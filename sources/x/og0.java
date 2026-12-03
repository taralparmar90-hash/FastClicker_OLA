package x;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class og0 {
    public static AlertDialog c;
    public static final ng0 a = new ng0(8192);
    public static final ExecutorService b = Executors.newSingleThreadExecutor();
    public static String d = "";

    public static JSONArray a(SharedPreferences sharedPreferences, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("serverAdsJson", "{}"));
            if (!jSONObject.optBoolean("enabled", true)) {
                return jSONArray;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            for (int i = 0; jSONArrayOptJSONArray != null && i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("active", true) && str.equals(jSONObjectOptJSONObject.optString("placement", "home"))) {
                    jSONArray.put(jSONObjectOptJSONObject);
                }
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    public static LinearLayout b(Activity activity, JSONObject jSONObject, boolean z) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(c(activity, 8), c(activity, 8), c(activity, 8), c(activity, 8));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-132097, -1120513});
        gradientDrawable.setCornerRadius(c(activity, 18));
        gradientDrawable.setStroke(c(activity, 2), -4545941);
        linearLayout.setBackground(gradientDrawable);
        if (z) {
            linearLayout.setPadding(0, 0, 0, 0);
            linearLayout.setBackgroundColor(0);
            linearLayout.setOnClickListener(new jg0(1));
        }
        if (jSONObject == null) {
            return linearLayout;
        }
        String strOptString = jSONObject.optString("imageUrl", "");
        if (strOptString.startsWith("https://")) {
            ImageView imageView = new ImageView(activity);
            imageView.setAdjustViewBounds(true);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (z) {
                imageView.setTag("fc_popup_poster");
            }
            imageView.setMaxHeight(Math.max(c(activity, 80), (int) (activity.getResources().getDisplayMetrics().heightPixels * 0.86f)));
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-1, -2));
            Bitmap bitmap = (Bitmap) a.get(strOptString);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                if ("fc_popup_poster".equals(imageView.getTag())) {
                    imageView.post(new lg0(activity, imageView, bitmap, 0));
                }
            } else {
                b.execute(new vi(strOptString, activity, imageView, 7));
            }
        }
        if (!z) {
            String strOptString2 = jSONObject.optString("title", "");
            if (!strOptString2.isEmpty()) {
                linearLayout.addView(g(activity, strOptString2, 20));
            }
            String strOptString3 = jSONObject.optString("body", "");
            if (!strOptString3.isEmpty()) {
                linearLayout.addView(g(activity, strOptString3, 15));
            }
        }
        String strOptString4 = jSONObject.optString("linkUrl", "");
        if (!z && strOptString4.startsWith("https://")) {
            TextView textViewG = g(activity, jSONObject.optString("cta", "Open"), 15);
            textViewG.setTypeface(Typeface.DEFAULT, 1);
            textViewG.setTextColor(-1);
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-10139945, -7709209});
            gradientDrawable2.setCornerRadius(c(activity, 14));
            textViewG.setBackground(gradientDrawable2);
            textViewG.setPadding(c(activity, 16), c(activity, 12), c(activity, 16), c(activity, 12));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = c(activity, 10);
            linearLayout.addView(textViewG, layoutParams);
            textViewG.setOnClickListener(new kv(2, activity, strOptString4));
        }
        return linearLayout;
    }

    public static int c(Activity activity, int i) {
        return Math.round(i * activity.getResources().getDisplayMetrics().density);
    }

    public static boolean d(SharedPreferences sharedPreferences) {
        return sharedPreferences != null && a(sharedPreferences, "popup").length() > 0;
    }

    public static void e(Activity activity, SharedPreferences sharedPreferences, View view, String str) {
        if (activity == null || sharedPreferences == null || !(view instanceof ScrollView)) {
            return;
        }
        ScrollView scrollView = (ScrollView) view;
        if (scrollView.getChildCount() == 0 || !(scrollView.getChildAt(0) instanceof LinearLayout)) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) scrollView.getChildAt(0);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewWithTag("fc_server_ads_host");
        if (linearLayout2 == null) {
            linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(1);
            linearLayout2.setTag("fc_server_ads_host");
            linearLayout.addView(linearLayout2, 0, new LinearLayout.LayoutParams(-1, -2));
        }
        linearLayout2.removeAllViews();
        JSONArray jSONArrayA = a(sharedPreferences, str);
        linearLayout2.setVisibility(jSONArrayA.length() == 0 ? 8 : 0);
        for (int i = 0; i < jSONArrayA.length(); i++) {
            linearLayout2.addView(b(activity, jSONArrayA.optJSONObject(i), false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Serializable, java.lang.Object, java.lang.Runnable[]] */
    public static void f(Activity activity, SharedPreferences sharedPreferences) {
        String strOptString;
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || sharedPreferences == null) {
            return;
        }
        JSONArray jSONArrayA = a(sharedPreferences, "popup");
        if (jSONArrayA.length() == 0) {
            return;
        }
        try {
            strOptString = new JSONObject(sharedPreferences.getString("serverAdsJson", "{}")).optString("revision", "");
        } catch (JSONException unused) {
            strOptString = "";
        }
        String str = strOptString + ":" + jSONArrayA.toString();
        if (str.equals(d)) {
            return;
        }
        AlertDialog alertDialog = c;
        if (alertDialog != null && alertDialog.isShowing()) {
            c.dismiss();
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setPadding(c(activity, 1), c(activity, 1), c(activity, 1), c(activity, 1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-519);
        gradientDrawable.setCornerRadius(c(activity, 22));
        gradientDrawable.setStroke(c(activity, 1), -2570345);
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setClipToOutline(true);
        View frameLayout2 = new FrameLayout(activity);
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setGravity(17);
        linearLayout.setPadding(c(activity, 7), c(activity, 3), c(activity, 7), c(activity, 3));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1727131624);
        gradientDrawable2.setCornerRadius(c(activity, 20));
        linearLayout.setBackground(gradientDrawable2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams.bottomMargin = c(activity, 14);
        frameLayout.addView(linearLayout, layoutParams);
        linearLayout.setVisibility(jSONArrayA.length() > 1 ? 0 : 8);
        TextView textViewG = g(activity, "×", 26);
        textViewG.setTextColor(-11057807);
        textViewG.setPadding(0, 0, 0, 0);
        textViewG.setGravity(17);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(-988171);
        gradientDrawable3.setCornerRadius(c(activity, 20));
        textViewG.setBackground(gradientDrawable3);
        textViewG.setContentDescription("Close poster");
        textViewG.setTextColor(-1);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(-1290069212);
        gradientDrawable4.setCornerRadius(c(activity, 22));
        textViewG.setBackground(gradientDrawable4);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(c(activity, 44), c(activity, 44), 8388661);
        layoutParams2.topMargin = c(activity, 10);
        layoutParams2.rightMargin = c(activity, 10);
        frameLayout.addView(textViewG, layoutParams2);
        final Handler handler = new Handler(Looper.getMainLooper());
        final int[] iArr = {0};
        final ?? r2 = new Runnable[1];
        final hg0 hg0Var = new hg0(frameLayout2, activity, jSONArrayA, iArr, handler, r2, linearLayout, 0);
        frameLayout2.setTag(hg0Var);
        r2[0] = new ov(activity, iArr, jSONArrayA, hg0Var, handler, (Object) r2, 4);
        int i = 0;
        while (i < jSONArrayA.length()) {
            FrameLayout frameLayout3 = new FrameLayout(activity);
            StringBuilder sb = new StringBuilder("Poster ");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(jSONArrayA.length());
            frameLayout3.setContentDescription(sb.toString());
            frameLayout3.addView(new View(activity), new FrameLayout.LayoutParams(c(activity, 6), c(activity, 6), 17));
            linearLayout.addView(frameLayout3, new LinearLayout.LayoutParams(c(activity, 12), c(activity, 30)));
            final int i3 = i;
            frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: x.ig0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Runnable[] runnableArr = r2;
                    Runnable runnable = runnableArr[0];
                    Handler handler2 = handler;
                    handler2.removeCallbacks(runnable);
                    iArr[0] = i3;
                    hg0Var.run();
                    handler2.postDelayed(runnableArr[0], 5000L);
                }
            });
            i = i2;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setView(frameLayout).create();
        c = alertDialogCreate;
        alertDialogCreate.setOwnerActivity(activity);
        c.setCancelable(true);
        c.setCanceledOnTouchOutside(true);
        textViewG.setOnClickListener(new jg0(0));
        c.setOnDismissListener(new ow(1, handler));
        hg0Var.run();
        c.show();
        d = str;
        for (int i4 = 1; i4 < jSONArrayA.length(); i4++) {
            String strOptString2 = jSONArrayA.optJSONObject(i4).optString("imageUrl", "");
            if (strOptString2.startsWith("https://")) {
                ImageView imageView = new ImageView(activity);
                Bitmap bitmap = (Bitmap) a.get(strOptString2);
                if (bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                    if ("fc_popup_poster".equals(imageView.getTag())) {
                        imageView.post(new lg0(activity, imageView, bitmap, 0));
                    }
                } else {
                    b.execute(new vi(strOptString2, activity, imageView, 7));
                }
            }
        }
        if (c.getWindow() != null) {
            c.getWindow().setBackgroundDrawableResource(R.color.transparent);
            c.getWindow().setDimAmount(0.65f);
            c.getWindow().setLayout((int) (activity.getResources().getDisplayMetrics().widthPixels * 0.94f), -2);
        }
        if (jSONArrayA.length() > 1) {
            handler.postDelayed(r2[0], 5000L);
        }
    }

    public static TextView g(Activity activity, String str, int i) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(-14410946);
        textView.setGravity(17);
        textView.setPadding(0, c(activity, 8), 0, c(activity, 8));
        return textView;
    }
}
