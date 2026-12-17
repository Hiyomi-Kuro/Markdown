package fa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class x extends m implements ca.u0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f10481w = {m9.p0.g(new m9.g0(x.class, "fragments", "getFragments()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(x.class, "empty", "getEmpty()Z", 0))};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f0 f10482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final gb.c f10483s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final xb.i f10484t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final xb.i f10485u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final rb.k f10486v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f0 f0Var, gb.c cVar, xb.n nVar) {
        super(da.h.f9348e.b(), cVar.g());
        m9.t.e(f0Var, "module");
        m9.t.e(cVar, "fqName");
        m9.t.e(nVar, "storageManager");
        this.f10482r = f0Var;
        this.f10483s = cVar;
        this.f10484t = nVar.f(new u(this));
        this.f10485u = nVar.f(new v(this));
        this.f10486v = new rb.i(nVar, new w(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R0(x xVar) {
        return ca.s0.b(xVar.A0().S0(), xVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List S0(x xVar) {
        return ca.s0.c(xVar.A0().S0(), xVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rb.k W0(x xVar) {
        if (xVar.isEmpty()) {
            return rb.k.b.f17382b;
        }
        List listN = xVar.N();
        ArrayList arrayList = new ArrayList(z8.u.w(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(((ca.n0) it.next()).u());
        }
        List listV0 = z8.u.v0(arrayList, new p0(xVar.A0(), xVar.e()));
        return rb.b.f17335d.a("package view scope for " + xVar.e() + " in " + xVar.A0().getName(), listV0);
    }

    @Override // ca.u0
    public List N() {
        return (List) xb.m.a(this.f10484t, this, f10481w[0]);
    }

    @Override // ca.m
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public ca.u0 b() {
        if (e().c()) {
            return null;
        }
        return A0().z0(e().d());
    }

    protected final boolean U0() {
        return ((Boolean) xb.m.a(this.f10485u, this, f10481w[1])).booleanValue();
    }

    @Override // ca.u0
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public f0 A0() {
        return this.f10482r;
    }

    @Override // ca.u0
    public gb.c e() {
        return this.f10483s;
    }

    public boolean equals(Object obj) {
        ca.u0 u0Var = obj instanceof ca.u0 ? (ca.u0) obj : null;
        return u0Var != null && m9.t.a(e(), u0Var.e()) && m9.t.a(A0(), u0Var.A0());
    }

    public int hashCode() {
        return (A0().hashCode() * 31) + e().hashCode();
    }

    @Override // ca.u0
    public boolean isEmpty() {
        return U0();
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        m9.t.e(oVar, "visitor");
        return oVar.j(this, obj);
    }

    @Override // ca.u0
    public rb.k u() {
        return this.f10486v;
    }
}
