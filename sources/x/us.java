package x;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class us implements Serializable {
    public final String toString() {
        qa0.a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        yn0.l(string, "renderLambdaToString(this)");
        return string;
    }
}
