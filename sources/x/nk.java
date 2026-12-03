package x;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.fastclicker.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class nk extends tl0 {
    public static final String[] H = {"android:visibility:visibility", "android:visibility:parent"};
    public int G;

    public nk(int i) {
        this.G = 3;
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.G = i;
    }

    public static void L(cm0 cm0Var) {
        int visibility = cm0Var.b.getVisibility();
        HashMap map = cm0Var.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = cm0Var.b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    public static float N(cm0 cm0Var, float f) {
        Float f2;
        return (cm0Var == null || (f2 = (Float) cm0Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r9 == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r0.e == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        if (r0.c == 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static x.ar0 O(x.cm0 r8, x.cm0 r9) {
        /*
            x.ar0 r0 = new x.ar0
            r0.<init>()
            r1 = 0
            r0.a = r1
            r0.b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.e = r6
            goto L33
        L2f:
            r0.c = r3
            r0.e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L4f:
            r0.f = r2
            goto L55
        L52:
            r0.d = r3
            goto L4f
        L55:
            r2 = 1
            if (r8 == 0) goto L7f
            if (r9 == 0) goto L7f
            int r8 = r0.c
            int r9 = r0.d
            if (r8 != r9) goto L67
            android.view.ViewGroup r3 = r0.e
            android.view.ViewGroup r4 = r0.f
            if (r3 != r4) goto L67
            goto L8d
        L67:
            if (r8 == r9) goto L75
            if (r8 != 0) goto L70
        L6b:
            r0.b = r1
        L6d:
            r0.a = r2
            goto L8d
        L70:
            if (r9 != 0) goto L8d
        L72:
            r0.b = r2
            goto L6d
        L75:
            android.view.ViewGroup r8 = r0.f
            if (r8 != 0) goto L7a
            goto L6b
        L7a:
            android.view.ViewGroup r8 = r0.e
            if (r8 != 0) goto L8d
            goto L72
        L7f:
            if (r8 != 0) goto L86
            int r8 = r0.d
            if (r8 != 0) goto L86
            goto L72
        L86:
            if (r9 != 0) goto L8d
            int r8 = r0.c
            if (r8 != 0) goto L8d
            goto L6b
        L8d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x.nk.O(x.cm0, x.cm0):x.ar0");
    }

    public final ObjectAnimator M(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        kq0.a.g1(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, kq0.b, f2);
        mk mkVar = new mk(view);
        objectAnimatorOfFloat.addListener(mkVar);
        p().a(mkVar);
        return objectAnimatorOfFloat;
    }

    @Override // x.tl0
    public final void e(cm0 cm0Var) {
        L(cm0Var);
    }

    @Override // x.tl0
    public final void h(cm0 cm0Var) {
        L(cm0Var);
        View view = cm0Var.b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = Float.valueOf(view.getVisibility() == 0 ? kq0.a.T(view) : 0.0f);
        }
        cm0Var.a.put("android:fade:transitionAlpha", fValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0163 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f7  */
    @Override // x.tl0
    public final Animator l(ViewGroup viewGroup, cm0 cm0Var, cm0 cm0Var2) {
        boolean z;
        View view;
        int i;
        View view2;
        View view3;
        int id;
        ImageView imageView;
        boolean z2;
        boolean zIsAttachedToWindow;
        ViewGroup viewGroup2;
        int i2;
        int iRound;
        Bitmap bitmapCreateBitmap;
        ObjectAnimator objectAnimatorM;
        ar0 ar0VarO = O(cm0Var, cm0Var2);
        if (ar0VarO.a && (ar0VarO.e != null || ar0VarO.f != null)) {
            boolean z3 = false;
            if (ar0VarO.b) {
                if ((this.G & 1) != 1 || cm0Var2 == null) {
                    objectAnimatorM = null;
                } else {
                    View view4 = cm0Var2.b;
                    if (cm0Var == null) {
                        View view5 = (View) view4.getParent();
                        if (O(o(view5, false), s(view5, false)).a) {
                            objectAnimatorM = null;
                        }
                    }
                    kq0.a.getClass();
                    objectAnimatorM = M(view4, N(cm0Var, 0.0f), 1.0f);
                }
                return objectAnimatorM;
            }
            int i3 = ar0VarO.d;
            if ((this.G & 2) == 2 && cm0Var != null) {
                View view6 = cm0Var2 != null ? cm0Var2.b : null;
                View view7 = cm0Var.b;
                View view8 = (View) view7.getTag(R.id.save_overlay_view);
                if (view8 != null) {
                    i = i3;
                    z3 = true;
                    view2 = null;
                } else {
                    if (view6 == null || view6.getParent() == null) {
                        if (view6 != null) {
                            z = false;
                        }
                        view = null;
                        if (!z) {
                            i = i3;
                            view = view;
                            view8 = view6;
                            view2 = view;
                            z3 = false;
                        } else if (view7.getParent() == null) {
                            i = i3;
                            view2 = view;
                            view8 = view7;
                        } else {
                            if (view7.getParent() instanceof View) {
                                view3 = (View) view7.getParent();
                                if (O(s(view3, true), o(view3, true)).a) {
                                    i = i3;
                                    view = view;
                                    id = view3.getId();
                                    if (view3.getParent() == null && id != -1) {
                                        viewGroup.findViewById(id);
                                    }
                                } else {
                                    boolean z4 = bm0.a;
                                    Matrix matrix = new Matrix();
                                    matrix.setTranslate(-view3.getScrollX(), -view3.getScrollY());
                                    tq0 tq0Var = kq0.a;
                                    tq0Var.w1(view7, matrix);
                                    tq0Var.x1(viewGroup, matrix);
                                    RectF rectF = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                    matrix.mapRect(rectF);
                                    int iRound2 = Math.round(rectF.left);
                                    int iRound3 = Math.round(rectF.top);
                                    int iRound4 = Math.round(rectF.right);
                                    int iRound5 = Math.round(rectF.bottom);
                                    imageView = new ImageView(view7.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    z2 = !view7.isAttachedToWindow();
                                    zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                    if (z2) {
                                        if (zIsAttachedToWindow) {
                                            ViewGroup viewGroup3 = (ViewGroup) view7.getParent();
                                            int iIndexOfChild = viewGroup3.indexOfChild(view7);
                                            viewGroup.getOverlay().add(view7);
                                            viewGroup2 = viewGroup3;
                                            i2 = iIndexOfChild;
                                        } else {
                                            i = i3;
                                            view = view;
                                            bitmapCreateBitmap = null;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view8 = imageView;
                                    } else {
                                        viewGroup2 = null;
                                        i2 = 0;
                                    }
                                    i = i3;
                                    iRound = Math.round(rectF.width());
                                    int iRound6 = Math.round(rectF.height());
                                    if (iRound > 0 || iRound6 <= 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                        int iRound7 = Math.round(iRound * fMin);
                                        int iRound8 = Math.round(iRound6 * fMin);
                                        matrix.postTranslate(-rectF.left, -rectF.top);
                                        matrix.postScale(fMin, fMin);
                                        if (bm0.a) {
                                            Picture picture = new Picture();
                                            Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                            canvasBeginRecording.concat(matrix);
                                            view7.draw(canvasBeginRecording);
                                            picture.endRecording();
                                            bitmapCreateBitmap = am0.a(picture);
                                        } else {
                                            bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                                            canvas.concat(matrix);
                                            view7.draw(canvas);
                                        }
                                    }
                                    if (z2) {
                                        viewGroup.getOverlay().remove(view7);
                                        viewGroup2.addView(view7, i2);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                    imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                    view8 = imageView;
                                }
                                view2 = view;
                                z3 = false;
                            } else {
                                i = i3;
                                view = view;
                            }
                            view8 = view6;
                            view2 = view;
                            z3 = false;
                        }
                    } else {
                        if (i3 == 4 || view7 == view6) {
                            view = view6;
                            z = false;
                            view6 = null;
                        }
                        if (!z) {
                            i = i3;
                            view = view;
                            view8 = view6;
                            view2 = view;
                            z3 = false;
                        } else if (view7.getParent() == null) {
                            i = i3;
                            view2 = view;
                            view8 = view7;
                        } else {
                            if (view7.getParent() instanceof View) {
                                view3 = (View) view7.getParent();
                                if (O(s(view3, true), o(view3, true)).a) {
                                    boolean z5 = bm0.a;
                                    Matrix matrix2 = new Matrix();
                                    matrix2.setTranslate(-view3.getScrollX(), -view3.getScrollY());
                                    tq0 tq0Var2 = kq0.a;
                                    tq0Var2.w1(view7, matrix2);
                                    tq0Var2.x1(viewGroup, matrix2);
                                    RectF rectF2 = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                    matrix2.mapRect(rectF2);
                                    int iRound9 = Math.round(rectF2.left);
                                    int iRound10 = Math.round(rectF2.top);
                                    int iRound11 = Math.round(rectF2.right);
                                    int iRound12 = Math.round(rectF2.bottom);
                                    imageView = new ImageView(view7.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    z2 = !view7.isAttachedToWindow();
                                    zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                    if (z2) {
                                        if (zIsAttachedToWindow) {
                                            i = i3;
                                            view = view;
                                            bitmapCreateBitmap = null;
                                        } else {
                                            ViewGroup viewGroup4 = (ViewGroup) view7.getParent();
                                            int iIndexOfChild2 = viewGroup4.indexOfChild(view7);
                                            viewGroup.getOverlay().add(view7);
                                            viewGroup2 = viewGroup4;
                                            i2 = iIndexOfChild2;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                        imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                        view8 = imageView;
                                    } else {
                                        viewGroup2 = null;
                                        i2 = 0;
                                    }
                                    i = i3;
                                    iRound = Math.round(rectF2.width());
                                    int iRound13 = Math.round(rectF2.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (z2) {
                                        viewGroup.getOverlay().remove(view7);
                                        viewGroup2.addView(view7, i2);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                    imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                    view8 = imageView;
                                } else {
                                    i = i3;
                                    view = view;
                                    id = view3.getId();
                                    if (view3.getParent() == null) {
                                        viewGroup.findViewById(id);
                                    }
                                }
                                view2 = view;
                                z3 = false;
                            } else {
                                i = i3;
                                view = view;
                            }
                            view8 = view6;
                            view2 = view;
                            z3 = false;
                        }
                    }
                    z = true;
                    view6 = null;
                    view = null;
                    if (!z) {
                        i = i3;
                        view = view;
                        view8 = view6;
                        view2 = view;
                        z3 = false;
                    } else if (view7.getParent() == null) {
                        i = i3;
                        view2 = view;
                        view8 = view7;
                    } else {
                        if (view7.getParent() instanceof View) {
                            view3 = (View) view7.getParent();
                            if (O(s(view3, true), o(view3, true)).a) {
                                boolean z6 = bm0.a;
                                Matrix matrix3 = new Matrix();
                                matrix3.setTranslate(-view3.getScrollX(), -view3.getScrollY());
                                tq0 tq0Var3 = kq0.a;
                                tq0Var3.w1(view7, matrix3);
                                tq0Var3.x1(viewGroup, matrix3);
                                RectF rectF3 = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                matrix3.mapRect(rectF3);
                                int iRound14 = Math.round(rectF3.left);
                                int iRound15 = Math.round(rectF3.top);
                                int iRound16 = Math.round(rectF3.right);
                                int iRound17 = Math.round(rectF3.bottom);
                                imageView = new ImageView(view7.getContext());
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                z2 = !view7.isAttachedToWindow();
                                zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                if (z2) {
                                    if (zIsAttachedToWindow) {
                                        i = i3;
                                        view = view;
                                        bitmapCreateBitmap = null;
                                    } else {
                                        ViewGroup viewGroup5 = (ViewGroup) view7.getParent();
                                        int iIndexOfChild3 = viewGroup5.indexOfChild(view7);
                                        viewGroup.getOverlay().add(view7);
                                        viewGroup2 = viewGroup5;
                                        i2 = iIndexOfChild3;
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                    imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                    view8 = imageView;
                                } else {
                                    viewGroup2 = null;
                                    i2 = 0;
                                }
                                i = i3;
                                iRound = Math.round(rectF3.width());
                                int iRound18 = Math.round(rectF3.height());
                                if (iRound > 0) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    bitmapCreateBitmap = null;
                                }
                                if (z2) {
                                    viewGroup.getOverlay().remove(view7);
                                    viewGroup2.addView(view7, i2);
                                }
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                view8 = imageView;
                            } else {
                                i = i3;
                                view = view;
                                id = view3.getId();
                                if (view3.getParent() == null) {
                                    viewGroup.findViewById(id);
                                }
                            }
                            view2 = view;
                            z3 = false;
                        } else {
                            i = i3;
                            view = view;
                        }
                        view8 = view6;
                        view2 = view;
                        z3 = false;
                    }
                }
                if (view8 != null) {
                    if (!z3) {
                        int[] iArr = (int[]) cm0Var.a.get("android:visibility:screenLocation");
                        int i4 = iArr[0];
                        int i5 = iArr[1];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view8.offsetLeftAndRight((i4 - iArr2[0]) - view8.getLeft());
                        view8.offsetTopAndBottom((i5 - iArr2[1]) - view8.getTop());
                        viewGroup.getOverlay().add(view8);
                    }
                    tq0 tq0Var4 = kq0.a;
                    tq0Var4.getClass();
                    ObjectAnimator objectAnimatorM2 = M(view8, N(cm0Var, 1.0f), 0.0f);
                    if (objectAnimatorM2 == null) {
                        tq0Var4.g1(view8, N(cm0Var2, 1.0f));
                    }
                    if (z3) {
                        return objectAnimatorM2;
                    }
                    if (objectAnimatorM2 == null) {
                        viewGroup.getOverlay().remove(view8);
                        return objectAnimatorM2;
                    }
                    view7.setTag(R.id.save_overlay_view, view8);
                    zq0 zq0Var = new zq0(this, viewGroup, view8, view7);
                    objectAnimatorM2.addListener(zq0Var);
                    objectAnimatorM2.addPauseListener(zq0Var);
                    p().a(zq0Var);
                    return objectAnimatorM2;
                }
                if (view2 != null) {
                    int visibility = view2.getVisibility();
                    kq0.b(view2, 0);
                    tq0 tq0Var5 = kq0.a;
                    tq0Var5.getClass();
                    ObjectAnimator objectAnimatorM3 = M(view2, N(cm0Var, 1.0f), 0.0f);
                    if (objectAnimatorM3 == null) {
                        tq0Var5.g1(view2, N(cm0Var2, 1.0f));
                    }
                    if (objectAnimatorM3 != null) {
                        yq0 yq0Var = new yq0(view2, i);
                        objectAnimatorM3.addListener(yq0Var);
                        p().a(yq0Var);
                    } else {
                        kq0.b(view2, visibility);
                    }
                    return objectAnimatorM3;
                }
            }
        }
        return null;
    }

    @Override // x.tl0
    public final /* bridge */ /* synthetic */ String[] r() {
        return H;
    }

    @Override // x.tl0
    public final boolean u(cm0 cm0Var, cm0 cm0Var2) {
        if (cm0Var == null && cm0Var2 == null) {
            return false;
        }
        if (cm0Var != null && cm0Var2 != null && cm0Var2.a.containsKey("android:visibility:visibility") != cm0Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        ar0 ar0VarO = O(cm0Var, cm0Var2);
        if (ar0VarO.a) {
            return ar0VarO.c == 0 || ar0VarO.d == 0;
        }
        return false;
    }
}
