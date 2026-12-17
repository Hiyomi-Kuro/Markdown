package ca;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xb.n f7169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f7170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.g f7171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.g f7172d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gb.b f7173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f7174b;

        public a(gb.b bVar, List list) {
            m9.t.e(bVar, "classId");
            m9.t.e(list, "typeParametersCount");
            this.f7173a = bVar;
            this.f7174b = list;
        }

        public final gb.b a() {
            return this.f7173a;
        }

        public final List b() {
            return this.f7174b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m9.t.a(this.f7173a, aVar.f7173a) && m9.t.a(this.f7174b, aVar.f7174b);
        }

        public int hashCode() {
            return (this.f7173a.hashCode() * 31) + this.f7174b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f7173a + ", typeParametersCount=" + this.f7174b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends fa.j {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f7175x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final List f7176y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final yb.u f7177z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(xb.n nVar, m mVar, gb.f fVar, boolean z10, int i10) {
            super(nVar, mVar, fVar, g1.f7161a, false);
            m9.t.e(nVar, "storageManager");
            m9.t.e(mVar, "container");
            m9.t.e(fVar, "name");
            this.f7175x = z10;
            s9.f fVarP = s9.g.p(0, i10);
            ArrayList arrayList = new ArrayList(z8.u.w(fVarP, 10));
            Iterator it = fVarP.iterator();
            while (it.hasNext()) {
                int iNextInt = ((z8.o0) it).nextInt();
                da.h hVarB = da.h.f9348e.b();
                m2 m2Var = m2.INVARIANT;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('T');
                sb2.append(iNextInt);
                arrayList.add(fa.t0.X0(this, hVarB, false, m2Var, gb.f.l(sb2.toString()), iNextInt, nVar));
            }
            this.f7176y = arrayList;
            this.f7177z = new yb.u(this, p1.g(this), z8.x0.c(ob.e.s(this).i().i()), nVar);
        }

        @Override // fa.j, ca.d0
        public boolean D() {
            return false;
        }

        @Override // ca.e
        public boolean E() {
            return false;
        }

        @Override // ca.e
        public q1 F0() {
            return null;
        }

        @Override // ca.e
        public boolean I() {
            return false;
        }

        @Override // ca.d0
        public boolean K0() {
            return false;
        }

        @Override // ca.d0
        public boolean O() {
            return false;
        }

        @Override // ca.e
        public boolean O0() {
            return false;
        }

        @Override // ca.i
        public boolean P() {
            return this.f7175x;
        }

        @Override // ca.e
        /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
        public rb.k.b V() {
            return rb.k.b.f17382b;
        }

        @Override // ca.h
        /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
        public yb.u o() {
            return this.f7177z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fa.z
        /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
        public rb.k.b h0(zb.g gVar) {
            m9.t.e(gVar, "kotlinTypeRefiner");
            return rb.k.b.f17382b;
        }

        @Override // ca.e
        public d U() {
            return null;
        }

        @Override // ca.e
        public e X() {
            return null;
        }

        @Override // da.a
        public da.h getAnnotations() {
            return da.h.f9348e.b();
        }

        @Override // ca.e, ca.d0, ca.q
        public u h() {
            u uVar = t.f7189e;
            m9.t.d(uVar, "PUBLIC");
            return uVar;
        }

        @Override // ca.e
        public f k() {
            return f.CLASS;
        }

        @Override // ca.e
        public boolean m() {
            return false;
        }

        @Override // ca.e, ca.d0
        public e0 q() {
            return e0.FINAL;
        }

        @Override // ca.e
        public Collection r() {
            return z8.x0.d();
        }

        @Override // ca.e
        public boolean s() {
            return false;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // ca.e, ca.i
        public List z() {
            return this.f7176y;
        }
    }

    public m0(xb.n nVar, h0 h0Var) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(h0Var, "module");
        this.f7169a = nVar;
        this.f7170b = h0Var;
        this.f7171c = nVar.e(new k0(this));
        this.f7172d = nVar.e(new l0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e c(m0 m0Var, a aVar) {
        m mVarD;
        m9.t.e(aVar, "<destruct>");
        gb.b bVarA = aVar.a();
        List listB = aVar.b();
        if (bVarA.i()) {
            throw new UnsupportedOperationException("Unresolved local class: " + bVarA);
        }
        gb.b bVarE = bVarA.e();
        if (bVarE == null || (mVarD = m0Var.d(bVarE, z8.u.X(listB, 1))) == null) {
            mVarD = (g) m0Var.f7171c.m(bVarA.f());
        }
        m mVar = mVarD;
        boolean zJ = bVarA.j();
        xb.n nVar = m0Var.f7169a;
        gb.f fVarH = bVarA.h();
        Integer num = (Integer) z8.u.d0(listB);
        return new b(nVar, mVar, fVarH, zJ, num != null ? num.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 e(m0 m0Var, gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return new fa.p(m0Var.f7170b, cVar);
    }

    public final e d(gb.b bVar, List list) {
        m9.t.e(bVar, "classId");
        m9.t.e(list, "typeParametersCount");
        return (e) this.f7172d.m(new a(bVar, list));
    }
}
