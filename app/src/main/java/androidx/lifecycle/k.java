package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f4987a = new k();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements z5.f.a {
        @Override // z5.f.a
        public void a(z5.i iVar) {
            m9.t.e(iVar, "owner");
            if (!(iVar instanceof w0)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + iVar).toString());
            }
            v0 v0VarN = ((w0) iVar).n();
            z5.f fVarQ = iVar.q();
            Iterator it = v0VarN.c().iterator();
            while (it.hasNext()) {
                q0 q0VarB = v0VarN.b((String) it.next());
                if (q0VarB != null) {
                    k.a(q0VarB, fVarQ, iVar.w());
                }
            }
            if (v0VarN.c().isEmpty()) {
                return;
            }
            fVarQ.d(a.class);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements n {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l f4988p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z5.f f4989q;

        b(l lVar, z5.f fVar) {
            this.f4988p = lVar;
            this.f4989q = fVar;
        }

        @Override // androidx.lifecycle.n
        public void i(p pVar, l.a aVar) {
            m9.t.e(pVar, "source");
            m9.t.e(aVar, "event");
            if (aVar == l.a.ON_START) {
                this.f4988p.c(this);
                this.f4989q.d(a.class);
            }
        }
    }

    private k() {
    }

    public static final void a(q0 q0Var, z5.f fVar, l lVar) {
        m9.t.e(q0Var, "viewModel");
        m9.t.e(fVar, "registry");
        m9.t.e(lVar, "lifecycle");
        h0 h0Var = (h0) q0Var.d("androidx.lifecycle.savedstate.vm.tag");
        if (h0Var == null || h0Var.c()) {
            return;
        }
        h0Var.a(fVar, lVar);
        f4987a.c(fVar, lVar);
    }

    public static final h0 b(z5.f fVar, l lVar, String str, Bundle bundle) {
        m9.t.e(fVar, "registry");
        m9.t.e(lVar, "lifecycle");
        m9.t.b(str);
        h0 h0Var = new h0(str, f0.f4973c.a(fVar.a(str), bundle));
        h0Var.a(fVar, lVar);
        f4987a.c(fVar, lVar);
        return h0Var;
    }

    private final void c(z5.f fVar, l lVar) {
        l.b bVarB = lVar.b();
        if (bVarB == l.b.INITIALIZED || bVarB.f(l.b.STARTED)) {
            fVar.d(a.class);
        } else {
            lVar.a(new b(lVar, fVar));
        }
    }
}
