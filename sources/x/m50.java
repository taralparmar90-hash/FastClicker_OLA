package x;

/* JADX INFO: loaded from: classes.dex */
public final class m50 {
    public final String a;
    public final String[] b;
    public final String[] c;
    public final boolean d;

    public m50(String[] strArr, String[] strArr2, String str) {
        this.a = str;
        this.b = strArr;
        this.c = strArr2;
        this.d = str.equals("battery-detail") || str.equals("app-info");
    }
}
