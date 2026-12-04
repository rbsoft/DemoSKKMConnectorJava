package rbsoftskkm.ui;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.jar.JarFile;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import rbsoftskkm.examples.Sample;

public final class ExampleSource {
    // Индекс файлов примеров строится один раз.
    private static Map<String, Source> FileIndex;

    // Где лежит исходник примера: файл на диске или запись в jar.
    private record Source(Path File, String Resource) {
    }

    private ExampleSource() {
    }

    public static String Read(ExampleItem example) {
        var raw = RawText(example.Instance.getClass().getSimpleName());
        return raw == null ? "" : FormatForDisplay(raw);
    }

    public static String RawText(String className) {
        var source = Index().get(className + ".java");
        if (source == null)
            return null;
        try {
            if (source.File() != null)
                return Files.readString(source.File(), StandardCharsets.UTF_8);
            try (InputStream stream = ExampleSource.class.getClassLoader().getResourceAsStream(source.Resource())) {
                return stream == null ? null : new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            return null;
        }
    }

    /**
     * Имя вызываемого метода коннектора (последний {@code connector.X().join()}) — для дерева и заголовка.
     */
    public static String ConnectorMethod(String className, String fallback) {
        var raw = RawText(className);
        if (raw == null)
            return fallback;
        var matcher = Pattern.compile("(?:kkm|connector)\\.([A-Za-z0-9]+)\\(\\)\\.join\\(\\)").matcher(raw);
        String last = null;
        while (matcher.find())
            last = matcher.group(1);
        return last != null ? last : fallback;
    }

    private static synchronized Map<String, Source> Index() {
        if (FileIndex == null)
            FileIndex = BuildFileIndex();
        return FileIndex;
    }

    private static Map<String, Source> BuildFileIndex() {
        var map = new TreeMap<String, Source>(String.CASE_INSENSITIVE_ORDER);
        var prefix = Sample.class.getPackageName().replace('.', '/');
        for (var root : Roots()) {
            if (Files.isDirectory(root)) {
                for (var examplesDir : List.of(root.resolve(prefix), root.resolve("src/main/java").resolve(prefix))) {
                    if (!Files.isDirectory(examplesDir))
                        continue;
                    try (Stream<Path> files = Files.walk(examplesDir)) {
                        files.filter(f -> f.toString().endsWith(".java"))
                            .forEach(f -> map.putIfAbsent(f.getFileName().toString(), new Source(f, null)));
                    } catch (IOException e) {
                        // пропускаем папку
                    }
                }
            } else if (Files.isRegularFile(root)) {
                try (var jar = new JarFile(root.toFile())) {
                    jar.stream().map(e -> e.getName())
                        .filter(n -> n.startsWith(prefix + "/") && n.endsWith(".java"))
                        .forEach(n -> map.putIfAbsent(n.substring(n.lastIndexOf('/') + 1), new Source(null, n)));
                } catch (IOException e) {
                    // пропускаем jar
                }
            }
        }
        return map;
    }

    // Тело метода примера + создание коннектора в начале, как в клиентском коде.
    private static String FormatForDisplay(String text) {
        text = text.replace("\r\n", "\n");
        var start = text.indexOf("    public SkkmConnector ");
        if (start < 0)
            return text.strip();

        var brace = text.indexOf('{', start);
        if (brace < 0)
            return text.strip();

        var depth = 0;
        var end = -1;
        for (var i = brace; i < text.length(); i++) {
            if (text.charAt(i) == '{') depth++;
            else if (text.charAt(i) == '}') {
                depth--;
                if (depth == 0) {
                    end = i;
                    break;
                }
            }
        }
        if (end < 0)
            return text.strip();

        var body = Unindent(text.substring(brace + 1, end).stripTrailing());
        body = Pattern.compile("\\nreturn connector;\\s*$").matcher(body).replaceAll("").stripTrailing();
        var imports = Arrays.stream(text.split("\n"))
            .filter(line -> line.startsWith("import "))
            .collect(Collectors.joining("\n"));
        return imports + "\n\nvar connector = new SkkmConnector();\n" + body + "\n";
    }

    private static String Unindent(String text) {
        var lines = text.split("\n", -1);
        var pad = Arrays.stream(lines)
            .filter(line -> !line.isBlank())
            .mapToInt(line -> line.length() - line.stripLeading().length())
            .min()
            .orElse(0);
        if (pad <= 0)
            return text;
        return Arrays.stream(lines)
            .map(line -> line.length() >= pad ? line.substring(pad) : line)
            .collect(Collectors.joining("\n"));
    }

    private static List<Path> Roots() {
        var roots = new ArrayList<Path>();
        try {
            var location = Path.of(ExampleSource.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            roots.add(location);

            var dir = Files.isDirectory(location) ? location : location.getParent();
            while (dir != null) {
                if (Files.exists(dir.resolve("pom.xml"))) {
                    roots.add(dir);
                    break;
                }
                dir = dir.getParent();
            }
        } catch (URISyntaxException e) {
            // только рабочая папка
        }
        roots.add(Path.of("").toAbsolutePath());
        return roots;
    }
}
