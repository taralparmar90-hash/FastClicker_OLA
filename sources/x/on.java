package x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class on {
    public static final on f;
    public static final on g;
    public static final on h;
    public static final on i;
    public static final on j;
    public static final /* synthetic */ on[] k;

    static {
        on onVar = new on("PENALTY_LOG", 0);
        f = onVar;
        on onVar2 = new on("PENALTY_DEATH", 1);
        g = onVar2;
        on onVar3 = new on("DETECT_FRAGMENT_REUSE", 2);
        h = onVar3;
        on onVar4 = new on("DETECT_FRAGMENT_TAG_USAGE", 3);
        i = onVar4;
        on onVar5 = new on("DETECT_RETAIN_INSTANCE_USAGE", 4);
        on onVar6 = new on("DETECT_SET_USER_VISIBLE_HINT", 5);
        on onVar7 = new on("DETECT_TARGET_FRAGMENT_USAGE", 6);
        on onVar8 = new on("DETECT_WRONG_FRAGMENT_CONTAINER", 7);
        j = onVar8;
        k = new on[]{onVar, onVar2, onVar3, onVar4, onVar5, onVar6, onVar7, onVar8};
    }

    public static on valueOf(String str) {
        return (on) Enum.valueOf(on.class, str);
    }

    public static on[] values() {
        return (on[]) k.clone();
    }
}
