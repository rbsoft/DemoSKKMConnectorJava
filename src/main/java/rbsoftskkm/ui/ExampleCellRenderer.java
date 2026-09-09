package rbsoftskkm.ui;

import rbsoftskkm.App;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;

/**
 * Рисует лист дерева как «POST Название»: метка метода цветом, как в шапке.
 */
public final class ExampleCellRenderer extends DefaultTreeCellRenderer {

    @Override
    public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected,
                                                           boolean expanded, boolean leaf, int row,
                                                           boolean focused) {
        super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, focused);
        setIcon(null);

        Object userObject = value instanceof DefaultMutableTreeNode node ? node.getUserObject() : null;
        if (userObject instanceof ExampleItem item) {
            String method = item.HttpMethod();
            setText("<html><span style=\"color:" + hex(MethodColor(method)) + ";\"><b>"
                    + method + "</b></span>&nbsp;&nbsp;" + escape(item.Title) + "</html>");
        }
        return this;
    }

    private static String hex(Color color) {
        return String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    /** Цвет метки HTTP-метода. */
    public static Color MethodColor(String method) {
        return switch (method) {
            case "GET" -> App.GetMethodColor;
            case "PUT" -> App.PutMethodColor;
            case "DELETE" -> App.DeleteMethodColor;
            default -> App.PostMethodColor;
        };
    }
}