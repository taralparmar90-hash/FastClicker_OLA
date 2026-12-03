package x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class ha {
    public static final Pattern a = Pattern.compile("(?:₹|rs\\.?|inr)\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)", 2);
    public static final Pattern b = Pattern.compile("([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*(?:₹|rs\\.?\\b|inr\\b)", 2);

    public static boolean a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.contains("bonus") || lowerCase.contains("extra") || lowerCase.contains("बोनस") || lowerCase.contains("एक्स्ट्रा");
    }

    public static HashSet b(String str) {
        HashSet hashSet = new HashSet();
        Iterator it = Arrays.asList(a, b).iterator();
        while (it.hasNext()) {
            Matcher matcher = ((Pattern) it.next()).matcher(str);
            while (matcher.find()) {
                if (!c(str, matcher.end())) {
                    try {
                        float f = Float.parseFloat(matcher.group(1).replace(",", ""));
                        if (Float.isFinite(f) && f > 0.0f) {
                            hashSet.add(Float.valueOf(f));
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashSet;
    }

    public static boolean c(String str, int i) {
        return str.substring(i, Math.min(str.length(), i + 32)).toLowerCase(Locale.ROOT).trim().matches("^(?:/\\s*(?:km|hr|hour|active)|per\\s+(?:km|hour)|प्रति).*?");
    }

    public static ArrayList d(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    for (String str2 : str.split("[\\r\\n]+")) {
                        String lowerCase = str2.toLowerCase(Locale.ROOT);
                        if (!lowerCase.contains("wallet") && !lowerCase.contains("balance") && !lowerCase.contains("earning") && !lowerCase.contains("incentive") && !lowerCase.contains("target") && !lowerCase.contains("बैलेंस") && !lowerCase.contains("वॉलेट") && !lowerCase.contains("कमाई")) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
