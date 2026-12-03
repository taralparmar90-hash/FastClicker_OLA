package x;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class tb0 {
    public static final Pattern a = Pattern.compile("(?:bike|auto|car)(?:\\s+(?:ride|taxi|saver|economy))?[.!]?", 2);
    public static final Pattern b = Pattern.compile("(?<![a-z])(?:kms?|mins?|minutes?)(?![a-z])", 2);
    public static final Pattern c = Pattern.compile("(?<![\\w.])(\\d{2,4})\\s*(?:m|meters?|metres?)(?![A-Za-z0-9])");

    public static boolean a(String str) {
        return str != null && b.matcher(str).find();
    }

    public static String b(String str) {
        if (str != null && str.length() >= 3) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= '0' && cCharAt <= '9') {
                    Matcher matcher = c.matcher(str);
                    if (!matcher.find()) {
                        return str;
                    }
                    StringBuffer stringBuffer = new StringBuffer(str.length() + 8);
                    do {
                        matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(String.format(Locale.US, "%.2f", Float.valueOf(Integer.parseInt(matcher.group(1)) / 1000.0f)).replaceAll("0+$", "").replaceAll("\\.$", "") + " km"));
                    } while (matcher.find());
                    matcher.appendTail(stringBuffer);
                    return stringBuffer.toString();
                }
            }
        }
        return str;
    }
}
