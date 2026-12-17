package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f15331a = new f0(0);

    public static final m a() {
        f0 f0Var = f15331a;
        m9.t.c(f0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
        return f0Var;
    }

    public static final m b() {
        f0 f0Var = f15331a;
        m9.t.c(f0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        return f0Var;
    }

    public static final f0 c() {
        return new f0(0, 1, null);
    }

    public static final f0 d(int i10, Object obj, int i11, Object obj2, int i12, Object obj3) {
        f0 f0Var = new f0(0, 1, null);
        f0Var.r(i10, obj);
        f0Var.r(i11, obj2);
        f0Var.r(i12, obj3);
        return f0Var;
    }
}
