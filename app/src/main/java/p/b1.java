package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p0 f15268a = new p0(0);

    public static final a1 a() {
        p0 p0Var = f15268a;
        m9.t.c(p0Var, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        return p0Var;
    }

    public static final p0 b() {
        return new p0(0, 1, null);
    }

    public static final p0 c(Object obj, Object obj2) {
        p0 p0Var = new p0(2);
        p0Var.w(obj);
        p0Var.w(obj2);
        return p0Var;
    }
}
