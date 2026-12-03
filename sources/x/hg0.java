package x;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.R;
import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hg0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Activity g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ hg0(Activity activity, Dialog dialog, Button button, TextView textView, Runnable runnable, BooleanSupplier booleanSupplier, JSONObject jSONObject) {
        this.f = 2;
        this.g = activity;
        this.h = booleanSupplier;
        this.i = dialog;
        this.j = jSONObject;
        this.k = runnable;
        this.l = textView;
        this.m = button;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb;
        String str;
        String upperCase;
        int i;
        int iB;
        int i2 = this.f;
        final Activity activity = this.g;
        Object obj = this.m;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        switch (i2) {
            case 0:
                final FrameLayout frameLayout = (FrameLayout) obj6;
                final JSONArray jSONArray = (JSONArray) obj5;
                final int[] iArr = (int[]) obj4;
                final Handler handler = (Handler) obj3;
                final Runnable[] runnableArr = (Runnable[]) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                frameLayout.removeAllViews();
                LinearLayout linearLayoutB = og0.b(activity, jSONArray.optJSONObject(iArr[0]), true);
                final float[] fArr = new float[2];
                linearLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: x.kg0
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        int i3;
                        int actionMasked = motionEvent.getActionMasked();
                        float[] fArr2 = fArr;
                        Handler handler2 = handler;
                        Runnable[] runnableArr2 = runnableArr;
                        if (actionMasked != 0) {
                            JSONArray jSONArray2 = jSONArray;
                            if (actionMasked == 1) {
                                float x2 = motionEvent.getX() - fArr2[0];
                                float y = motionEvent.getY() - fArr2[1];
                                float fC = og0.c(activity, 48);
                                if (jSONArray2.length() < 2 || Math.abs(x2) < fC || Math.abs(x2) <= Math.abs(y)) {
                                    i3 = 0;
                                } else {
                                    i3 = x2 < 0.0f ? 1 : -1;
                                }
                                if (i3 != 0) {
                                    int[] iArr2 = iArr;
                                    iArr2[0] = (jSONArray2.length() + (iArr2[0] + i3)) % jSONArray2.length();
                                    FrameLayout frameLayout2 = frameLayout;
                                    frameLayout2.post((Runnable) frameLayout2.getTag());
                                } else {
                                    view.performClick();
                                }
                                if (jSONArray2.length() > 1) {
                                    handler2.postDelayed(runnableArr2[0], 5000L);
                                }
                            } else if (actionMasked == 3 && jSONArray2.length() > 1) {
                                handler2.postDelayed(runnableArr2[0], 5000L);
                            }
                        } else {
                            fArr2[0] = motionEvent.getX();
                            fArr2[1] = motionEvent.getY();
                            handler2.removeCallbacks(runnableArr2[0]);
                        }
                        return true;
                    }
                });
                frameLayout.addView(linearLayoutB);
                int i3 = 0;
                while (i3 < linearLayout.getChildCount()) {
                    View childAt = ((FrameLayout) linearLayout.getChildAt(i3)).getChildAt(0);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(og0.c(activity, 4));
                    gradientDrawable.setColor(i3 == iArr[0] ? -1 : 2013265919);
                    childAt.setBackground(gradientDrawable);
                    i3++;
                }
                break;
            case 1:
                gm0 gm0Var = (gm0) obj6;
                final BooleanSupplier booleanSupplier = (BooleanSupplier) obj5;
                JSONObject jSONObject = (JSONObject) obj4;
                final String str2 = (String) obj3;
                final String str3 = (String) obj2;
                final Runnable runnable = (Runnable) obj;
                gm0Var.a = false;
                if (activity.isFinishing() || activity.isDestroyed() || !booleanSupplier.getAsBoolean()) {
                    gm0Var.a();
                    break;
                } else if (jSONObject == null || !jSONObject.optBoolean("eligible")) {
                    gm0Var.a();
                    break;
                } else {
                    String str4 = str2 + ":" + jSONObject.optString("id");
                    if (!str4.equals(gm0Var.c)) {
                        gm0Var.c = str4;
                        gm0Var.a();
                        final Dialog dialog = new Dialog(activity);
                        gm0Var.d = dialog;
                        dialog.requestWindowFeature(1);
                        float f = activity.getResources().getDisplayMetrics().density;
                        LinearLayout linearLayout2 = new LinearLayout(activity);
                        linearLayout2.setOrientation(1);
                        linearLayout2.setGravity(1);
                        linearLayout2.setPadding(gm0.b(activity, 22), gm0.b(activity, 26), gm0.b(activity, 22), gm0.b(activity, 20));
                        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14805440, -15790564, -15265749});
                        gradientDrawable2.setCornerRadius(21.0f * f);
                        linearLayout2.setBackground(gradientDrawable2);
                        ImageView imageView = new ImageView(activity);
                        imageView.setImageResource(R.drawable.fc_logo);
                        imageView.setContentDescription("FastClicker");
                        linearLayout2.addView(imageView, new LinearLayout.LayoutParams(gm0.b(activity, 68), gm0.b(activity, 68)));
                        TextView textViewF = gm0.f(activity, "EXCLUSIVE INVITATION", 11, -3559302);
                        textViewF.setLetterSpacing(0.22f);
                        textViewF.setPadding(0, gm0.b(activity, 12), 0, gm0.b(activity, 2));
                        TextView textViewF2 = gm0.f(activity, "🎁 " + jSONObject.optString("title", "Exclusive Trial"), 24, -9845);
                        Typeface typeface = Typeface.DEFAULT_BOLD;
                        textViewF2.setTypeface(typeface);
                        textViewF2.setPadding(0, gm0.b(activity, 2), 0, gm0.b(activity, 10));
                        int iOptInt = jSONObject.optInt("durationHours");
                        if (iOptInt < 48 || iOptInt % 24 != 0) {
                            sb = new StringBuilder();
                            sb.append(iOptInt);
                            str = " HOURS";
                        } else {
                            sb = new StringBuilder();
                            sb.append(iOptInt / 24);
                            str = " DAYS";
                        }
                        sb.append(str);
                        TextView textViewF3 = gm0.f(activity, th0.i("⏱  ", sb.toString(), " PREMIUM  •  FREE"), 12, -7256);
                        textViewF3.setTypeface(typeface);
                        textViewF3.setPadding(gm0.b(activity, 14), gm0.b(activity, 7), gm0.b(activity, 14), gm0.b(activity, 7));
                        textViewF3.setBackground(gm0.c(452314193, -2131377071, 1, gm0.b(activity, 20), activity));
                        TextView textViewF4 = gm0.f(activity, "Unlock premium access on any 2 platforms.\nTap claim, pick your platforms and enter your invitation code.", 14, -2699030);
                        textViewF4.setPadding(0, gm0.b(activity, 14), 0, gm0.b(activity, 16));
                        linearLayout2.addView(textViewF);
                        linearLayout2.addView(textViewF2);
                        linearLayout2.addView(textViewF3);
                        linearLayout2.addView(textViewF4);
                        final LinearLayout linearLayout3 = new LinearLayout(activity);
                        linearLayout3.setOrientation(1);
                        linearLayout3.setVisibility(8);
                        final LinkedHashSet linkedHashSet = new LinkedHashSet();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("platforms");
                        int i4 = -2;
                        if (jSONArrayOptJSONArray != null) {
                            LinearLayout linearLayout4 = null;
                            int i5 = 0;
                            while (i5 < jSONArrayOptJSONArray.length()) {
                                String strOptString = jSONArrayOptJSONArray.optString(i5);
                                int i6 = i5 % 2;
                                if (i6 == 0) {
                                    linearLayout4 = new LinearLayout(activity);
                                    linearLayout4.setOrientation(0);
                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i4);
                                    layoutParams.setMargins(0, 0, 0, gm0.b(activity, 8));
                                    linearLayout3.addView(linearLayout4, layoutParams);
                                }
                                strOptString.getClass();
                                strOptString.hashCode();
                                switch (strOptString) {
                                    case "porter":
                                        upperCase = "🚚  PORTER";
                                        break;
                                    case "rapido":
                                        upperCase = "🛵  RAPIDO";
                                        break;
                                    case "ola":
                                        upperCase = "🚖  OLA";
                                        break;
                                    case "uber":
                                        upperCase = "🚗  UBER";
                                        break;
                                    default:
                                        upperCase = strOptString.toUpperCase(Locale.ROOT);
                                        break;
                                }
                                TextView textViewF5 = gm0.f(activity, upperCase, 13, -7256);
                                textViewF5.setTypeface(Typeface.DEFAULT_BOLD);
                                JSONObject jSONObject2 = jSONObject;
                                textViewF5.setPadding(0, gm0.b(activity, 13), 0, gm0.b(activity, 13));
                                gm0.d(activity, textViewF5, false);
                                gm0 gm0Var2 = gm0Var;
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                if (i6 == 0) {
                                    iB = 0;
                                    i = 4;
                                } else {
                                    i = 4;
                                    iB = gm0.b(activity, 4);
                                }
                                layoutParams2.setMargins(iB, 0, i6 == 0 ? gm0.b(activity, i) : 0, 0);
                                textViewF5.setOnClickListener(new vv(linkedHashSet, strOptString, activity, textViewF5));
                                linearLayout4.addView(textViewF5, layoutParams2);
                                i5++;
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                gm0Var = gm0Var2;
                                jSONObject = jSONObject2;
                                i4 = -2;
                            }
                        }
                        final gm0 gm0Var3 = gm0Var;
                        final JSONObject jSONObject3 = jSONObject;
                        final EditText editText = new EditText(activity);
                        editText.setHint("6-digit invitation code");
                        editText.setTextColor(-1);
                        editText.setHintTextColor(-7568216);
                        editText.setInputType(2);
                        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
                        editText.setGravity(17);
                        editText.setTextSize(20.0f);
                        editText.setLetterSpacing(0.25f);
                        editText.setPadding(gm0.b(activity, 12), gm0.b(activity, 12), gm0.b(activity, 12), gm0.b(activity, 12));
                        editText.setBackground(gm0.c(352321535, 1509278801, 1, gm0.b(activity, 14), activity));
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams3.setMargins(0, gm0.b(activity, 4), 0, 0);
                        linearLayout3.addView(editText, layoutParams3);
                        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
                        final TextView textViewF6 = gm0.f(activity, "", 13, -24416);
                        textViewF6.setPadding(0, gm0.b(activity, 8), 0, gm0.b(activity, 4));
                        linearLayout2.addView(textViewF6);
                        final Button button = new Button(activity);
                        button.setText("Claim free trial ✨");
                        button.setAllCaps(false);
                        button.setTextSize(16.0f);
                        button.setTypeface(Typeface.DEFAULT_BOLD);
                        button.setTextColor(-14017280);
                        button.setStateListAnimator(null);
                        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-7526, -670639, -3696085});
                        gradientDrawable3.setCornerRadius(gm0.b(activity, 16));
                        button.setBackground(gradientDrawable3);
                        linearLayout2.addView(button, new LinearLayout.LayoutParams(-1, gm0.b(activity, 54)));
                        Button button2 = new Button(activity);
                        button2.setText("Maybe later");
                        button2.setAllCaps(false);
                        button2.setTextSize(13.0f);
                        button2.setTextColor(-5791804);
                        button2.setBackground(null);
                        button2.setStateListAnimator(null);
                        linearLayout2.addView(button2, new LinearLayout.LayoutParams(-1, gm0.b(activity, 44)));
                        FrameLayout frameLayout2 = new FrameLayout(activity);
                        final op opVar = new op(f, 26);
                        frameLayout2.setBackground(opVar);
                        frameLayout2.setPadding(gm0.b(activity, 5), gm0.b(activity, 5), gm0.b(activity, 5), gm0.b(activity, 5));
                        frameLayout2.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
                        final int i7 = 0;
                        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: x.dm0
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                int i8 = i7;
                                op opVar2 = opVar;
                                switch (i8) {
                                    case 0:
                                        ValueAnimator valueAnimator = opVar2.h;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                            opVar2.h = null;
                                        }
                                        break;
                                    default:
                                        ValueAnimator valueAnimator2 = opVar2.h;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                            opVar2.h = null;
                                        }
                                        break;
                                }
                            }
                        });
                        button2.setOnClickListener(new r60(dialog, 1));
                        button.setOnClickListener(new View.OnClickListener() { // from class: x.em0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                final Dialog dialog2 = dialog;
                                String str5 = str2;
                                String str6 = str3;
                                JSONObject jSONObject4 = jSONObject3;
                                final Activity activity2 = activity;
                                final Runnable runnable2 = runnable;
                                final gm0 gm0Var4 = gm0Var3;
                                gm0Var4.getClass();
                                LinearLayout linearLayout5 = linearLayout3;
                                int visibility = linearLayout5.getVisibility();
                                final Button button3 = button;
                                if (visibility != 0) {
                                    linearLayout5.setVisibility(0);
                                    button3.setText("Activate my trial");
                                    return;
                                }
                                final BooleanSupplier booleanSupplier2 = booleanSupplier;
                                if (!booleanSupplier2.getAsBoolean()) {
                                    dialog2.dismiss();
                                    return;
                                }
                                LinkedHashSet linkedHashSet2 = linkedHashSet;
                                int size = linkedHashSet2.size();
                                final TextView textView = textViewF6;
                                if (size == 2) {
                                    EditText editText2 = editText;
                                    if (editText2.length() == 6) {
                                        final JSONObject jSONObject5 = new JSONObject();
                                        try {
                                            jSONObject5.put("userId", str5).put("deviceId", str6).put("claim", true).put("campaignId", jSONObject4.optString("id")).put("code", editText2.getText().toString()).put("platforms", new JSONArray((Collection) linkedHashSet2));
                                            button3.setEnabled(false);
                                            button3.setText("Activating…");
                                            textView.setText("");
                                            new Thread(new Runnable() { // from class: x.fm0
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    JSONObject jSONObject6;
                                                    Activity activity3 = activity2;
                                                    JSONObject jSONObject7 = jSONObject5;
                                                    BooleanSupplier booleanSupplier3 = booleanSupplier2;
                                                    Dialog dialog3 = dialog2;
                                                    Runnable runnable3 = runnable2;
                                                    TextView textView2 = textView;
                                                    Button button4 = button3;
                                                    gm0Var4.getClass();
                                                    try {
                                                        jSONObject6 = gm0.e(activity3, jSONObject7);
                                                    } catch (Exception unused) {
                                                        jSONObject6 = new JSONObject();
                                                        try {
                                                            jSONObject6.put("error", "Connection unavailable. Please try again.");
                                                        } catch (JSONException unused2) {
                                                        }
                                                    }
                                                    activity3.runOnUiThread(new hg0(activity3, dialog3, button4, textView2, runnable3, booleanSupplier3, jSONObject6));
                                                }
                                            }, "fc-trial-claim").start();
                                            return;
                                        } catch (JSONException unused) {
                                            return;
                                        }
                                    }
                                }
                                textView.setText("Select exactly 2 platforms and enter your 6-digit code.");
                            }
                        });
                        dialog.setContentView(frameLayout2);
                        if (dialog.getWindow() != null) {
                            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                        }
                        dialog.show();
                        if (dialog.getWindow() != null) {
                            dialog.getWindow().setLayout((int) (activity.getResources().getDisplayMetrics().widthPixels * 0.92f), -2);
                            dialog.getWindow().setDimAmount(0.7f);
                        }
                        opVar.a();
                        frameLayout2.setAlpha(0.0f);
                        frameLayout2.setScaleX(0.94f);
                        frameLayout2.setScaleY(0.94f);
                        frameLayout2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).start();
                        break;
                    }
                }
                break;
            case 2:
                BooleanSupplier booleanSupplier2 = (BooleanSupplier) obj6;
                Dialog dialog2 = (Dialog) obj5;
                JSONObject jSONObject4 = (JSONObject) obj4;
                Runnable runnable2 = (Runnable) obj3;
                TextView textView = (TextView) obj2;
                Button button3 = (Button) obj;
                if (!activity.isFinishing() && !activity.isDestroyed() && booleanSupplier2.getAsBoolean() && dialog2.isShowing()) {
                    if (!jSONObject4.optBoolean("claimed")) {
                        textView.setText(jSONObject4.optString("error", "Trial expired or unavailable"));
                        button3.setEnabled(true);
                        button3.setText("Activate my trial");
                    } else {
                        dialog2.dismiss();
                        runnable2.run();
                        Toast.makeText(activity, "Your premium trial is active", 1).show();
                    }
                    break;
                }
                break;
            default:
                final jr0 jr0Var = (jr0) obj6;
                final BooleanSupplier booleanSupplier3 = (BooleanSupplier) obj5;
                JSONObject jSONObject5 = (JSONObject) obj4;
                final hv hvVar = (hv) obj3;
                final String str5 = (String) obj2;
                final String str6 = (String) obj;
                jr0Var.a = false;
                if (!activity.isFinishing() && !activity.isDestroyed() && booleanSupplier3.getAsBoolean() && jSONObject5 != null) {
                    if (!jSONObject5.optBoolean("eligible")) {
                        hvVar.a("", false);
                        break;
                    } else if (jSONObject5.optBoolean("claimed") && !jSONObject5.optString("code").isEmpty()) {
                        hvVar.a(jSONObject5.optString("code"), false);
                        break;
                    } else {
                        String str7 = str5 + ":" + jSONObject5.optString("expiresAt");
                        if (!str7.equals(jr0Var.b)) {
                            jr0Var.b = str7;
                            int iOptInt2 = jSONObject5.optInt("amount");
                            final Dialog dialog3 = new Dialog(activity);
                            dialog3.requestWindowFeature(1);
                            float f2 = activity.getResources().getDisplayMetrics().density;
                            final LinearLayout linearLayout5 = new LinearLayout(activity);
                            linearLayout5.setOrientation(1);
                            linearLayout5.setGravity(1);
                            linearLayout5.setPadding(jr0.a(activity, 24), jr0.a(activity, 26), jr0.a(activity, 24), jr0.a(activity, 18));
                            GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14279862, -15725026, -15068882});
                            gradientDrawable4.setCornerRadius(23.0f * f2);
                            linearLayout5.setBackground(gradientDrawable4);
                            final TextView textViewC = jr0.c(activity, "🎁", 52, -10880);
                            textViewC.setPadding(0, 0, 0, jr0.a(activity, 4));
                            final TextView textViewC2 = jr0.c(activity, "WELCOME BACK", 12, -3559302);
                            textViewC2.setLetterSpacing(0.24f);
                            textViewC2.setPadding(0, 0, 0, jr0.a(activity, 2));
                            final TextView textViewC3 = jr0.c(activity, "A gift is waiting for you", 20, -7256);
                            textViewC3.setPadding(0, 0, 0, jr0.a(activity, 12));
                            final TextView textViewC4 = jr0.c(activity, th0.g("₹", iOptInt2, " OFF"), 44, -670639);
                            textViewC4.setPadding(jr0.a(activity, 26), jr0.a(activity, 6), jr0.a(activity, 26), jr0.a(activity, 8));
                            GradientDrawable gradientDrawable5 = new GradientDrawable();
                            gradientDrawable5.setColor(452314193);
                            gradientDrawable5.setCornerRadius(jr0.a(activity, 22));
                            gradientDrawable5.setStroke(jr0.a(activity, 1), -2131377071);
                            textViewC4.setBackground(gradientDrawable5);
                            final TextView textViewC5 = jr0.c(activity, "Exclusive one-time discount on any Single or Combo plan.\nTap claim and it is applied at checkout.", 14, -2699030);
                            textViewC5.setTypeface(null, 0);
                            textViewC5.setPadding(0, jr0.a(activity, 14), 0, jr0.a(activity, 10));
                            final Button button4 = new Button(activity);
                            button4.setText("Claim now ✨");
                            button4.setAllCaps(false);
                            button4.setTextSize(16.0f);
                            button4.setTypeface(null, 1);
                            button4.setTextColor(-14017280);
                            button4.setStateListAnimator(null);
                            GradientDrawable gradientDrawable6 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-7526, -670639, -3696085});
                            gradientDrawable6.setCornerRadius(jr0.a(activity, 16));
                            button4.setBackground(gradientDrawable6);
                            Button button5 = new Button(activity);
                            button5.setText("Maybe later");
                            button5.setAllCaps(false);
                            button5.setTextSize(13.0f);
                            button5.setTextColor(-5791804);
                            button5.setBackground(null);
                            button5.setStateListAnimator(null);
                            linearLayout5.addView(textViewC);
                            linearLayout5.addView(textViewC2);
                            linearLayout5.addView(textViewC3);
                            linearLayout5.addView(textViewC4);
                            linearLayout5.addView(textViewC5);
                            linearLayout5.addView(button4, new LinearLayout.LayoutParams(-1, jr0.a(activity, 54)));
                            linearLayout5.addView(button5, new LinearLayout.LayoutParams(-1, jr0.a(activity, 44)));
                            FrameLayout frameLayout3 = new FrameLayout(activity);
                            final op opVar2 = new op(f2, 28);
                            frameLayout3.setBackground(opVar2);
                            frameLayout3.setPadding(jr0.a(activity, 5), jr0.a(activity, 5), jr0.a(activity, 5), jr0.a(activity, 5));
                            frameLayout3.addView(linearLayout5, new FrameLayout.LayoutParams(-1, -2));
                            final int i8 = 1;
                            dialog3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: x.dm0
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    int i9 = i8;
                                    op opVar3 = opVar2;
                                    switch (i9) {
                                        case 0:
                                            ValueAnimator valueAnimator = opVar3.h;
                                            if (valueAnimator != null) {
                                                valueAnimator.cancel();
                                                opVar3.h = null;
                                            }
                                            break;
                                        default:
                                            ValueAnimator valueAnimator2 = opVar3.h;
                                            if (valueAnimator2 != null) {
                                                valueAnimator2.cancel();
                                                opVar3.h = null;
                                            }
                                            break;
                                    }
                                }
                            });
                            dialog3.setContentView(frameLayout3);
                            if (dialog3.getWindow() != null) {
                                dialog3.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                            }
                            button5.setOnClickListener(new r60(dialog3, 2));
                            button4.setOnClickListener(new View.OnClickListener() { // from class: x.gr0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final Dialog dialog4 = dialog3;
                                    final Activity activity2 = activity;
                                    final String str8 = str5;
                                    final String str9 = str6;
                                    final TextView textView2 = textViewC5;
                                    final TextView textView3 = textViewC2;
                                    final TextView textView4 = textViewC3;
                                    final TextView textView5 = textViewC4;
                                    final LinearLayout linearLayout6 = linearLayout5;
                                    final hv hvVar2 = hvVar;
                                    final jr0 jr0Var2 = jr0Var;
                                    jr0Var2.getClass();
                                    final BooleanSupplier booleanSupplier4 = booleanSupplier3;
                                    if (!booleanSupplier4.getAsBoolean()) {
                                        dialog4.dismiss();
                                        return;
                                    }
                                    final Button button6 = button4;
                                    button6.setEnabled(false);
                                    button6.setText("Opening your gift…");
                                    final TextView textView6 = textViewC;
                                    textView6.animate().rotationBy(18.0f).scaleX(1.2f).scaleY(1.2f).setDuration(220L).withEndAction(new gl(7, textView6)).start();
                                    new Thread(new Runnable() { // from class: x.hr0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            JSONObject jSONObjectB;
                                            final Activity activity3 = activity2;
                                            String str10 = str8;
                                            String str11 = str9;
                                            final BooleanSupplier booleanSupplier5 = booleanSupplier4;
                                            final Dialog dialog5 = dialog4;
                                            final Button button7 = button6;
                                            final TextView textView7 = textView2;
                                            final TextView textView8 = textView6;
                                            final TextView textView9 = textView3;
                                            final TextView textView10 = textView4;
                                            final TextView textView11 = textView5;
                                            final LinearLayout linearLayout7 = linearLayout6;
                                            final hv hvVar3 = hvVar2;
                                            jr0Var2.getClass();
                                            try {
                                                jSONObjectB = jr0.b(activity3, str10, str11, true);
                                            } catch (Exception unused) {
                                                jSONObjectB = null;
                                            }
                                            final JSONObject jSONObject6 = jSONObjectB;
                                            activity3.runOnUiThread(new Runnable() { // from class: x.ir0
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    hv hvVar4 = hvVar3;
                                                    Activity activity4 = activity3;
                                                    if (activity4.isFinishing() || activity4.isDestroyed()) {
                                                        return;
                                                    }
                                                    BooleanSupplier booleanSupplier6 = booleanSupplier5;
                                                    if (booleanSupplier6.getAsBoolean()) {
                                                        Dialog dialog6 = dialog5;
                                                        if (dialog6.isShowing()) {
                                                            JSONObject jSONObject7 = jSONObject6;
                                                            Button button8 = button7;
                                                            TextView textView12 = textView7;
                                                            if (jSONObject7 == null || !jSONObject7.optBoolean("claimed") || jSONObject7.optString("code").isEmpty()) {
                                                                button8.setEnabled(true);
                                                                button8.setText("Retry claim");
                                                                textView12.setText("Could not claim this gift. Please retry.\nEligibility is checked securely.");
                                                                return;
                                                            }
                                                            textView8.setText("✨🎉");
                                                            textView9.setText("GIFT UNLOCKED");
                                                            textView10.setText("Enjoy your discount");
                                                            textView11.setText("₹" + jSONObject7.optInt("amount") + " OFF");
                                                            textView12.setText("Claimed successfully\nApplying at checkout…");
                                                            button8.setText("Claimed ✓");
                                                            linearLayout7.postDelayed(new nv(dialog6, booleanSupplier6, hvVar4, jSONObject7, 3), 700L);
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    }, "fc-claim-offer").start();
                                }
                            });
                            dialog3.show();
                            if (dialog3.getWindow() != null) {
                                dialog3.getWindow().setLayout((int) (activity.getResources().getDisplayMetrics().widthPixels * 0.9f), -2);
                                dialog3.getWindow().setDimAmount(0.7f);
                            }
                            opVar2.a();
                            frameLayout3.setScaleX(0.92f);
                            frameLayout3.setScaleY(0.92f);
                            frameLayout3.setAlpha(0.0f);
                            frameLayout3.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(280L).start();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ hg0(Object obj, Activity activity, Object obj2, Object obj3, Object obj4, Serializable serializable, Object obj5, int i) {
        this.f = i;
        this.h = obj;
        this.g = activity;
        this.i = obj2;
        this.j = obj3;
        this.k = obj4;
        this.l = serializable;
        this.m = obj5;
    }
}
