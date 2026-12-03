package x;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class hh implements View.OnTouchListener {
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ nh g;

    public hh(nh nhVar, ViewGroup viewGroup) {
        this.g = nhVar;
        this.f = viewGroup;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float f;
        boolean z;
        nh nhVar = this.g;
        nhVar.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int i = 1;
        int i2 = 0;
        if (actionMasked == 0) {
            nhVar.k = motionEvent.getRawX();
            nhVar.l = motionEvent.getRawY();
            nhVar.m = nhVar.d.getX();
            nhVar.n = nhVar.d.getY();
            nhVar.j = false;
            nhVar.d.setScaleX(0.94f);
            nhVar.d.setScaleY(0.94f);
            return true;
        }
        ViewGroup viewGroup = this.f;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawX = motionEvent.getRawX() - nhVar.k;
                float rawY = motionEvent.getRawY() - nhVar.l;
                if (!nhVar.j && Math.hypot(rawX, rawY) > nhVar.f(8.0f)) {
                    nhVar.j = true;
                    nhVar.e(viewGroup);
                }
                if (!nhVar.j) {
                    return true;
                }
                nhVar.d.setX(Math.max(0.0f, Math.min(nhVar.m + rawX, viewGroup.getWidth() - nhVar.d.getWidth())));
                nhVar.d.setY(nhVar.d(viewGroup, nhVar.n + rawY));
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        nhVar.d.setScaleX(1.0f);
        nhVar.d.setScaleY(1.0f);
        boolean z2 = nhVar.j;
        Activity activity = nhVar.a;
        if (z2) {
            boolean z3 = (((float) nhVar.d.getWidth()) / 2.0f) + nhVar.d.getX() > ((float) viewGroup.getWidth()) / 2.0f;
            float x2 = nhVar.d.getX();
            float width = z3 ? (viewGroup.getWidth() - nhVar.d.getWidth()) - nhVar.f(8.0f) : nhVar.f(8.0f);
            activity.getSharedPreferences("fc_doctor_bubble", 0).edit().putBoolean("right", z3).putFloat("y", nhVar.d.getY() / Math.max(1, viewGroup.getHeight())).apply();
            nhVar.c.post(new jh(nhVar, SystemClock.uptimeMillis(), x2, width));
            return true;
        }
        if (motionEvent.getActionMasked() != 1) {
            return true;
        }
        if (nhVar.q != null) {
            nhVar.e(viewGroup);
            return true;
        }
        int iF = nhVar.f(248.0f);
        View view2 = new View(activity);
        nhVar.p = view2;
        view2.setBackgroundColor(Color.parseColor("#44000000"));
        nhVar.p.setOnClickListener(new kh(nhVar, viewGroup, i2));
        viewGroup.addView(nhVar.p, new FrameLayout.LayoutParams(-1, -1));
        nhVar.d.bringToFront();
        LinearLayout linearLayout = new LinearLayout(activity);
        nhVar.q = linearLayout;
        linearLayout.setOrientation(1);
        nhVar.q.setPadding(nhVar.f(16.0f), nhVar.f(14.0f), nhVar.f(16.0f), nhVar.f(14.0f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{yn0.Q(activity, "#1A1760", "#FFFFFF"), yn0.Q(activity, "#0B0F29", "#EEF0FF")});
        gradientDrawable.setCornerRadius(nhVar.f(22.0f));
        gradientDrawable.setStroke(nhVar.f(1.5f), Color.parseColor("#885A55FF"));
        nhVar.q.setBackground(gradientDrawable);
        try {
            nhVar.q.setElevation(nhVar.f(14.0f));
        } catch (Throwable unused) {
        }
        boolean z4 = (activity.getResources().getConfiguration().uiMode & 48) == 32;
        int i3 = nh.y;
        TextView textViewI = nhVar.i("DOCTOR", 10.0f, z4 ? i3 : Color.parseColor("#B07A00"), true);
        textViewI.setLetterSpacing(0.2f);
        nhVar.q.addView(textViewI);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, nhVar.f(8.0f), 0, nhVar.f(4.0f));
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        linearLayout3.addView(nhVar.i("Fix automatically", 15.5f, activity.getColor(R.color.colorOnSurface), true));
        TextView textViewI2 = nhVar.i("", 12.0f, activity.getColor(R.color.colorOnSurfaceMuted), false);
        nhVar.r = textViewI2;
        textViewI2.setLineSpacing(0.0f, 1.1f);
        linearLayout3.addView(nhVar.r);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        FrameLayout frameLayout = new FrameLayout(activity);
        View view3 = new View(activity);
        nhVar.s = view3;
        frameLayout.addView(view3, new FrameLayout.LayoutParams(nhVar.f(50.0f), nhVar.f(28.0f)));
        nhVar.t = new View(activity);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-1);
        nhVar.t.setBackground(gradientDrawable2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(nhVar.f(22.0f), nhVar.f(22.0f));
        layoutParams.topMargin = nhVar.f(3.0f);
        frameLayout.addView(nhVar.t, layoutParams);
        TextView textViewI3 = nhVar.i("", 9.5f, -1, true);
        nhVar.u = textViewI3;
        textViewI3.setGravity(17);
        frameLayout.addView(nhVar.u, new FrameLayout.LayoutParams(nhVar.f(26.0f), nhVar.f(28.0f)));
        linearLayout2.addView(frameLayout, new LinearLayout.LayoutParams(nhVar.f(50.0f), nhVar.f(28.0f)));
        nhVar.q.addView(linearLayout2);
        frameLayout.setOnClickListener(new lh(0, nhVar));
        TextView textViewI4 = nhVar.i("Open Doctor", 13.5f, Color.parseColor("#1A1300"), true);
        textViewI4.setGravity(17);
        textViewI4.setPadding(nhVar.f(12.0f), nhVar.f(11.0f), nhVar.f(12.0f), nhVar.f(11.0f));
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{i3, Color.parseColor("#FFD978")});
        gradientDrawable3.setCornerRadius(nhVar.f(16.0f));
        textViewI4.setBackground(gradientDrawable3);
        textViewI4.setOnClickListener(new kh(nhVar, viewGroup, i));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = nhVar.f(10.0f);
        nhVar.q.addView(textViewI4, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iF, -2);
        if ((nhVar.d.getWidth() / 2.0f) + nhVar.d.getX() > viewGroup.getWidth() / 2.0f) {
            z = true;
            f = 8.0f;
        } else {
            f = 8.0f;
            z = false;
        }
        layoutParams3.leftMargin = Math.max(nhVar.f(f), Math.round(z ? (nhVar.d.getX() - iF) - nhVar.f(10.0f) : nhVar.d.getX() + nhVar.d.getWidth() + nhVar.f(10.0f)));
        layoutParams3.topMargin = Math.max(nhVar.f(70.0f), Math.round(nhVar.d.getY() - nhVar.f(20.0f)));
        viewGroup.addView(nhVar.q, layoutParams3);
        nhVar.h();
        return true;
    }
}
