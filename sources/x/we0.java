package x;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class we0 {
    public List A;
    public long b;
    public volatile long d;
    public boolean e;
    public boolean k;
    public boolean l;
    public boolean m;
    public long o;
    public boolean r;
    public int s;
    public boolean u;
    public boolean v;
    public f10 y;
    public boolean z;
    public String t = "";
    public int a = -1;
    public long c = 0;
    public float f = -1.0f;
    public float g = -1.0f;
    public float h = -1.0f;
    public String i = "";
    public String j = "";
    public long n = -1;
    public String p = "";
    public String q = "";
    public String w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f57x = "";

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rs");
        float f = this.f;
        sb.append(f < 0.0f ? "?" : Integer.valueOf((int) f));
        sb.append(" pickup=");
        float f2 = this.g;
        sb.append(f2 < 0.0f ? "?" : Float.valueOf(f2));
        sb.append(" drop=");
        float f3 = this.h;
        sb.append(f3 >= 0.0f ? Float.valueOf(f3) : "?");
        sb.append(" pickupAddr=\"");
        sb.append(this.i);
        sb.append("\" addr=\"");
        return th0.j(sb, this.j, "\"");
    }
}
