package rbsoftskkm.ui;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Чтение исходника примера для панели «Запрос».
 */
public final class ExampleSource {

    private ExampleSource() {
    }

    public static String Read(ExampleItem example) {
        String fileName = example.Instance.getClass().getSimpleName() + ".java";
        for (Path root : roots()) {
            Path examplesDir = root.resolve("src/main/java/rbsoftskkm/examples");
            if (!Files.isDirectory(examplesDir)) {
                continue;
            }
            try (Stream<Path> files = Files.walk(examplesDir)) {
                Path match = files.filter(p -> p.getFileName().toString().equals(fileName))
                        .findFirst().orElse(null);
                if (match != null) {
                    return formatForDisplay(Files.readString(match, StandardCharsets.UTF_8));
                }
            } catch (IOException ignored) {
                // ищем в следующем корне
            }
        }
        return "";
    }

    private static String formatForDisplay(String text) {
        int start = text.indexOf("    public SkkmConnector ");
        if (start < 0) {
            return text.trim();
        }
        int brace = text.indexOf('{', start);
        if (brace < 0) {
            return text.trim();
        }

        int depth = 0;
        int end = -1;
        for (int i = brace; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '{') {
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0) {
                    end = i;
                    break;
                }
            }
        }
        if (end < 0) {
            return text.trim();
        }

        String body = unindent(text.substring(brace + 1, end).stripTrailing());
        body = body.replaceAll("\\r?\\n\\s*return kkm;\\s*$", "");
        body = body.stripTrailing();

        return "import rbsoftskkm.core.SkkmConnector;\n\n"
                + "try (SkkmConnector kkm = new SkkmConnector()) {\n"
                + body + "\n}\n";
    }

    private static String unindent(String text) {
        String[] lines = text.replace("\r\n", "\n").split("\n", -1);
        int pad = Integer.MAX_VALUE;
        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            int spaces = 0;
            while (spaces < line.length() && Character.isWhitespace(line.charAt(spaces))) {
                spaces++;
            }
            pad = Math.min(pad, spaces);
        }
        if (pad <= 0 || pad == Integer.MAX_VALUE) {
            return text;
        }
        List<String> result = new ArrayList<>();
        for (String line : lines) {
            result.add(line.length() >= pad ? line.substring(pad) : line);
        }
        return String.join("\n", result);
    }

    /** Каталог запуска и вверх до папки с pom.xml. */
    private static List<Path> roots() {
        List<Path> roots = new ArrayList<>();
        Path dir = Path.of("").toAbsolutePath();
        roots.add(dir);
        while (dir != null) {
            if (Files.exists(dir.resolve("pom.xml"))) {
                roots.add(dir);
                break;
            }
            dir = dir.getParent();
        }
        return roots;
    }
}
