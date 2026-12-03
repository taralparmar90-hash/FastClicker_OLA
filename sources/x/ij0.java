package x;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import com.fastclicker.link.core.LinkWire;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ij0 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij0(Class cls, String str, int i) {
        super(cls, str);
        this.a = i;
    }

    public final Float a(View view) {
        switch (this.a) {
            case LinkWire.F_DESTROY /* 6 */:
                return Float.valueOf(kq0.a.T(view));
            case 7:
            default:
                WeakHashMap weakHashMap = lp0.a;
                return Float.valueOf(view.getPaddingEnd());
            case 8:
                return Float.valueOf(view.getLayoutParams().width);
            case 9:
                return Float.valueOf(view.getLayoutParams().height);
            case LinkWire.IN_TAP /* 10 */:
                WeakHashMap weakHashMap2 = lp0.a;
                return Float.valueOf(view.getPaddingStart());
        }
    }

    public final void b(View view, PointF pointF) {
        switch (this.a) {
            case LinkWire.F_EXIT /* 3 */:
                kq0.a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                break;
            case LinkWire.F_ERROR /* 4 */:
                kq0.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                break;
            default:
                int iRound = Math.round(pointF.x);
                int iRound2 = Math.round(pointF.y);
                kq0.a(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
                break;
        }
    }

    public final void c(View view, Float f) {
        switch (this.a) {
            case LinkWire.F_DESTROY /* 6 */:
                kq0.a.g1(view, f.floatValue());
                break;
            case 7:
            default:
                WeakHashMap weakHashMap = lp0.a;
                view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
                break;
            case 8:
                view.getLayoutParams().width = f.intValue();
                view.requestLayout();
                break;
            case 9:
                view.getLayoutParams().height = f.intValue();
                view.requestLayout();
                break;
            case LinkWire.IN_TAP /* 10 */:
                int iIntValue = f.intValue();
                int paddingTop = view.getPaddingTop();
                WeakHashMap weakHashMap2 = lp0.a;
                view.setPaddingRelative(iIntValue, paddingTop, view.getPaddingEnd(), view.getPaddingBottom());
                break;
        }
    }

    public final void d(ya yaVar, PointF pointF) {
        switch (this.a) {
            case 1:
                yaVar.getClass();
                yaVar.a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                yaVar.b = iRound;
                int i = yaVar.f + 1;
                yaVar.f = i;
                if (i == yaVar.g) {
                    kq0.a(yaVar.e, yaVar.a, iRound, yaVar.c, yaVar.d);
                    yaVar.f = 0;
                    yaVar.g = 0;
                }
                break;
            default:
                yaVar.getClass();
                yaVar.c = Math.round(pointF.x);
                int iRound2 = Math.round(pointF.y);
                yaVar.d = iRound2;
                int i2 = yaVar.g + 1;
                yaVar.g = i2;
                if (yaVar.f == i2) {
                    kq0.a(yaVar.e, yaVar.a, yaVar.b, yaVar.c, iRound2);
                    yaVar.f = 0;
                    yaVar.g = 0;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Float.valueOf(((kj0) obj).E);
            case 1:
                return null;
            case 2:
                return null;
            case LinkWire.F_EXIT /* 3 */:
                return null;
            case LinkWire.F_ERROR /* 4 */:
                return null;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return null;
            case LinkWire.F_DESTROY /* 6 */:
                return a((View) obj);
            case 7:
                return ((View) obj).getClipBounds();
            case 8:
                return a((View) obj);
            case 9:
                return a((View) obj);
            case LinkWire.IN_TAP /* 10 */:
                return a((View) obj);
            default:
                return a((View) obj);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((kj0) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                d((ya) obj, (PointF) obj2);
                break;
            case 2:
                d((ya) obj, (PointF) obj2);
                break;
            case LinkWire.F_EXIT /* 3 */:
                b((View) obj, (PointF) obj2);
                break;
            case LinkWire.F_ERROR /* 4 */:
                b((View) obj, (PointF) obj2);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                b((View) obj, (PointF) obj2);
                break;
            case LinkWire.F_DESTROY /* 6 */:
                c((View) obj, (Float) obj2);
                break;
            case 7:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            case 8:
                c((View) obj, (Float) obj2);
                break;
            case 9:
                c((View) obj, (Float) obj2);
                break;
            case LinkWire.IN_TAP /* 10 */:
                c((View) obj, (Float) obj2);
                break;
            default:
                c((View) obj, (Float) obj2);
                break;
        }
    }
}
