package rbsoftskkm;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.ui.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Главное окно.
 */
public final class MainWindow extends JFrame {

    private final ConnectionSettings connection = new ConnectionSettings();

    private final JTextField host = field(ConnectionSettings.HintHost);
    private final JTextField port = field(ConnectionSettings.HintPort);
    private final JTextField token = field("Токен (api_key)");
    private final JTextField device = field(ConnectionSettings.HintDevice);
    private final JTextField cashier = field("Кассир, напр. " + ConnectionSettings.HintCashier);
    private final JTextField cashierVatin = field("ИНН кассира");
    private final JTextField documentId = field("Id документа (DocId / taskId)");
    private final JTextField from = field(ConnectionSettings.DateFormat);
    private final JTextField to = field(ConnectionSettings.DateFormat);

    private final DefaultMutableTreeNode root = new DefaultMutableTreeNode("Коллекция");
    private final DefaultTreeModel treeModel = new DefaultTreeModel(root);
    private final JTree tree = new JTree(treeModel);

    private final JButton run = new JButton("Выполнить");
    private final JButton cancel = new JButton("Отменить");
    private final JButton copy = new JButton(new CopyIcon(16));
    private final JLabel status = new JLabel("");
    private final JLabel methodBadge = new JLabel(" ");
    private final JLabel requestTitle = new JLabel("Выберите пример слева");
    private final DocTextPane source = new DocTextPane();
    private final JTextPane response = new JTextPane();

    private ExampleItem selected;
    private String currentSource = "";

