package x;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class zh extends vh {
    public boolean g;

    @Override // x.vh, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.g) {
            super.draw(canvas);
        }
    }

    @Override // x.vh, android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        if (this.g) {
            super.setHotspot(f, f2);
        }
    }

    @Override // x.vh, android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i, int i2, int i3, int i4) {
        if (this.g) {
            super.setHotspotBounds(i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (this.g) {
            return this.f.setState(iArr);
        }
        return false;
    }

    @Override // x.vh, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        if (this.g) {
            return super.setVisible(z, z2);
        }
        return false;
    }
}
