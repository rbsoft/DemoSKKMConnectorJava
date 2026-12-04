package rbsoftskkm;

import javax.swing.SwingUtilities;

public final class Program {
    private Program() {
    }

    // Точка входа. Swing сам выбирает бэкенд под ОС (Windows/Linux/macOS).
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            var app = new App();
            app.Initialize();
            app.OnFrameworkInitializationCompleted();
        });
    }
}
