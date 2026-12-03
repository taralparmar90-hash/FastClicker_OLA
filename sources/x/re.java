package x;

import android.view.View;
import java.util.Comparator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class re implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ re(int i) {
        this.a = i;
    }

    public final int a(View view, View view2) {
        switch (this.a) {
            case 0:
                WeakHashMap weakHashMap = lp0.a;
                float fG = cp0.g(view);
                float fG2 = cp0.g(view2);
                if (fG > fG2) {
                    return -1;
                }
                return fG < fG2 ? 1 : 0;
            default:
                return view.getTop() - view2.getTop();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r8 < r9) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        if (r0 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        if (r0 != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (x.yn0.q(r5, r6) < 0) goto L10;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int compare(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            int r0 = r7.a
            r1 = 0
            r2 = -1
            r3 = 1
            switch(r0) {
                case 0: goto Lac;
                case 1: goto L77;
                case 2: goto L53;
                case 3: goto L4a;
                default: goto L8;
            }
        L8:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r0 = "a"
            x.yn0.m(r8, r0)
            java.lang.String r0 = "b"
            x.yn0.m(r9, r0)
            int r0 = r8.length()
            int r4 = r9.length()
            int r0 = java.lang.Math.min(r0, r4)
            r4 = 4
        L23:
            if (r4 >= r0) goto L3c
            char r5 = r8.charAt(r4)
            char r6 = r9.charAt(r4)
            if (r5 == r6) goto L39
            int r8 = x.yn0.q(r5, r6)
            if (r8 >= 0) goto L37
        L35:
            r1 = r2
            goto L49
        L37:
            r1 = r3
            goto L49
        L39:
            int r4 = r4 + 1
            goto L23
        L3c:
            int r8 = r8.length()
            int r9 = r9.length()
            if (r8 == r9) goto L49
            if (r8 >= r9) goto L37
            goto L35
        L49:
            return r1
        L4a:
            android.view.View r8 = (android.view.View) r8
            android.view.View r9 = (android.view.View) r9
            int r8 = r7.a(r8, r9)
            return r8
        L53:
            x.s80 r8 = (x.s80) r8
            x.s80 r9 = (x.s80) r9
            android.graphics.Rect r0 = r8.c
            int r0 = r0.top
            int r0 = r0 / 40
            android.graphics.Rect r1 = r9.c
            int r1 = r1.top
            int r1 = r1 / 40
            int r0 = java.lang.Integer.compare(r0, r1)
            if (r0 == 0) goto L6a
            goto L76
        L6a:
            android.graphics.Rect r8 = r8.c
            int r8 = r8.left
            android.graphics.Rect r9 = r9.c
            int r9 = r9.left
            int r0 = java.lang.Integer.compare(r8, r9)
        L76:
            return r0
        L77:
            x.ip r8 = (x.ip) r8
            x.ip r9 = (x.ip) r9
            androidx.recyclerview.widget.RecyclerView r0 = r8.d
            if (r0 != 0) goto L81
            r4 = r3
            goto L82
        L81:
            r4 = r1
        L82:
            androidx.recyclerview.widget.RecyclerView r5 = r9.d
            if (r5 != 0) goto L88
            r5 = r3
            goto L89
        L88:
            r5 = r1
        L89:
            if (r4 == r5) goto L91
            if (r0 != 0) goto L8f
        L8d:
            r1 = r3
            goto Lab
        L8f:
            r1 = r2
            goto Lab
        L91:
            boolean r0 = r8.a
            boolean r4 = r9.a
            if (r0 == r4) goto L9a
            if (r0 == 0) goto L8d
            goto L8f
        L9a:
            int r0 = r9.b
            int r2 = r8.b
            int r0 = r0 - r2
            if (r0 == 0) goto La3
            r1 = r0
            goto Lab
        La3:
            int r8 = r8.c
            int r9 = r9.c
            int r8 = r8 - r9
            if (r8 == 0) goto Lab
            r1 = r8
        Lab:
            return r1
        Lac:
            android.view.View r8 = (android.view.View) r8
            android.view.View r9 = (android.view.View) r9
            int r8 = r7.a(r8, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x.re.compare(java.lang.Object, java.lang.Object):int");
    }
}
