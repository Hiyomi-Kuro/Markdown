package w9;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f22237a = c.a(d.f22158p);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f22238b = c.a(e.f22169p);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f22239c = c.a(f.f22181p);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f22240d = c.a(g.f22212p);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f22241e = c.a(h.f22232p);

    /* JADX INFO: Access modifiers changed from: private */
    public static final t9.o a(Class cls) {
        m9.t.e(cls, "it");
        return u9.d.b(k(cls), z8.u.l(), false, z8.u.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap b(Class cls) {
        m9.t.e(cls, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t9.o c(Class cls) {
        m9.t.e(cls, "it");
        return u9.d.b(k(cls), z8.u.l(), true, z8.u.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 d(Class cls) {
        m9.t.e(cls, "it");
        return new f0(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 e(Class cls) {
        m9.t.e(cls, "it");
        return new b2(cls);
    }

    public static final f0 k(Class cls) {
        m9.t.e(cls, "jClass");
        Object objA = f22237a.a(cls);
        m9.t.c(objA, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (f0) objA;
    }

    public static final t9.e l(Class cls) {
        m9.t.e(cls, "jClass");
        return (t9.e) f22238b.a(cls);
    }
}
