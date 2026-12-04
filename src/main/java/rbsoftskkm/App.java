package rbsoftskkm;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Color;
import java.awt.Insets;
import javax.swing.UIManager;
import javax.swing.plaf.BorderUIResource;

public class App {
    /** Тема приложения: тёмная. */
    public void Initialize() {
        FlatDarkLaf.setup();
        UIManager.put("Component.arc", 8);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("Button.arc", 8);
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("Component.borderColor", new Color(0x2C2C32));
        UIManager.put("Component.hoverBorderColor", new Color(0x45454D));
        // Выпадающий список и поле даты выглядят так же, как обычные поля ввода.
        // Фон поля не меняется при наведении / фокусе.
        UIManager.put("TextComponent.background", new Color(0x1B1B1F));
        UIManager.put("TextField.background", new Color(0x1B1B1F));
        UIManager.put("ComboBox.background", new Color(0x1B1B1F));
        UIManager.put("ComboBox.buttonBackground", new Color(0x1B1B1F));
        UIManager.put("ComboBox.buttonEditableBackground", new Color(0x1B1B1F));
        UIManager.put("Panel.background", new Color(0x17171A));
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("SplitPane.dividerSize", 6);
        UIManager.put("SplitPaneDivider.gripDotCount", 0);
        // Дерево коллекции
        UIManager.put("Tree.paintLines", false);
        UIManager.put("Tree.selectionArc", 6);
        UIManager.put("TitlePane.unifiedBackground", true);
        UIManager.put("ToolTip.background", new Color(0x252526));
        UIManager.put("ToolTip.foreground", new Color(0xD4D4D4));
        UIManager.put("ToolTip.border", new BorderUIResource.CompoundBorderUIResource(
            javax.swing.BorderFactory.createLineBorder(new Color(0x454545)),
            javax.swing.BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }

    /** Главное окно. */
    public void OnFrameworkInitializationCompleted() {
        new MainWindow().setVisible(true);
    }
}
