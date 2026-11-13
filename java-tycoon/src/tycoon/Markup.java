package tycoon;

/** Mini-Markdown fuer die Lektionstexte: # Ueberschrift, ``` Codeblock, `code`, **fett**, - Liste. */
final class Markup {
    private Markup() {}

    static String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    static String html(String src) {
        StringBuilder sb = new StringBuilder();
        boolean code = false, list = false;
        StringBuilder para = new StringBuilder();
        for (String line : src.strip().split("\n")) {
            if (line.strip().equals("```")) {
                flush(sb, para);
                if (list) { sb.append("</ul>"); list = false; }
                sb.append(code ? "</pre>" : "<pre>");
                code = !code;
                continue;
            }
            if (code) {
                sb.append(esc(line)).append("\n");
                continue;
            }
            if (line.isBlank()) {
                flush(sb, para);
                if (list) { sb.append("</ul>"); list = false; }
            } else if (line.startsWith("# ")) {
                flush(sb, para);
                sb.append("<h2>").append(inline(line.substring(2))).append("</h2>");
            } else if (line.startsWith("- ")) {
                flush(sb, para);
                if (!list) { sb.append("<ul>"); list = true; }
                sb.append("<li>").append(inline(line.substring(2))).append("</li>");
            } else {
                if (para.length() > 0) para.append(' ');
                para.append(line.strip());
            }
        }
        flush(sb, para);
        if (list) sb.append("</ul>");
        return sb.toString();
    }

    private static void flush(StringBuilder sb, StringBuilder para) {
        if (para.length() > 0) {
            sb.append("<p>").append(inline(para.toString())).append("</p>");
            para.setLength(0);
        }
    }

    private static String inline(String s) {
        return esc(s).replaceAll("`([^`]+)`", "<code>$1</code>").replaceAll("\\*\\*([^*]+)\\*\\*", "<b>$1</b>");
    }
}
