package x;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class yi extends li {
    public final EditText h;
    public final mj i;

    public yi(EditText editText) {
        super(15);
        this.h = editText;
        mj mjVar = new mj(editText);
        this.i = mjVar;
        editText.addTextChangedListener(mjVar);
        if (aj.b == null) {
            synchronized (aj.a) {
                try {
                    if (aj.b == null) {
                        aj ajVar = new aj();
                        try {
                            aj.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, aj.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        aj.b = ajVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(aj.b);
    }

    @Override // x.li
    public final KeyListener k(KeyListener keyListener) {
        if (keyListener instanceof fj) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new fj(keyListener);
    }

    @Override // x.li
    public final InputConnection r(InputConnection inputConnection, EditorInfo editorInfo) {
        return inputConnection instanceof cj ? inputConnection : new cj(this.h, inputConnection, editorInfo);
    }

    @Override // x.li
    public final void w(boolean z) {
        mj mjVar = this.i;
        if (mjVar.i != z) {
            if (mjVar.h != null) {
                ui uiVarA = ui.a();
                jj0 jj0Var = mjVar.h;
                uiVarA.getClass();
                eq.h(jj0Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = uiVarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    uiVarA.b.remove(jj0Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            mjVar.i = z;
            if (z) {
                mj.a(mjVar.f, ui.a().b());
            }
        }
    }
}
