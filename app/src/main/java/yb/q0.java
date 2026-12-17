package yb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 implements u1, cc.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r0 f23973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f23974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23975c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l9.l f23976a;

        public a(l9.l lVar) {
            this.f23976a = lVar;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            r0 r0Var = (r0) obj;
            l9.l lVar = this.f23976a;
            m9.t.b(r0Var);
            String string = lVar.m(r0Var).toString();
            r0 r0Var2 = (r0) obj2;
            l9.l lVar2 = this.f23976a;
            m9.t.b(r0Var2);
            return b9.a.d(string, lVar2.m(r0Var2).toString());
        }
    }

    public q0(Collection collection) {
        m9.t.e(collection, "typesToIntersect");
        collection.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        this.f23974b = linkedHashSet;
        this.f23975c = linkedHashSet.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 m(q0 q0Var, zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return q0Var.b(gVar).l();
    }

    public static /* synthetic */ String p(q0 q0Var, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = o0.f23964p;
        }
        return q0Var.o(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(r0 r0Var) {
        m9.t.e(r0Var, "it");
        return r0Var.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence r(l9.l lVar, r0 r0Var) {
        m9.t.b(r0Var);
        return lVar.m(r0Var).toString();
    }

    @Override // yb.u1
    public List a() {
        return z8.u.l();
    }

    @Override // yb.u1
    public Collection c() {
        return this.f23974b;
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
        if (obj instanceof q0) {
            return m9.t.a(this.f23974b, ((q0) obj).f23974b);
        }
        return false;
    }

    public int hashCode() {
        return this.f23975c;
    }

    @Override // yb.u1
    public z9.i i() {
        z9.i iVarI = ((r0) this.f23974b.iterator().next()).T0().i();
        m9.t.d(iVarI, "getBuiltIns(...)");
        return iVarI;
    }

    public final rb.k k() {
        return rb.x.f17400d.a("member scope for intersection type", this.f23974b);
    }

    public final c1 l() {
        return u0.n(q1.f23977q.k(), this, z8.u.l(), false, k(), new p0(this));
    }

    public final r0 n() {
        return this.f23973a;
    }

    public final String o(l9.l lVar) {
        m9.t.e(lVar, "getProperTypeRelatedToStringify");
        return z8.u.k0(z8.u.C0(this.f23974b, new a(lVar)), " & ", "{", "}", 0, null, new n0(lVar), 24, null);
    }

    @Override // yb.u1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public q0 b(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        Collection collectionC = c();
        ArrayList arrayList = new ArrayList(z8.u.w(collectionC, 10));
        Iterator it = collectionC.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            arrayList.add(((r0) it.next()).V0(gVar));
            z10 = true;
        }
        q0 q0VarT = null;
        if (z10) {
            r0 r0VarN = n();
            q0VarT = new q0(arrayList).t(r0VarN != null ? r0VarN.V0(gVar) : null);
        }
        return q0VarT == null ? this : q0VarT;
    }

    public final q0 t(r0 r0Var) {
        return new q0(this.f23974b, r0Var);
    }

    public String toString() {
        return p(this, null, 1, null);
    }

    private q0(Collection collection, r0 r0Var) {
        this(collection);
        this.f23973a = r0Var;
    }
}
