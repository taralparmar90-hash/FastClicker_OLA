package x;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class w2 implements r0, ii {
    public final /* synthetic */ int f;
    public int g;
    public final Object h;

    public w2(int i) {
        this.f = 4;
        this.h = new byte[i];
        this.g = 0;
    }

    @Override // x.ii
    public final boolean a(int i) {
        if (i >= 0) {
            Object obj = this.h;
            if (i < ((int[]) obj).length) {
                return ((int[]) obj)[i] > 255 && ((int[]) obj)[i] <= 999;
            }
        }
        throw new IndexOutOfBoundsException(th0.f("", i));
    }

    @Override // x.r0
    public final boolean b(View view) {
        ((BottomSheetBehavior) this.h).B(this.g);
        return true;
    }

    @Override // x.ii
    public final int c(int i) {
        if (i >= 0) {
            Object obj = this.h;
            if (i < ((int[]) obj).length) {
                if (a(i)) {
                    return ((int[]) obj)[i] - 256;
                }
                throw new IllegalArgumentException(th0.g("value at ", i, " is not an ECI but a character"));
            }
        }
        throw new IndexOutOfBoundsException(th0.f("", i));
    }

    @Override // x.ii
    public final char charAt(int i) {
        if (i >= 0) {
            Object obj = this.h;
            if (i < ((int[]) obj).length) {
                if (a(i)) {
                    throw new IllegalArgumentException(th0.g("value at ", i, " is not a character but an ECI"));
                }
                return (char) (e(i) ? this.g : ((int[]) obj)[i]);
            }
        }
        throw new IndexOutOfBoundsException(th0.f("", i));
    }

    public final x2 d() {
        s2 s2Var = (s2) this.h;
        x2 x2Var = new x2(s2Var.a, this.g);
        View view = s2Var.e;
        v2 v2Var = x2Var.k;
        int i = 0;
        if (view != null) {
            v2Var.v = view;
        } else {
            CharSequence charSequence = s2Var.d;
            if (charSequence != null) {
                v2Var.e = charSequence;
                TextView textView = v2Var.t;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = s2Var.c;
            if (drawable != null) {
                v2Var.r = drawable;
                v2Var.q = 0;
                ImageView imageView = v2Var.s;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    v2Var.s.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = s2Var.f;
        if (charSequence2 != null) {
            DialogInterface.OnClickListener onClickListener = s2Var.g;
            Message messageObtainMessage = onClickListener != null ? v2Var.D.obtainMessage(-1, onClickListener) : null;
            v2Var.k = charSequence2;
            v2Var.l = messageObtainMessage;
            v2Var.m = null;
        }
        if (s2Var.j != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) s2Var.b.inflate(v2Var.z, (ViewGroup) null);
            int i2 = s2Var.m ? v2Var.A : v2Var.B;
            ListAdapter u2Var = s2Var.j;
            if (u2Var == null) {
                u2Var = new u2(s2Var.a, i2, R.id.text1, null);
            }
            v2Var.w = u2Var;
            v2Var.f51x = s2Var.n;
            if (s2Var.k != null) {
                alertController$RecycleListView.setOnItemClickListener(new r2(s2Var, i, v2Var));
            }
            if (s2Var.m) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            v2Var.f = alertController$RecycleListView;
        }
        View view2 = s2Var.l;
        if (view2 != null) {
            v2Var.g = view2;
            v2Var.h = 0;
            v2Var.i = false;
        }
        x2Var.setCancelable(s2Var.h);
        if (s2Var.h) {
            x2Var.setCanceledOnTouchOutside(true);
        }
        s2Var.getClass();
        x2Var.setOnCancelListener(null);
        s2Var.getClass();
        x2Var.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = s2Var.i;
        if (onKeyListener != null) {
            x2Var.setOnKeyListener(onKeyListener);
        }
        return x2Var;
    }

    public final boolean e(int i) {
        if (i >= 0) {
            Object obj = this.h;
            if (i < ((int[]) obj).length) {
                return ((int[]) obj)[i] == 1000;
            }
        }
        throw new IndexOutOfBoundsException(th0.f("", i));
    }

    @Override // x.ii
    public final int length() {
        return ((int[]) this.h).length;
    }

    @Override // x.ii
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.h).length) {
            throw new IndexOutOfBoundsException(th0.f("", i));
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (a(i)) {
                throw new IllegalArgumentException(th0.g("value at ", i, " is not a character but an ECI"));
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    public final String toString() {
        char c;
        switch (this.f) {
            case LinkWire.F_EXIT /* 3 */:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.h).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (a(i)) {
                        sb.append("ECI(");
                        sb.append(c(i));
                        c = ')';
                    } else {
                        if (charAt(i) < 128) {
                            c = '\'';
                            sb.append('\'');
                            sb.append(charAt(i));
                        } else {
                            sb.append((int) charAt(i));
                        }
                    }
                    sb.append(c);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ w2(int i, Serializable serializable, int i2) {
        this.f = i2;
        this.g = i;
        this.h = serializable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w2(Context context) {
        this(context, x2.l(context, 0));
        this.f = 0;
    }

    public w2(Context context, int i) {
        this.f = 0;
        this.h = new s2(new ContextThemeWrapper(context, x2.l(context, i)));
        this.g = i;
    }

    public w2(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.f = 2;
        this.h = bottomSheetBehavior;
        this.g = i;
    }
}
