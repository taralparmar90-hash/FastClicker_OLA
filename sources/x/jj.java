package x;

import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.KeyEvent;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class jj {
    public final li a;
    public final aj0 b;
    public final ri c;

    public jj(aj0 aj0Var, li liVar, qf qfVar, Set set) {
        this.a = liVar;
        this.b = aj0Var;
        this.c = qfVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            c(str, 0, str.length(), 1, true, new vs(20, str));
        }
    }

    public static boolean a(Editable editable, KeyEvent keyEvent, boolean z) {
        tm0[] tm0VarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (tm0VarArr = (tm0[]) editable.getSpans(selectionStart, selectionEnd, tm0.class)) != null && tm0VarArr.length > 0) {
            for (tm0 tm0Var : tm0VarArr) {
                int spanStart = editable.getSpanStart(tm0Var);
                int spanEnd = editable.getSpanEnd(tm0Var);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(CharSequence charSequence, int i, int i2, sm0 sm0Var) {
        if ((sm0Var.c & 3) == 0) {
            ri riVar = this.c;
            yy yyVarC = sm0Var.c();
            int iA = yyVarC.a(8);
            if (iA != 0) {
                ((ByteBuffer) yyVarC.d).getShort(iA + yyVarC.a);
            }
            qf qfVar = (qf) riVar;
            qfVar.getClass();
            ThreadLocal threadLocal = qf.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = qfVar.a;
            String string = sb.toString();
            int i3 = t30.a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i4 = sm0Var.c & 4;
            sm0Var.c = zHasGlyph ? i4 | 2 : i4 | 1;
        }
        return (sm0Var.c & 3) == 2;
    }

    public final Object c(CharSequence charSequence, int i, int i2, int i3, boolean z, hj hjVar) {
        char c;
        az azVar = null;
        ij ijVar = new ij((az) this.b.c, false, null);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i4 = 0;
        boolean zR = true;
        int iCharCount = i;
        int i5 = iCharCount;
        while (iCharCount < i2 && i4 < i3 && zR) {
            SparseArray sparseArray = ijVar.c.a;
            az azVar2 = sparseArray == null ? azVar : (az) sparseArray.get(iCodePointAt);
            if (ijVar.a == 2) {
                if (azVar2 != null) {
                    ijVar.c = azVar2;
                    ijVar.f++;
                } else {
                    if (iCodePointAt != 65038) {
                        if (iCodePointAt != 65039) {
                            az azVar3 = ijVar.c;
                            if (azVar3.b != null) {
                                if (ijVar.f == 1) {
                                    if (ijVar.b()) {
                                        azVar3 = ijVar.c;
                                    }
                                }
                                ijVar.d = azVar3;
                                ijVar.a();
                                c = 3;
                            }
                        }
                    }
                    ijVar.a();
                    c = 1;
                }
                c = 2;
            } else if (azVar2 == null) {
                ijVar.a();
                c = 1;
            } else {
                ijVar.a = 2;
                ijVar.c = azVar2;
                ijVar.f = 1;
                c = 2;
            }
            ijVar.e = iCodePointAt;
            if (c != 1) {
                if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !b(charSequence, i5, iCharCount, ijVar.d.b)) {
                        zR = hjVar.r(charSequence, i5, iCharCount, ijVar.d.b);
                        i4++;
                    }
                }
                azVar = null;
            } else {
                iCharCount = Character.charCount(Character.codePointAt(charSequence, i5)) + i5;
                if (iCharCount < i2) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                }
            }
            i5 = iCharCount;
            azVar = null;
        }
        if (ijVar.a == 2 && ijVar.c.b != null && ((ijVar.f > 1 || ijVar.b()) && i4 < i3 && zR && (z || !b(charSequence, i5, iCharCount, ijVar.c.b)))) {
            hjVar.r(charSequence, i5, iCharCount, ijVar.c.b);
        }
        return hjVar.a();
    }
}
