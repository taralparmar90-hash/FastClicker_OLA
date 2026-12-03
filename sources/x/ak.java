package x;

import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ak {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final Pattern e = Pattern.compile("[,. ]+double tap to activate[.!]?$");
    public static final Pattern f = Pattern.compile("[,. ]+(?:button|slider)[.!]?$");
    public static final Pattern g = Pattern.compile("[.!]$");
    public final char a;
    public final String b;
    public final String[][] c;

    public ak(String str) {
        if (str == null || str.length() < 3 || str.length() > 600 || str.matches("(?s).*[\\x00-\\x1f].*")) {
            throw new IllegalArgumentException("rule");
        }
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        char cCharAt = lowerCase.charAt(0);
        this.a = cCharAt;
        String strSubstring = lowerCase.substring(1);
        this.b = strSubstring;
        if ("=*^&".indexOf(cCharAt) < 0 || !strSubstring.equals(strSubstring.trim()) || strSubstring.trim().length() < 2) {
            throw new IllegalArgumentException("rule mode");
        }
        String[] strArrSplit = cCharAt == '&' ? strSubstring.split("\\|", -1) : new String[0];
        this.c = new String[strArrSplit.length][];
        for (int i = 0; i < strArrSplit.length; i++) {
            this.c[i] = strArrSplit[i].split("/", -1);
            for (String str2 : this.c[i]) {
                if (str2.trim().length() < 2) {
                    throw new IllegalArgumentException("rule clause");
                }
            }
        }
    }

    public static String a(CharSequence charSequence) {
        if (charSequence == null) {
            return "";
        }
        return g.matcher(f.matcher(e.matcher(d.matcher(charSequence.toString().trim().toLowerCase(Locale.ROOT)).replaceAll(" ")).replaceFirst("")).replaceFirst("")).replaceFirst("").trim();
    }
}
