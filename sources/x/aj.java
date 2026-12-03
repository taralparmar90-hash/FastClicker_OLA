package x;

import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public final class aj extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile aj b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new xh0(cls, charSequence) : super.newEditable(charSequence);
    }
}
