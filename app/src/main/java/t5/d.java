package t5;

import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements t0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f19365a = new d();

    private d() {
    }

    @Override // androidx.lifecycle.t0.c
    public /* synthetic */ q0 a(Class cls) {
        return u0.a(this, cls);
    }

    @Override // androidx.lifecycle.t0.c
    public /* synthetic */ q0 b(Class cls, s5.a aVar) {
        return u0.b(this, cls, aVar);
    }

    @Override // androidx.lifecycle.t0.c
    public q0 c(t9.c cVar, s5.a aVar) {
        t.e(cVar, "modelClass");
        t.e(aVar, "extras");
        try { return e.f19366a.a(k9.a.b(cVar)); }
        catch (java.lang.reflect.InvocationTargetException failure) { throw y8.y.nativeRethrow(failure); }
    }
}
