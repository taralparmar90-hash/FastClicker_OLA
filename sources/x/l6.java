package x;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.PowerLinkPairingService;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class l6 implements View.OnClickListener {
    public final /* synthetic */ int f = 0;
    public final View g;
    public final Object h;
    public Object i;
    public Context j;

    public l6(View view, String str) {
        this.g = view;
        this.h = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Method method;
        PowerLinkActivity powerLinkActivity;
        String str;
        Toast toastMakeText;
        int i = this.f;
        Object obj = this.h;
        View view2 = this.g;
        switch (i) {
            case 0:
                if (((Method) this.i) == null) {
                    Context context = view2.getContext();
                    while (true) {
                        if (context == null) {
                            int id = view2.getId();
                            throw new IllegalStateException("Could not find method " + ((String) obj) + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + view2.getClass() + (id == -1 ? "" : " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'"));
                        }
                        try {
                            if (!context.isRestricted() && (method = context.getClass().getMethod((String) obj, View.class)) != null) {
                                this.i = method;
                                this.j = context;
                            }
                            break;
                        } catch (NoSuchMethodException unused) {
                        }
                        context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                    }
                }
                try {
                    ((Method) this.i).invoke(this.j, view);
                    return;
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
                } catch (InvocationTargetException e2) {
                    throw new IllegalStateException("Could not execute method for android:onClick", e2);
                }
            default:
                String strE = th0.e((EditText) view2);
                String strE2 = th0.e((EditText) obj);
                if (strE.length() < 4 || !strE.matches("\\d+")) {
                    powerLinkActivity = (PowerLinkActivity) this.j;
                    str = "Enter the port number from the pairing screen";
                } else {
                    if (strE2.length() == 6 && strE2.matches("\\d+")) {
                        ((Dialog) this.i).dismiss();
                        if (PowerLinkPairingService.i(Integer.parseInt(strE), (PowerLinkActivity) this.j, strE2)) {
                            toastMakeText = Toast.makeText((PowerLinkActivity) this.j, "Pairing…", 0);
                        } else {
                            powerLinkActivity = (PowerLinkActivity) this.j;
                            str = "Couldn't start. Please try again";
                        }
                        toastMakeText.show();
                        return;
                    }
                    powerLinkActivity = (PowerLinkActivity) this.j;
                    str = "Enter all 6 digits of the code";
                }
                toastMakeText = Toast.makeText(powerLinkActivity, str, 1);
                toastMakeText.show();
                return;
        }
    }

    public l6(PowerLinkActivity powerLinkActivity, EditText editText, EditText editText2, Dialog dialog) {
        this.j = powerLinkActivity;
        this.g = editText;
        this.h = editText2;
        this.i = dialog;
    }
}
