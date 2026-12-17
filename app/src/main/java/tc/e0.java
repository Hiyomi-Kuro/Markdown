package tc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f19560a = new a.a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f19561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19562c;

    static {
        Object objB;
        Object objB2;
        try {
            y8.x.a aVar = y8.x.f23732q;
            objB = y8.x.b(e9.a.class.getCanonicalName());
        } catch (Throwable th) {
            y8.x.a aVar2 = y8.x.f23732q;
            objB = y8.x.b(y8.y.a(th));
        }
        if (y8.x.e(objB) != null) {
            objB = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f19561b = (String) objB;
        try {
            objB2 = y8.x.b(e0.class.getCanonicalName());
        } catch (Throwable th2) {
            y8.x.a aVar3 = y8.x.f23732q;
            objB2 = y8.x.b(y8.y.a(th2));
        }
        if (y8.x.e(objB2) != null) {
            objB2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f19562c = (String) objB2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
