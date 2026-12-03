package x;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class b10 {
    public static final Pattern a = Pattern.compile("(?i)(?:\\d+(?:\\.\\d+)?)\\s*KM\\b");

    public static boolean a(List list, CharSequence charSequence, CharSequence charSequence2) {
        StringBuilder sb = new StringBuilder(160);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CharSequence charSequence3 = (CharSequence) it.next();
                if (charSequence3 != null && sb.length() < 512) {
                    sb.append(' ');
                    sb.append(charSequence3);
                }
            }
        }
        if (charSequence != null) {
            sb.append(' ');
            sb.append(charSequence);
        }
        if (charSequence2 != null) {
            sb.append(' ');
            sb.append(charSequence2);
        }
        String strTrim = sb.toString().trim();
        if (strTrim.isEmpty()) {
            return false;
        }
        for (String str : strTrim.split("[\\n\\r|]")) {
            if (!b20.c(str.trim()).isEmpty() || b20.b(str.trim())) {
                return true;
            }
        }
        String upperCase = strTrim.toUpperCase(Locale.ROOT);
        boolean z = upperCase.contains("ACCEPT") || upperCase.contains("BOOKING");
        boolean z2 = upperCase.contains("₹") || upperCase.matches("(?s).*\\bRS\\.?\\s*\\d+.*");
        Matcher matcher = a.matcher(strTrim);
        int i = 0;
        while (matcher.find() && i < 2) {
            i++;
        }
        boolean z3 = upperCase.contains("EARNING") || upperCase.contains("TODAY'S") || upperCase.contains("TODAY EARNING") || upperCase.contains("PERFORMANCE") || upperCase.contains("TOTAL TRIPS") || upperCase.contains("TRIPS TODAY") || upperCase.contains("YOU ARE ONLINE");
        boolean zContains = upperCase.contains("FARE");
        boolean z4 = (z2 && i >= 1) || i >= 2 || (zContains && i >= 1);
        if (!z3 || z || zContains) {
            return z || z4;
        }
        return false;
    }
}
