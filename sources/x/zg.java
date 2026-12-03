package x;

import android.view.View;
import com.fastclicker.MainActivity;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zg implements sl0, q20, o20, hk0 {
    public final /* synthetic */ int f;

    public /* synthetic */ zg(int i) {
        this.f = i;
    }

    @Override // x.o20
    public final Process b() throws NoSuchMethodException {
        String[] strArr = y10.a;
        Method declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
        declaredMethod.setAccessible(true);
        return (Process) declaredMethod.invoke(null, new String[]{"sh"}, null, null);
    }

    @Override // x.q20
    public final ns0 e(View view, ns0 ns0Var) {
        int i = MainActivity.Q3;
        view.setPadding(0, ns0Var.a.f(129).b, 0, 0);
        return ns0Var;
    }
}
