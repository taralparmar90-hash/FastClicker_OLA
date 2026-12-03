package x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class ln0 {
    public static final Pattern a = Pattern.compile("(?i)(?<![\\d.])(\\d+(?:\\.\\d+)?)\\s*(km|m)\\b");
    public static final Pattern b = Pattern.compile("(?i)\\s*(?:\\d+\\s*(?:hr|hrs|hour|hours)\\s*)?\\d+\\s*(?:min|mins|minutes?)\\s*\\(?\\s*$");

    public static String a(String str) {
        String strTrim = str.replaceFirst("^[\\s)\\]:|,•–—-]+", "").replaceFirst("(?i)^(?:pickup|pick up|dropoff|drop off|drop|destination)\\s*[:–-]?\\s*", "").trim().replaceFirst("(?i)\\s+(?:match|accept|confirm)\\s*$", "").trim();
        String lowerCase = strTrim.toLowerCase(Locale.ROOT);
        return (strTrim.length() < 3 || strTrim.contains("₹") || a.matcher(strTrim).find() || lowerCase.matches(".*\\b(?:min|mins|minutes?|payment|rating|extra|includes|bike|match|accept|confirm)\\b.*") || lowerCase.matches("(?:map|view map|close|dismiss)") || lowerCase.matches("[\\d.★\\s]+")) ? "" : strTrim;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0170  */
    public static m80 b(List list, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            kn0 kn0Var = null;
            String str = "";
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 != null) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    if (en0.b(str2) || lowerCase.trim().equals("interested")) {
                        if (arrayList.size() == 2 && ((kn0) arrayList.get(0)).c && ((kn0) arrayList.get(1)).c) {
                            break;
                        }
                    } else if (!lowerCase.contains("/km") && !lowerCase.contains("/ km") && !lowerCase.contains("per km") && !lowerCase.contains("wallet")) {
                        Matcher matcher = a.matcher(str2);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        while (matcher.find()) {
                            try {
                                float f = Float.parseFloat(matcher.group(1));
                                if (matcher.group(2).equalsIgnoreCase("m")) {
                                    f /= 1000.0f;
                                }
                                if (Float.isFinite(f) && f >= 0.0f && f < 500.0f) {
                                    arrayList2.add(Integer.valueOf(matcher.start()));
                                    arrayList3.add(Integer.valueOf(matcher.end()));
                                    arrayList4.add(Float.valueOf(f));
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                        String lowerCase2 = str2.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
                        if (arrayList4.size() != 1 || kn0Var == null || kn0Var.c || !lowerCase2.equals(str)) {
                            if (!arrayList4.isEmpty()) {
                                str = lowerCase2;
                            }
                            if (arrayList.size() == 2 && !arrayList4.isEmpty()) {
                                break;
                            }
                            if (arrayList4.size() >= 2 && arrayList.size() < 2) {
                                arrayList.clear();
                            }
                            int i = 0;
                            while (i < arrayList4.size() && arrayList.size() < 2) {
                                float fFloatValue = ((Float) arrayList4.get(i)).floatValue();
                                kn0Var = new kn0();
                                kn0Var.b = "";
                                kn0Var.a = fFloatValue;
                                arrayList.add(kn0Var);
                                int i2 = i + 1;
                                String strA = a(b.matcher(str2.substring(((Integer) arrayList3.get(i)).intValue(), i2 < arrayList2.size() ? ((Integer) arrayList2.get(i2)).intValue() : str2.length())).replaceFirst(""));
                                kn0Var.c = !strA.isEmpty();
                                if (arrayList.size() == 1) {
                                    if (z) {
                                        kn0Var.b = strA;
                                    }
                                } else if (z2) {
                                    kn0Var.b = strA;
                                }
                                i = i2;
                            }
                            if (arrayList4.isEmpty() && kn0Var != null) {
                                boolean z3 = arrayList.size() == 1 ? z : z2;
                                if (z3 || !kn0Var.c) {
                                    String strA2 = a(str2);
                                    if (strA2.isEmpty() && !kn0Var.b.isEmpty() && str2.trim().matches("[0-9]{6}")) {
                                        strA2 = str2.trim();
                                    }
                                    if (!strA2.isEmpty()) {
                                        kn0Var.c = true;
                                        if (z3) {
                                            String str3 = kn0Var.b;
                                            if (!str3.isEmpty()) {
                                                Locale locale = Locale.ROOT;
                                                String lowerCase3 = str3.toLowerCase(locale);
                                                String lowerCase4 = strA2.toLowerCase(locale);
                                                if (lowerCase3.contains(lowerCase4)) {
                                                    strA2 = str3;
                                                } else if (!lowerCase4.contains(lowerCase3)) {
                                                    strA2 = str3 + " " + strA2;
                                                }
                                            }
                                            kn0Var.b = strA2;
                                        }
                                    }
                                }
                            }
                            if (!z2 && arrayList.size() == 2) {
                                break;
                            }
                        }
                    }
                }
            }
        }
        m80 m80Var = new m80();
        if (!arrayList.isEmpty()) {
            m80Var.a = ((kn0) arrayList.get(0)).a;
            m80Var.c = ((kn0) arrayList.get(0)).b;
        }
        if (arrayList.size() > 1) {
            m80Var.b = ((kn0) arrayList.get(1)).a;
            m80Var.d = ((kn0) arrayList.get(1)).b;
        }
        return m80Var;
    }
}
