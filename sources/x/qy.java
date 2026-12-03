package x;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public final class qy extends bi {
    public final int r;
    public final int s;
    public ey t;
    public fy u;

    public qy(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.r = 21;
            this.s = 22;
        } else {
            this.r = 22;
            this.s = 21;
        }
    }

    @Override // x.bi, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        xx xxVar;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.t != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                xxVar = (xx) headerViewListAdapter.getWrappedAdapter();
            } else {
                xxVar = (xx) adapter;
                headersCount = 0;
            }
            fy fyVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= xxVar.getCount()) ? null : xxVar.getItem(i);
            fy fyVar = this.u;
            if (fyVar != fyVarB) {
                ay ayVar = xxVar.a;
                if (fyVar != null) {
                    this.t.o(ayVar, fyVar);
                }
                this.u = fyVarB;
                if (fyVarB != null) {
                    this.t.d(ayVar, fyVarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.r) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.s) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        if (adapter instanceof HeaderViewListAdapter) {
            adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
        }
        ((xx) adapter).a.c(false);
        return true;
    }

    public void setHoverListener(ey eyVar) {
        this.t = eyVar;
    }

    @Override // x.bi, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
