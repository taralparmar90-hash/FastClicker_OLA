package x;

/* JADX INFO: loaded from: classes.dex */
public final class aq {
    public final m9 a;
    public long b = 262144;

    public aq(m9 m9Var) {
        this.a = m9Var;
    }

    public final zp a() {
        yp ypVar = new yp();
        while (true) {
            String strJ = this.a.j(this.b);
            this.b -= (long) strJ.length();
            if (strJ.length() == 0) {
                return ypVar.b();
            }
            int iY = wi0.Y(strJ, ':', 1, false, 4);
            if (iY != -1) {
                String strSubstring = strJ.substring(0, iY);
                yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = strJ.substring(iY + 1);
                yn0.l(strSubstring2, "this as java.lang.String).substring(startIndex)");
                ypVar.a(strSubstring, strSubstring2);
            } else {
                if (strJ.charAt(0) == ':') {
                    strJ = strJ.substring(1);
                    yn0.l(strJ, "this as java.lang.String).substring(startIndex)");
                }
                ypVar.a("", strJ);
            }
        }
    }
}
