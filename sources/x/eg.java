package x;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class eg extends p4 {
    public boolean c;
    public boolean d;
    public vm e;

    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9 A[Catch: RuntimeException -> 0x00df, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00df, blocks: (B:79:0x00d3, B:81:0x00d9), top: B:92:0x00d3 }] */
    public final vm h(Context context) {
        int i;
        vm vmVar;
        Animator animatorLoadAnimator;
        int iE;
        int i2;
        if (this.d) {
            return this.e;
        }
        bi0 bi0Var = (bi0) this.a;
        rm rmVar = bi0Var.c;
        boolean z = bi0Var.a == 2;
        pm pmVar = rmVar.M;
        int i3 = pmVar == null ? 0 : pmVar.f;
        if (this.c) {
            if (z) {
                if (pmVar == null) {
                    i = 0;
                } else {
                    i = pmVar.d;
                }
            } else if (pmVar == null) {
                i = 0;
            } else {
                i = pmVar.e;
            }
        } else if (z) {
            if (pmVar == null) {
                i = 0;
            } else {
                i = pmVar.b;
            }
        } else if (pmVar == null) {
            i = 0;
        } else {
            i = pmVar.c;
        }
        rmVar.D(0, 0, 0, 0);
        ViewGroup viewGroup = rmVar.I;
        vm vmVar2 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            rmVar.I.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = rmVar.I;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            if (i == 0 && i3 != 0) {
                if (i3 == 4097) {
                    iE = z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                } else if (i3 != 8194) {
                    if (i3 == 8197) {
                        i2 = z ? android.R.attr.activityCloseEnterAnimation : android.R.attr.activityCloseExitAnimation;
                    } else if (i3 == 4099) {
                        iE = z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                    } else if (i3 != 4100) {
                        iE = -1;
                    } else {
                        i2 = z ? android.R.attr.activityOpenEnterAnimation : android.R.attr.activityOpenExitAnimation;
                    }
                    iE = af0.E(context, i2);
                } else {
                    iE = z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                }
                i = iE;
            }
            if (i != 0) {
                boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i));
                if (zEquals) {
                    try {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
                        if (animationLoadAnimation != null) {
                            vmVar = new vm(animationLoadAnimation);
                            vmVar2 = vmVar;
                        }
                    } catch (Resources.NotFoundException e) {
                        throw e;
                    } catch (RuntimeException unused) {
                        try {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                            if (animatorLoadAnimator != null) {
                                vmVar = new vm(animatorLoadAnimator);
                                vmVar2 = vmVar;
                            }
                        } catch (RuntimeException e2) {
                            if (zEquals) {
                                throw e2;
                            }
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i);
                            if (animationLoadAnimation2 != null) {
                                vmVar2 = new vm(animationLoadAnimation2);
                            }
                        }
                    }
                } else {
                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                    if (animatorLoadAnimator != null) {
                        vmVar = new vm(animatorLoadAnimator);
                        vmVar2 = vmVar;
                    }
                }
            }
        }
        this.e = vmVar2;
        this.d = true;
        return vmVar2;
    }
}
