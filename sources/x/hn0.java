package x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class hn0 {
    public static final Pattern a = Pattern.compile("(?:₹|rs\\.?|inr)\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)", 2);

    public static float a(List list) {
        Pattern pattern;
        int i;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (list == null) {
            return -1.0f;
        }
        ArrayList arrayListD = ha.d(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListD.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            for (String str : ((String) it.next()).split("[\\r\\n]+")) {
                if (!str.trim().isEmpty()) {
                    arrayList.add(oo0.r(str).trim());
                }
            }
        }
        ArrayList<String> arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            pattern = a;
            if (i2 >= size) {
                break;
            }
            String str2 = (String) arrayList.get(i2);
            if (str2.matches("(?i)(?:₹|rs\\.?|inr)") && (i = i2 + 1) < arrayList.size() && ((String) arrayList.get(i)).matches("[0-9][0-9,]*(?:\\.[0-9]+)?")) {
                str2 = str2 + ((String) arrayList.get(i));
                i2 = i;
            }
            if (pattern.matcher(str2).matches()) {
                if (i2 > 0) {
                    int i3 = i2 - 1;
                    if (((String) arrayList.get(i3)).matches("(?i)(?:includes|extra|bonus)")) {
                        str2 = ((String) arrayList.get(i3)) + " " + str2;
                    }
                }
                int i4 = i2 + 1;
                if (i4 < arrayList.size() && ((String) arrayList.get(i4)).matches("(?i)(?:/\\s*(?:active\\s*hr|active\\s*hour|hr|hour|km)(?:\\s*\\(est\\.?\\))?|per\\s+hour|extra|bonus)")) {
                    str2 = str2 + " " + ((String) arrayList.get(i4));
                    i2 = i4;
                }
            }
            arrayList2.add(str2);
            i2++;
        }
        for (String str3 : arrayList2) {
            if (str3 != null) {
                for (String str4 : str3.split("[\\r\\n]+")) {
                    String lowerCase = str4.toLowerCase(Locale.ROOT);
                    Matcher matcher = pattern.matcher(str4);
                    int i5 = 0;
                    while (matcher.find()) {
                        i5++;
                    }
                    if (i5 != 1 || (!lowerCase.contains("includes") && !lowerCase.contains("extra") && !lowerCase.contains("bonus"))) {
                        matcher.reset();
                        while (matcher.find()) {
                            String strTrim = lowerCase.substring(matcher.end(), Math.min(lowerCase.length(), matcher.end() + 28)).trim();
                            if (!strTrim.startsWith("/active") && !strTrim.startsWith("/ active") && !strTrim.startsWith("/hr") && !strTrim.startsWith("/ hr") && !strTrim.startsWith("/hour") && !strTrim.startsWith("per hour") && !strTrim.startsWith("/km") && !strTrim.startsWith("/ km") && !lowerCase.substring(Math.max(0, matcher.start() - 20), matcher.start()).matches(".*(?:includes|extra|bonus)\\s*$")) {
                                try {
                                    float f = Float.parseFloat(matcher.group(1).replace(",", ""));
                                    if (Float.isFinite(f) && f > 0.0f) {
                                        linkedHashSet.add(Float.valueOf(f));
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                    }
                }
            }
        }
        if (linkedHashSet.size() == 1) {
            return ((Float) linkedHashSet.iterator().next()).floatValue();
        }
        return -1.0f;
    }
}
