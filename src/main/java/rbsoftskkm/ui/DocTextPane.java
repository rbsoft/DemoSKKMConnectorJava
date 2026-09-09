package rbsoftskkm.ui;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * Панель кода со всплывающими подсказками.
 */
public final class DocTextPane extends JTextPane {

    private List<JavaHighlighter.DocSpan> spans = List.of();

    public DocTextPane() {
        ToolTipManager.sharedInstance().registerComponent(this);
    }

    public void setDocSpans(List<JavaHighlighter.DocSpan> spans) {
        this.spans = spans == null ? List.of() : spans;
    }

    @Override
    public String getToolTipText(MouseEvent event) {
        int offset = viewToModel2D(event.getPoint());
        for (JavaHighlighter.DocSpan span : spans) {
            if (offset >= span.start() && offset < span.end()) {
                return "<html><body style='width: 320px'>"
                        + span.doc().replace("&", "&amp;").replace("<", "&lt;")
                                .replace(">", "&gt;").replace("\n", "<br>")
                        + "</body></html>";
            }
        }
        return null;
    }
}