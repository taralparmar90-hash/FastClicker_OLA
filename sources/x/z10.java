package x;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class z10 {
    public static final Pattern a = Pattern.compile("(?:₹|Rs\\.?|INR)\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)", 2);
    public static final Pattern b = Pattern.compile("^(₹\\s*[0-9][0-9,]*(?:\\.[0-9]+)?)\\s*[|•·]\\s*₹\\s*[0-9][0-9,]*(?:\\.[0-9]+)?\\s*/\\s*km$", 2);

    public static String a(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        String strTrim = charSequence == null ? "" : charSequence.toString().trim();
        String strTrim2 = charSequence2 != null ? charSequence2.toString().trim() : "";
        boolean zIsEmpty = strTrim.isEmpty();
        String str = strTrim;
        if (zIsEmpty) {
            str = strTrim2;
        }
        if (!strTrim2.isEmpty() && !strTrim2.equals(str)) {
            return null;
        }
        if ((z || str.startsWith("₹")) && b(str) > 0.0f) {
            return str;
        }
        Matcher matcher = b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        if (b(strGroup) > 0.0f) {
            return strGroup;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (r8.startsWith(".") != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static float b(java.lang.CharSequence r8) {
        /*
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r8 != 0) goto L5
            return r0
        L5:
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.trim()
            java.lang.String r1 = "₹"
            boolean r1 = r8.startsWith(r1)
            r7 = 1
            if (r1 == 0) goto L1f
        L16:
            java.lang.String r8 = r8.substring(r7)
        L1a:
            java.lang.String r8 = r8.trim()
            goto L51
        L1f:
            r2 = 1
            r3 = 0
            java.lang.String r4 = "INR"
            r5 = 0
            r6 = 3
            r1 = r8
            boolean r1 = r1.regionMatches(r2, r3, r4, r5, r6)
            if (r1 == 0) goto L32
            r1 = 3
            java.lang.String r8 = r8.substring(r1)
            goto L1a
        L32:
            r2 = 1
            r3 = 0
            java.lang.String r4 = "Rs"
            r5 = 0
            r6 = 2
            r1 = r8
            boolean r1 = r1.regionMatches(r2, r3, r4, r5, r6)
            if (r1 == 0) goto L51
            r1 = 2
            java.lang.String r8 = r8.substring(r1)
            java.lang.String r8 = r8.trim()
            java.lang.String r1 = "."
            boolean r1 = r8.startsWith(r1)
            if (r1 == 0) goto L51
            goto L16
        L51:
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto L58
            return r0
        L58:
            r1 = 0
            r2 = r1
            r3 = r2
        L5b:
            int r4 = r8.length()
            if (r1 >= r4) goto L85
            char r4 = r8.charAt(r1)
            r5 = 48
            if (r4 < r5) goto L6f
            r5 = 57
            if (r4 > r5) goto L6f
            r2 = r7
            goto L81
        L6f:
            r5 = 44
            if (r4 != r5) goto L78
            if (r2 == 0) goto L78
            if (r3 != 0) goto L78
            goto L81
        L78:
            r5 = 46
            if (r4 != r5) goto L84
            if (r2 == 0) goto L84
            if (r3 != 0) goto L84
            r3 = r7
        L81:
            int r1 = r1 + 1
            goto L5b
        L84:
            return r0
        L85:
            if (r2 != 0) goto L88
            return r0
        L88:
            java.lang.String r1 = ","
            java.lang.String r2 = ""
            java.lang.String r8 = r8.replace(r1, r2)     // Catch: java.lang.NumberFormatException -> La0
            float r8 = java.lang.Float.parseFloat(r8)     // Catch: java.lang.NumberFormatException -> La0
            boolean r1 = java.lang.Float.isFinite(r8)     // Catch: java.lang.NumberFormatException -> La0
            if (r1 == 0) goto La0
            r1 = 0
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 <= 0) goto La0
            r0 = r8
        La0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x.z10.b(java.lang.CharSequence):float");
    }

    public static float c(List list, boolean z) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        if (list == null) {
            return -1.0f;
        }
        for (String str : ha.d(list)) {
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                int i = 0;
                boolean z2 = lowerCase.contains("bonus") || lowerCase.contains("extra") || lowerCase.contains("बोनस") || lowerCase.contains("एक्स्ट्रा");
                Matcher matcher = a.matcher(str);
                if (z2) {
                    while (matcher.find()) {
                        i++;
                    }
                    if (i <= 1) {
                        matcher.reset();
                    }
                }
                while (matcher.find()) {
                    String strTrim = lowerCase.substring(matcher.end(), Math.min(lowerCase.length(), matcher.end() + 14)).trim();
                    if (!ha.c(str, matcher.end()) && !strTrim.startsWith("/km") && !strTrim.startsWith("/ km") && !strTrim.startsWith("per km") && !strTrim.startsWith("/hr") && !strTrim.startsWith("/ hr") && !strTrim.startsWith("per hour")) {
                        try {
                            float f = Float.parseFloat(matcher.group(1).replace(",", ""));
                            if (Float.isFinite(f) && f > 0.0f) {
                                (z2 ? linkedHashSet2 : linkedHashSet).add(Float.valueOf(f));
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            }
        }
        if (linkedHashSet.size() != 1 || (z && linkedHashSet2.size() > 1)) {
            return -1.0f;
        }
        float fFloatValue = ((Float) linkedHashSet.iterator().next()).floatValue();
        return (z && linkedHashSet2.size() == 1) ? fFloatValue + ((Float) linkedHashSet2.iterator().next()).floatValue() : fFloatValue;
    }

    public static boolean d(CharSequence charSequence, CharSequence charSequence2) {
        int iIndexOf;
        String strTrim = charSequence == null ? "" : charSequence.toString().trim();
        String strTrim2 = charSequence2 != null ? charSequence2.toString().trim() : "";
        boolean zIsEmpty = strTrim.isEmpty();
        String str = strTrim;
        if (zIsEmpty) {
            str = strTrim2;
        }
        return (strTrim2.isEmpty() || strTrim2.equals(str)) && (iIndexOf = str.indexOf(47)) > 0 && str.startsWith("₹") && "km".equalsIgnoreCase(str.substring(iIndexOf + 1).trim()) && b(str.substring(0, iIndexOf)) > 0.0f;
    }

    public static boolean e(float f, float f2, float f3, float f4, float f5, float f6) {
        if (f >= 0.0f && (f4 < 0.0f || Math.abs(f - f4) >= 0.01f)) {
            return false;
        }
        if (f2 >= 0.0f && (f5 < 0.0f || Math.abs(f2 - f5) >= 0.01f)) {
            return false;
        }
        if (f3 < 0.0f || (f6 >= 0.0f && Math.abs(f3 - f6) < 0.01f)) {
            return f >= 0.0f || f2 >= 0.0f || f3 >= 0.0f;
        }
        return false;
    }
}
