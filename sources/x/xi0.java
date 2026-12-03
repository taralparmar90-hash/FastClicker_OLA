package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class xi0 extends wi0 {
    public static String p0(String str, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(th0.g("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(0, i);
        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
