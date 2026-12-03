package x;

import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class pi extends vs {
    public volatile jj h;
    public volatile aj0 i;

    public final void G() {
        try {
            ((ui) this.g).f.a(new oi(this));
        } catch (Throwable th) {
            ((ui) this.g).d(th);
        }
    }

    public final CharSequence H(CharSequence charSequence, int i, int i2, boolean z) {
        tn0 tn0Var;
        tm0[] tm0VarArr;
        jj jjVar = this.h;
        jjVar.getClass();
        boolean z2 = charSequence instanceof xh0;
        if (z2) {
            ((xh0) charSequence).a();
        }
        if (z2) {
            tn0Var = new tn0((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    tn0Var = new tn0((Spannable) charSequence);
                } else if (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, tm0.class) > i2) {
                    tn0Var = null;
                } else {
                    tn0Var = new tn0();
                    tn0Var.f = false;
                    tn0Var.g = new SpannableString(charSequence);
                }
            } finally {
                if (z2) {
                    ((xh0) charSequence).b();
                }
            }
        }
        if (tn0Var != null && (tm0VarArr = (tm0[]) tn0Var.g.getSpans(i, i2, tm0.class)) != null && tm0VarArr.length > 0) {
            for (tm0 tm0Var : tm0VarArr) {
                int spanStart = tn0Var.g.getSpanStart(tm0Var);
                int spanEnd = tn0Var.g.getSpanEnd(tm0Var);
                if (spanStart != i2) {
                    tn0Var.removeSpan(tm0Var);
                }
                i = Math.min(spanStart, i);
                i2 = Math.max(spanEnd, i2);
            }
        }
        int i3 = i;
        if (i3 != i2 && i3 < charSequence.length()) {
            tn0 tn0Var2 = (tn0) jjVar.c(charSequence, i3, i2, Integer.MAX_VALUE, z, new gj(tn0Var, jjVar.a));
            if (tn0Var2 != null) {
                return tn0Var2.g;
            }
            if (!z2) {
                return charSequence;
            }
        } else if (!z2) {
            return charSequence;
        }
        return charSequence;
    }

    public final void I(EditorInfo editorInfo) {
        Bundle bundle = editorInfo.extras;
        zy zyVar = (zy) this.i.a;
        int iA = zyVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) zyVar.d).getInt(iA + zyVar.a) : 0);
        Bundle bundle2 = editorInfo.extras;
        ((ui) this.g).getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
