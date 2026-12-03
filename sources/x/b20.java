package x;

import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class b20 {
    public static final Pattern a = Pattern.compile("\\s+");
    public static final Pattern b = Pattern.compile("(?i)^accept\\s+in\\s+([1-9]|1[0-9]|20)\\s*s?$");
    public static final String[] c = {"accept", "स्वीकार करें", "स्वीकारें", "स्वीकार", "स्वीकार करा", "स्वीकारा", "అంగీకరించండి", "అంగీకరించు", "ఆమోదించండి", "ఆమోదించు"};

    public static String a(CharSequence charSequence, CharSequence charSequence2) {
        String strTrim = charSequence == null ? "" : charSequence.toString().trim();
        if (strTrim.isEmpty() || (strTrim.equalsIgnoreCase("button") && (!c(charSequence2).isEmpty() || b(charSequence2)))) {
            return charSequence2 == null ? "" : charSequence2.toString().trim();
        }
        return strTrim;
    }

    public static boolean b(CharSequence charSequence) {
        if (charSequence != null) {
            if (b.matcher(charSequence.toString().trim()).matches()) {
                return true;
            }
        }
        return false;
    }

    public static String c(CharSequence charSequence) {
        if (charSequence == null) {
            return "";
        }
        String lowerCase = a.matcher(charSequence.toString().replace((char) 160, ' ').trim()).replaceAll(" ").toLowerCase(Locale.ROOT);
        for (String str : c) {
            if (!lowerCase.equals(str)) {
                if (!lowerCase.equals(str + " " + str)) {
                }
            }
            return str;
        }
        return "";
    }
}
