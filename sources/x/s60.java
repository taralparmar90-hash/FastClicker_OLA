package x;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class s60 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ Activity f;
    public final /* synthetic */ LinearLayout g;
    public final /* synthetic */ SharedPreferences h;
    public final /* synthetic */ String i;
    public final /* synthetic */ ScrollView j;

    public s60(Activity activity, LinearLayout linearLayout, SharedPreferences sharedPreferences, String str, ScrollView scrollView) {
        this.f = activity;
        this.g = linearLayout;
        this.h = sharedPreferences;
        this.i = str;
        this.j = scrollView;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x016f  */
    /* JADX WARN: Code duplicated, block: B:45:0x017d A[SYNTHETIC] */
    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        SharedPreferences sharedPreferences;
        int i2;
        int i3;
        int i4;
        int i5;
        String[][] strArr = va0.w;
        String[] strArr2 = strArr[i];
        LinearLayout linearLayout = this.g;
        linearLayout.removeAllViews();
        int i6 = 0;
        while (true) {
            sharedPreferences = this.h;
            if (i6 >= 5) {
                break;
            }
            if (strArr[i6] == strArr2) {
                sharedPreferences.edit().putInt("proUpgradeLanguage", i6).apply();
            }
            i6++;
        }
        String str = strArr2[0];
        Activity activity = this.f;
        TextView textViewK0 = va0.k0(activity, str, 30, -14081729);
        textViewK0.setTypeface(Typeface.create("serif", 0));
        linearLayout.addView(textViewK0);
        int i7 = 1;
        linearLayout.addView(va0.k0(activity, strArr2[1], 15, -8752508));
        String[] strArr3 = {"01 / SIMPLICITY", "02 / THE PRO KIT", "03 / ₹1,499", "04 / ON THE ROAD", "05 / YOUR RESERVATION"};
        int i8 = 0;
        for (i2 = 5; i8 < i2; i2 = 5) {
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(i7);
            linearLayout2.setPadding(va0.E(activity, 20), va0.E(activity, 20), va0.E(activity, 20), va0.E(activity, 20));
            linearLayout2.setBackground(va0.o(-520, -1780041, 22, activity));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = va0.E(activity, 16);
            linearLayout.addView(linearLayout2, layoutParams);
            linearLayout2.addView(va0.k0(activity, strArr3[i8], 11, -6654414));
            int i9 = i8 * 2;
            TextView textViewK1 = va0.k0(activity, strArr2[i9 + 2], 22, -13621695);
            textViewK1.setTypeface(Typeface.DEFAULT, 1);
            linearLayout2.addView(textViewK1);
            linearLayout2.addView(va0.k0(activity, strArr2[i9 + 3], 15, -9148035));
            i8++;
            i7 = 1;
        }
        int i10 = sharedPreferences.getInt("proUpgradeLanguage", i7);
        int i11 = 0;
        while (true) {
            i3 = 14;
            if (i11 >= 5) {
                break;
            }
            LinearLayout linearLayout3 = (LinearLayout) linearLayout.getChildAt(i11 + 2);
            TextView textViewK2 = va0.k0(activity, oo0.l[Math.max(0, Math.min(i10, 4))][i11], 14, -9148035);
            textViewK2.setPadding(0, va0.E(activity, 16), 0, va0.E(activity, 4));
            linearLayout3.addView(textViewK2);
            i11++;
        }
        EditText[] editTextArr = new EditText[4];
        int i12 = 0;
        for (i4 = 4; i12 < i4; i4 = 4) {
            EditText editText = new EditText(activity);
            editText.setHint(strArr2[i12 + 12]);
            editText.setTextColor(-13621695);
            editText.setHintTextColor(-7634796);
            editText.setTextSize(15.0f);
            editText.setPadding(va0.E(activity, 16), va0.E(activity, i3), va0.E(activity, 16), va0.E(activity, i3));
            editText.setBackground(va0.o(-1, -2503767, i3, activity));
            if (i12 != 1) {
                i5 = 3;
                if (i12 != 3) {
                    editText.setInputType((i12 == 2 ? 131072 : 0) | 16385);
                    i5 = 3;
                }
                if (i12 == i5) {
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
                }
                editTextArr[i12] = editText;
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = va0.E(activity, 12);
                linearLayout.addView(editText, layoutParams2);
                i12++;
                i3 = 14;
            } else {
                i5 = 3;
            }
            editText.setInputType(i5);
            if (i12 == i5) {
                editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
            }
            editTextArr[i12] = editText;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = va0.E(activity, 12);
            linearLayout.addView(editText, layoutParams3);
            i12++;
            i3 = 14;
        }
        Button button = new Button(activity);
        button.setText(strArr2[16]);
        button.setAllCaps(false);
        button.setTextColor(-1);
        button.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-10205244, -7313701}));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, va0.E(activity, 56));
        layoutParams4.topMargin = va0.E(activity, 20);
        linearLayout.addView(button, layoutParams4);
        linearLayout.addView(va0.k0(activity, strArr2[17], 12, -7700591));
        button.setOnClickListener(new n7(editTextArr, activity, this.i, 4));
        this.j.scrollTo(0, 0);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
