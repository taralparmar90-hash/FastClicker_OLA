package x;

import com.fastclicker.link.core.LinkWire;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class bt {
    private static final /* synthetic */ bt[] $VALUES;
    public static final zs Companion;
    public static final bt ON_ANY;
    public static final bt ON_CREATE;
    public static final bt ON_DESTROY;
    public static final bt ON_PAUSE;
    public static final bt ON_RESUME;
    public static final bt ON_START;
    public static final bt ON_STOP;

    static {
        bt btVar = new bt("ON_CREATE", 0);
        ON_CREATE = btVar;
        bt btVar2 = new bt("ON_START", 1);
        ON_START = btVar2;
        bt btVar3 = new bt("ON_RESUME", 2);
        ON_RESUME = btVar3;
        bt btVar4 = new bt("ON_PAUSE", 3);
        ON_PAUSE = btVar4;
        bt btVar5 = new bt("ON_STOP", 4);
        ON_STOP = btVar5;
        bt btVar6 = new bt("ON_DESTROY", 5);
        ON_DESTROY = btVar6;
        bt btVar7 = new bt("ON_ANY", 6);
        ON_ANY = btVar7;
        $VALUES = new bt[]{btVar, btVar2, btVar3, btVar4, btVar5, btVar6, btVar7};
        Companion = new zs();
    }

    public static bt valueOf(String str) {
        return (bt) Enum.valueOf(bt.class, str);
    }

    public static bt[] values() {
        return (bt[]) $VALUES.clone();
    }

    public final ct a() {
        switch (at.a[ordinal()]) {
            case 1:
            case 2:
                return ct.h;
            case LinkWire.F_EXIT /* 3 */:
            case LinkWire.F_ERROR /* 4 */:
                return ct.i;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return ct.j;
            case LinkWire.F_DESTROY /* 6 */:
                return ct.f;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
