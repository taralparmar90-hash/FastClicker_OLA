package x;

import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class dn0 {
    public static final Pattern a = Pattern.compile("(?i)(?:₹|\\b(?:rs\\.?|inr)\\s*)\\s*\\d");
    public static final Pattern b = Pattern.compile("(?i)\\b\\d+(?:\\.\\d+)?\\s*k(?:m|ms)?\\b");
    public static final Pattern c = Pattern.compile("(?i)\\b\\d+\\s*min(?:ute)?s?\\b");

    public static boolean a(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        String strTrim = charSequence.toString().trim();
        if (strTrim.isEmpty()) {
            return false;
        }
        String upperCase = strTrim.toUpperCase(Locale.ROOT);
        if (upperCase.contains("EARNING") || upperCase.contains("TODAY AT A GLANCE") || upperCase.contains("PERFORMANCE")) {
            return false;
        }
        return a.matcher(strTrim).find() || b.matcher(strTrim).find() || c.matcher(strTrim).find();
    }
}
