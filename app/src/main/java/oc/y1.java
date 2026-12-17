package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final tc.f0 f15061a = new tc.f0("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final tc.f0 f15062b = new tc.f0("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final tc.f0 f15063c = new tc.f0("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final tc.f0 f15064d = new tc.f0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final tc.f0 f15065e = new tc.f0("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b1 f15066f = new b1(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b1 f15067g = new b1(true);

    public static final b1 c() {
        return f15067g;
    }

    public static final b1 d() {
        return f15066f;
    }

    public static final tc.f0 a() {
        return f15061a;
    }

    public static final tc.f0 b() {
        return f15063c;
    }

    public static final tc.f0 e() {
        return f15065e;
    }

    public static final tc.f0 f() {
        return f15064d;
    }

    public static final Object g(Object obj) {
        return obj instanceof l1 ? new m1((l1) obj) : obj;
    }

    public static final Object h(Object obj) {
        l1 l1Var;
        m1 m1Var = obj instanceof m1 ? (m1) obj : null;
        return (m1Var == null || (l1Var = m1Var.f14998a) == null) ? obj : l1Var;
    }
}
