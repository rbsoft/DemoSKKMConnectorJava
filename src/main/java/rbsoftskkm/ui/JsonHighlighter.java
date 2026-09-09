package rbsoftskkm.ui;

import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;

/**
 * Подсветка JSON в панели «Ответ».
 */
public final class JsonHighlighter {

    private static final Color Key = new Color(0x79ABFF);
    private static final Color StringValue = new Color(0x6AAB73);
    private static final Color Number = new Color(0x2AACB8);
    private static final Color Literal = new Color(0xCF8E6D);
    private static final Color Punctuation = new Color(0x9DA0A8);

    private JsonHighlighter() {
    }

    /** Заполняет документ текстом ответа с подсветкой. */
    public static void Apply(StyledDocument document, String text) {
        try {
            document.remove(0, document.getLength());
            if (text == null || text.isEmpty()) {
                return;
            }

            int i = 0;
            int length = text.length();
            while (i < length) {
                char c = text.charAt(i);

                if (c == '"') {
                    int end = i + 1;
                    while (end < length && text.charAt(end) != '"') {
                        if (text.charAt(end) == '\\') {
                            end++;
                        }
                        end++;
                    }
                    end = Math.min(length, end + 1);
                    String token = text.substring(i, end);
                    boolean isKey = nextNonSpace(text, end) == ':';
                    append(document, token, isKey ? Key : StringValue, isKey);
                    i = end;
                    continue;
                }

                if (Character.isDigit(c) || (c == '-' && i + 1 < length && Character.isDigit(text.charAt(i + 1)))) {
                    int end = i + 1;
                    while (end < length && (Character.isDigit(text.charAt(end))
                            || text.charAt(end) == '.' || text.charAt(end) == 'e'
                            || text.charAt(end) == 'E' || text.charAt(end) == '+'
                            || text.charAt(end) == '-')) {
                        end++;
                    }
                    append(document, text.substring(i, end), Number, false);
                    i = end;
                    continue;
                }

                if (Character.isLetter(c)) {
                    int end = i;
                    while (end < length && Character.isLetter(text.charAt(end))) {
                        end++;
                    }
                    append(document, text.substring(i, end), Literal, false);
                    i = end;
                    continue;
                }

                append(document, String.valueOf(c), Punctuation, false);
                i++;
            }
        } catch (BadLocationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static char nextNonSpace(String text, int from) {
        int i = from;
        while (i < text.length() && Character.isWhitespace(text.charAt(i))) {
            i++;
        }
        return i < text.length() ? text.charAt(i) : '\0';
    }

    private static void append(StyledDocument document, String text, Color color, boolean bold)
            throws BadLocationException {
        SimpleAttributeSet style = new SimpleAttributeSet();
        StyleConstants.setForeground(style, color);
        StyleConstants.setBold(style, bold);
        document.insertString(document.getLength(), text, style);
    }
}