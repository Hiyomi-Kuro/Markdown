package ub;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final tb.a f20421a;

    /* JADX INFO: renamed from: ub.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class C0361a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20422a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20422a = iArr;
        }
    }

    public a(tb.a aVar) {
        m9.t.e(aVar, "protocol");
        this.f20421a = aVar;
    }

    @Override // ub.h
    public List a(bb.t tVar, db.d dVar) {
        m9.t.e(tVar, "proto");
        m9.t.e(dVar, "nameResolver");
        List listL = (List) tVar.u(this.f20421a.p());
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), dVar));
        }
        return arrayList;
    }

    @Override // ub.h
    public List b(o0 o0Var, ib.p pVar, d dVar, int i10, bb.v vVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "callableProto");
        m9.t.e(dVar, "kind");
        List listD = vVar != null ? d(o0Var, pVar, dVar, i10, vVar) : null;
        return listD == null ? z8.u.l() : listD;
    }

    @Override // ub.h
    public List d(o0 o0Var, ib.p pVar, d dVar, int i10, bb.v vVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "callableProto");
        m9.t.e(dVar, "kind");
        m9.t.e(vVar, "proto");
        List listL = (List) vVar.u(this.f20421a.h());
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), o0Var.b()));
        }
        return arrayList;
    }

    @Override // ub.h
    public List e(o0 o0Var, bb.h hVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(hVar, "proto");
        List listL = (List) hVar.u(this.f20421a.d());
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), o0Var.b()));
        }
        return arrayList;
    }

    @Override // ub.h
    public List f(o0 o0Var, ib.p pVar, d dVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "proto");
        m9.t.e(dVar, "kind");
        List listL = null;
        if (pVar instanceof bb.j) {
            ib.i.f fVarG = this.f20421a.g();
            if (fVarG != null) {
                listL = (List) ((bb.j) pVar).u(fVarG);
            }
        } else {
            if (!(pVar instanceof bb.o)) {
                throw new IllegalStateException(("Unknown message: " + pVar).toString());
            }
            int i10 = C0361a.f20422a[dVar.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + dVar).toString());
            }
            ib.i.f fVarL = this.f20421a.l();
            if (fVarL != null) {
                listL = (List) ((bb.o) pVar).u(fVarL);
            }
        }
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), o0Var.b()));
        }
        return arrayList;
    }

    @Override // ub.h
    public List h(o0.a aVar) {
        m9.t.e(aVar, "container");
        List listL = (List) aVar.f().u(this.f20421a.a());
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), aVar.b()));
        }
        return arrayList;
    }

    @Override // ub.h
    public List i(o0 o0Var, bb.o oVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        ib.i.f fVarK = this.f20421a.k();
        List listL = fVarK != null ? (List) oVar.u(fVarK) : null;
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), o0Var.b()));
        }
        return arrayList;
    }

    @Override // ub.h
    public List j(o0 o0Var, bb.o oVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        ib.i.f fVarJ = this.f20421a.j();
        List listL = fVarJ != null ? (List) oVar.u(fVarJ) : null;
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), o0Var.b()));
        }
        return arrayList;
    }

    @Override // ub.h
    public List k(o0 o0Var, ib.p pVar, d dVar) {
        List listL;
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "proto");
        m9.t.e(dVar, "kind");
        if (pVar instanceof bb.e) {
            listL = (List) ((bb.e) pVar).u(this.f20421a.c());
        } else if (pVar instanceof bb.j) {
            listL = (List) ((bb.j) pVar).u(this.f20421a.f());
        } else {
            if (!(pVar instanceof bb.o)) {
                throw new IllegalStateException(("Unknown message: " + pVar).toString());
            }
            int i10 = C0361a.f20422a[dVar.ordinal()];
            if (i10 == 1) {
                listL = (List) ((bb.o) pVar).u(this.f20421a.i());
            } else if (i10 == 2) {
                listL = (List) ((bb.o) pVar).u(this.f20421a.m());
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listL = (List) ((bb.o) pVar).u(this.f20421a.n());
            }
        }
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), o0Var.b()));
        }
        return arrayList;
    }

    @Override // ub.h
    public List m(bb.r rVar, db.d dVar) {
        m9.t.e(rVar, "proto");
        m9.t.e(dVar, "nameResolver");
        List listL = (List) rVar.u(this.f20421a.o());
        if (listL == null) {
            listL = z8.u.l();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(l((bb.b) it.next(), dVar));
        }
        return arrayList;
    }

    protected final tb.a n() {
        return this.f20421a;
    }
}
