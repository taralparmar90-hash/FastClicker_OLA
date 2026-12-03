package x;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lg0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Activity g;
    public final /* synthetic */ ImageView h;
    public final /* synthetic */ Bitmap i;

    public /* synthetic */ lg0(Activity activity, ImageView imageView, Bitmap bitmap, int i) {
        this.f = i;
        this.g = activity;
        this.h = imageView;
        this.i = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Bitmap bitmap = this.i;
        ImageView imageView = this.h;
        Activity activity = this.g;
        switch (i) {
            case 0:
                AlertDialog alertDialog = og0.c;
                if (alertDialog != null && alertDialog.isShowing() && og0.c.getOwnerActivity() == activity && og0.c.getWindow() != null && og0.c.getWindow().getDecorView().findViewWithTag("fc_popup_poster") == imageView) {
                    og0.c.getWindow().setLayout(Math.min((int) (activity.getResources().getDisplayMetrics().widthPixels * 0.94f), og0.c(activity, 2) + ((int) (activity.getResources().getDisplayMetrics().heightPixels * 0.86f * (bitmap.getWidth() / Math.max(1, bitmap.getHeight()))))), -2);
                    break;
                }
                break;
            default:
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    imageView.setImageBitmap(bitmap);
                    if ("fc_popup_poster".equals(imageView.getTag())) {
                        imageView.post(new lg0(activity, imageView, bitmap, 0));
                        break;
                    }
                }
                break;
        }
    }
}
