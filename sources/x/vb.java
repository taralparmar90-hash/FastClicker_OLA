package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class vb extends yn0 {
    public static final char[] p = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] q = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    public static boolean r0(char[] cArr, char c) {
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }
}
