package x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l80 {
    public final List a;

    public l80(ArrayList arrayList) {
        this.a = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public final ArrayList a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.a) {
            if (str2.toLowerCase(Locale.ROOT).contains(lowerCase)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }
}
