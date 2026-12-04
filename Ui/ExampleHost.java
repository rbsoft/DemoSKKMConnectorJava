package Ui;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import Core.SkkmConnector;
import Examples.Sample;

public final class ExampleHost {
    private ExampleHost() {
    }

    public static final class ExampleItem {
        public String[] GroupPath = new String[0];
        public String Title = "";
        public String MethodName = "";
        public boolean DocumentIdOptional;
        public boolean GuidOptional;
        public int SortOrder;
        public Set<String> Fields = new HashSet<>();
        public Sample Instance;
        public Method Method;

        public boolean Uses(String field) {
            return Fields.contains(field);
        }

        public SkkmConnector Run() throws Exception {
            try {
                return (SkkmConnector) Method.invoke(Instance);
            } catch (InvocationTargetException e) {
                if (e.getCause() instanceof Exception cause)
                    throw cause;
                throw e;
            }
        }
    }

    public static final class ExampleTreeNode {
        public String Title = "";
        public ExampleItem Item;
        public final List<ExampleTreeNode> Children = new ArrayList<>();
    }

    public static final class Examples {
        private static final String[] RootOrder =
            { "Авторизация", "Служебные", "Администрирование", "Работа с ККМ" };

        private static final Map<String, Integer> FolderOrder = Map.ofEntries(
            Map.entry("ККТ", 0),
            Map.entry("Служба", 1),
            Map.entry("Кассовые смены", 0),
            Map.entry("Отчеты", 1),
            Map.entry("Печать чеков", 2),
            Map.entry("Примеры чеков", 0),
            Map.entry("Корректировочные чеки", 3),
            Map.entry("Корректировки ФФД 1.0.5", 0),
            Map.entry("Корректировки ФФД 1.2", 1),
            Map.entry("Денежный ящик", 4),
            Map.entry("Нефискальные чеки", 5),
            Map.entry("Очередь", 6),
            Map.entry("Работа с маркировкой", 7));

        // Поля панели, которые ищем в исходнике примера.
        private static final String[] PanelFields =
        {
            "cashierName", "cashierVatin", "documentId", "fromDate", "toDate", "filePath",
            "pool", "checkNumber", "cashAmount", "guid", "confirmationType", "codes",
            "shiftNumber", "isProcessed", "markingCode", "markingQuantity", "measureOfQuantity",
            "fractionalQuantityNumerator", "fractionalQuantityDenominator",
            "plannedStatus", "notSendToServer", "waitForResult",
        };

        public static final List<ExampleTreeNode> Tree = BuildTree();

        private Examples() {
        }

        private static List<ExampleTreeNode> BuildTree() {
            var roots = new LinkedHashMap<String, ExampleTreeNode>();
            for (var item : Discover())
                Place(roots, item);

            return roots.values().stream()
                .sorted(Comparator.comparingInt(n -> IndexOf(RootOrder, n.Title)))
                .map(Examples::SortNode)
                .toList();
        }

        // Классы примеров — наследники Sample в пакете примеров (папка классов или jar).
        private static List<ExampleItem> Discover() {
            var items = new ArrayList<ExampleItem>();
            var prefix = Sample.class.getPackageName().replace('.', '/') + "/";
            for (var name : ClassFiles(prefix)) {
                try {
                    var type = Class.forName(name.substring(0, name.length() - ".class".length()).replace('/', '.'));
                    if (type != Sample.class && Sample.class.isAssignableFrom(type) && !Modifier.isAbstract(type.getModifiers()))
                        items.add(From(type));
                } catch (ReflectiveOperationException | LinkageError e) {
                    // не пример
                }
            }
            return items;
        }

        private static List<String> ClassFiles(String prefix) {
            var names = new ArrayList<String>();
            try {
                var location = Path.of(Sample.class.getProtectionDomain().getCodeSource().getLocation().toURI());
                if (Files.isDirectory(location)) {
                    try (Stream<Path> files = Files.walk(location.resolve(prefix))) {
                        files.filter(f -> f.toString().endsWith(".class"))
                            .forEach(f -> names.add(location.relativize(f).toString().replace('\\', '/')));
                    }
                } else {
                    try (var jar = new JarFile(location.toFile())) {
                        jar.stream().map(e -> e.getName())
                            .filter(n -> n.startsWith(prefix) && n.endsWith(".class"))
                            .forEach(names::add);
                    }
                }
            } catch (IOException | URISyntaxException e) {
                // нет примеров
            }
            return names;
        }

