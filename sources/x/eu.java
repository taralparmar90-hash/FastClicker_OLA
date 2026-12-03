package x;

/* JADX INFO: loaded from: classes.dex */
public final class eu implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ lu g;

    public /* synthetic */ eu(lu luVar, int i) {
        this.f = i;
        this.g = luVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        lu luVar = this.g;
        switch (i) {
            case 1:
                bi biVar = luVar.h;
                if (biVar != null) {
                    biVar.setListSelectionHidden(true);
                    biVar.requestLayout();
                }
                break;
            default:
                bi biVar2 = luVar.h;
                if (biVar2 != null && biVar2.isAttachedToWindow() && luVar.h.getCount() > luVar.h.getChildCount() && luVar.h.getChildCount() <= luVar.r) {
                    luVar.E.setInputMethodMode(2);
                    luVar.g();
                    break;
                }
                break;
        }
    }
}
