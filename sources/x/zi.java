package x;

import android.widget.EditText;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class zi {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;
    public final Object d;

    public zi() {
        this.a = 2;
        this.d = new zi[256];
        this.b = 0;
        this.c = 0;
    }

    public final byte a(int i, int i2) {
        return ((byte[][]) this.d)[i2][i];
    }

    public final void b(int i, int i2, int i3) {
        ((byte[][]) this.d)[i2][i] = (byte) i3;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder((this.b * 2 * this.c) + 2);
                for (int i = 0; i < this.c; i++) {
                    byte[] bArr = ((byte[][]) this.d)[i];
                    for (int i2 = 0; i2 < this.b; i2++) {
                        byte b = bArr[i2];
                        sb.append(b != 0 ? b != 1 ? "  " : " 1" : " 0");
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public zi(int i, int i2, int i3) {
        this.a = i3;
        if (i3 != 2) {
            this.d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
            this.b = i;
            this.c = i2;
        } else {
            this.d = null;
            this.b = i;
            int i4 = i2 & 7;
            this.c = i4 == 0 ? 8 : i4;
        }
    }

    public zi(EditText editText) {
        this.a = 0;
        this.b = Integer.MAX_VALUE;
        this.c = 0;
        if (editText == null) {
            throw new NullPointerException("editText cannot be null");
        }
        this.d = new yi(editText);
    }
}
