package x;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class su {
    public static final su b = new su(new uu(new LocaleList(new Locale[0])));
    public final tu a;

    public su(uu uuVar) {
        this.a = uuVar;
    }

    public static su a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArrSplit[i];
            int i2 = ru.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return new su(new uu(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof su) {
            if (this.a.equals(((su) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
