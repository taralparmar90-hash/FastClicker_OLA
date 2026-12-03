package x;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.fastclicker.R;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ja extends v90 {
    public final Paint a;
    public final List b;

    public ja() {
        Paint paint = new Paint();
        this.a = paint;
        this.b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // x.v90
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float f2;
        int iF;
        float f3;
        float f4;
        int iD;
        Paint paint = this.a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        for (ts tsVar : this.b) {
            tsVar.getClass();
            ThreadLocal threadLocal = hc.a;
            float f5 = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * 0.0f) + (Color.alpha(-65281) * f5)), (int) ((Color.red(-16776961) * 0.0f) + (Color.red(-65281) * f5)), (int) ((Color.green(-16776961) * 0.0f) + (Color.green(-65281) * f5)), (int) ((Color.blue(-16776961) * 0.0f) + (Color.blue(-65281) * f5))));
            int iE = 0;
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).E0()) {
                f = 0.0f;
                tsVar.getClass();
                ka kaVar = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                switch (kaVar.b) {
                    case 0:
                        break;
                    default:
                        iE = kaVar.c.G();
                        break;
                }
                f2 = iE;
                f3 = 0.0f;
                tsVar.getClass();
                ka kaVar2 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                int i = kaVar2.b;
                CarouselLayoutManager carouselLayoutManager = kaVar2.c;
                switch (i) {
                    case 0:
                        iD = carouselLayoutManager.o;
                        break;
                    default:
                        iD = carouselLayoutManager.o - carouselLayoutManager.D();
                        break;
                }
                f4 = iD;
            } else {
                ka kaVar3 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                switch (kaVar3.b) {
                    case 0:
                        iE = kaVar3.c.E();
                        break;
                }
                f = iE;
                f2 = 0.0f;
                tsVar.getClass();
                ka kaVar4 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q;
                int i2 = kaVar4.b;
                CarouselLayoutManager carouselLayoutManager2 = kaVar4.c;
                switch (i2) {
                    case 0:
                        iF = carouselLayoutManager2.n - carouselLayoutManager2.F();
                        break;
                    default:
                        iF = carouselLayoutManager2.n;
                        break;
                }
                f3 = iF;
                f4 = 0.0f;
                tsVar.getClass();
            }
            canvas.drawLine(f, f2, f3, f4, paint);
        }
    }
}
