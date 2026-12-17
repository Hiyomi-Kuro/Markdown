package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class t extends q0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final t0.c f4552i = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f4556e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, androidx.fragment.app.i> f4553b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, t> f4554c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, v0> f4555d = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4557f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4558g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4559h = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements t0.c {
        a() {
        }

        @Override // androidx.lifecycle.t0.c
        public q0 a(Class cls) {
            return new t(true);
        }

        @Override // androidx.lifecycle.t0.c
        public /* synthetic */ q0 b(Class cls, s5.a aVar) {
            return u0.b(this, cls, aVar);
        }

        @Override // androidx.lifecycle.t0.c
        public /* synthetic */ q0 c(t9.c cVar, s5.a aVar) {
            return u0.c(this, cVar, aVar);
        }
    }

    t(boolean z10) {
        this.f4556e = z10;
    }

    private void i(String str) {
        t tVar = (t) this.f4554c.get(str);
        if (tVar != null) {
            tVar.e();
            this.f4554c.remove(str);
        }
        v0 v0Var = (v0) this.f4555d.get(str);
        if (v0Var != null) {
            v0Var.a();
            this.f4555d.remove(str);
        }
    }

    static t l(v0 v0Var) {
        return (t) new t0(v0Var, f4552i).a(t.class);
    }

    @Override // androidx.lifecycle.q0
    protected void e() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f4557f = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f4553b.equals(tVar.f4553b) && this.f4554c.equals(tVar.f4554c) && this.f4555d.equals(tVar.f4555d)) {
                return true;
            }
        }
        return false;
    }

    void f(androidx.fragment.app.i iVar) {
        if (this.f4559h) {
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f4553b.containsKey(iVar.f4440u)) {
                return;
            }
            this.f4553b.put(iVar.f4440u, iVar);
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + iVar);
            }
        }
    }

    void g(androidx.fragment.app.i iVar) {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + iVar);
        }
        i(iVar.f4440u);
    }

    void h(String str) {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        i(str);
    }

    public int hashCode() {
        return (((this.f4553b.hashCode() * 31) + this.f4554c.hashCode()) * 31) + this.f4555d.hashCode();
    }

    androidx.fragment.app.i j(String str) {
        return (androidx.fragment.app.i) this.f4553b.get(str);
    }

    t k(androidx.fragment.app.i iVar) {
        t tVar = (t) this.f4554c.get(iVar.f4440u);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this.f4556e);
        this.f4554c.put(iVar.f4440u, tVar2);
        return tVar2;
    }

    Collection<androidx.fragment.app.i> m() {
        return new ArrayList(this.f4553b.values());
    }

    v0 n(androidx.fragment.app.i iVar) {
        v0 v0Var = (v0) this.f4555d.get(iVar.f4440u);
        if (v0Var != null) {
            return v0Var;
        }
        v0 v0Var2 = new v0();
        this.f4555d.put(iVar.f4440u, v0Var2);
        return v0Var2;
    }

    boolean o() {
        return this.f4557f;
    }

    void p(androidx.fragment.app.i iVar) {
        if (this.f4559h) {
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f4553b.remove(iVar.f4440u) == null || !androidx.fragment.app.q.F0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + iVar);
        }
    }

    void q(boolean z10) {
        this.f4559h = z10;
    }

    boolean r(androidx.fragment.app.i iVar) {
        if (this.f4553b.containsKey(iVar.f4440u)) {
            return this.f4556e ? this.f4557f : !this.f4558g;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f4553b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f4554c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f4555d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
