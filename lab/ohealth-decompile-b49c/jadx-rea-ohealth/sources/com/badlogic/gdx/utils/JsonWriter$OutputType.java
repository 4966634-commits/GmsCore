package com.badlogic.gdx.utils;

import com.oplus.aiunit.vision.bja;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public enum JsonWriter$OutputType {
    json,
    javascript,
    minimal;

    private static Pattern javascriptPattern = Pattern.compile("^[a-zA-Z_$][a-zA-Z_$0-9]*$");
    private static Pattern minimalNamePattern = Pattern.compile("^[^\":,}/ ][^:]*$");
    private static Pattern minimalValuePattern = Pattern.compile("^[^\":,{\\[\\]/ ][^}\\],]*$");

    private static String escape(String str, int i) {
        StringBuilder sb = new StringBuilder(str.length() + 6);
        sb.append((CharSequence) str, 0, i);
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                sb.append("\\\\");
            }
            i++;
        }
        return sb.toString();
    }

    private static String escapeQuote(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 6);
        sb.append('\"');
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String quoteName(String str) {
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r') {
                if (cCharAt == '\"') {
                    z = true;
                } else if (cCharAt != '\\') {
                }
            }
            str = escape(str, i);
            z = true;
        }
        int i2 = bja.a[ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
            }
            if (!z) {
                return escapeQuote(str);
            }
            return '\"' + str + '\"';
        }
        if (!str.contains("//") && !str.contains("/*") && minimalNamePattern.matcher(str).matches()) {
            return str;
        }
        if (javascriptPattern.matcher(str).matches()) {
            return str;
        }
        if (!z) {
        }
    }

    public String quoteValue(Object obj) {
        int length;
        if (obj == null) {
            return AbstractJsonLexerKt.NULL;
        }
        String string = obj.toString();
        if ((obj instanceof Number) || (obj instanceof Boolean)) {
            return string;
        }
        boolean z = false;
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r') {
                if (cCharAt == '\"') {
                    z = true;
                } else if (cCharAt != '\\') {
                }
            }
            string = escape(string, i);
            z = true;
        }
        if (this == minimal && !string.equals("true") && !string.equals("false") && !string.equals(AbstractJsonLexerKt.NULL) && !string.contains("//") && !string.contains("/*") && (length = string.length()) > 0 && string.charAt(length - 1) != ' ' && minimalValuePattern.matcher(string).matches()) {
            return string;
        }
        if (z) {
            return escapeQuote(string);
        }
        return '\"' + string + '\"';
    }
}
