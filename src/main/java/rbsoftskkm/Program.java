package rbsoftskkm;

import javax.swing.SwingUtilities;

/**
 * Точка входа.
 */
public final class Program {

    public static void main(String[] args) {
        App.setupTheme();
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
