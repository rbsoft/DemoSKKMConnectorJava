package rbsoftskkm;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JTree;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.ToolTipManager;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.BadLocationException;
import javax.swing.text.StyledDocument;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;
import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.enums.KmConfirmationType;
import rbsoftskkm.dto.enums.MarkingPlannedStatus;
import rbsoftskkm.dto.enums.MeasureOfQuantity;
import rbsoftskkm.ui.ConnectionSettings;
import rbsoftskkm.ui.EnumChoices;
import rbsoftskkm.ui.EnumChoices.EnumChoice;
import rbsoftskkm.ui.ExampleItem;
import rbsoftskkm.ui.ExampleSource;
import rbsoftskkm.ui.ExampleTreeNode;
import rbsoftskkm.ui.Examples;
import rbsoftskkm.ui.JavaHighlighter;

public final class MainWindow extends JFrame {
    private final ConnectionSettings _connection = new ConnectionSettings();

    private JTextField _address;
    private JTextField _token;
    private JComboBox<String> _device;
    private JComponent _cashierPanel;
    private JComponent _periodPanel;
    private JComponent _filePanel;
    private JTextField _pool;
    private JTextField _checkNumber;
    private JTextField _cashAmount;
    private JTextField _guid;
    private JComboBox<String> _confirmationType;
    private JTextArea _codes;
    private JComponent _codesPanel;
    private JTextField _shiftNumber;
    private JComboBox<String> _isProcessed;
    private JTextField _markingCode;
    private JComponent _markingQuantityPanel;
    private JTextField _markingQuantity;
    private JComboBox<EnumChoice<MeasureOfQuantity>> _measureOfQuantity;
    private JComponent _fractionalQuantityPanel;
    private JTextField _fractionalNumerator;
    private JTextField _fractionalDenominator;
    private JComboBox<EnumChoice<MarkingPlannedStatus>> _plannedStatus;
    private JCheckBox _notSendToServer;
    private JCheckBox _waitForResult;
    private JTextField _cashier;
    private JTextField _cashierVatin;
    private JTextField _documentId;
    private JTextField _filePath;
    private CalendarDatePicker _from;
    private CalendarDatePicker _to;
    private JTree _tree;
    private JButton _run;
    private JButton _cancel;
    private JLabel _status;
    private DocTextPane _source;
    private JButton _copy;
    private DocTextPane _response;
    private JLabel _requestTitle;

    private static final Color WindowBackground = new Color(0x17171A);
    private static final Color PanelBackground = new Color(0x1E1E22);
    private static final Color EditorBackground = new Color(0x1B1B1F);
    private static final Color HeaderBackground = new Color(0x232327);
    private static final Color BorderColor = new Color(0x2C2C32);
    private static final Color TextColor = new Color(0xE6E6EA);
    private static final Color CodeColor = new Color(0xDCDCDC);
    private static final Color DescriptionBrush = new Color(0x7E7E86);
    private static final Color StatusOkBrush = new Color(0x62C073);
    private static final Color StatusErrorBrush = new Color(0xE06C75);
    private static final Color StatusIdleBrush = new Color(0x7E7E86);

    private ExampleItem _selected;
    private final Map<ExampleItem, Result> _results = new HashMap<>();
    private DefaultMutableTreeNode _selectedLeaf;
    private boolean _syncingSelection;
    private String _currentSource = "";
    private String _currentResponse = "";
    private int _deviceLoadVersion;
    private boolean _reopeningDevices;

    // Ответ примера, статус и его цвет.
    private record Result(String Response, String Status, Color Brush) {
    }

