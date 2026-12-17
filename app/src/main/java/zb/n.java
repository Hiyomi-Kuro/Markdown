package zb;

import ca.l1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yb.a2;
import yb.l2;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements lb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2 f24654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l9.a f24655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f24656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l1 f24657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y8.o f24658e;

    public n(a2 a2Var, l9.a aVar, n nVar, l1 l1Var) {
        m9.t.e(a2Var, "projection");
        this.f24654a = a2Var;
        this.f24655b = aVar;
        this.f24656c = nVar;
        this.f24657d = l1Var;
        this.f24658e = y8.p.b(y8.s.PUBLICATION, new j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h(n nVar) {
        l9.a aVar = nVar.f24655b;
        if (aVar != null) {
            return (List) aVar.b();
        }
        return null;
    }

    private final List o() {
        return (List) this.f24658e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(n nVar, g gVar) {
        List listC = nVar.c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((l2) it.next()).Y0(gVar));
        }
        return arrayList;
    }

    @Override // yb.u1
    public List a() {
        return z8.u.l();
    }

    @Override // yb.u1
    public ca.h d() {
        return null;
    }

    @Override // yb.u1
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m9.t.a(n.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        m9.t.c(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        n nVar = (n) obj;
        n nVar2 = this.f24656c;
        if (nVar2 == null) {
            nVar2 = this;
        }
        n nVar3 = nVar.f24656c;
        if (nVar3 != null) {
            obj = nVar3;
        }
        return nVar2 == obj;
    }

    @Override // lb.b
    public a2 f() {
        return this.f24654a;
    }

    public int hashCode() {
        n nVar = this.f24656c;
        return nVar != null ? nVar.hashCode() : super.hashCode();
    }

    @Override // yb.u1
    public z9.i i() {
        r0 type = f().getType();
        m9.t.d(type, "getType(...)");
        return dc.d.n(type);
    }

    @Override // yb.u1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public List c() {
        List listO = o();
        return listO == null ? z8.u.l() : listO;
    }

    public final void p(List list) {
        m9.t.e(list, "supertypes");
        this.f24655b = new l(list);
    }

    @Override // yb.u1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public n b(g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        a2 a2VarB = f().b(gVar);
        m9.t.d(a2VarB, "refine(...)");
        m mVar = this.f24655b != null ? new m(this, gVar) : null;
        n nVar = this.f24656c;
        if (nVar == null) {
            nVar = this;
        }
        return new n(a2VarB, mVar, nVar, this.f24657d);
    }

    public String toString() {
        return "CapturedType(" + f() + ')';
    }

    public /* synthetic */ n(a2 a2Var, l9.a aVar, n nVar, l1 l1Var, int i10, m9.k kVar) {
        this(a2Var, (i10 & 2) != 0 ? null : aVar, (i10 & 4) != 0 ? null : nVar, (i10 & 8) != 0 ? null : l1Var);
    }

    public /* synthetic */ n(a2 a2Var, List list, n nVar, int i10, m9.k kVar) {
        this(a2Var, list, (i10 & 4) != 0 ? null : nVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(a2 a2Var, List list, n nVar) {
        this(a2Var, new k(list), nVar, null, 8, null);
        m9.t.e(a2Var, "projection");
        m9.t.e(list, "supertypes");
    }
}
