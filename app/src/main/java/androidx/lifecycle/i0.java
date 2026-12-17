package androidx.lifecycle;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s5.a.c f4983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s5.a.c f4984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s5.a.c f4985c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements t0.c {
        a() {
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
            m9.t.e(cVar, "modelClass");
            m9.t.e(aVar, "extras");
            return new l0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements s5.a.c {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements s5.a.c {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d implements s5.a.c {
    }

    static {
        s5.a.C0337a c0337a = s5.a.f18180b;
        f4983a = new b();
        f4984b = new c();
        f4985c = new d();
    }

    public static final f0 a(s5.a aVar) {
        m9.t.e(aVar, "<this>");
        z5.i iVar = (z5.i) aVar.a(f4983a);
        if (iVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        w0 w0Var = (w0) aVar.a(f4984b);
        if (w0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f4985c);
        String str = (String) aVar.a(t0.f5041c);
        if (str != null) {
            return b(iVar, w0Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final f0 b(z5.i iVar, w0 w0Var, String str, Bundle bundle) {
        k0 k0VarD = d(iVar);
        l0 l0VarE = e(w0Var);
        f0 f0Var = (f0) l0VarE.f().get(str);
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0VarA = f0.f4973c.a(k0VarD.c(str), bundle);
        l0VarE.f().put(str, f0VarA);
        return f0VarA;
    }

    public static final void c(z5.i iVar) {
        m9.t.e(iVar, "<this>");
        l.b bVarB = iVar.w().b();
        if (bVarB != l.b.INITIALIZED && bVarB != l.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iVar.q().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            k0 k0Var = new k0(iVar.q(), (w0) iVar);
            iVar.q().c("androidx.lifecycle.internal.SavedStateHandlesProvider", k0Var);
            iVar.w().a(new g0(k0Var));
        }
    }

    public static final k0 d(z5.i iVar) {
        m9.t.e(iVar, "<this>");
        z5.f.b bVarB = iVar.q().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        k0 k0Var = bVarB instanceof k0 ? (k0) bVarB : null;
        if (k0Var != null) {
            return k0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final l0 e(w0 w0Var) {
        m9.t.e(w0Var, "<this>");
        return (l0) t0.b.c(t0.f5040b, w0Var, new a(), null, 4, null).b("androidx.lifecycle.internal.SavedStateHandlesVM", m9.p0.b(l0.class));
    }
}
