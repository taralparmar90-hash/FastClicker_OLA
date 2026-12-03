package x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class o80 {
    public static final Pattern a = Pattern.compile("(?i)(?<![\\d.])(\\d+(?:\\.\\d+)?)\\s*(km|m)\\b");
    public static final Pattern b = Pattern.compile("(?i)\\s*\\d+\\s*(?:min|mins|minutes?)\\s*\\(?\\s*$");

    public static String a(String str) {
        String strTrim = str.replaceFirst("^[\\s)\\]:|,•–—-]+", "").replaceFirst("(?i)^(?:pickup|pick up|dropoff|drop off|drop|destination)\\s*[:–-]\\s*", "").trim().replaceFirst("(?i)\\s+(?:match|accept|confirm)\\s*$", "").trim();
        String lowerCase = strTrim.toLowerCase(Locale.ROOT);
        return (strTrim.length() < 3 || strTrim.contains("₹") || a.matcher(strTrim).find() || lowerCase.matches(".*\\b(?:min|mins|minutes?|payment|rating|extra|includes|bike|match|accept|confirm)\\b.*") || lowerCase.matches("(?:map|view map|close|dismiss)") || lowerCase.matches("[\\d.★\\s]+")) ? "" : strTrim;
    }

    public static m80 b(List list, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            n80 n80Var = null;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    if (lowerCase.trim().matches("(?:match|confirm|conform|accept|interested)")) {
                        break;
                    }
                    if (!lowerCase.contains("/km") && !lowerCase.contains("/ km") && !lowerCase.contains("per km") && !lowerCase.contains("wallet")) {
                        Matcher matcher = a.matcher(str);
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
                        if (arrayList.size() == 2 && !arrayList4.isEmpty()) {
                            break;
                        }
                        if (arrayList4.size() >= 2 && arrayList.size() < 2) {
                            arrayList.clear();
                        }
                        for (int i = 0; i < arrayList4.size() && arrayList.size() < 2; i++) {
                            float fFloatValue = ((Float) arrayList4.get(i)).floatValue();
                            n80Var = new n80();
                            n80Var.b = "";
                            n80Var.a = fFloatValue;
                            arrayList.add(n80Var);
                            if (arrayList.size() != 1 || z) {
                                int i2 = i + 1;
                                n80Var.b = a(b.matcher(str.substring(((Integer) arrayList3.get(i)).intValue(), i2 < arrayList2.size() ? ((Integer) arrayList2.get(i2)).intValue() : str.length())).replaceFirst(""));
                            }
                        }
                        if (arrayList4.isEmpty() && n80Var != null && (arrayList.size() > 1 || z)) {
                            String strA = a(str);
                            if (strA.isEmpty() && !n80Var.b.isEmpty() && str.trim().matches("[0-9]{6}")) {
                                strA = str.trim();
                            }
                            if (!strA.isEmpty()) {
                                String str2 = n80Var.b;
                                if (!str2.isEmpty()) {
                                    Locale locale = Locale.ROOT;
                                    String lowerCase2 = str2.toLowerCase(locale);
                                    String lowerCase3 = strA.toLowerCase(locale);
                                    if (lowerCase2.contains(lowerCase3)) {
                                        strA = str2;
                                    } else if (!lowerCase3.contains(lowerCase2)) {
                                        strA = str2 + " " + strA;
                                    }
                                }
                                n80Var.b = strA;
                            }
                        }
                    }
                }
            }
        }
        m80 m80Var = new m80();
        if (!arrayList.isEmpty()) {
            m80Var.a = ((n80) arrayList.get(0)).a;
            m80Var.c = ((n80) arrayList.get(0)).b;
        }
        if (arrayList.size() > 1) {
            m80Var.b = ((n80) arrayList.get(1)).a;
            m80Var.d = ((n80) arrayList.get(1)).b;
        }
        return m80Var;
    }
}
