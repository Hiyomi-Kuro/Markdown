package rc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final tc.f0 f17448a = new tc.f0("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final tc.f0 f17449b = new tc.f0("PENDING");

    public static final tc.f0 b() {
        return f17448a;
    }

    public static final tc.f0 c() {
        return f17449b;
    }

    public static final r a(Object obj) {
        if (obj == null) {
            obj = sc.p.f18366a;
        }
        return new f0(obj);
    }

    public static final d d(e0 e0Var, c9.i iVar, int i10, qc.a aVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != qc.a.DROP_OLDEST) ? w.e(e0Var, iVar, i10, aVar) : e0Var;
    }
}
