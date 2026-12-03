package x;

/* JADX INFO: loaded from: classes.dex */
public final class g extends us implements to {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public g(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // x.to
    public final Object b(Object obj) {
        int i = this.f;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                return obj == ((h) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                String str = (String) obj;
                yn0.m(str, "line");
                return th0.j(new StringBuilder(), (String) obj2, str);
            default:
                js jsVar = (js) obj;
                yn0.m(jsVar, "it");
                return wi0.m0((CharSequence) obj2, jsVar);
        }
    }
}
