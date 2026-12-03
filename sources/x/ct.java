package x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ct {
    public static final ct f;
    public static final ct g;
    public static final ct h;
    public static final ct i;
    public static final ct j;
    public static final /* synthetic */ ct[] k;

    static {
        ct ctVar = new ct("DESTROYED", 0);
        f = ctVar;
        ct ctVar2 = new ct("INITIALIZED", 1);
        g = ctVar2;
        ct ctVar3 = new ct("CREATED", 2);
        h = ctVar3;
        ct ctVar4 = new ct("STARTED", 3);
        i = ctVar4;
        ct ctVar5 = new ct("RESUMED", 4);
        j = ctVar5;
        k = new ct[]{ctVar, ctVar2, ctVar3, ctVar4, ctVar5};
    }

    public static ct valueOf(String str) {
        return (ct) Enum.valueOf(ct.class, str);
    }

    public static ct[] values() {
        return (ct[]) k.clone();
    }
}