    public MainWindow() {
        super("Демо SkkmConnector");
        BindControls();

        // Даты списков необязательны: пустые from/to не уходят в запрос (Сервер ККМ 4.0.70.1116+).
        _from.SelectedDateChanged = this::LimitPeriod;
        _to.SelectedDateChanged = this::LimitPeriod;
        LimitPeriod();

        _device.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                if (!_reopeningDevices)
                    LoadDevicesAsync();
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
            }
        });

        var root = new DefaultMutableTreeNode();
        for (var node : Examples.Tree)
            root.add(BuildNode(node));
        _tree.setModel(new DefaultTreeModel(root));
        for (var row = 0; row < _tree.getRowCount(); row++)
            _tree.expandRow(row);

        _tree.addTreeSelectionListener(e -> OnExampleSelected());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                _tree.requestFocusInWindow();
            }

            @Override
            public void windowClosed(WindowEvent e) {
                Connector.Instance.Dispose();
            }
        });
    }

    // Окно и элементы управления: слева — о программе, подключение и коллекция; справа — запрос и ответ.
    private void BindControls() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 740);
        setMinimumSize(new Dimension(880, 520));
        setLocationRelativeTo(null);
        getContentPane().setBackground(WindowBackground);
        try (var icon = MainWindow.class.getResourceAsStream("/Assets/skkmconnector-java-icon.png")) {
            if (icon != null)
                setIconImage(ImageIO.read(icon));
        } catch (IOException e) {
            // без иконки
        }

        // Левая панель: о программе + подключение + коллекция
        var aboutButton = IconButton(new MaterialIcon(MaterialIcon.Kind.AlertCircleOutline), "Открыть справку (PDF)");
        aboutButton.addActionListener(e -> OnAboutClick());
        var about = new RoundedPanel(PanelBackground, 6, new Insets(8, 12, 8, 12));
        about.setLayout(new BorderLayout());
        about.add(Section("О ПРОГРАММЕ"), BorderLayout.CENTER);
        about.add(aboutButton, BorderLayout.EAST);
        about.setMinimumSize(new Dimension(0, 38));

        _address = Field("Адрес сервера, напр. localhost:4398");
        _address.setText("localhost");
        _token = Field("Токен (api_key)");
        _device = new JComboBox<>(new DefaultComboBoxModel<>());
        _device.setRenderer(new DevicePlaceholderRenderer(_device.getRenderer(), "Имя ККТ"));
        _device.setMaximumRowCount(12);
        _device.setToolTipText("Нажмите, чтобы получить список ККТ с сервера");

        // Поля ниже показываются только для запросов, которым они нужны
        _cashier = Field("Кассир, напр. Иванов А.И.");
        _cashierVatin = Field("ИНН кассира");
        _cashierVatin.setPreferredSize(new Dimension(140, _cashierVatin.getPreferredSize().height));
        _cashierPanel = Row(_cashier, _cashierVatin);
        _documentId = Field("Id документа (DocId / taskId)");
        // Дату можно ввести вручную или выбрать в календаре
        _from = new CalendarDatePicker("С (необяз.)", "from — пусто: параметр не отправляется");
        _to = new CalendarDatePicker("По (необяз.)", "to — пусто: параметр не отправляется");
        _periodPanel = Columns(_from, _to);
        _filePath = Field("Картинка (BMP/PNG)");
        _filePath.setEditable(false);
        var browse = new JButton("Обзор…");
        browse.addActionListener(e -> OnBrowseFileClick());
        _filePanel = Row(_filePath, browse);
        _pool = Field("Имя пула (Pool)");
        _checkNumber = Field("Номер ФД (CheckNumber), напр. 1");
        _cashAmount = Field("Сумма (CashAmount), напр. 1000");
        _guid = Field("Guid из проверки КМ (RequestKM)");
        _confirmationType = new JComboBox<>(new String[] {
            "Включён в документ (Included)",
            "Не включён в документ (NotIncluded)" });
        _confirmationType.setToolTipText("Признак подтверждения кода маркировки (ConfirmationType)");
        _codes = new JTextArea(3, 20);
        _codes.setLineWrap(true);
        _codes.setWrapStyleWord(true);
        _codes.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Коды маркировки (Codes) — несколько через запятую");
        _codesPanel = new JScrollPane(_codes);
        _codesPanel.setPreferredSize(new Dimension(100, 64));
        _codesPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        _shiftNumber = Field("Смена (необяз.), напр. 1");
        _shiftNumber.setToolTipText("shift — пусто: параметр не отправляется");
        _isProcessed = new JComboBox<>(new String[] {
            "Обработка: не задано",
            "Обработка: успешные (true)",
            "Обработка: неуспешные (false)" });
        _isProcessed.setToolTipText("isProcessed — «не задано»: параметр не отправляется");
        // Проверка кода маркировки (RequestKM)
        _markingCode = Field("Код маркировки в Base64 (MarkingCode)");
        _markingQuantity = Field("Количество (Quantity)");
        _markingQuantity.setText("1");
        _measureOfQuantity = new JComboBox<>(EnumChoices.Measures);
        _measureOfQuantity.setMaximumRowCount(12);
        _measureOfQuantity.setToolTipText("Мера количества (MeasureOfQuantity), таблица 114 ФФД");
        _markingQuantityPanel = Columns(_markingQuantity, _measureOfQuantity);
        _fractionalNumerator = Field("Числитель дроби");
        _fractionalDenominator = Field("Знаменатель дроби");
        _fractionalQuantityPanel = Columns(_fractionalNumerator, _fractionalDenominator);
        _plannedStatus = new JComboBox<>(EnumChoices.PlannedStatuses);
        _plannedStatus.setToolTipText("Планируемый статус товара (PlannedStatus), таблица 105 ФФД");
        _notSendToServer = new JCheckBox("Не отправлять в ОИСМ (NotSendToServer)");
        _notSendToServer.setToolTipText("Результат проверки не отправлять на сервер ОИСМ");
        _waitForResult = new JCheckBox("Ждать ответа ОИСМ (WaitForResult)", true);
        _waitForResult.setToolTipText("Признак ожидания ответа ОИСМ");

        var fields = new JPanel();
        fields.setOpaque(false);
        fields.setLayout(new BoxLayout(fields, BoxLayout.Y_AXIS));
        for (var control : new JComponent[] {
            Section("ПОДКЛЮЧЕНИЕ"), _address, _token, _device, _cashierPanel, _documentId, _periodPanel, _filePanel,
            _pool, _checkNumber, _cashAmount, _guid, _confirmationType, _codesPanel, _shiftNumber, _isProcessed,
            _markingCode, _markingQuantityPanel, _fractionalQuantityPanel, _plannedStatus, _notSendToServer,
            _waitForResult }) {
            control.setAlignmentX(Component.LEFT_ALIGNMENT);
            if (!(control instanceof JLabel || control instanceof JCheckBox || control == _codesPanel))
                control.setMaximumSize(new Dimension(Integer.MAX_VALUE, control.getPreferredSize().height));
            fields.add(control);
            var strut = Box.createVerticalStrut(6);
            // Отступ скрывается вместе с полем.
            control.putClientProperty(StrutKey, strut);
            fields.add(strut);
        }
        for (var hidden : new JComponent[] {
            _cashierPanel, _documentId, _periodPanel, _filePanel, _pool, _checkNumber, _cashAmount, _guid,
            _confirmationType, _codesPanel, _shiftNumber, _isProcessed, _markingCode, _markingQuantityPanel,
            _fractionalQuantityPanel, _plannedStatus, _notSendToServer, _waitForResult })
            SetVisible(hidden, false);
        var collection = Section("КОЛЛЕКЦИЯ");
        collection.setBorder(BorderFactory.createEmptyBorder(8, 0, 4, 0));
        collection.setAlignmentX(Component.LEFT_ALIGNMENT);
        fields.add(collection);

        // Дерево коллекции
        _tree = new JTree() {
            // Строки во всю ширину панели: длинные подписи обрезаются, а не прокручиваются вбок.
            @Override
            public boolean getScrollableTracksViewportWidth() {
                return true;
            }
        };
        _tree.setRootVisible(false);
        _tree.setShowsRootHandles(true);
        _tree.setRowHeight(0);
        _tree.setBackground(EditorBackground);
        _tree.setCellRenderer(new ExampleRenderer());
        _tree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        var treeScroll = new JScrollPane(_tree);
        treeScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        treeScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        treeScroll.setBorder(BorderFactory.createLineBorder(BorderColor));
        treeScroll.getViewport().setBackground(EditorBackground);

        var connection = new RoundedPanel(PanelBackground, 6, new Insets(12, 12, 12, 12));
        connection.setLayout(new BorderLayout());
        connection.add(fields, BorderLayout.NORTH);
        connection.add(treeScroll, BorderLayout.CENTER);

        var left = new JPanel(new BorderLayout(0, 6));
        left.setOpaque(false);
        left.add(about, BorderLayout.NORTH);
        left.add(connection, BorderLayout.CENTER);
        left.setMinimumSize(new Dimension(230, 0));
        left.setPreferredSize(new Dimension(290, 0));

        // Верхняя панель запроса
        _requestTitle = new JLabel("Выберите запрос");
        _requestTitle.setForeground(TextColor);
        _requestTitle.setFont(_requestTitle.getFont().deriveFont(Font.BOLD));
        _status = new JLabel();
        _status.setFont(_status.getFont().deriveFont(Font.BOLD));
        _status.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 14));
        _run = new JButton("Выполнить");
        _run.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_BORDERLESS);
        _run.setBackground(new Color(0x3574F0));
        _run.setForeground(Color.WHITE);
        _run.setOpaque(true);
        _run.setMargin(new Insets(7, 18, 7, 18));
        _run.addActionListener(e -> OnRunClick());
        _cancel = new JButton("Отменить");
        _cancel.setMargin(new Insets(7, 18, 7, 18));
        _cancel.setEnabled(false);
        _cancel.addActionListener(e -> OnCancelClick());
        var buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttons.setOpaque(false);
        buttons.add(_status);
        buttons.add(_run);
        buttons.add(Box.createHorizontalStrut(8));
        buttons.add(_cancel);
        var requestBar = new RoundedPanel(PanelBackground, 6, new Insets(8, 12, 8, 12));
        requestBar.setLayout(new BorderLayout());
        requestBar.add(_requestTitle, BorderLayout.CENTER);
        requestBar.add(buttons, BorderLayout.EAST);

        // Блоки запрос / ответ
        _source = new DocTextPane();
        _copy = IconButton(new MaterialIcon(MaterialIcon.Kind.ContentCopy), "Копировать");
        _copy.addActionListener(e -> OnCopyClick());
        _response = new DocTextPane();
        var request = CodePanel("ЗАПРОС", _source, _copy);
        var response = CodePanel("ОТВЕТ", _response, null);
        var blocks = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, request, response);
        blocks.setResizeWeight(0.5);
        blocks.setBorder(null);
        blocks.setOpaque(false);
        blocks.setContinuousLayout(true);

        var right = new JPanel(new BorderLayout(0, 10));
        right.setOpaque(false);
        right.add(requestBar, BorderLayout.NORTH);
        right.add(blocks, BorderLayout.CENTER);
        right.setMinimumSize(new Dimension(480, 0));

        var split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setBorder(null);
        split.setOpaque(false);
        split.setContinuousLayout(true);
        split.setDividerLocation(290);
        // Левая колонка не шире 440.
        split.addPropertyChangeListener(JSplitPane.DIVIDER_LOCATION_PROPERTY, e -> {
            if (split.getDividerLocation() > 440)
                split.setDividerLocation(440);
        });

        var content = new JPanel(new BorderLayout());
        content.setBackground(WindowBackground);
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        content.add(split, BorderLayout.CENTER);
        setContentPane(content);

        // Подсказки к коду появляются сразу и не пропадают, пока курсор над словом.
        ToolTipManager.sharedInstance().setInitialDelay(150);
        ToolTipManager.sharedInstance().setDismissDelay(60000);
    }

    // Заголовки секций
    private static JLabel Section(String text) {
        var label = new JLabel(text);
        label.setForeground(DescriptionBrush);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 11f));
        return label;
    }

    // Поля ввода / редакторы
    private static JTextField Field(String watermark) {
        var field = new JTextField();
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, watermark);
        return field;
    }

    // Поле во всю ширину и элемент справа.
    private static JComponent Row(JComponent main, JComponent right) {
        var panel = new JPanel(new BorderLayout(6, 0));
        panel.setOpaque(false);
        panel.add(main, BorderLayout.CENTER);
        panel.add(right, BorderLayout.EAST);
        return panel;
    }

    // Два поля одинаковой ширины.
    private static JComponent Columns(JComponent first, JComponent second) {
        var panel = new JPanel(new GridLayout(1, 2, 6, 0));
        panel.setOpaque(false);
        panel.add(first);
        panel.add(second);
        return panel;
    }

    private static JButton IconButton(Icon icon, String tip) {
        var button = new JButton(icon);
        button.setToolTipText(tip);
        button.setMargin(new Insets(6, 6, 6, 6));
        button.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_TOOLBAR_BUTTON);
        button.setFocusable(false);
        return button;
    }

    private static JComponent CodePanel(String title, DocTextPane text, JButton button) {
        var header = new JPanel(new BorderLayout());
        header.setBackground(HeaderBackground);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, BorderColor),
            BorderFactory.createEmptyBorder(0, 12, 0, 12)));
        header.setPreferredSize(new Dimension(0, 38));
        header.add(Section(title), BorderLayout.CENTER);
        if (button != null)
            header.add(button, BorderLayout.EAST);

        var scroll = new JScrollPane(text);
        scroll.setBorder(null);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.getViewport().setBackground(EditorBackground);

        var panel = new RoundedPanel(EditorBackground, 6, new Insets(1, 1, 1, 1));
        panel.setLayout(new BorderLayout());
        panel.add(header, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private DefaultMutableTreeNode BuildNode(ExampleTreeNode node) {
        if (node.Item != null)
            return new DefaultMutableTreeNode(node.Item, false);

        var folder = new DefaultMutableTreeNode(node.Title);
        for (var child : node.Children)
            folder.add(BuildNode(child));
        return folder;
    }

    private void OnExampleSelected() {
        if (_syncingSelection)
            return;

        var path = _tree.getSelectionPath();
        if (path == null || !(path.getLastPathComponent() instanceof DefaultMutableTreeNode node)
            || !(node.getUserObject() instanceof ExampleItem item)) {
            RestoreLeafSelection();
            return;
        }

        _selectedLeaf = node;
        ShowExample(item);
    }

    private void RestoreLeafSelection() {
        _syncingSelection = true;
        try {
            _tree.clearSelection();
            if (_selectedLeaf != null)
                _tree.setSelectionPath(new TreePath(_selectedLeaf.getPath()));
        } finally {
            _syncingSelection = false;
        }
    }

    private void ShowExample(ExampleItem item) {
        _selected = item;
        _currentSource = ExampleSource.Read(item);
        _copy.setToolTipText("Копировать");
        _requestTitle.setText(item.MethodName + "()");

        // Адрес, токен и ККТ видны всегда; остальное — по использованию в примере.
        Show(item, _cashierPanel, "cashierName", "cashierVatin");
        Show(item, _documentId, "documentId");
        _documentId.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, item.DocumentIdOptional
            ? "Id документа для повторной печати (необязательно)"
            : "Id документа (DocId / taskId)");
        Show(item, _periodPanel, "fromDate", "toDate");
        Show(item, _filePanel, "filePath");
        Show(item, _pool, "pool");
        Show(item, _checkNumber, "checkNumber");
        Show(item, _cashAmount, "cashAmount");
        Show(item, _guid, "guid");
        _guid.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, item.GuidOptional
            ? "Guid (создаётся при RequestKM)"
            : "Guid из проверки КМ (RequestKM)");
        Show(item, _confirmationType, "confirmationType");
        Show(item, _codesPanel, "codes");
        Show(item, _shiftNumber, "shiftNumber");
        Show(item, _isProcessed, "isProcessed");
        Show(item, _markingCode, "markingCode");
        Show(item, _markingQuantityPanel, "markingQuantity", "measureOfQuantity");
        Show(item, _markingQuantity, "markingQuantity");
        Show(item, _measureOfQuantity, "measureOfQuantity");
        Show(item, _fractionalQuantityPanel, "fractionalQuantityNumerator", "fractionalQuantityDenominator");
        Show(item, _plannedStatus, "plannedStatus");
        Show(item, _notSendToServer, "notSendToServer");
        Show(item, _waitForResult, "waitForResult");
        _cashierPanel.getParent().revalidate();

        var result = _results.getOrDefault(item, new Result("", "", StatusIdleBrush));
        ShowResponse(result.Response());
        SetStatus(result.Status(), result.Brush());
        _source.Show(_currentSource, JavaHighlighter.Apply(_currentSource));
    }

    private static void Show(ExampleItem item, JComponent control, String... fields) {
        var any = false;
        for (var field : fields)
            any |= item.Uses(field);
        SetVisible(control, any);
    }

    private static final String StrutKey = "MainWindow.Strut";

    private static void SetVisible(JComponent control, boolean visible) {
        control.setVisible(visible);
        if (control.getClientProperty(StrutKey) instanceof Component strut)
            strut.setVisible(visible);
    }

    private void OnAboutClick() {
        var path = Path.of("Assets", "SkkmConnector.pdf");
        if (!Files.exists(path))
            path = Path.of("SkkmConnector.pdf");
        if (!Files.exists(path)) {
            // Справка внутри jar — копируем во временный файл, чтобы открыть программой для PDF.
            try (var stream = MainWindow.class.getResourceAsStream("/Assets/SkkmConnector.pdf")) {
                if (stream != null) {
                    path = Files.createTempFile("SkkmConnector", ".pdf");
                    path.toFile().deleteOnExit();
                    Files.copy(stream, path, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (IOException e) {
                path = Path.of("SkkmConnector.pdf");
            }
        }
        if (!Files.exists(path)) {
            SetStatus("PDF не найден", StatusErrorBrush);
            return;
        }

        try {
            Desktop.getDesktop().open(path.toFile());
        } catch (IOException | UnsupportedOperationException e) {
            SetStatus("PDF не открылся", StatusErrorBrush);
        }
    }

    private void OnCopyClick() {
        if (_currentSource.isEmpty())
            return;

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(_currentSource), null);
        _copy.setToolTipText("Скопировано");
    }

    private void OnRunClick() {
        // Пока запрос выполняется, можно перейти на другой пример — ответ запишется своему.
        var item = _selected;
        if (item == null) {
            SetStatus("Выберите пример", StatusIdleBrush);
            return;
        }

        ReadConnection();
        var error = _connection.TryRead(item);
        if (error != null) {
            SetResult(item, error, "Проверьте подключение", StatusIdleBrush);
            return;
        }

        _run.setEnabled(false);
        _cancel.setEnabled(true);
        SetResult(item, "", "Выполняется…", StatusIdleBrush);

        _connection.ApplyTo(item.Instance, Connector.Instance);
        CompletableFuture.runAsync(() -> {
            Result result;
            try {
                var originalOut = System.out;
                var printed = new ByteArrayOutputStream();
                System.setOut(new PrintStream(printed, true, StandardCharsets.UTF_8));
                SkkmConnector kkm;
                try {
                    kkm = item.Run();
                } finally {
                    System.setOut(originalOut);
                }

                var response = printed.toString(StandardCharsets.UTF_8).stripTrailing();

                if (kkm.ErrorCode == 0 && !kkm.Guid.isBlank()) {
                    var guid = kkm.Guid;
                    SwingUtilities.invokeLater(() -> _guid.setText(guid));
                }

                if (kkm.ErrorCode == -3)
                    result = new Result(response, "Отменено", StatusIdleBrush);
                else
                    result = new Result(response, kkm.ErrorCode == 0 ? "OK" : "Error",
                        kkm.ErrorCode == 0 ? StatusOkBrush : StatusErrorBrush);
            } catch (Exception ex) {
                var text = new java.io.StringWriter();
                ex.printStackTrace(new java.io.PrintWriter(text));
                result = new Result(text.toString(), "Error", StatusErrorBrush);
            }

            var done = result;
            SwingUtilities.invokeLater(() -> {
                SetResult(item, done.Response(), done.Status(), done.Brush());
                _run.setEnabled(true);
                _cancel.setEnabled(false);
            });
        });
    }

    private void OnCancelClick() {
        Connector.Instance.Cancel();
    }

    private void OnBrowseFileClick() {
        var chooser = new JFileChooser();
        chooser.setDialogTitle("Выберите картинку (BMP/PNG)");
        chooser.setMultiSelectionEnabled(false);
        chooser.setFileFilter(new FileNameExtensionFilter("Картинки (BMP, PNG)", "bmp", "png"));

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
            _filePath.setText(chooser.getSelectedFile().getAbsolutePath());
    }

    /**
     * «с» — не позже «по» и не позже сегодня; «по» — не раньше «с», будущие даты разрешены.
     */
    private void LimitPeriod() {
        var today = LocalDate.now();
        var from = _from.SelectedDate;
        var to = _to.SelectedDate;

        // «с»: верхняя граница — сегодня, и не позже выбранного «по» (если «по» раньше сегодня).
        var fromEnd = today;
        if (to != null && to.isBefore(today))
            fromEnd = to;

        _from.DisplayDateStart = null;
        _from.DisplayDateEnd = fromEnd;
        _to.DisplayDateStart = from;
        _to.DisplayDateEnd = null; // «по» без ограничения на будущие дни
    }

    /**
     * Список ККТ с сервера. Отдельный коннектор — чтобы не мешать текущему запросу.
     */
    private void LoadDevicesAsync() {
        var version = ++_deviceLoadVersion;
        var selected = (String) _device.getSelectedItem();

        var kkm = new SkkmConnector();
        kkm.Address = _address.getText().strip();
        kkm.Token = _token.getText().strip();

        CompletableFuture.supplyAsync(() -> {
            try (kkm) {
                if (kkm.Address.length() == 0)
                    return "Укажите адрес сервера ККМ.";
                if (!kkm.GetDeviceList().join())
                    return "Код ошибки: " + kkm.ErrorCode + " " + kkm.ErrorDescription;
                return null;
            } catch (Exception ex) {
                return ex.getMessage();
            }
        }).thenAccept(error -> SwingUtilities.invokeLater(() -> {
            if (version != _deviceLoadVersion)
                return;

            var model = (DefaultComboBoxModel<String>) _device.getModel();
            if (error != null) {
                _device.setToolTipText("Не удалось получить список ККТ: " + error);
                model.removeAllElements();
                if (selected != null)
                    model.addElement(selected);
                model.setSelectedItem(selected);
                return;
            }

            _device.setToolTipText("Нажмите, чтобы получить список ККТ с сервера");
            model.removeAllElements();
            for (var device : kkm.DeviceList)
                model.addElement(device.DeviceName);
            model.setSelectedItem(model.getIndexOf(selected) >= 0 ? selected : null);

            // Открытый список перерисовываем под новые строки.
            if (_device.isPopupVisible()) {
                _reopeningDevices = true;
                _device.hidePopup();
                _device.showPopup();
                _reopeningDevices = false;
            }
        }));
    }

    private void ReadConnection() {
        _connection.Address = _address.getText();
        _connection.Token = _token.getText();
        _connection.Device = _device.getSelectedItem() instanceof String device ? device : "";
        _connection.Cashier = _cashier.getText();
        _connection.CashierVatin = _cashierVatin.getText();
        _connection.DocumentId = _documentId.getText();
        _connection.FilePath = _filePath.getText();
        _connection.Pool = _pool.getText();
        _connection.CheckNumberText = _checkNumber.getText();
        _connection.CashAmountText = _cashAmount.getText();
        _connection.Guid = _guid.getText();
        _connection.ConfirmationType = _confirmationType.getSelectedIndex() == 1
            ? KmConfirmationType.NotIncluded
            : KmConfirmationType.Included;
        _connection.Codes = _codes.getText();
        _connection.ShiftNumberText = _shiftNumber.getText();
        _connection.IsProcessed = switch (_isProcessed.getSelectedIndex()) {
            case 1 -> true;
            case 2 -> false;
            default -> null;
        };
        _connection.MarkingCode = _markingCode.getText();
        _connection.MarkingQuantityText = _markingQuantity.getText();
        _connection.MeasureOfQuantity = _measureOfQuantity.getSelectedItem() instanceof EnumChoice<?> measure
            ? (MeasureOfQuantity) measure.Value() : MeasureOfQuantity.Piece;
        _connection.FractionalNumeratorText = _fractionalNumerator.getText();
        _connection.FractionalDenominatorText = _fractionalDenominator.getText();
        _connection.PlannedStatus = _plannedStatus.getSelectedItem() instanceof EnumChoice<?> status
            ? (MarkingPlannedStatus) status.Value() : MarkingPlannedStatus.Sold;
        _connection.NotSendToServer = _notSendToServer.isSelected();
        _connection.WaitForResult = _waitForResult.isSelected();
        _connection.FromText = DateText(_from);
        _connection.ToText = DateText(_to);
    }

    private static String DateText(CalendarDatePicker picker) {
        return picker.SelectedDate != null
            ? picker.SelectedDate.format(DateTimeFormatter.ofPattern(ConnectionSettings.DateFormat))
            : picker.Text.getText();
    }

    private void SetResult(ExampleItem item, String response, String status, Color brush) {
        _results.put(item, new Result(response, status, brush));
        if (item != _selected)
            return;
        ShowResponse(response);
        SetStatus(status, brush);
    }

    private void ShowResponse(String response) {
        _currentResponse = response;
        _response.Show(_currentResponse, JavaHighlighter.ApplyResponse(response));
    }

    private void SetStatus(String text, Color brush) {
        _status.setText(text);
        _status.setForeground(brush);
    }

    // Шрифт кода: первый установленный из списка.
    private static Font CodeFont() {
        var installed = java.util.Set.of(GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames());
        for (var name : new String[] { "Cascadia Code", "Consolas", "JetBrains Mono", "Courier New" })
            if (installed.contains(name))
                return new Font(name, Font.PLAIN, 13);
        return new Font(Font.MONOSPACED, Font.PLAIN, 13);
    }

    /** Текст кода или ответа: выделяется и копируется, при наведении на имя — описание из документации. */
    private static final class DocTextPane extends JTextPane {
        private String _text = "";

        DocTextPane() {
            setEditable(false);
            setFont(CodeFont());
            setBackground(EditorBackground);
            setForeground(CodeColor);
            setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
            ToolTipManager.sharedInstance().registerComponent(this);
        }

        void Show(String text, StyledDocument document) {
            _text = text;
            setStyledDocument(document);
            setCaretPosition(0);
            // Новый текст показываем с начала строки, а не там, где была прокрутка.
            SwingUtilities.invokeLater(() -> scrollRectToVisible(new java.awt.Rectangle(0, 0, 1, 1)));
        }

        // Строки не переносятся: длинную строку видно горизонтальной прокруткой.
        @Override
        public boolean getScrollableTracksViewportWidth() {
            return getUI().getPreferredSize(this).width <= getParent().getWidth();
        }

        @Override
        public String getToolTipText(MouseEvent e) {
            try {
                var index = viewToModel2D(e.getPoint());
                if (index < 0 || index >= _text.length())
                    return null;
                // Курсор должен быть над самим символом, а не правее конца строки.
                var bounds = modelToView2D(index);
                if (bounds == null || e.getX() > bounds.getX() + getFontMetrics(getFont()).charWidth('W') + 1
                    || e.getX() < bounds.getX() - 1)
                    return null;
                var tip = JavaHighlighter.SummaryAt(_text, index);
                if (tip == null)
                    return null;
                var html = tip.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\n", "<br>");
                return "<html><div style='width: 400px'>" + html + "</div></html>";
            } catch (BadLocationException ex) {
                // без подсказки
                return null;
            }
        }

        // Оверлей с подсказкой — рядом с курсором.
        @Override
        public Point getToolTipLocation(MouseEvent e) {
            return new Point(e.getX() + 14, e.getY() + 18);
        }
    }

    /** Выпадающий список ККТ: пока ничего не выбрано, в поле видна подсказка. */
    private static final class DevicePlaceholderRenderer implements javax.swing.ListCellRenderer<String> {
        private final javax.swing.ListCellRenderer<? super String> _inner;
        private final String _placeholder;

        DevicePlaceholderRenderer(javax.swing.ListCellRenderer<? super String> inner, String placeholder) {
            _inner = inner;
            _placeholder = placeholder;
        }

        @Override
        public Component getListCellRendererComponent(javax.swing.JList<? extends String> list, String value, int index,
            boolean isSelected, boolean cellHasFocus) {
            var component = _inner.getListCellRendererComponent(list, value == null && index < 0 ? _placeholder : value,
                index, isSelected, cellHasFocus);
            if (value == null && index < 0)
                component.setForeground(new Color(0x6B6E76));
            return component;
        }
    }

    /** Строка дерева коллекции: папка — заголовком, запрос — именем метода и описанием. */
    private static final class ExampleRenderer implements TreeCellRenderer {
        private final JLabel _folder = new JLabel();
        private final JPanel _request = new JPanel();
        private final JLabel _method = new JLabel();
        private final JLabel _title = new JLabel();

        ExampleRenderer() {
            _folder.setFont(_folder.getFont().deriveFont(Font.BOLD));
            _folder.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
            _request.setLayout(new BoxLayout(_request, BoxLayout.Y_AXIS));
            _request.setBorder(BorderFactory.createEmptyBorder(3, 4, 3, 4));
            _title.setForeground(DescriptionBrush);
            _request.add(_method);
            _request.add(_title);
        }

        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected, boolean expanded,
            boolean leaf, int row, boolean hasFocus) {
            var node = (DefaultMutableTreeNode) value;
            if (node.getUserObject() instanceof ExampleItem item) {
                _method.setText(item.MethodName + "()");
                _title.setText(item.Title);
                _request.setOpaque(false);
                _method.setForeground(TextColor);
                return _request;
            }
            _folder.setText(String.valueOf(node.getUserObject()));
            _folder.setForeground(TextColor);
            return _folder;
        }
    }

    /** Панель со скруглёнными углами и рамкой. */
    private static final class RoundedPanel extends JPanel {
        private final Color _background;
        private final int _radius;

        RoundedPanel(Color background, int radius, Insets padding) {
            _background = background;
            _radius = radius;
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(padding.top, padding.left, padding.bottom, padding.right));
        }

        @Override
        protected void paintComponent(Graphics g) {
            var g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            var shape = new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 1, getHeight() - 1, _radius * 2, _radius * 2);
            g2.setColor(_background);
            g2.fill(shape);
            g2.setColor(BorderColor);
            g2.draw(shape);
            g2.dispose();
        }
    }

    /** Значок в стиле Material Icons. */
    private static final class MaterialIcon implements Icon {
        enum Kind { AlertCircleOutline, ContentCopy, CalendarMonthOutline }

        private final Kind _kind;

        MaterialIcon(Kind kind) {
            _kind = kind;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            var g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.translate(x, y);
            g2.setColor(c.isEnabled() ? c.getForeground() : DescriptionBrush);
            g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            switch (_kind) {
                case AlertCircleOutline -> {
                    g2.drawOval(1, 1, 14, 14);
                    g2.drawLine(8, 4, 8, 9);
                    g2.fillOval(7, 11, 2, 2);
                }
                case ContentCopy -> {
                    g2.drawRoundRect(5, 4, 9, 11, 2, 2);
                    var back = new Path2D.Float();
                    back.moveTo(3, 11);
                    back.lineTo(3, 2);
                    back.quadTo(3, 1, 4, 1);
                    back.lineTo(11, 1);
                    g2.draw(back);
                }
                case CalendarMonthOutline -> {
                    g2.drawRoundRect(1, 3, 14, 12, 2, 2);
                    g2.drawLine(1, 7, 15, 7);
                    g2.drawLine(5, 1, 5, 4);
                    g2.drawLine(11, 1, 11, 4);
                    for (var row = 0; row < 2; row++)
                        for (var col = 0; col < 3; col++)
                            g2.fillRect(4 + col * 3, 9 + row * 3, 2, 2);
                }
            }
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 16;
        }

        @Override
        public int getIconHeight() {
            return 16;
        }
    }

    /** Поле даты: ввод вручную или выбор в календаре. */
    private static final class CalendarDatePicker extends JPanel {
        final JTextField Text = new JTextField();
        LocalDate SelectedDate;
        LocalDate DisplayDateStart;
        LocalDate DisplayDateEnd;
        Runnable SelectedDateChanged = () -> { };

        private static final DateTimeFormatter Format = DateTimeFormatter.ofPattern(ConnectionSettings.DateFormat);
        private final JPopupMenu _popup = new JPopupMenu();
        private LocalDate _month = LocalDate.now().withDayOfMonth(1);

        CalendarDatePicker(String watermark, String tip) {
            super(new BorderLayout());
            setOpaque(false);
            Text.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, watermark);
            Text.setToolTipText(tip);
            // Кнопка календаря: вместо стандартного значка с числом — обычная иконка
            var button = IconButton(new MaterialIcon(MaterialIcon.Kind.CalendarMonthOutline), tip);
            button.setForeground(DescriptionBrush);
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            button.addActionListener(e -> ShowCalendar());
            Text.putClientProperty(FlatClientProperties.TEXT_FIELD_TRAILING_COMPONENT, button);
            add(Text, BorderLayout.CENTER);

            // Дата, введённая вручную, тоже становится выбранной.
            Text.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
                @Override
                public void insertUpdate(javax.swing.event.DocumentEvent e) {
                    ParseText();
                }

                @Override
                public void removeUpdate(javax.swing.event.DocumentEvent e) {
                    ParseText();
                }

                @Override
                public void changedUpdate(javax.swing.event.DocumentEvent e) {
                    ParseText();
                }
            });
        }

        private void ParseText() {
            LocalDate date;
            try {
                date = LocalDate.parse(Text.getText().strip(), Format);
            } catch (RuntimeException e) {
                date = null;
            }
            if (java.util.Objects.equals(date, SelectedDate))
                return;
            SelectedDate = date;
            SelectedDateChanged.run();
        }

        private void Select(LocalDate date) {
            _popup.setVisible(false);
            Text.setText(date.format(Format));
        }

        private void ShowCalendar() {
            if (SelectedDate != null)
                _month = SelectedDate.withDayOfMonth(1);
            FillCalendar();
            _popup.show(this, 0, getHeight());
        }

        private void FillCalendar() {
            _popup.removeAll();
            var panel = new JPanel(new BorderLayout(0, 6));
            panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

            var previous = new JButton("‹");
            previous.addActionListener(e -> {
                _month = _month.minusMonths(1);
                FillCalendar();
            });
            var next = new JButton("›");
            next.addActionListener(e -> {
                _month = _month.plusMonths(1);
                FillCalendar();
            });
            var monthName = _month.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, Locale.forLanguageTag("ru"));
            var title = new JLabel(Character.toUpperCase(monthName.charAt(0)) + monthName.substring(1) + " " + _month.getYear(),
                SwingConstants.CENTER);
            var header = new JPanel(new BorderLayout());
            header.add(previous, BorderLayout.WEST);
            header.add(title, BorderLayout.CENTER);
            header.add(next, BorderLayout.EAST);

            var days = new JPanel(new GridLayout(0, 7, 2, 2));
            for (var day : DayOfWeek.values()) {
                var name = new JLabel(day.getDisplayName(TextStyle.SHORT_STANDALONE, Locale.forLanguageTag("ru")), SwingConstants.CENTER);
                name.setForeground(DescriptionBrush);
                days.add(name);
            }
            for (var i = 1; i < _month.getDayOfWeek().getValue(); i++)
                days.add(new JLabel());
            for (var date = _month; date.getMonth() == _month.getMonth(); date = date.plusDays(1)) {
                var day = date;
                var button = new JButton(String.valueOf(date.getDayOfMonth()));
                button.setMargin(new Insets(2, 2, 2, 2));
                button.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_TOOLBAR_BUTTON);
                button.setEnabled((DisplayDateStart == null || !day.isBefore(DisplayDateStart))
                    && (DisplayDateEnd == null || !day.isAfter(DisplayDateEnd)));
                button.setSelected(day.equals(SelectedDate));
                button.addActionListener(e -> Select(day));
                days.add(button);
            }

            panel.add(header, BorderLayout.NORTH);
            panel.add(days, BorderLayout.CENTER);
            _popup.add(panel);
            _popup.pack();
        }
    }
}
