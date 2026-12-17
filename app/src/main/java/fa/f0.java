package fa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends m implements ca.h0 {
    private final y8.o A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final xb.n f10338r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final z9.i f10339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final gb.f f10340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f10341u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final i0 f10342v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b0 f10343w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ca.o0 f10344x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f10345y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final xb.g f10346z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(gb.f fVar, xb.n nVar, z9.i iVar, hb.a aVar) {
        this(fVar, nVar, iVar, aVar, null, null, 48, null);
        m9.t.e(fVar, "moduleName");
        m9.t.e(nVar, "storageManager");
        m9.t.e(iVar, "builtIns");
    }

    private final String R0() {
        String string = getName().toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    private final l T0() {
        return (l) this.A.getValue();
    }

    private final boolean V0() {
        return this.f10344x != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l X0(f0 f0Var) {
        b0 b0Var = f0Var.f10343w;
        if (b0Var == null) {
            throw new AssertionError("Dependencies of module " + f0Var.R0() + " were not set before querying module content");
        }
        List listA = b0Var.a();
        f0Var.Q0();
        listA.contains(f0Var);
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).V0();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listA, 10));
        Iterator it2 = listA.iterator();
        while (it2.hasNext()) {
            ca.o0 o0Var = ((f0) it2.next()).f10344x;
            m9.t.b(o0Var);
            arrayList.add(o0Var);
        }
        return new l(arrayList, "CompositeProvider@ModuleDescriptor for " + f0Var.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.u0 Y0(f0 f0Var, gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return f0Var.f10342v.a(f0Var, cVar, f0Var.f10338r);
    }

    @Override // ca.h0
    public boolean B0(ca.h0 h0Var) {
        m9.t.e(h0Var, "targetModule");
        if (m9.t.a(this, h0Var)) {
            return true;
        }
        b0 b0Var = this.f10343w;
        m9.t.b(b0Var);
        return z8.u.V(b0Var.b(), h0Var) || x0().contains(h0Var) || h0Var.x0().contains(this);
    }

    public void Q0() {
        if (W0()) {
            return;
        }
        ca.c0.a(this);
    }

    public final ca.o0 S0() {
        Q0();
        return T0();
    }

    public final void U0(ca.o0 o0Var) {
        m9.t.e(o0Var, "providerForModuleContent");
        V0();
        this.f10344x = o0Var;
    }

    public boolean W0() {
        return this.f10345y;
    }

    public final void Z0(b0 b0Var) {
        m9.t.e(b0Var, "dependencies");
        this.f10343w = b0Var;
    }

    public final void a1(List list) {
        m9.t.e(list, "descriptors");
        b1(list, z8.x0.d());
    }

    @Override // ca.m
    public /* bridge */ ca.m b() {
        return ca.h0.a.b(this);
    }

    public final void b1(List list, Set set) {
        m9.t.e(list, "descriptors");
        m9.t.e(set, "friends");
        Z0(new c0(list, set, z8.u.l(), z8.x0.d()));
    }

    public final void c1(f0... f0VarArr) {
        m9.t.e(f0VarArr, "descriptors");
        a1(z8.n.B0(f0VarArr));
    }

    @Override // ca.h0
    public z9.i i() {
        return this.f10339s;
    }

    @Override // ca.h0
    public Collection p(gb.c cVar, l9.l lVar) {
        m9.t.e(cVar, "fqName");
        m9.t.e(lVar, "nameFilter");
        Q0();
        return S0().p(cVar, lVar);
    }

    @Override // ca.m
    public /* bridge */ Object s0(ca.o oVar, Object obj) {
        return ca.h0.a.a(this, oVar, obj);
    }

    @Override // fa.m
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (!W0()) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        ca.o0 o0Var = this.f10344x;
        sb2.append(o0Var != null ? o0Var.getClass().getSimpleName() : null);
        return sb2.toString();
    }

    @Override // ca.h0
    public Object u0(ca.g0 g0Var) {
        m9.t.e(g0Var, "capability");
        Object obj = this.f10341u.get(g0Var);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // ca.h0
    public List x0() {
        b0 b0Var = this.f10343w;
        if (b0Var != null) {
            return b0Var.c();
        }
        throw new AssertionError("Dependencies of module " + R0() + " were not set");
    }

    @Override // ca.h0
    public ca.u0 z0(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        Q0();
        return (ca.u0) this.f10346z.m(cVar);
    }

    public /* synthetic */ f0(gb.f fVar, xb.n nVar, z9.i iVar, hb.a aVar, Map map, gb.f fVar2, int i10, m9.k kVar) {
        this(fVar, nVar, iVar, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? z8.p0.i() : map, (i10 & 32) != 0 ? null : fVar2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(gb.f fVar, xb.n nVar, z9.i iVar, hb.a aVar, Map map, gb.f fVar2) {
        super(da.h.f9348e.b(), fVar);
        m9.t.e(fVar, "moduleName");
        m9.t.e(nVar, "storageManager");
        m9.t.e(iVar, "builtIns");
        m9.t.e(map, "capabilities");
        this.f10338r = nVar;
        this.f10339s = iVar;
        this.f10340t = fVar2;
        if (fVar.m()) {
            this.f10341u = map;
            i0 i0Var = (i0) u0(i0.f10373a.a());
            this.f10342v = i0Var == null ? i0.b.f10376b : i0Var;
            this.f10345y = true;
            this.f10346z = nVar.e(new d0(this));
            this.A = y8.p.a(new e0(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + fVar);
    }
}
