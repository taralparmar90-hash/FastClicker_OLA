package x;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class sa0 implements Serializable {
    public final Pattern f;

    public sa0() {
        Pattern patternCompile = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        yn0.l(patternCompile, "compile(pattern)");
        this.f = patternCompile;
    }

    public final String toString() {
        String string = this.f.toString();
        yn0.l(string, "nativePattern.toString()");
        return string;
    }
}
