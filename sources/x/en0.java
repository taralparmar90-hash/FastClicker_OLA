package x;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class en0 {
    public static final Pattern a = Pattern.compile("(?:accept(?: ?(?:in ?)?[0-9]+)?|match|confirm|conform)(?: (?:ride|trip|request))?(?:[, ]+button)?(?:[, ]+double tap to activate)?[.!]?", 2);

    public static boolean a(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        String strTrim = charSequence.toString().trim();
        return "Accept".equalsIgnoreCase(strTrim) || "Match".equalsIgnoreCase(strTrim) || "Confirm".equalsIgnoreCase(strTrim);
    }

    public static boolean b(CharSequence charSequence) {
        if (a(charSequence)) {
            return true;
        }
        return a.matcher(oo0.r(charSequence).trim().replaceAll("\\s+", " ")).matches();
    }
}
