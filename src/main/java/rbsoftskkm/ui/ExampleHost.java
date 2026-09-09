package rbsoftskkm.ui;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.examples.Sample;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * Поиск примеров и запуск выбранного.
 */
public final class ExampleHost {

    private static final String ExamplesPackage = "rbsoftskkm.examples";

    private static final String[] RootOrder = {
            "Авторизация",
            "Служебные",
            "Администрирование",
            "Работа с ККМ"
    };

    private static final Map<String, Integer> KnownOrder = new HashMap<>();

    static {
        KnownOrder.put("ККТ", 0);
        KnownOrder.put("Служба", 1);
        KnownOrder.put("Кассовые смены", 0);
        KnownOrder.put("Отчеты", 1);
        KnownOrder.put("Печать чеков", 2);
        KnownOrder.put("Примеры чеков", 0);
        KnownOrder.put("Корректировочные чеки", 3);
        KnownOrder.put("Корректировки ФФД 1.0.5", 0);
        KnownOrder.put("Корректировки ФФД 1.2", 1);
        KnownOrder.put("Денежный ящик", 4);
        KnownOrder.put("Нефискальные чеки", 5);
        KnownOrder.put("Рекламные чеки", 0);
        KnownOrder.put("Работа с картинками", 1);
        KnownOrder.put("Очередь", 6);
        KnownOrder.put("Работа с маркировкой", 7);
        KnownOrder.put("Фискализация", 8);
        KnownOrder.put("Шаблоны чека", 9);
        KnownOrder.put("Операции", 10);
    }

    private static List<ExampleTreeNode> tree;

    private ExampleHost() {
    }

    /** Дерево примеров, как в списке «Коллекция». */
    public static List<ExampleTreeNode> Tree() {
        if (tree == null) {
            tree = buildTree();
        }
        return tree;
    }

    private static List<ExampleTreeNode> buildTree() {
        List<ExampleItem> items = new ArrayList<>();
        for (Class<?> type : findExampleClasses()) {
            ExampleItem item = from(type);
            if (item != null) {
                items.add(item);
            }
        }
        items.sort(Comparator.comparing((ExampleItem i) -> String.join("/", i.GroupPath))
                .thenComparing(i -> i.Title));

        Map<String, ExampleTreeNode> roots = new LinkedHashMap<>();
        for (ExampleItem item : items) {
            addItem(roots, item);
        }

        List<ExampleTreeNode> result = new ArrayList<>(roots.values());
        result.sort(Comparator.comparingInt(n -> rootIndex(n.Title)));
        for (ExampleTreeNode node : result) {
            sortNode(node);
        }
        return result;
    }

    private static void addItem(Map<String, ExampleTreeNode> roots, ExampleItem item) {
        if (item.GroupPath.length == 0) {
            getOrCreateRoot(roots, "Прочее").Children.add(new ExampleTreeNode(item.Title, item));
            return;
        }
        ExampleTreeNode node = getOrCreateRoot(roots, item.GroupPath[0]);
        for (int i = 1; i < item.GroupPath.length; i++) {
            node = getOrCreateChild(node, item.GroupPath[i]);
        }
        node.Children.add(new ExampleTreeNode(item.Title, item));
    }

    private static ExampleTreeNode getOrCreateRoot(Map<String, ExampleTreeNode> roots, String title) {
        return roots.computeIfAbsent(title, t -> new ExampleTreeNode(t, null));
    }

    private static ExampleTreeNode getOrCreateChild(ExampleTreeNode parent, String title) {
        for (ExampleTreeNode child : parent.Children) {
            if (child.Item == null && child.Title.equals(title)) {
                return child;
            }
        }
        ExampleTreeNode node = new ExampleTreeNode(title, null);
        parent.Children.add(node);
        return node;
    }

    private static void sortNode(ExampleTreeNode node) {
        node.Children.sort((a, b) -> {
            if (a.Item == null && b.Item == null) {
                return Integer.compare(childIndex(a.Title), childIndex(b.Title));
            }
            if (a.Item == null) {
                return -1;
            }
            if (b.Item == null) {
                return 1;
            }
            int byOrder = Integer.compare(a.Item.SortOrder, b.Item.SortOrder);
            return byOrder != 0 ? byOrder : a.Title.compareTo(b.Title);
        });
        for (ExampleTreeNode child : node.Children) {
            if (child.Item == null) {
                sortNode(child);
            }
        }
    }

