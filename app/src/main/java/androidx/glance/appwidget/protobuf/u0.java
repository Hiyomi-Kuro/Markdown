package androidx.glance.appwidget.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u0 f4896c = new u0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f4897d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f4899b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0 f4898a = new b0();

    private u0() {
    }

    public static u0 a() {
        return f4896c;
    }

    public y0 b(Class cls, y0 y0Var) {
        u.b(cls, "messageType");
        u.b(y0Var, "schema");
        return (y0) this.f4899b.putIfAbsent(cls, y0Var);
    }

    public y0 c(Class cls) {
        y0 y0VarB;
        u.b(cls, "messageType");
        y0 y0VarA = (y0) this.f4899b.get(cls);
        return (y0VarA != null || (y0VarB = b(cls, (y0VarA = this.f4898a.a(cls)))) == null) ? y0VarA : y0VarB;
    }

    public y0 d(Object obj) {
        return c(obj.getClass());
    }
}