    public MainWindow() {
        super("Демо SkkmConnector");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1470, 910);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ConnectionSettings.DateFormat);
        from.setText(LocalDate.now().minusDays(7).format(formatter));
        to.setText(LocalDate.now().format(formatter));

        add(buildBody(), BorderLayout.CENTER);

        loadExamples();
        tree.addTreeSelectionListener(e -> onExampleSelected());
        run.addActionListener(e -> execute());
        cancel.addActionListener(e -> ExampleRunner.Session.Cancel());
        copy.setToolTipText("Скопировать код примера");
        copy.putClientProperty("JButton.buttonType", "toolBarButton");
        copy.setFocusable(false);
        copy.addActionListener(e -> Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(currentSource), null));

        run.setEnabled(false);
        cancel.setEnabled(false);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                ExampleRunner.Session.Dispose();
            }
        });
    }

    /** Разметка. */
    private JComponent buildHeader() {
        JPanel bar = new JPanel(new BorderLayout(12, 0));
        bar.setBorder(panelBorder());

        methodBadge.setOpaque(true);
        methodBadge.setForeground(Color.WHITE);
        methodBadge.setBorder(new EmptyBorder(3, 10, 3, 10));
        methodBadge.setFont(methodBadge.getFont().deriveFont(Font.BOLD));

        requestTitle.setFont(requestTitle.getFont().deriveFont(Font.BOLD, 14f));

        JPanel left = new JPanel(new BorderLayout(10, 0));
        left.setOpaque(false);
        left.add(methodBadge, BorderLayout.WEST);
        left.add(requestTitle, BorderLayout.CENTER);

        status.setForeground(App.muted());
        JPanel right = new JPanel(new BorderLayout(12, 0));
        right.setOpaque(false);
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
        buttons.setOpaque(false);
        buttons.add(run);
        buttons.add(cancel);
        right.add(status, BorderLayout.WEST);
        right.add(buttons, BorderLayout.EAST);

        bar.add(left, BorderLayout.CENTER);
        bar.add(right, BorderLayout.EAST);

        JPanel holder = new JPanel(new BorderLayout());
        holder.setOpaque(false);
        holder.setBorder(new EmptyBorder(10, 5, 0, 10));
        holder.add(bar, BorderLayout.CENTER);
        return holder;
    }

    private JComponent buildBody() {
        JPanel rightSide = new JPanel(new BorderLayout());
        rightSide.setOpaque(false);
        rightSide.add(buildHeader(), BorderLayout.NORTH);
        rightSide.add(buildEditors(), BorderLayout.CENTER);

        JSplitPane panes = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buildSidebar(), rightSide);
        panes.setResizeWeight(0.3);
        panes.setBorder(null);
        return panes;
    }

    private JComponent buildSidebar() {
        JPanel fields = new JPanel(new GridLayout(0, 1, 0, 4));
        fields.setOpaque(false);
        fields.add(row(host, port));
        fields.add(token);
        fields.add(device);
        fields.add(row(cashier, cashierVatin));
        fields.add(documentId);
        fields.add(row(from, to));

        JPanel connectionPanel = new JPanel(new BorderLayout(0, 8));
        connectionPanel.setBorder(panelBorder());
        connectionPanel.add(caption("ПОДКЛЮЧЕНИЕ"), BorderLayout.NORTH);
        connectionPanel.add(fields, BorderLayout.CENTER);

        tree.setRootVisible(false);
        tree.setShowsRootHandles(true);
        tree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        tree.setCellRenderer(new ExampleCellRenderer());

        JPanel collection = new JPanel(new BorderLayout(0, 8));
        collection.setBorder(panelBorder());
        collection.add(caption("КОЛЛЕКЦИЯ"), BorderLayout.NORTH);
        collection.add(new JScrollPane(tree), BorderLayout.CENTER);

        JPanel connectionHolder = new JPanel(new BorderLayout());
        connectionHolder.setOpaque(false);
        connectionHolder.add(connectionPanel, BorderLayout.NORTH);

        JPanel sidebar = new JPanel(new BorderLayout(0, 10));
        sidebar.setBorder(new EmptyBorder(10, 10, 10, 5));
        sidebar.add(connectionHolder, BorderLayout.NORTH);
        sidebar.add(collection, BorderLayout.CENTER);
        sidebar.setPreferredSize(new Dimension(280, 100));
        return sidebar;
    }

    private JComponent buildEditors() {
        source.setEditable(false);
        source.setFont(App.MonoFont);

        JPanel request = new JPanel(new BorderLayout(0, 8));
        request.setBorder(panelBorder());
        request.add(panelHeader("ЗАПРОС", copy), BorderLayout.NORTH);
        request.add(new JScrollPane(source), BorderLayout.CENTER);

        response.setEditable(false);
        response.setFont(App.MonoFont);

        JPanel answer = new JPanel(new BorderLayout(0, 8));
        answer.setBorder(panelBorder());
        answer.add(panelHeader("ОТВЕТ", null), BorderLayout.NORTH);
        answer.add(new JScrollPane(response), BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, request, answer);
        split.setResizeWeight(0.55);
        split.setBorder(new EmptyBorder(10, 5, 10, 10));
        return split;
    }

    /** Рамка панели: скругленная линия цвета темы плюс внутренние отступы. */
    private static javax.swing.border.Border panelBorder() {
        return BorderFactory.createCompoundBorder(
                new com.formdev.flatlaf.ui.FlatLineBorder(new Insets(1, 1, 1, 1),
                        UIManager.getColor("Component.borderColor"), 1f, 10),
                new EmptyBorder(10, 10, 10, 10));
    }

    private static JPanel panelHeader(String text, JComponent right) {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(caption(text), BorderLayout.WEST);
        if (right != null) {
            header.add(right, BorderLayout.EAST);
        }
        header.setPreferredSize(new Dimension(10, 26));
        return header;
    }

    private static JTextField field(String hint) {
        JTextField box = new JTextField();
        box.putClientProperty("JTextField.placeholderText", hint);
        box.setMargin(new Insets(4, 6, 4, 6));
        box.setToolTipText(hint.isEmpty() ? null : hint);
        return box;
    }

    private static JPanel row(JComponent left, JComponent right) {
        JPanel panel = new JPanel(new GridLayout(1, 2, 6, 0));
        panel.setOpaque(false);
        panel.add(left);
        panel.add(right);
        return panel;
    }

    private static JLabel caption(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(App.muted());
        label.setFont(label.getFont().deriveFont(11f));
        return label;
    }

    /** Дерево. */

    private void loadExamples() {
        root.removeAllChildren();
        for (ExampleTreeNode node : ExampleHost.Tree()) {
            root.add(toSwingNode(node));
        }
        treeModel.reload();
        for (int i = 0; i < tree.getRowCount(); i++) {
            tree.expandRow(i);
        }
    }

    private DefaultMutableTreeNode toSwingNode(ExampleTreeNode node) {
        DefaultMutableTreeNode swing = new DefaultMutableTreeNode(node.Item == null ? node.Title : node.Item);
        for (ExampleTreeNode child : node.Children) {
            swing.add(toSwingNode(child));
        }
        return swing;
    }

    private void onExampleSelected() {
        TreePath path = tree.getSelectionPath();
        selected = null;
        if (path != null) {
            Object value = ((DefaultMutableTreeNode) path.getLastPathComponent()).getUserObject();
            if (value instanceof ExampleItem item) {
                selected = item;
            }
        }

        run.setEnabled(selected != null);
        if (selected == null) {
            requestTitle.setText("Выберите пример слева");
            methodBadge.setText(" ");
            currentSource = "";
            source.setDocSpans(JavaHighlighter.Apply(source.getStyledDocument(), ""));
            return;
        }

        requestTitle.setText(selected.Title);
        methodBadge.setText(selected.HttpMethod());
        methodBadge.setBackground(ExampleCellRenderer.MethodColor(selected.HttpMethod()));
        currentSource = ExampleSource.Read(selected);
        source.setDocSpans(JavaHighlighter.Apply(source.getStyledDocument(), currentSource));
        source.setCaretPosition(0);
        status.setText("");
    }

    /** Запуск. */

    private void execute() {
        if (selected == null) {
            return;
        }

        connection.Host = orHint(host.getText(), ConnectionSettings.HintHost);
        connection.Port = parsePort(orHint(port.getText(), ConnectionSettings.HintPort));
        connection.Token = token.getText();
        connection.Device = orHint(device.getText(), ConnectionSettings.HintDevice);
        connection.Cashier = cashier.getText();
        connection.CashierVatin = cashierVatin.getText();
        connection.DocumentId = documentId.getText();
        connection.FromText = from.getText();
        connection.ToText = to.getText();

        if (!connection.TryRead(selected.NeedDocumentId)) {
            status.setForeground(App.StatusErrorColor);
            status.setText(connection.Error);
            return;
        }

        ExampleRunner.ApplyConnection(selected.Instance, connection);

        run.setEnabled(false);
        cancel.setEnabled(true);
        status.setForeground(App.muted());
        status.setText("Выполняется...");

        ExampleItem example = selected;
        new SwingWorker<SkkmConnector, Void>() {
            @Override
            protected SkkmConnector doInBackground() {
                return ExampleRunner.Invoke(example);
            }

            @Override
            protected void done() {
                run.setEnabled(selected != null);
                cancel.setEnabled(false);
                try {
                    SkkmConnector kkm = get();
                    JsonHighlighter.Apply(response.getStyledDocument(), ResponseText.Format(kkm));
                    response.setCaretPosition(0);
                    status.setForeground(kkm.Ok ? App.StatusOkColor : App.StatusErrorColor);
                    status.setText(kkm.Ok ? "OK" : "Ошибка " + kkm.ErrorCode);
                } catch (Exception ex) {
                    Throwable cause = ex.getCause() == null ? ex : ex.getCause();
                    JsonHighlighter.Apply(response.getStyledDocument(), String.valueOf(cause.getMessage()));
                    status.setForeground(App.StatusErrorColor);
                    status.setText("Ошибка");
                }
            }
        }.execute();
    }

    private static String orHint(String text, String hint) {
        return text == null || text.isBlank() ? hint : text;
    }

    private static int parsePort(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}