    private static ExampleItem from(Class<?> type) {
        Method method = null;
        for (Method candidate : type.getDeclaredMethods()) {
            if (Modifier.isPublic(candidate.getModifiers())
                    && candidate.getReturnType() == SkkmConnector.class
                    && candidate.getParameterCount() == 0) {
                method = candidate;
                break;
            }
        }
        if (method == null) {
            return null;
        }

        String groupPath = stringField(type, "GroupPath");
        if (groupPath == null || groupPath.isBlank()) {
            groupPath = stringField(type, "Group");
        }
        if (groupPath == null || groupPath.isBlank()) {
            groupPath = "Прочее";
        }

        String[] path = Arrays.stream(groupPath.split("\\|"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        String title = stringField(type, "Title");
        Sample instance;
        try {
            instance = (Sample) type.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            return null;
        }

        ExampleItem item = new ExampleItem();
        item.GroupPath = path;
        item.Title = title == null ? type.getSimpleName() : title;
        item.NeedDocumentId = Boolean.TRUE.equals(field(type, "NeedDocumentId"));
        Object order = field(type, "SortOrder");
        item.SortOrder = order instanceof Integer value ? value : Integer.MAX_VALUE;
        item.Instance = instance;
        item.Method = method;
        return item;
    }

    private static String stringField(Class<?> type, String name) {
        Object value = field(type, name);
        return value instanceof String text ? text : null;
    }

    private static Object field(Class<?> type, String name) {
        try {
            java.lang.reflect.Field f = type.getField(name);
            if (!Modifier.isStatic(f.getModifiers())) {
                return null;
            }
            return f.get(null);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    private static int rootIndex(String title) {
        for (int i = 0; i < RootOrder.length; i++) {
            if (RootOrder[i].equals(title)) {
                return i;
            }
        }
        return Integer.MAX_VALUE;
    }

    private static int childIndex(String title) {
        Integer index = KnownOrder.get(title);
        return index == null ? Integer.MAX_VALUE : index;
    }

    /** Классы-примеры из пакета rbsoftskkm.examples (каталог классов или jar). */
    private static List<Class<?>> findExampleClasses() {
        List<Class<?>> found = new ArrayList<>();
        String path = ExamplesPackage.replace('.', '/');
        try {
            Enumeration<URL> urls = Thread.currentThread().getContextClassLoader().getResources(path);
            while (urls.hasMoreElements()) {
                URL url = urls.nextElement();
                if ("file".equals(url.getProtocol())) {
                    collectFromDirectory(new File(url.toURI()), ExamplesPackage, found);
                } else if ("jar".equals(url.getProtocol())) {
                    collectFromJar(url, path, found);
                }
            }
        } catch (IOException | URISyntaxException e) {
            return found;
        }
        return found;
    }

    private static void collectFromDirectory(File dir, String packageName, List<Class<?>> found) {
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isDirectory()) {
                collectFromDirectory(file, packageName + "." + file.getName(), found);
            } else if (file.getName().endsWith(".class")) {
                addClass(packageName + "." + file.getName().substring(0, file.getName().length() - 6), found);
            }
        }
    }

    private static void collectFromJar(URL url, String path, List<Class<?>> found) throws IOException {
        String file = url.getPath();
        String jarPath = file.substring(5, file.indexOf('!'));
        try (JarFile jar = new JarFile(java.net.URLDecoder.decode(jarPath, java.nio.charset.StandardCharsets.UTF_8))) {
            Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (name.startsWith(path) && name.endsWith(".class")) {
                    addClass(name.substring(0, name.length() - 6).replace('/', '.'), found);
                }
            }
        }
    }

    private static void addClass(String className, List<Class<?>> found) {
        try {
            Class<?> type = Class.forName(className);
            if (Sample.class.isAssignableFrom(type) && type != Sample.class
                    && !Modifier.isAbstract(type.getModifiers())) {
                found.add(type);
            }
        } catch (ClassNotFoundException | NoClassDefFoundError ignored) {
            // класс не относится к примерам
        }
    }
}
