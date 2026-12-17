package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final v0 f4182c = new v0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f4183d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f4185b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a1 f4184a = new c0();

    private v0() {
    }

    public static v0 a() {
        return f4182c;
    }

    public z0 b(Class cls, z0 z0Var) {
        u.b(cls, "messageType");
        u.b(z0Var, "schema");
        return (z0) this.f4185b.putIfAbsent(cls, z0Var);
    }

    public z0 c(Class cls) {
        z0 z0VarB;
        u.b(cls, "messageType");
        z0 z0VarA = (z0) this.f4185b.get(cls);
        return (z0VarA != null || (z0VarB = b(cls, (z0VarA = this.f4184a.a(cls)))) == null) ? z0VarA : z0VarB;
    }

    public z0 d(Object obj) {
        return c(obj.getClass());
    }
}