        private static void Place(Map<String, ExampleTreeNode> roots, ExampleItem item) {
            var path = item.GroupPath.length == 0 ? new String[] { "Прочее" } : item.GroupPath;
            var node = Folder(roots, path[0]);
            for (var i = 1; i < path.length; i++)
                node = Folder(node, path[i]);
            var leaf = new ExampleTreeNode();
            leaf.Title = item.Title;
            leaf.Item = item;
            node.Children.add(leaf);
        }

        private static ExampleTreeNode Folder(Map<String, ExampleTreeNode> roots, String title) {
            return roots.computeIfAbsent(title, t -> {
                var node = new ExampleTreeNode();
                node.Title = t;
                return node;
            });
        }

        private static ExampleTreeNode Folder(ExampleTreeNode parent, String title) {
            for (var child : parent.Children)
                if (child.Item == null && child.Title.equals(title))
                    return child;
            var node = new ExampleTreeNode();
            node.Title = title;
            parent.Children.add(node);
            return node;
        }

        private static ExampleTreeNode SortNode(ExampleTreeNode node) {
            node.Children.sort((a, b) -> {
                if (a.Item == null && b.Item == null)
                    return Integer.compare(FolderOrder.getOrDefault(a.Title, Integer.MAX_VALUE),
                        FolderOrder.getOrDefault(b.Title, Integer.MAX_VALUE));
                if (a.Item == null) return -1;
                if (b.Item == null) return 1;
                var byOrder = Integer.compare(a.Item.SortOrder, b.Item.SortOrder);
                return byOrder != 0 ? byOrder : a.Title.compareTo(b.Title);
            });

            for (var child : node.Children)
                if (child.Item == null)
                    SortNode(child);
            return node;
        }

        private static ExampleItem From(Class<?> type) throws ReflectiveOperationException {
            var method = Arrays.stream(type.getDeclaredMethods())
                .filter(m -> Modifier.isPublic(m.getModifiers()) && !Modifier.isStatic(m.getModifiers()))
                .filter(m -> m.getReturnType() == SkkmConnector.class && m.getParameterCount() == 0)
                .reduce((a, b) -> {
                    throw new IllegalStateException("В примере " + type.getSimpleName() + " больше одного метода.");
                })
                .orElseThrow();

            var source = ExampleSource.RawText(type.getSimpleName());
            var text = source != null ? source : "";

            var fields = new HashSet<String>();
            for (var field : PanelFields)
                if (Pattern.compile("(?<![.\\w])" + field + "\\b").matcher(text).find())
                    fields.add(field);
            // RequestKM не пишет guid в коде, но поле нужно для ConfirmKM после ответа.
            if (Boolean.TRUE.equals(Const(type, "NeedGuid")))
                fields.add("guid");

            var group = Const(type, "GroupPath") instanceof String g ? g : "Прочее";

            var item = new ExampleItem();
            item.GroupPath = Arrays.stream(group.split("\\|")).map(String::strip).filter(s -> !s.isEmpty()).toArray(String[]::new);
            item.Title = Const(type, "Title") instanceof String title ? title : type.getSimpleName();
            item.MethodName = ExampleSource.ConnectorMethod(type.getSimpleName(), type.getSimpleName());
            item.DocumentIdOptional = Boolean.TRUE.equals(Const(type, "DocumentIdOptional"));
            item.GuidOptional = Boolean.TRUE.equals(Const(type, "GuidOptional"));
            item.SortOrder = Const(type, "SortOrder") instanceof Integer order ? order : Integer.MAX_VALUE;
            item.Fields = fields;
            item.Instance = (Sample) type.getDeclaredConstructor().newInstance();
            item.Method = method;
            return item;
        }

        private static Object Const(Class<?> type, String name) {
            try {
                var field = type.getDeclaredField(name);
                return Modifier.isStatic(field.getModifiers()) ? field.get(null) : null;
            } catch (ReflectiveOperationException e) {
                return null;
            }
        }

        private static int IndexOf(String[] order, String title) {
            var index = Arrays.asList(order).indexOf(title);
            return index < 0 ? Integer.MAX_VALUE : index;
        }
    }
}
