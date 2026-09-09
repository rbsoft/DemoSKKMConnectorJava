package rbsoftskkm.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public final class CopyIcon implements Icon {

    private static final String PATH =
            "M16 1H4c-1.1 0-2 .9-2 2v14h2V3h12V1zm3 4H8c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h11c1.1 0 2-.9 2-2V7"
                    + "c0-1.1-.9-2-2-2zm0 16H8V7h11v14z";

    private static final Path2D SHAPE = parse(PATH);

    private final int size;

    public CopyIcon(int size) {
        this.size = size;
    }

    @Override
    public void paintIcon(Component component, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g2.setColor(component.isEnabled()
                ? component.getForeground()
                : UIManager.getColor("Label.disabledForeground"));

        g2.translate(x, y);
        g2.scale(size / 24.0, size / 24.0);
        g2.fill(SHAPE);
        g2.dispose();
    }

    @Override
    public int getIconWidth() {
        return size;
    }

    @Override
    public int getIconHeight() {
        return size;
    }

    private static Path2D parse(String data) {
        Path2D path = new Path2D.Double(Path2D.WIND_EVEN_ODD);
        Point2D.Double current = new Point2D.Double();
        Point2D.Double start = new Point2D.Double();

        int i = 0;
        char command = 0;
        while (i < data.length()) {
            char c = data.charAt(i);
            if (Character.isLetter(c)) {
                command = c;
                i++;
                if (command == 'Z' || command == 'z') {
                    path.closePath();
                    current.setLocation(start);
                }
                continue;
            }
            if (c == ' ' || c == ',') {
                i++;
                continue;
            }

            List<Double> numbers = new ArrayList<>();
            int need = switch (Character.toUpperCase(command)) {
                case 'M', 'L' -> 2;
                case 'H', 'V' -> 1;
                case 'C' -> 6;
                default -> 0;
            };
            while (numbers.size() < need) {
                int[] end = new int[1];
                numbers.add(readNumber(data, i, end));
                i = end[0];
                while (i < data.length() && (data.charAt(i) == ' ' || data.charAt(i) == ',')) {
                    i++;
                }
            }

            boolean relative = Character.isLowerCase(command);
            double baseX = relative ? current.x : 0;
            double baseY = relative ? current.y : 0;

            switch (Character.toUpperCase(command)) {
                case 'M' -> {
                    current.setLocation(baseX + numbers.get(0), baseY + numbers.get(1));
                    start.setLocation(current);
                    path.moveTo(current.x, current.y);
                    command = relative ? 'l' : 'L';
                }
                case 'L' -> {
                    current.setLocation(baseX + numbers.get(0), baseY + numbers.get(1));
                    path.lineTo(current.x, current.y);
                }
                case 'H' -> {
                    current.x = baseX + numbers.get(0);
                    path.lineTo(current.x, current.y);
                }
                case 'V' -> {
                    current.y = baseY + numbers.get(0);
                    path.lineTo(current.x, current.y);
                }
                case 'C' -> {
                    double x1 = baseX + numbers.get(0);
                    double y1 = baseY + numbers.get(1);
                    double x2 = baseX + numbers.get(2);
                    double y2 = baseY + numbers.get(3);
                    current.setLocation(baseX + numbers.get(4), baseY + numbers.get(5));
                    path.curveTo(x1, y1, x2, y2, current.x, current.y);
                }
                default -> {
                }
            }
        }
        return path;
    }

    private static double readNumber(String data, int from, int[] end) {
        int i = from;
        if (i < data.length() && (data.charAt(i) == '-' || data.charAt(i) == '+')) {
            i++;
        }
        boolean dotSeen = false;
        while (i < data.length()) {
            char c = data.charAt(i);
            if (Character.isDigit(c)) {
                i++;
            } else if (c == '.' && !dotSeen) {
                dotSeen = true;
                i++;
            } else {
                break;
            }
        }
        end[0] = i;
        return Double.parseDouble(data.substring(from, i));
    }
}