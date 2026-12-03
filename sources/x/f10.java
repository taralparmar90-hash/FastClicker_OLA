package x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class f10 {
    public static final Pattern g = Pattern.compile("(?iu)([0-9]+(?:[.,][0-9]+)?)\\s*(km|किमी|कि\\.मी\\.?|m|मीटर)(?![\\p{L}])");
    public final List a;
    public final String b;
    public final String c;
    public final String d;
    public final float e;
    public final float f;

    public f10(List list, List list2, List list3, List list4, List list5) {
        this.a = Collections.unmodifiableList(new ArrayList(list));
        this.e = a(list2);
        this.f = a(list3);
        this.b = b(list4);
        this.c = b(list5);
        StringBuilder sb = new StringBuilder();
        for (List list6 : Arrays.asList(list, list2, list3, list4, list5)) {
            if (list6.isEmpty()) {
                sb.setLength(0);
                break;
            }
            String string = list6.toString();
            sb.append(string.length());
            sb.append(':');
            sb.append(string);
            sb.append('|');
        }
        this.d = sb.toString();
    }

    public static float a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Matcher matcher = g.matcher((String) it.next());
            if (matcher.find()) {
                try {
                    float f = Float.parseFloat(matcher.group(1).replace(',', '.'));
                    String lowerCase = matcher.group(2).toLowerCase(Locale.ROOT);
                    if ("m".equals(lowerCase) || "मीटर".equals(lowerCase)) {
                        f /= 1000.0f;
                    }
                    if (Float.isFinite(f) && f >= 0.0f) {
                        return f;
                    }
                } catch (NumberFormatException unused) {
                    continue;
                }
            }
        }
        return -1.0f;
    }

    public static String b(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(str);
        }
        return sb.toString().trim();
    }
}
