package x;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class o00 {
    public final Notification.Builder a;
    public final k00 b;
    public final Bundle c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public o00(k00 k00Var) {
        String str;
        Notification notification;
        String str2;
        ArrayList arrayList;
        Bundle[] bundleArr;
        String str3;
        int i;
        ArrayList arrayList2;
        Set set;
        int i2;
        o00 o00Var = this;
        new ArrayList();
        o00Var.c = new Bundle();
        o00Var.b = k00Var;
        Context context = k00Var.a;
        int i3 = Build.VERSION.SDK_INT;
        String str4 = k00Var.o;
        o00Var.a = i3 >= 26 ? m00.a(context, str4) : new Notification.Builder(k00Var.a);
        Notification notification2 = k00Var.q;
        CharSequence[] charSequenceArr = null;
        int i4 = 0;
        o00Var.a.setWhen(notification2.when).setSmallIcon(notification2.icon, notification2.iconLevel).setContent(notification2.contentView).setTicker(notification2.tickerText, null).setVibrate(notification2.vibrate).setLights(notification2.ledARGB, notification2.ledOnMS, notification2.ledOffMS).setOngoing((notification2.flags & 2) != 0).setOnlyAlertOnce((notification2.flags & 8) != 0).setAutoCancel((notification2.flags & 16) != 0).setDefaults(notification2.defaults).setContentTitle(k00Var.e).setContentText(k00Var.f).setContentInfo(null).setContentIntent(k00Var.g).setDeleteIntent(notification2.deleteIntent).setFullScreenIntent(null, (notification2.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        o00Var.a.setLargeIcon((Icon) null);
        o00Var.a.setSubText(null).setUsesChronometer(false).setPriority(k00Var.h);
        Iterator it = k00Var.b.iterator();
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (!it.hasNext()) {
                break;
            }
            h00 h00Var = (h00) it.next();
            if (h00Var.b == null && (i2 = h00Var.h) != 0) {
                h00Var.b = IconCompat.b(i2);
            }
            IconCompat iconCompat = h00Var.b;
            Notification.Action.Builder builder = new Notification.Action.Builder(iconCompat != null ? iconCompat.e() : charSequenceArr, h00Var.i, h00Var.j);
            wa0[] wa0VarArr = h00Var.c;
            if (wa0VarArr != null) {
                int length = wa0VarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                while (i4 < wa0VarArr.length) {
                    wa0 wa0Var = wa0VarArr[i4];
                    RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(wa0Var.a).setLabel(wa0Var.b).setChoices(charSequenceArr).setAllowFreeFormInput(wa0Var.c).addExtras(wa0Var.d);
                    if (Build.VERSION.SDK_INT >= 26 && (set = wa0Var.e) != null) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            m00.g(builderAddExtras, (String) it2.next());
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        s6.g(builderAddExtras);
                    }
                    remoteInputArr[i4] = builderAddExtras.build();
                    i4++;
                    charSequenceArr = null;
                }
                for (int i5 = 0; i5 < length; i5++) {
                    builder.addRemoteInput(remoteInputArr[i5]);
                }
            }
            Bundle bundle = h00Var.a;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            boolean z = h00Var.d;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            int i6 = Build.VERSION.SDK_INT;
            builder.setAllowGeneratedReplies(z);
            int i7 = h00Var.f;
            bundle2.putInt("android.support.action.semanticAction", i7);
            if (i6 >= 28) {
                ig.m(builder, i7);
            }
            if (i6 >= 29) {
                s6.f(builder, h00Var.g);
            }
            if (i6 >= 31) {
                n00.a(builder, h00Var.k);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", h00Var.e);
            builder.addExtras(bundle2);
            o00Var.a.addAction(builder.build());
            charSequenceArr = null;
            i4 = 0;
        }
        Bundle bundle3 = k00Var.l;
        if (bundle3 != null) {
            o00Var.c.putAll(bundle3);
        }
        int i8 = Build.VERSION.SDK_INT;
        o00Var.a.setShowWhen(k00Var.i);
        o00Var.a.setLocalOnly(false);
        o00Var.a.setGroup(null);
        o00Var.a.setSortKey(null);
        o00Var.a.setGroupSummary(false);
        o00Var.d = 0;
        o00Var.a.setCategory(k00Var.k);
        o00Var.a.setColor(k00Var.m);
        o00Var.a.setVisibility(k00Var.n);
        o00Var.a.setPublicVersion(null);
        o00Var.a.setSound(notification2.sound, notification2.audioAttributes);
        ArrayList arrayList3 = k00Var.c;
        ArrayList arrayList4 = k00Var.s;
        if (i8 < 28) {
            if (arrayList3 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList3.size());
                Iterator it3 = arrayList3.iterator();
                if (it3.hasNext()) {
                    th0.n(it3.next());
                    throw null;
                }
            }
            if (arrayList2 != null) {
                if (arrayList4 == null) {
                    arrayList4 = arrayList2;
                } else {
                    h7 h7Var = new h7(arrayList4.size() + arrayList2.size());
                    h7Var.addAll(arrayList2);
                    h7Var.addAll(arrayList4);
                    arrayList4 = new ArrayList(h7Var);
                }
            }
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                o00Var.a.addPerson((String) it4.next());
            }
        }
        ArrayList arrayList5 = k00Var.d;
        if (arrayList5.size() > 0) {
            if (k00Var.l == null) {
                k00Var.l = new Bundle();
            }
            Bundle bundle4 = k00Var.l.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                String string = Integer.toString(i9);
                h00 h00Var2 = (h00) arrayList5.get(i9);
                Bundle bundle7 = new Bundle();
                if (h00Var2.b == null && (i = h00Var2.h) != 0) {
                    h00Var2.b = IconCompat.b(i);
                }
                IconCompat iconCompat2 = h00Var2.b;
                bundle7.putInt("icon", iconCompat2 != null ? iconCompat2.c() : 0);
                bundle7.putCharSequence("title", h00Var2.i);
                bundle7.putParcelable("actionIntent", h00Var2.j);
                Bundle bundle8 = h00Var2.a;
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean(str, h00Var2.d);
                bundle7.putBundle("extras", bundle9);
                wa0[] wa0VarArr2 = h00Var2.c;
                if (wa0VarArr2 == null) {
                    str3 = str4;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[wa0VarArr2.length];
                    int i10 = 0;
                    while (i10 < wa0VarArr2.length) {
                        wa0 wa0Var2 = wa0VarArr2[i10];
                        wa0[] wa0VarArr3 = wa0VarArr2;
                        Bundle bundle10 = new Bundle();
                        String str5 = str4;
                        bundle10.putString("resultKey", wa0Var2.a);
                        bundle10.putCharSequence("label", wa0Var2.b);
                        bundle10.putCharSequenceArray("choices", null);
                        bundle10.putBoolean("allowFreeFormInput", wa0Var2.c);
                        bundle10.putBundle("extras", wa0Var2.d);
                        Set set2 = wa0Var2.e;
                        if (set2 != null && !set2.isEmpty()) {
                            ArrayList<String> arrayList6 = new ArrayList<>(set2.size());
                            Iterator it5 = set2.iterator();
                            while (it5.hasNext()) {
                                arrayList6.add((String) it5.next());
                            }
                            bundle10.putStringArrayList("allowedDataTypes", arrayList6);
                        }
                        bundleArr[i10] = bundle10;
                        i10++;
                        wa0VarArr2 = wa0VarArr3;
                        str4 = str5;
                    }
                    str3 = str4;
                }
                bundle7.putParcelableArray("remoteInputs", bundleArr);
                bundle7.putBoolean("showsUserInterface", h00Var2.e);
                bundle7.putInt("semanticAction", h00Var2.f);
                bundle6.putBundle(string, bundle7);
                i9++;
                arrayList5 = arrayList5;
                str = str;
                notification2 = notification2;
                arrayList3 = arrayList3;
                str4 = str3;
            }
            notification = notification2;
            str2 = str4;
            arrayList = arrayList3;
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (k00Var.l == null) {
                k00Var.l = new Bundle();
            }
            k00Var.l.putBundle("android.car.EXTENSIONS", bundle4);
            o00Var = this;
            o00Var.c.putBundle("android.car.EXTENSIONS", bundle5);
        } else {
            notification = notification2;
            str2 = str4;
            arrayList = arrayList3;
        }
        int i11 = Build.VERSION.SDK_INT;
        o00Var.a.setExtras(k00Var.l);
        o00Var.a.setRemoteInputHistory(null);
        if (i11 >= 26) {
            m00.i(o00Var.a);
            m00.o(o00Var.a);
            m00.p(o00Var.a);
            m00.q(o00Var.a);
            m00.k(o00Var.a, 0);
            if (!TextUtils.isEmpty(str2)) {
                o00Var.a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i11 >= 28) {
            Iterator it6 = arrayList.iterator();
            if (it6.hasNext()) {
                th0.n(it6.next());
                throw null;
            }
        }
        if (i11 >= 29) {
            s6.d(o00Var.a, k00Var.p);
            s6.e(o00Var.a);
        }
        if (k00Var.r) {
            o00Var.b.getClass();
            o00Var.d = 1;
            o00Var.a.setVibrate(null);
            o00Var.a.setSound(null);
            Notification notification3 = notification;
            int i12 = notification3.defaults & (-4);
            notification3.defaults = i12;
            o00Var.a.setDefaults(i12);
            if (i11 >= 26) {
                o00Var.b.getClass();
                if (TextUtils.isEmpty(null)) {
                    o00Var.a.setGroup("silent");
                }
                m00.k(o00Var.a, 1);
            }
        }
    }
}
