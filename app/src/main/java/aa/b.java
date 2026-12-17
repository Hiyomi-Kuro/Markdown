package aa;

import ca.e0;
import ca.g1;
import ca.h0;
import ca.j1;
import ca.l1;
import ca.n0;
import ca.y;
import da.h;
import fa.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import m9.k;
import m9.t;
import xb.n;
import yb.c2;
import yb.m2;
import yb.q1;
import yb.u0;
import yb.u1;
import z8.o0;
import z8.u;
import z9.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends fa.a {
    public static final a C = new a(null);
    private static final gb.b D;
    private static final gb.b E;
    private final List A;
    private final c B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final n f834u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final n0 f835v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final f f836w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f837x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C0012b f838y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d f839z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: aa.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class C0012b extends yb.b {
        public C0012b() {
            super(b.this.f834u);
        }

        @Override // yb.v, yb.u1
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b d() {
            return b.this;
        }

        @Override // yb.u1
        public List a() {
            return b.this.A;
        }

        @Override // yb.u1
        public boolean e() {
            return true;
        }

        @Override // yb.p
        protected Collection s() {
            List<gb.b> listO;
            f fVarA1 = b.this.a1();
            f.a aVar = f.a.f854f;
            if (t.a(fVarA1, aVar)) {
                listO = u.e(b.D);
            } else if (t.a(fVarA1, f.b.f855f)) {
                listO = u.o(b.E, new gb.b(o.B, aVar.c(b.this.W0())));
            } else {
                f.d dVar = f.d.f857f;
                if (t.a(fVarA1, dVar)) {
                    listO = u.e(b.D);
                } else {
                    if (!t.a(fVarA1, f.c.f856f)) {
                        jc.a.b(null, 1, null);
                        throw new y8.k();
                    }
                    listO = u.o(b.E, new gb.b(o.f24426s, dVar.c(b.this.W0())));
                }
            }
            h0 h0VarB = b.this.f835v.b();
            ArrayList arrayList = new ArrayList(u.w(listO, 10));
            for (gb.b bVar : listO) {
                ca.e eVarB = y.b(h0VarB, bVar);
                if (eVarB == null) {
                    throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
                }
                List listE0 = u.E0(a(), eVarB.o().a().size());
                ArrayList arrayList2 = new ArrayList(u.w(listE0, 10));
                Iterator it = listE0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new c2(((l1) it.next()).w()));
                }
                arrayList.add(u0.h(q1.f23977q.k(), eVarB, arrayList2));
            }
            return u.J0(arrayList);
        }

        public String toString() {
            return d().toString();
        }

        @Override // yb.p
        protected j1 w() {
            return j1.a.f7166a;
        }
    }

    static {
        gb.c cVar = o.B;
        gb.f fVarL = gb.f.l("Function");
        t.d(fVarL, "identifier(...)");
        D = new gb.b(cVar, fVarL);
        gb.c cVar2 = o.f24432y;
        gb.f fVarL2 = gb.f.l("KFunction");
        t.d(fVarL2, "identifier(...)");
        E = new gb.b(cVar2, fVarL2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n nVar, n0 n0Var, f fVar, int i10) {
        super(nVar, fVar.c(i10));
        t.e(nVar, "storageManager");
        t.e(n0Var, "containingDeclaration");
        t.e(fVar, "functionTypeKind");
        this.f834u = nVar;
        this.f835v = n0Var;
        this.f836w = fVar;
        this.f837x = i10;
        this.f838y = new C0012b();
        this.f839z = new d(nVar, this);
        ArrayList arrayList = new ArrayList();
        s9.f fVar2 = new s9.f(1, i10);
        ArrayList arrayList2 = new ArrayList(u.w(fVar2, 10));
        Iterator it = fVar2.iterator();
        while (it.hasNext()) {
            int iNextInt = ((o0) it).nextInt();
            m2 m2Var = m2.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(iNextInt);
            Q0(arrayList, this, m2Var, sb2.toString());
            arrayList2.add(y8.n0.f23721a);
        }
        Q0(arrayList, this, m2.OUT_VARIANCE, "R");
        this.A = u.J0(arrayList);
        this.B = c.f841p.a(this.f836w);
    }

    private static final void Q0(ArrayList arrayList, b bVar, m2 m2Var, String str) {
        arrayList.add(t0.X0(bVar, h.f9348e.b(), false, m2Var, gb.f.l(str), arrayList.size(), bVar.f834u));
    }

    @Override // ca.d0
    public boolean D() {
        return false;
    }

    @Override // ca.e
    public boolean E() {
        return false;
    }

    @Override // ca.e
    public ca.q1 F0() {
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
        return false;
    }

    @Override // ca.e
    public /* bridge */ /* synthetic */ ca.d U() {
        return (ca.d) (Object) d1();
    }

    public final int W0() {
        return this.f837x;
    }

    @Override // ca.e
    public /* bridge */ /* synthetic */ ca.e X() {
        return (ca.e) (Object) X0();
    }

    public Void X0() {
        return null;
    }

    @Override // ca.e
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public List r() {
        return u.l();
    }

    @Override // ca.e, ca.n, ca.m
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public n0 b() {
        return this.f835v;
    }

    public final f a1() {
        return this.f836w;
    }

    @Override // ca.e
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public rb.k.b V() {
        return rb.k.b.f17382b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fa.z
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public d h0(zb.g gVar) {
        t.e(gVar, "kotlinTypeRefiner");
        return this.f839z;
    }

    public Void d1() {
        return null;
    }

    @Override // da.a
    public h getAnnotations() {
        return h.f9348e.b();
    }

    @Override // ca.e, ca.d0, ca.q
    public ca.u h() {
        ca.u uVar = ca.t.f7189e;
        t.d(uVar, "PUBLIC");
        return uVar;
    }

    @Override // ca.e
    public ca.f k() {
        return ca.f.INTERFACE;
    }

    @Override // ca.e
    public boolean m() {
        return false;
    }

    @Override // ca.p
    public g1 n() {
        g1 g1Var = g1.f7161a;
        t.d(g1Var, "NO_SOURCE");
        return g1Var;
    }

    @Override // ca.h
    public u1 o() {
        return this.f838y;
    }

    @Override // ca.e, ca.d0
    public e0 q() {
        return e0.ABSTRACT;
    }

    @Override // ca.e
    public boolean s() {
        return false;
    }

    public String toString() {
        String strF = getName().f();
        t.d(strF, "asString(...)");
        return strF;
    }

    @Override // ca.e, ca.i
    public List z() {
        return this.A;
    }
}
