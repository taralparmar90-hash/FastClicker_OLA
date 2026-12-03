package x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class k80 {
    public static final Pattern a = Pattern.compile("(?:₹|Rs\\.?|INR)\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)", 2);
    public static final Pattern b = Pattern.compile("(?<![\\d.])(\\d+(?:\\.\\d+)?)\\s*(km|kms|m|metres?|meters?)\\b", 2);

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    String lowerCase = str.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
                    if (!lowerCase.isEmpty() && hashSet.add(lowerCase)) {
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(str);
                    }
                }
            }
            Matcher matcher = b.matcher(sb.toString());
            while (matcher.find() && arrayList.size() < 2) {
                try {
                    float f = Float.parseFloat(matcher.group(1));
                    if (!matcher.group(2).toLowerCase(Locale.ROOT).startsWith("k")) {
                        f /= 1000.0f;
                    }
                    if (f >= 0.0f && f < 500.0f) {
                        arrayList.add(Float.valueOf(f));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public static float b(List list, boolean z) {
        float fMax;
        float fMax2;
        if (list == null) {
            return -1.0f;
        }
        ArrayList arrayListD = ha.d(list);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        for (String str : ha.d(arrayListD)) {
            if (!ha.a(str)) {
                HashSet hashSetB = ha.b(str);
                if (!str.contains("+") || hashSetB.size() <= 1) {
                    hashSet.addAll(hashSetB);
                } else {
                    hashSet2.addAll(hashSetB);
                    hashSet3.add(hashSetB);
                }
            }
        }
        if (!hashSet2.isEmpty()) {
            hashSet.removeAll(hashSet2);
        }
        if (hashSet3.size() > 1) {
            return -1.0f;
        }
        if (hashSet2.isEmpty()) {
            if (hashSet.size() > 1) {
                return -1.0f;
            }
        } else if (!hashSet.isEmpty()) {
            return -1.0f;
        }
        HashSet hashSet4 = new HashSet();
        Iterator it = arrayListD.iterator();
        float fMax3 = -1.0f;
        float f = -1.0f;
        float fMax4 = -1.0f;
        while (true) {
            float fFloatValue = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2 != null && !str2.trim().isEmpty()) {
                String strReplaceAll = str2.trim().replaceAll("\\s+", " ");
                Locale locale = Locale.ROOT;
                if (hashSet4.add(strReplaceAll.toLowerCase(locale))) {
                    String lowerCase = str2.toLowerCase(locale);
                    boolean z2 = lowerCase.contains("bonus") || lowerCase.contains("extra") || str2.contains("बोनस") || str2.contains("एक्स्ट्रा");
                    ArrayList<Float> arrayList = new ArrayList();
                    Matcher matcher = a.matcher(str2);
                    while (matcher.find()) {
                        String strTrim = lowerCase.substring(matcher.end(), Math.min(lowerCase.length(), matcher.end() + 14)).trim();
                        if (!ha.c(str2, matcher.end()) && !strTrim.startsWith("/km") && !strTrim.startsWith("/ km") && !strTrim.startsWith("per km") && !strTrim.startsWith("/hr") && !strTrim.startsWith("/ hr") && !strTrim.startsWith("per hour")) {
                            try {
                                float f2 = Float.parseFloat(matcher.group(1).replace(",", ""));
                                if (f2 >= 1.0f && f2 < 100000.0f) {
                                    arrayList.add(Float.valueOf(f2));
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        float fMax5 = -1.0f;
                        for (Float f3 : arrayList) {
                            if (f3 != null) {
                                fMax5 = Math.max(fMax5, f3.floatValue());
                                fFloatValue += f3.floatValue();
                            }
                        }
                        if (arrayList.size() > 1 && str2.contains("+")) {
                            fMax = Math.max(fMax3, fMax5);
                            fMax2 = Math.max(f, fFloatValue);
                        } else if (!z2) {
                            fMax = Math.max(fMax3, fMax5);
                            fMax3 = fMax;
                        } else if (arrayList.size() == 1) {
                            fMax4 = Math.max(fMax4, fMax5);
                        } else if (lowerCase.contains("total") && arrayList.size() == 2) {
                            fMax = Math.max(fMax3, fMax5 - (fFloatValue - fMax5));
                            fMax2 = Math.max(f, fMax5);
                        }
                        f = fMax2;
                        fMax3 = fMax;
                    }
                }
            }
        }
        if (!z) {
            return fMax3;
        }
        if (fMax3 < 0.0f && f < 0.0f) {
            return -1.0f;
        }
        if (fMax4 >= 0.0f) {
            fMax3 = Math.max(0.0f, fMax3) + fMax4;
        }
        return Math.max(fMax3, f);
    }
}
