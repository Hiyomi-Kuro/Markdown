package ac;

import ca.g0;
import ca.h0;
import ca.u0;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import m9.t;
import y8.o;
import y8.p;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements h0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e f916p = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final gb.f f917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final List f918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final List f919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set f920t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final o f921u;

    static {
        gb.f fVarO = gb.f.o(b.ERROR_MODULE.f());
        t.d(fVarO, "special(...)");
        f917q = fVarO;
        f918r = u.l();
        f919s = u.l();
        f920t = x0.d();
        f921u = p.a(d.f915p);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z9.g h0() {
        return z9.g.f24364h.a();
    }

    @Override // ca.h0
    public boolean B0(h0 h0Var) {
        t.e(h0Var, "targetModule");
        return false;
    }

    public gb.f G0() {
        return f917q;
    }

    @Override // ca.m
    public ca.m a() {
        return this;
    }

    @Override // ca.m
    public ca.m b() {
        return null;
    }

    @Override // da.a
    public da.h getAnnotations() {
        return da.h.f9348e.b();
    }

    @Override // ca.j0
    public gb.f getName() {
        return G0();
    }

    @Override // ca.h0
    public z9.i i() {
        return (z9.i) f921u.getValue();
    }

    @Override // ca.h0
    public Collection p(gb.c cVar, l9.l lVar) {
        t.e(cVar, "fqName");
        t.e(lVar, "nameFilter");
        return u.l();
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        t.e(oVar, "visitor");
        return null;
    }

    @Override // ca.h0
    public Object u0(g0 g0Var) {
        t.e(g0Var, "capability");
        return null;
    }

    @Override // ca.h0
    public List x0() {
        return f919s;
    }

    @Override // ca.h0
    public u0 z0(gb.c cVar) {
        t.e(cVar, "fqName");
        throw new IllegalStateException("Should not be called!");
    }
}
