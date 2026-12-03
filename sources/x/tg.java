package x;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class tg {
    public final Executor a;
    public final y60 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public ug[] g;
    public byte[] h;

    public tg(AssetManager assetManager, u6 u6Var, y60 y60Var, String str, File file) {
        byte[] bArr;
        this.a = u6Var;
        this.b = y60Var;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 24:
                case 25:
                    bArr = vt.w;
                    break;
                case 26:
                    bArr = vt.v;
                    break;
                case 27:
                    bArr = vt.u;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = vt.t;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = vt.s;
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.b.g();
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new sg(i, 0, this, serializable));
    }
}
