package aa;

import c.j0;
import ca.b1;
import ca.e0;
import ca.g1;
import ca.l1;
import ca.m;
import ca.s1;
import ca.z;
import da.h;
import fa.o0;
import fa.s;
import fa.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import m9.k;
import m9.t;
import y8.v;
import yb.c1;
import yb.f2;
import yb.m2;
import yb.r0;
import z8.l0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends o0 {
    public static final a T = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private final s1 b(e eVar, int i10, l1 l1Var) {
            String lowerCase;
            String strF = l1Var.getName().f();
            t.d(strF, "asString(...)");
            if (t.a(strF, "T")) {
                lowerCase = "instance";
            } else if (t.a(strF, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strF.toLowerCase(Locale.ROOT);
                t.d(lowerCase, "toLowerCase(...)");
            }
            h hVarB = h.f9348e.b();
            gb.f fVarL = gb.f.l(lowerCase);
            t.d(fVarL, "identifier(...)");
            c1 c1VarW = l1Var.w();
            t.d(c1VarW, "getDefaultType(...)");
            g1 g1Var = g1.f7161a;
            t.d(g1Var, "NO_SOURCE");
            return new u0(eVar, null, i10, hVarB, fVarL, c1VarW, false, false, false, null, g1Var);
        }

        public final e a(b bVar, boolean z10) {
            t.e(bVar, "functionClass");
            List listZ = bVar.z();
            e eVar = new e(bVar, null, ca.b.a.DECLARATION, z10, null);
            b1 b1VarP0 = bVar.P0();
            List listL = u.l();
            List listL2 = u.l();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listZ) {
                if (((l1) obj).t() != m2.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<l0> iterableP0 = u.P0(arrayList);
            ArrayList arrayList2 = new ArrayList(u.w(iterableP0, 10));
            for (l0 l0Var : iterableP0) {
                arrayList2.add(e.T.b(eVar, l0Var.c(), (l1) l0Var.d()));
            }
            eVar.X0(null, b1VarP0, listL, listL2, arrayList2, ((l1) u.m0(listZ)).w(), e0.ABSTRACT, ca.t.f7189e);
            eVar.f1(true);
            return eVar;
        }

        private a() {
        }
    }

    public /* synthetic */ e(m mVar, e eVar, ca.b.a aVar, boolean z10, k kVar) {
        this(mVar, eVar, aVar, z10);
    }

    private final z v1(List list) {
        gb.f fVar;
        int size = l().size() - list.size();
        boolean z10 = true;
        if (size == 0) {
            List listL = l();
            t.d(listL, "getValueParameters(...)");
            List<v> listR0 = u.R0(list, listL);
            if (j0.a(listR0) && listR0.isEmpty()) {
                return this;
            }
            for (v vVar : listR0) {
                if (!t.a((gb.f) vVar.a(), ((s1) vVar.b()).getName())) {
                }
            }
            return this;
        }
        List<s1> listL2 = l();
        t.d(listL2, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(u.w(listL2, 10));
        for (s1 s1Var : listL2) {
            gb.f name = s1Var.getName();
            t.d(name, "getName(...)");
            int index = s1Var.getIndex();
            int i10 = index - size;
            if (i10 >= 0 && (fVar = (gb.f) list.get(i10)) != null) {
                name = fVar;
            }
            arrayList.add(s1Var.e0(this, name, index));
        }
        s.c cVarY0 = Y0(f2.f23896b);
        if (list.isEmpty()) {
            z10 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((gb.f) it.next()) == null) {
                }
            }
            z10 = false;
        }
        s.c cVarC = cVarY0.G(z10).d(arrayList).c(a());
        t.d(cVarC, "setOriginal(...)");
        z zVarS0 = super.S0(cVarC);
        t.b(zVarS0);
        return zVarS0;
    }

    @Override // fa.s, ca.d0
    public boolean D() {
        return false;
    }

    @Override // fa.s, ca.z
    public boolean R() {
        return false;
    }

    @Override // fa.o0, fa.s
    protected s R0(m mVar, z zVar, ca.b.a aVar, gb.f fVar, h hVar, g1 g1Var) {
        t.e(mVar, "newOwner");
        t.e(aVar, "kind");
        t.e(hVar, "annotations");
        t.e(g1Var, "source");
        return new e(mVar, (e) zVar, aVar, x());
    }

    @Override // fa.s
    protected z S0(s.c cVar) {
        t.e(cVar, "configuration");
        e eVar = (e) super.S0(cVar);
        if (eVar == null) {
            return null;
        }
        List listL = eVar.l();
        t.d(listL, "getValueParameters(...)");
        if (j0.a(listL) && listL.isEmpty()) {
            return eVar;
        }
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            r0 type = ((s1) it.next()).getType();
            t.d(type, "getType(...)");
            if (z9.h.d(type) != null) {
                List listL2 = eVar.l();
                t.d(listL2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(u.w(listL2, 10));
                Iterator it2 = listL2.iterator();
                while (it2.hasNext()) {
                    r0 type2 = ((s1) it2.next()).getType();
                    t.d(type2, "getType(...)");
                    arrayList.add(z9.h.d(type2));
                }
                return eVar.v1(arrayList);
            }
        }
        return eVar;
    }

    @Override // fa.s, ca.z
    public boolean m() {
        return false;
    }

    private e(m mVar, e eVar, ca.b.a aVar, boolean z10) {
        super(mVar, eVar, h.f9348e.b(), fc.t.f10579i, aVar, g1.f7161a);
        l1(true);
        n1(z10);
        e1(false);
    }
}
