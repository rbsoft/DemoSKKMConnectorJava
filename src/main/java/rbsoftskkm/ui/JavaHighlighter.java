package rbsoftskkm.ui;

import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Подсветка исходника примера.
 */
public final class JavaHighlighter {

    private static final Color Plain = new Color(0xBCBEC4);
    private static final Color Keyword = new Color(0xCF8E6D);
    private static final Color Type = new Color(0xB5B6E3);
    private static final Color StringLiteral = new Color(0x6AAB73);
    private static final Color Number = new Color(0x2AACB8);
    private static final Color Comment = new Color(0x7A7E85);
    private static final Color Member = new Color(0xC77DBB);

    private static final Set<String> Keywords = Set.of(
            "abstract", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue",
            "default", "do", "double", "else", "enum", "extends", "final", "finally", "float", "for", "if",
            "implements", "import", "instanceof", "int", "interface", "long", "new", "null", "package",
            "private", "protected", "public", "return", "short", "static", "super", "switch", "this",
            "throw", "throws", "true", "false", "try", "var", "void", "while");

    private JavaHighlighter() {
    }

    /** Участок текста, для которого есть описание из docs/*.json. */
    public record DocSpan(int start, int end, String doc) {
    }

    /** Заполняет документ текстом с подсветкой и возвращает участки с подсказками. */
    public static List<DocSpan> Apply(StyledDocument document, String text) {
        List<DocSpan> spans = new ArrayList<>();
        try {
            document.remove(0, document.getLength());
            int i = 0;
            int length = text.length();
            while (i < length) {
                char c = text.charAt(i);

                if (c == '/' && i + 1 < length && (text.charAt(i + 1) == '/' || text.charAt(i + 1) == '*')) {
                    int end = text.charAt(i + 1) == '/'
                            ? indexOrEnd(text, "\n", i)
                            : Math.min(length, indexOrEnd(text, "*/", i) + 2);
                    append(document, text.substring(i, end), Comment);
                    i = end;
                    continue;
                }

                if (c == '"') {
                    int end = i + 1;
                    while (end < length && text.charAt(end) != '"') {
                        if (text.charAt(end) == '\\') {
                            end++;
                        }
                        end++;
                    }
                    end = Math.min(length, end + 1);
                    append(document, text.substring(i, end), StringLiteral);
                    i = end;
                    continue;
                }

                if (Character.isDigit(c)) {
                    int end = i;
                    while (end < length && (Character.isLetterOrDigit(text.charAt(end)) || text.charAt(end) == '.')) {
                        end++;
                    }
                    append(document, text.substring(i, end), Number);
                    i = end;
                    continue;
                }

                if (Character.isJavaIdentifierStart(c)) {
                    int end = i;
                    while (end < length && Character.isJavaIdentifierPart(text.charAt(end))) {
                        end++;
                    }
                    String word = text.substring(i, end);
                    boolean afterDot = i > 0 && text.charAt(i - 1) == '.';
                    boolean isType = Character.isUpperCase(word.charAt(0));
                    Color color;
                    if (Keywords.contains(word)) {
                        color = Keyword;
                    } else if (isType) {
                        color = afterDot ? Member : Type;
                    } else {
                        color = Plain;
                    }

                    if (!Keywords.contains(word)) {
                        boolean call = end < length && nextNonSpace(text, end) == '(';
                        String doc = DocLookup.find(word, call, isType, afterDot);
                        if (doc != null) {
                            spans.add(new DocSpan(document.getLength(), document.getLength() + word.length(), doc));
                        }
                    }

                    append(document, word, color);
                    i = end;
                    continue;
                }

                append(document, String.valueOf(c), Plain);
                i++;
            }
        } catch (javax.swing.text.BadLocationException e) {
            throw new IllegalStateException(e);
        }
        return spans;
    }

    private static char nextNonSpace(String text, int from) {
        int i = from;
        while (i < text.length() && Character.isWhitespace(text.charAt(i))) {
            i++;
        }
        return i < text.length() ? text.charAt(i) : '\0';
    }

    private static int indexOrEnd(String text, String token, int from) {
        int index = text.indexOf(token, from);
        return index < 0 ? text.length() : index;
    }

    private static void append(StyledDocument document, String text, Color color)
            throws javax.swing.text.BadLocationException {
        SimpleAttributeSet style = new SimpleAttributeSet();
        StyleConstants.setForeground(style, color);
        document.insertString(document.getLength(), text, style);
    }
}
