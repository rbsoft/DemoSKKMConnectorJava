package rbsoftskkm.ui;

import java.util.ArrayList;
import java.util.List;

/**
 * Узел дерева примеров: раздел (Item == null) или сам пример.
 */
public final class ExampleTreeNode {

    public final String Title;
    public final ExampleItem Item;
    public final List<ExampleTreeNode> Children = new ArrayList<>();

    public ExampleTreeNode(String title, ExampleItem item) {
        this.Title = title;
        this.Item = item;
    }

    @Override
    public String toString() {
        return Title;
    }
}
