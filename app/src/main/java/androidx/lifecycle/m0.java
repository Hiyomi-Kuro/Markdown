package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends t0.e implements t0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f5007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0.c f5008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f5009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f5010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z5.f f5011e;

    public m0(Application application, z5.i iVar, Bundle bundle) {
        m9.t.e(iVar, "owner");
        this.f5011e = iVar.q();
        this.f5010d = iVar.w();
        this.f5009c = bundle;
        this.f5007a = application;
        this.f5008b = application != null ? t0.a.f5043e.a(application) : new t0.a();
    }

    @Override // androidx.lifecycle.t0.c
    public q0 a(Class cls) {
        m9.t.e(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.t0.c
    public q0 b(Class cls, s5.a aVar) {
        m9.t.e(cls, "modelClass");
        m9.t.e(aVar, "extras");
        String str = (String) aVar.a(t0.f5041c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (aVar.a(i0.f4983a) == null || aVar.a(i0.f4984b) == null) {
            if (this.f5010d != null) {
                return e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) aVar.a(t0.a.f5045g);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? n0.c(cls, n0.b()) : n0.c(cls, n0.a());
        if (constructorC == null) {
            return this.f5008b.b(cls, aVar);
        }
        return (!zIsAssignableFrom || application == null) ? n0.d(cls, constructorC, i0.a(aVar)) : n0.d(cls, constructorC, application, i0.a(aVar));
    }

    @Override // androidx.lifecycle.t0.c
    public q0 c(t9.c cVar, s5.a aVar) {
        m9.t.e(cVar, "modelClass");
        m9.t.e(aVar, "extras");
        return b(k9.a.b(cVar), aVar);
    }

    @Override // androidx.lifecycle.t0.e
    public void d(q0 q0Var) {
        m9.t.e(q0Var, "viewModel");
        if (this.f5010d != null) {
            z5.f fVar = this.f5011e;
            m9.t.b(fVar);
            l lVar = this.f5010d;
            m9.t.b(lVar);
            k.a(q0Var, fVar, lVar);
        }
    }

    public final q0 e(String str, Class cls) {
        q0 q0VarD;
        Application application;
        m9.t.e(str, "key");
        m9.t.e(cls, "modelClass");
        l lVar = this.f5010d;
        if (lVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || this.f5007a == null) ? n0.c(cls, n0.b()) : n0.c(cls, n0.a());
        if (constructorC == null) {
            return this.f5007a != null ? this.f5008b.a(cls) : t0.d.f5047a.a().a(cls);
        }
        z5.f fVar = this.f5011e;
        m9.t.b(fVar);
        h0 h0VarB = k.b(fVar, lVar, str, this.f5009c);
        if (!zIsAssignableFrom || (application = this.f5007a) == null) {
            q0VarD = n0.d(cls, constructorC, h0VarB.b());
        } else {
            m9.t.b(application);
            q0VarD = n0.d(cls, constructorC, application, h0VarB.b());
        }
        q0VarD.b("androidx.lifecycle.savedstate.vm.tag", h0VarB);
        return q0VarD;
    }
}
