package rbsoftskkm;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;

/**
 * Оформление приложения: тема FlatLaf
 */
public final class App {

    public static final Font MonoFont = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    public static final Color GetMethodColor = new Color(0x6BAF5A);
    public static final Color PostMethodColor = new Color(0xD19A66);
    public static final Color PutMethodColor = new Color(0x61AFEF);
    public static final Color DeleteMethodColor = new Color(0xE06C75);
    public static final Color StatusOkColor = new Color(0x62C073);
    public static final Color StatusErrorColor = new Color(0xE06C75);

    public static final Color Background = new Color(0x171819);
    public static final Color Surface = new Color(0x1C1D1F);
    public static final Color Editor = new Color(0x111213);
    public static final Color Border = new Color(0x2E3033);

    private App() {
    }

    public static Color muted() {
        Color color = UIManager.getColor("Label.disabledForeground");
        return color == null ? new Color(0x7E7E86) : color;
    }

    public static Color panel() {
        return Background;
    }

    public static void setupTheme() {
        FlatDarkLaf.setup();

        for (String key : new String[]{"Panel.background", "SplitPane.background", "ScrollPane.background",
                "Viewport.background", "ToolBar.background", "TitlePane.background", "MenuBar.background",
                "OptionPane.background", "RootPane.background"}) {
            UIManager.put(key, Background);
        }
        for (String key : new String[]{"TextField.background", "FormattedTextField.background",
                "PasswordField.background", "TextArea.background", "TextPane.background",
                "EditorPane.background", "Tree.background", "Tree.textBackground",
                "List.background", "Table.background"}) {
            UIManager.put(key, Editor);
        }
        UIManager.put("Button.background", Surface);
        UIManager.put("Component.borderColor", Border);
        UIManager.put("Component.disabledBorderColor", Border);
        UIManager.put("Button.borderColor", Border);
        UIManager.put("TextField.placeholderForeground", new Color(0x6B6E76));
        UIManager.put("TitlePane.unifiedBackground", true);

        UIManager.put("Component.arc", 8);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("Button.arc", 8);
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));
        UIManager.put("ScrollBar.width", 12);
        UIManager.put("Tree.rowHeight", 22);
        UIManager.put("Tree.paintLines", false);
        UIManager.put("TitlePane.unifiedBackground", true);
        UIManager.put("SplitPane.dividerSize", 6);
        UIManager.put("SplitPaneDivider.gripDotCount", 0);
    }
}
