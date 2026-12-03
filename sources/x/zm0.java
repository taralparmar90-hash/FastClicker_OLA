package x;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class zm0 {
    public static final Pattern a = Pattern.compile("(?:^|[^\\p{L}\\p{N}])accept(?:$|[^\\p{L}\\p{N}])", 2);

    public static boolean a(CharSequence charSequence) {
        return charSequence == null || !a.matcher(oo0.r(charSequence)).find();
    }
}
