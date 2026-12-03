package x;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class jp0 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static ge b(View view, ge geVar) {
        ContentInfo contentInfoH = geVar.a.h();
        Objects.requireNonNull(contentInfoH);
        ContentInfo contentInfoG = v8.g(contentInfoH);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoG);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoG ? geVar : new ge(new vs(contentInfoPerformReceiveContent));
    }
}
