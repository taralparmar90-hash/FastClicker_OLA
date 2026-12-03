package x;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class vi0 extends us implements xo {
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public vi0(Object obj, boolean z, int i) {
        this.f = i;
        this.h = obj;
        this.g = z;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x009c A[LOOP:0: B:28:0x0069->B:39:0x009c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7 A[LOOP:2: B:44:0x00a6->B:55:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d9 A[SYNTHETIC] */
    public final u30 c(int i, CharSequence charSequence) {
        Object next;
        String str;
        u30 u30Var;
        String str2;
        Object next2;
        String str3;
        String str4;
        int i2 = this.f;
        Object obj = this.h;
        switch (i2) {
            case 0:
                yn0.m(charSequence, "$this$$receiver");
                int iA0 = wi0.a0(i, charSequence, this.g, (char[]) obj);
                if (iA0 < 0) {
                    return null;
                }
                return new u30(Integer.valueOf(iA0), 1);
            default:
                yn0.m(charSequence, "$this$$receiver");
                List list = (List) obj;
                boolean z = this.g;
                if (z || list.size() != 1) {
                    if (i < 0) {
                        i = 0;
                    }
                    js jsVar = new js(i, charSequence.length(), 1);
                    boolean z2 = charSequence instanceof String;
                    int i3 = jsVar.h;
                    int i4 = jsVar.g;
                    if (z2) {
                        if ((i3 <= 0 || i > i4) && (i3 >= 0 || i4 > i)) {
                            u30Var = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        u30Var = new u30(Integer.valueOf(i), str3);
                                    } else if (i != i4) {
                                        i += i3;
                                    } else {
                                        u30Var = null;
                                    }
                                } while (!wi0.d0(0, i, str4.length(), str4, (String) charSequence, z));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    u30Var = new u30(Integer.valueOf(i), str3);
                                } else if (i != i4) {
                                    i += i3;
                                } else {
                                    u30Var = null;
                                }
                            }
                        }
                    } else if ((i3 <= 0 || i > i4) && (i3 >= 0 || i4 > i)) {
                        u30Var = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    u30Var = new u30(Integer.valueOf(i), str);
                                } else if (i != i4) {
                                    i += i3;
                                } else {
                                    u30Var = null;
                                }
                            } while (!wi0.e0(str2, 0, charSequence, i, str2.length(), z));
                            str = (String) next;
                            if (str != null) {
                                u30Var = new u30(Integer.valueOf(i), str);
                            } else if (i != i4) {
                                i += i3;
                            } else {
                                u30Var = null;
                            }
                        }
                    }
                } else {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iZ = wi0.Z(charSequence, str5, i, false, 4);
                    if (iZ < 0) {
                        u30Var = null;
                    } else {
                        u30Var = new u30(Integer.valueOf(iZ), str5);
                    }
                }
                if (u30Var == null) {
                    return null;
                }
                return new u30(u30Var.f, Integer.valueOf(((String) u30Var.g).length()));
        }
    }
}
