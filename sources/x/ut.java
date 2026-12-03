package x;

import com.fastclicker.link.core.LinkWire;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ut implements Runnable {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;

    public ut(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = str6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            int i = 0;
            while (true) {
                try {
                    Thread.sleep(10000L);
                    try {
                        if (new File(this.f).exists()) {
                            String strTrim = vt.a("c=$(ps -A -o ARGS 2>/dev/null); if [ -z \"$c\" ]; then echo skip; else echo \"$c\" | grep -c \"[f]c_link_supervisor\"; fi").trim();
                            if (strTrim.isEmpty() || strTrim.startsWith("skip") || !strTrim.startsWith("0")) {
                                break;
                            }
                            i++;
                            if (i >= 2) {
                                try {
                                    vt.b("the restart loop was gone: started it again from the server");
                                    vt.a(LinkWire.supervisorLaunch(this.f, this.g, Integer.parseInt(this.h), this.i, this.j, Integer.parseInt(this.k)));
                                    break;
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (InterruptedException unused3) {
                    return;
                }
            }
        }
    }
}
