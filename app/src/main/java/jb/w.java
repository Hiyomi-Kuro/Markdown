package jb;

import ca.a1;
import ca.b1;
import ca.k1;
import ca.l1;
import ca.m0;
import ca.p1;
import ca.s1;
import ca.t1;
import ca.u0;
import ca.w0;
import ca.x0;
import ca.y0;
import ca.z0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.text.Typography;
import y8.n0;
import yb.a2;
import yb.c1;
import yb.g1;
import yb.i2;
import yb.l2;
import yb.m2;
import yb.n2;
import yb.q0;
import yb.r0;
import yb.u1;
import yb.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends n implements y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b0 f13011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y8.o f13012n;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements ca.o {

        /* JADX INFO: renamed from: jb.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class C0242a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f13014a;

            static {
                int[] iArr = new int[g0.values().length];
                try {
                    iArr[g0.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[g0.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[g0.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13014a = iArr;
            }
        }

        public a() throws IOException {
        }

        private final void t(x0 x0Var, StringBuilder sb2, String str) throws IOException {
            int i10 = C0242a.f13014a[w.this.S0().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    p(x0Var, sb2);
                    return;
                } else {
                    if (i10 != 3) {
                        throw new y8.t();
                    }
                    return;
                }
            }
            w.this.z1(x0Var, sb2);
            sb2.append(str + " for ");
            w wVar = w.this;
            y0 y0VarH0 = x0Var.H0();
            m9.t.d(y0VarH0, "getCorrespondingProperty(...)");
            wVar.m2(y0VarH0, sb2);
        }

        public void A(s1 s1Var, StringBuilder sb2) {
            m9.t.e(s1Var, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.G2(s1Var, true, sb2, true);
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object a(y0 y0Var, Object obj) throws IOException {
            u(y0Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object b(l1 l1Var, Object obj) {
            z(l1Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object c(z0 z0Var, Object obj) throws IOException {
            v(z0Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object d(ca.n0 n0Var, Object obj) {
            r(n0Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object e(ca.z zVar, Object obj) throws IOException {
            p(zVar, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object f(ca.l lVar, Object obj) throws IOException {
            o(lVar, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object g(ca.e eVar, Object obj) throws IOException {
            n(eVar, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object h(ca.h0 h0Var, Object obj) {
            q(h0Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object i(k1 k1Var, Object obj) {
            y(k1Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object j(u0 u0Var, Object obj) {
            s(u0Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object k(b1 b1Var, Object obj) {
            x(b1Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object l(a1 a1Var, Object obj) throws IOException {
            w(a1Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        @Override // ca.o
        public /* bridge */ /* synthetic */ Object m(s1 s1Var, Object obj) {
            A(s1Var, (StringBuilder) obj);
            return n0.f23721a;
        }

        public void n(ca.e eVar, StringBuilder sb2) throws IOException {
            m9.t.e(eVar, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.F1(eVar, sb2);
        }

        public void o(ca.l lVar, StringBuilder sb2) throws IOException {
            m9.t.e(lVar, "constructorDescriptor");
            m9.t.e(sb2, "builder");
            w.this.K1(lVar, sb2);
        }

        public void p(ca.z zVar, StringBuilder sb2) throws IOException {
            m9.t.e(zVar, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.U1(zVar, sb2);
        }

        public void q(ca.h0 h0Var, StringBuilder sb2) {
            m9.t.e(h0Var, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.e2(h0Var, sb2, true);
        }

        public void r(ca.n0 n0Var, StringBuilder sb2) {
            m9.t.e(n0Var, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.i2(n0Var, sb2);
        }

        public void s(u0 u0Var, StringBuilder sb2) {
            m9.t.e(u0Var, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.k2(u0Var, sb2);
        }

        public void u(y0 y0Var, StringBuilder sb2) throws IOException {
            m9.t.e(y0Var, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.m2(y0Var, sb2);
        }

        public void v(z0 z0Var, StringBuilder sb2) throws IOException {
            m9.t.e(z0Var, "descriptor");
            m9.t.e(sb2, "builder");
            t(z0Var, sb2, "getter");
        }

        public void w(a1 a1Var, StringBuilder sb2) throws IOException {
            m9.t.e(a1Var, "descriptor");
            m9.t.e(sb2, "builder");
            t(a1Var, sb2, "setter");
        }

        public void x(b1 b1Var, StringBuilder sb2) {
            m9.t.e(b1Var, "descriptor");
            m9.t.e(sb2, "builder");
            sb2.append(b1Var.getName());
        }

        public void y(k1 k1Var, StringBuilder sb2) {
            m9.t.e(k1Var, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.v2(k1Var, sb2);
        }

        public void z(l1 l1Var, StringBuilder sb2) {
            m9.t.e(l1Var, "descriptor");
            m9.t.e(sb2, "builder");
            w.this.B2(l1Var, sb2, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f13016b;

        static {
            int[] iArr = new int[h0.values().length];
            try {
                iArr[h0.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h0.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13015a = iArr;
            int[] iArr2 = new int[f0.values().length];
            try {
                iArr2[f0.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[f0.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[f0.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f13016b = iArr2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class c extends m9.q implements l9.l {
        c(Object obj) {
            super(1, obj, w.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0);
        }


        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final String m(String str) {
            m9.t.e(str, "p0");
            return ((w) this.f14404q).t0(str);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return m((String) obj);
        }
    }

    public w(b0 b0Var) {
        m9.t.e(b0Var, "options");
        this.f13011m = b0Var;
        b0Var.p0();
        this.f13012n = y8.p.a(new o(this));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    private final void A1(ca.z zVar, StringBuilder sb2) throws IOException {
        boolean z10;
        boolean z11 = false;
        if (zVar.S()) {
            Collection collectionF = zVar.f();
            m9.t.d(collectionF, "getOverriddenDescriptors(...)");
            Collection collection = collectionF;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((ca.z) it.next()).S()) {
                            if (!x0()) {
                                z10 = false;
                            }
                        }
                    }
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (zVar.N0()) {
            Collection collectionF2 = zVar.f();
            m9.t.d(collectionF2, "getOverriddenDescriptors(...)");
            Collection collection2 = collectionF2;
            if (collection2.isEmpty()) {
                z11 = true;
            } else {
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    if (((ca.z) it2.next()).N0()) {
                        if (x0()) {
                            break;
                        }
                    }
                }
                z11 = true;
            }
        }
        d2(sb2, zVar.R(), "tailrec");
        u2(zVar, sb2);
        d2(sb2, zVar.m(), "inline");
        d2(sb2, z11, "infix");
        d2(sb2, z10, "operator");
    }

    static /* synthetic */ void A2(w wVar, StringBuilder sb2, r0 r0Var, u1 u1Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            u1Var = r0Var.T0();
        }
        wVar.z2(sb2, r0Var, u1Var);
    }

    private final List B1(da.c cVar) {
        ca.d dVarU;
        List listL;
        Map mapA = cVar.a();
        List listL2 = null;
        ca.e eVarL = Y0() ? ob.e.l(cVar) : null;
        if (eVarL != null && (dVarU = eVarL.U()) != null && (listL = dVarU.l()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listL) {
                if (((s1) obj).y0()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((s1) it.next()).getName());
            }
            listL2 = arrayList2;
        }
        if (listL2 == null) {
            listL2 = z8.u.l();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listL2) {
            if (!mapA.containsKey((gb.f) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(z8.u.w(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((gb.f) it2.next()).f() + " = ...");
        }
        Set<Map.Entry> setEntrySet = mapA.entrySet();
        ArrayList arrayList5 = new ArrayList(z8.u.w(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            gb.f fVar = (gb.f) entry.getKey();
            mb.g gVar = (mb.g) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fVar.f());
            sb2.append(" = ");
            sb2.append(!listL2.contains(fVar) ? J1(gVar) : "...");
            arrayList5.add(sb2.toString());
        }
        return z8.u.B0(z8.u.u0(arrayList4, arrayList5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B2(l1 l1Var, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(w1());
        }
        if (m1()) {
            sb2.append("/*");
            sb2.append(l1Var.getIndex());
            sb2.append("*/ ");
        }
        d2(sb2, l1Var.K(), "reified");
        String strG = l1Var.t().g();
        boolean z11 = true;
        d2(sb2, strG.length() > 0, strG);
        D1(this, sb2, l1Var, null, 2, null);
        e2(l1Var, sb2, z10);
        int size = l1Var.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            r0 r0Var = (r0) l1Var.getUpperBounds().iterator().next();
            if (!z9.i.k0(r0Var)) {
                sb2.append(" : ");
                m9.t.b(r0Var);
                sb2.append(S(r0Var));
            }
        } else if (z10) {
            for (r0 r0Var2 : (java.lang.Iterable<r0>) l1Var.getUpperBounds()) {
                if (!z9.i.k0(r0Var2)) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    m9.t.b(r0Var2);
                    sb2.append(S(r0Var2));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(s1());
        }
    }

    private final void C1(StringBuilder sb2, da.a aVar, da.e eVar) {
        if (L0().contains(x.ANNOTATIONS)) {
            Set setM = aVar instanceof r0 ? m() : E0();
            l9.l lVarY0 = y0();
            for (da.c cVar : (java.lang.Iterable<da.c>) aVar.getAnnotations()) {
                if (!z8.u.V(setM, cVar.e()) && !v1(cVar) && (lVarY0 == null || ((Boolean) lVarY0.m(cVar)).booleanValue())) {
                    sb2.append(N(cVar, eVar));
                    if (D0()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    private final void C2(StringBuilder sb2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            B2((l1) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    static /* synthetic */ void D1(w wVar, StringBuilder sb2, da.a aVar, da.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        wVar.C1(sb2, aVar, eVar);
    }

    private final void D2(List list, StringBuilder sb2, boolean z10) {
        if (r1() || list.isEmpty()) {
            return;
        }
        sb2.append(w1());
        C2(sb2, list);
        sb2.append(s1());
        if (z10) {
            sb2.append(" ");
        }
    }

    private final void E1(ca.i iVar, StringBuilder sb2) {
        List listZ = iVar.z();
        m9.t.d(listZ, "getDeclaredTypeParameters(...)");
        List listA = iVar.o().a();
        m9.t.d(listA, "getParameters(...)");
        if (m1() && iVar.P() && listA.size() > listZ.size()) {
            sb2.append(" /*captured type parameters: ");
            C2(sb2, listA.subList(listZ.size(), listA.size()));
            sb2.append("*/");
        }
    }

    private final void E2(t1 t1Var, StringBuilder sb2, boolean z10) {
        if (z10 || !(t1Var instanceof s1)) {
            sb2.append(X1(t1Var.l0() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    private final w F0() {
        return (w) this.f13012n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F1(ca.e eVar, StringBuilder sb2) throws IOException {
        ca.d dVarU;
        boolean z10 = eVar.k() == ca.f.ENUM_ENTRY;
        if (!g1()) {
            List listM0 = eVar.M0();
            m9.t.d(listM0, "getContextReceivers(...)");
            M1(listM0, sb2);
            D1(this, sb2, eVar, null, 2, null);
            if (!z10) {
                ca.u uVarH = eVar.h();
                m9.t.d(uVarH, "getVisibility(...)");
                J2(uVarH, sb2);
            }
            if ((eVar.k() != ca.f.INTERFACE || eVar.q() != ca.e0.ABSTRACT) && (!eVar.k().f() || eVar.q() != ca.e0.FINAL)) {
                ca.e0 e0VarQ = eVar.q();
                m9.t.d(e0VarQ, "getModality(...)");
                b2(e0VarQ, sb2, u1(eVar));
            }
            Z1(eVar, sb2);
            d2(sb2, L0().contains(x.INNER) && eVar.P(), "inner");
            d2(sb2, L0().contains(x.DATA) && eVar.O0(), "data");
            d2(sb2, L0().contains(x.INLINE) && eVar.m(), "inline");
            d2(sb2, L0().contains(x.VALUE) && eVar.s(), "value");
            d2(sb2, L0().contains(x.FUN) && eVar.I(), "fun");
            G1(eVar, sb2);
        }
        if (kb.i.x(eVar)) {
            I1(eVar, sb2);
        } else {
            if (!g1()) {
                r2(sb2);
            }
            e2(eVar, sb2, true);
        }
        if (z10) {
            return;
        }
        List listZ = eVar.z();
        m9.t.d(listZ, "getDeclaredTypeParameters(...)");
        D2(listZ, sb2, false);
        E1(eVar, sb2);
        if (!eVar.k().f() && A0() && (dVarU = eVar.U()) != null) {
            sb2.append(" ");
            D1(this, sb2, dVarU, null, 2, null);
            ca.u uVarH2 = dVarU.h();
            m9.t.d(uVarH2, "getVisibility(...)");
            J2(uVarH2, sb2);
            sb2.append(X1("constructor"));
            List listL = dVarU.l();
            m9.t.d(listL, "getValueParameters(...)");
            H2(listL, dVarU.L(), sb2);
        }
        s2(eVar, sb2);
        K2(listZ, sb2);
    }

    static /* synthetic */ void F2(w wVar, t1 t1Var, StringBuilder sb2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        wVar.E2(t1Var, sb2, z10);
    }

    private final void G1(ca.e eVar, StringBuilder sb2) throws IOException {
        sb2.append(X1(n.f12987a.a(eVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    public final void G2(s1 s1Var, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(X1("value-parameter"));
            sb2.append(" ");
        }
        if (m1()) {
            sb2.append("/*");
            sb2.append(s1Var.getIndex());
            sb2.append("*/ ");
        }
        D1(this, sb2, s1Var, null, 2, null);
        d2(sb2, s1Var.d0(), "crossinline");
        d2(sb2, s1Var.b0(), "noinline");
        boolean z13 = false;
        if (b1()) {
            ca.a aVarB = s1Var.b();
            ca.d dVar = aVarB instanceof ca.d ? (ca.d) aVarB : null;
            if (dVar == null || !dVar.G()) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            d2(sb2, w0(), "actual");
        }
        I2(s1Var, z10, sb2, z11, z12);
        if (C0() != null) {
            if (n() ? s1Var.y0() : ob.e.f(s1Var)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" = ");
            l9.l lVarC0 = C0();
            m9.t.b(lVarC0);
            sb3.append((String) lVarC0.m(s1Var));
            sb2.append(sb3.toString());
        }
    }

    private final void H2(Collection collection, boolean z10, StringBuilder sb2) throws IOException {
        boolean zM2 = M2(z10);
        int size = collection.size();
        l1().b(size, sb2);
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            s1 s1Var = (s1) it.next();
            l1().c(s1Var, i10, size, sb2);
            G2(s1Var, zM2, sb2, false);
            l1().a(s1Var, i10, size, sb2);
            i10++;
        }
        l1().d(size, sb2);
    }

    private final void I1(ca.m mVar, StringBuilder sb2) throws IOException {
        if (V0()) {
            if (g1()) {
                sb2.append("companion object");
            }
            r2(sb2);
            ca.m mVarB = mVar.b();
            if (mVarB != null) {
                sb2.append("of ");
                gb.f name = mVarB.getName();
                m9.t.d(name, "getName(...)");
                sb2.append(R(name, false));
            }
        }
        if (m1() || !m9.t.a(mVar.getName(), gb.h.f10935d)) {
            if (!g1()) {
                r2(sb2);
            }
            gb.f name2 = mVar.getName();
            m9.t.d(name2, "getName(...)");
            sb2.append(R(name2, true));
        }
    }

    private final void I2(t1 t1Var, boolean z10, StringBuilder sb2, boolean z11, boolean z12) {
        r0 type = t1Var.getType();
        m9.t.d(type, "getType(...)");
        s1 s1Var = t1Var instanceof s1 ? (s1) t1Var : null;
        r0 r0VarM0 = s1Var != null ? s1Var.m0() : null;
        r0 r0Var = r0VarM0 == null ? type : r0VarM0;
        d2(sb2, r0VarM0 != null, "vararg");
        if (z12 || (z11 && !g1())) {
            E2(t1Var, sb2, z12);
        }
        if (z10) {
            e2(t1Var, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(S(r0Var));
        W1(t1Var, sb2);
        if (!m1() || r0VarM0 == null) {
            return;
        }
        sb2.append(" /*");
        sb2.append(S(type));
        sb2.append("*/");
    }

    private final String J1(mb.g gVar) {
        l9.l lVarP = this.f13011m.P();
        if (lVarP != null) {
            return (String) lVarP.m(gVar);
        }
        if (gVar instanceof mb.b) {
            Iterable iterable = (Iterable) ((mb.b) gVar).b();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strJ1 = J1((mb.g) it.next());
                if (strJ1 != null) {
                    arrayList.add(strJ1);
                }
            }
            return z8.u.k0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (gVar instanceof mb.a) {
            return lc.p.r0(n.O(this, (da.c) ((mb.a) gVar).b(), null, 2, null), "@");
        }
        if (!(gVar instanceof mb.s)) {
            return gVar.toString();
        }
        mb.s.b bVar = (mb.s.b) ((mb.s) gVar).b();
        if (bVar instanceof mb.s.b.a) {
            return ((mb.s.b.a) bVar).a() + "::class";
        }
        if (!(bVar instanceof mb.s.b.C0272b)) {
            throw new y8.t();
        }
        mb.s.b.C0272b c0272b = (mb.s.b.C0272b) bVar;
        String strA = c0272b.b().a().a();
        int iA = c0272b.a();
        for (int i10 = 0; i10 < iA; i10++) {
            strA = "kotlin.Array<" + strA + Typography.greater;
        }
        return strA + "::class";
    }

    private final boolean J2(ca.u uVar, StringBuilder sb2) {
        if (!L0().contains(x.VISIBILITY)) {
            return false;
        }
        if (M0()) {
            uVar = uVar.f();
        }
        if (!a1() && m9.t.a(uVar, ca.t.f7196l)) {
            return false;
        }
        sb2.append(X1(uVar.c()));
        sb2.append(" ");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    public final void K1(ca.l lVar, StringBuilder sb2) throws IOException {
        boolean z10;
        ca.d dVarU;
        D1(this, sb2, lVar, null, 2, null);
        if (this.f13011m.X() || lVar.H().q() != ca.e0.SEALED) {
            ca.u uVarH = lVar.h();
            m9.t.d(uVarH, "getVisibility(...)");
            if (J2(uVarH, sb2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        Y1(lVar, sb2);
        boolean z11 = X0() || !lVar.G() || z10;
        if (z11) {
            sb2.append(X1("constructor"));
        }
        ca.i iVarB = lVar.b();
        m9.t.d(iVarB, "getContainingDeclaration(...)");
        if (e1()) {
            if (z11) {
                sb2.append(" ");
            }
            e2(iVarB, sb2, true);
            List typeParameters = lVar.getTypeParameters();
            m9.t.d(typeParameters, "getTypeParameters(...)");
            D2(typeParameters, sb2, false);
        }
        List listL = lVar.l();
        m9.t.d(listL, "getValueParameters(...)");
        H2(listL, lVar.L(), sb2);
        if (W0() && !lVar.G() && (iVarB instanceof ca.e) && (dVarU = ((ca.e) iVarB).U()) != null) {
            List listL2 = dVarU.l();
            m9.t.d(listL2, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listL2) {
                s1 s1Var = (s1) obj;
                if (!s1Var.y0() && s1Var.m0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(" : ");
                sb2.append(X1("this"));
                sb2.append(z8.u.k0(arrayList, ", ", "(", ")", 0, null, t.f13008p, 24, null));
            }
        }
        if (e1()) {
            List typeParameters2 = lVar.getTypeParameters();
            m9.t.d(typeParameters2, "getTypeParameters(...)");
            K2(typeParameters2, sb2);
        }
    }

    private final void K2(List list, StringBuilder sb2) throws IOException {
        if (r1()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l1 l1Var = (l1) it.next();
            List upperBounds = l1Var.getUpperBounds();
            m9.t.d(upperBounds, "getUpperBounds(...)");
            for (r0 r0Var : (java.lang.Iterable<r0>) z8.u.X(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                gb.f name = l1Var.getName();
                m9.t.d(name, "getName(...)");
                sb3.append(R(name, false));
                sb3.append(" : ");
                m9.t.b(r0Var);
                sb3.append(S(r0Var));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(X1("where"));
        sb2.append(" ");
        z8.u.i0(arrayList, sb2, ", ", null, null, 0, null, null, 0x7c, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence L1(s1 s1Var) {
        return "";
    }

    private final boolean L2(r0 r0Var) {
        if (!z9.h.p(r0Var)) {
            return false;
        }
        List listR0 = r0Var.R0();
        if (listR0 != null && listR0.isEmpty()) {
            return true;
        }
        Iterator it = listR0.iterator();
        while (it.hasNext()) {
            if (((a2) it.next()).c()) {
                return false;
            }
        }
        return true;
    }

    private final void M1(List list, StringBuilder sb2) throws IOException {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            b1 b1Var = (b1) it.next();
            C1(sb2, b1Var, da.e.RECEIVER);
            r0 type = b1Var.getType();
            m9.t.d(type, "getType(...)");
            sb2.append(S1(type));
            if (i10 == z8.u.n(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    private final boolean M2(boolean z10) {
        int i10 = b.f13016b[P0().ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return !z10;
        }
        if (i10 == 3) {
            return false;
        }
        throw new y8.t();
    }

    private final void N1(StringBuilder sb2, r0 r0Var) {
        D1(this, sb2, r0Var, null, 2, null);
        yb.y yVar = r0Var instanceof yb.y ? (yb.y) r0Var : null;
        if (yVar != null) {
            yVar.f1();
        }
        if (!v0.a(r0Var)) {
            A2(this, sb2, r0Var, null, 2, null);
            n0 n0Var = n0.f23721a;
        } else if (dc.d.z(r0Var) && R0()) {
            sb2.append(O1(ac.l.f983a.p(r0Var)));
        } else {
            if (!(r0Var instanceof ac.i) || K0()) {
                sb2.append(r0Var.T0().toString());
            } else {
                sb2.append(((ac.i) r0Var).c1());
            }
            sb2.append(w2(r0Var.R0()));
        }
        if (r0Var.U0()) {
            sb2.append("?");
        }
        if (g1.c(r0Var)) {
            sb2.append(" & Any");
        }
    }

    private final String O1(String str) {
        int i10 = b.f13015a[h1().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new y8.t();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    private final void P1(StringBuilder sb2, yb.a aVar) {
        h0 h0VarH1 = h1();
        h0 h0Var = h0.HTML;
        if (h0VarH1 == h0Var) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("= ");
        g2(sb2, aVar.Z());
        sb2.append(" */");
        if (h1() == h0Var) {
            sb2.append("</i></font>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q1(w wVar, z9.i iVar) {
        jb.b bVarB0 = wVar.B0();
        ca.e eVarX = iVar.x();
        m9.t.d(eVarX, "getCollection(...)");
        return lc.p.J0(bVarB0.a(eVarX, wVar), "Collection", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String R1(w wVar, z9.i iVar) {
        jb.b bVarB0 = wVar.B0();
        ca.e eVarJ = iVar.j();
        m9.t.d(eVarJ, "getArray(...)");
        return lc.p.J0(bVarB0.a(eVarJ, wVar), "Array", null, 2, null);
    }

    private final String S1(r0 r0Var) throws IOException {
        String strS = S(r0Var);
        if ((!L2(r0Var) || i2.l(r0Var)) && !(r0Var instanceof yb.y)) {
            return strS;
        }
        return '(' + strS + ')';
    }

    private final String T1(List list) {
        return t0(j0.g(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U1(ca.z zVar, StringBuilder sb2) throws IOException {
        ca.z zVar2;
        StringBuilder sb3;
        if (g1()) {
            zVar2 = zVar;
            sb3 = sb2;
        } else {
            if (f1()) {
                zVar2 = zVar;
                sb3 = sb2;
            } else {
                List listV0 = zVar.v0();
                m9.t.d(listV0, "getContextReceiverParameters(...)");
                M1(listV0, sb2);
                zVar2 = zVar;
                sb3 = sb2;
                D1(this, sb3, zVar2, null, 2, null);
                ca.u uVarH = zVar2.h();
                m9.t.d(uVarH, "getVisibility(...)");
                J2(uVarH, sb3);
                c2(zVar2, sb3);
                if (G0()) {
                    Z1(zVar2, sb3);
                }
                h2(zVar2, sb3);
                if (G0()) {
                    A1(zVar2, sb3);
                } else {
                    u2(zVar2, sb3);
                }
                Y1(zVar2, sb3);
                if (m1()) {
                    if (zVar2.C0()) {
                        sb3.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (zVar2.I0()) {
                        sb3.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb3.append(X1("fun"));
            sb3.append(" ");
            List typeParameters = zVar2.getTypeParameters();
            m9.t.d(typeParameters, "getTypeParameters(...)");
            D2(typeParameters, sb3, true);
            o2(zVar2, sb3);
        }
        e2(zVar2, sb3, true);
        List listL = zVar2.l();
        m9.t.d(listL, "getValueParameters(...)");
        H2(listL, zVar2.L(), sb3);
        p2(zVar2, sb3);
        r0 r0VarG = zVar2.g();
        if (!p1() && (k1() || r0VarG == null || !z9.i.D0(r0VarG))) {
            sb3.append(": ");
            sb3.append(r0VarG == null ? "[NULL]" : S(r0VarG));
        }
        List typeParameters2 = zVar2.getTypeParameters();
        m9.t.d(typeParameters2, "getTypeParameters(...)");
        K2(typeParameters2, sb3);
    }

    private final void V1(StringBuilder sb2, r0 r0Var) {
        gb.f fVarD;
        int length = sb2.length();
        D1(F0(), sb2, r0Var, null, 2, null);
        boolean z10 = sb2.length() != length;
        r0 r0VarK = z9.h.k(r0Var);
        List listE = z9.h.e(r0Var);
        boolean zS = z9.h.s(r0Var);
        boolean zU0 = r0Var.U0();
        boolean z11 = zU0 || (z10 && r0VarK != null);
        if (z11) {
            if (zS) {
                sb2.insert(length, '(');
            } else {
                if (z10) {
                    lc.a.c(lc.p.O0(sb2));
                    if (sb2.charAt(lc.p.Y(sb2) - 1) != ')') {
                        sb2.insert(lc.p.Y(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        d2(sb2, zS, "suspend");
        if (!listE.isEmpty()) {
            sb2.append("context(");
            Iterator it = listE.subList(0, z8.u.n(listE)).iterator();
            while (it.hasNext()) {
                f2(sb2, (r0) it.next());
                sb2.append(", ");
            }
            f2(sb2, (r0) z8.u.m0(listE));
            sb2.append(") ");
        }
        if (r0VarK != null) {
            boolean z12 = (L2(r0VarK) && !r0VarK.U0()) || t1(r0VarK) || (r0VarK instanceof yb.y);
            if (z12) {
                sb2.append("(");
            }
            f2(sb2, r0VarK);
            if (z12) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!z9.h.n(r0Var) || r0Var.R0().size() > 1) {
            int i10 = 0;
            for (a2 a2Var : (java.lang.Iterable<a2>) z9.h.m(r0Var)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (Q0()) {
                    r0 type = a2Var.getType();
                    m9.t.d(type, "getType(...)");
                    fVarD = z9.h.d(type);
                } else {
                    fVarD = null;
                }
                if (fVarD != null) {
                    sb2.append(R(fVarD, false));
                    sb2.append(": ");
                }
                sb2.append(T(a2Var));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        sb2.append(s0());
        sb2.append(" ");
        f2(sb2, z9.h.l(r0Var));
        if (z11) {
            sb2.append(")");
        }
        if (zU0) {
            sb2.append("?");
        }
    }

    private final void W1(t1 t1Var, StringBuilder sb2) {
        mb.g gVarA0;
        String strJ1;
        if (!J0() || (gVarA0 = t1Var.a0()) == null || (strJ1 = J1(gVarA0)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(t0(strJ1));
    }

    private final String X1(String str) {
        int i10 = b.f13015a[h1().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new y8.t();
            }
            if (!z0()) {
                return "<b>" + str + "</b>";
            }
        }
        return str;
    }

    private final void Y1(ca.b bVar, StringBuilder sb2) throws IOException {
        if (L0().contains(x.MEMBER_KIND) && m1() && bVar.k() != ca.b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(gc.a.f(bVar.k().name()));
            sb2.append("*/ ");
        }
    }

    private final void Z1(ca.d0 d0Var, StringBuilder sb2) {
        d2(sb2, d0Var.D(), "external");
        boolean z10 = false;
        d2(sb2, L0().contains(x.EXPECT) && d0Var.O(), "expect");
        if (L0().contains(x.ACTUAL) && d0Var.K0()) {
            z10 = true;
        }
        d2(sb2, z10, "actual");
    }

    private final void b2(ca.e0 e0Var, StringBuilder sb2, ca.e0 e0Var2) throws IOException {
        if (Z0() || e0Var != e0Var2) {
            d2(sb2, L0().contains(x.MODALITY), gc.a.f(e0Var.name()));
        }
    }

    private final void c2(ca.b bVar, StringBuilder sb2) throws IOException {
        if (kb.i.J(bVar) && bVar.q() == ca.e0.FINAL) {
            return;
        }
        if (O0() == e0.RENDER_OVERRIDE && bVar.q() == ca.e0.OPEN && x1(bVar)) {
            return;
        }
        ca.e0 e0VarQ = bVar.q();
        m9.t.d(e0VarQ, "getModality(...)");
        b2(e0VarQ, sb2, u1(bVar));
    }

    private final void d2(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(X1(str));
            sb2.append(" ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e2(ca.m mVar, StringBuilder sb2, boolean z10) {
        gb.f name = mVar.getName();
        m9.t.d(name, "getName(...)");
        sb2.append(R(name, z10));
    }

    private final void f2(StringBuilder sb2, r0 r0Var) {
        l2 l2VarW0 = r0Var.W0();
        yb.a aVar = l2VarW0 instanceof yb.a ? (yb.a) l2VarW0 : null;
        if (aVar == null) {
            g2(sb2, r0Var);
            return;
        }
        if (c1()) {
            g2(sb2, aVar.Z());
            if (U0()) {
                y1(sb2, aVar);
                return;
            }
            return;
        }
        g2(sb2, aVar.f1());
        if (d1()) {
            P1(sb2, aVar);
        }
    }

    private final void g2(StringBuilder sb2, r0 r0Var) {
        if ((r0Var instanceof n2) && n() && !((n2) r0Var).Y0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        l2 l2VarW0 = r0Var.W0();
        if (l2VarW0 instanceof yb.i0) {
            sb2.append(((yb.i0) l2VarW0).d1(this, this));
        } else {
            if (!(l2VarW0 instanceof c1)) {
                throw new y8.t();
            }
            q2(sb2, (c1) l2VarW0);
        }
    }

    private final void h2(ca.b bVar, StringBuilder sb2) throws IOException {
        if (L0().contains(x.OVERRIDE) && x1(bVar) && O0() != e0.RENDER_OPEN) {
            d2(sb2, true, "override");
            if (m1()) {
                sb2.append("/*");
                sb2.append(bVar.f().size());
                sb2.append("*/ ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i2(ca.n0 n0Var, StringBuilder sb2) {
        j2(n0Var.e(), "package-fragment", sb2);
        if (n()) {
            sb2.append(" in ");
            e2(n0Var.b(), sb2, false);
        }
    }

    private final void j2(gb.c cVar, String str, StringBuilder sb2) {
        sb2.append(X1(str));
        String strQ = Q(cVar.i());
        if (strQ.length() > 0) {
            sb2.append(" ");
            sb2.append(strQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k2(u0 u0Var, StringBuilder sb2) {
        j2(u0Var.e(), "package", sb2);
        if (n()) {
            sb2.append(" in context of ");
            e2(u0Var.A0(), sb2, false);
        }
    }

    private final void l2(StringBuilder sb2, w0 w0Var) {
        w0 w0VarC = w0Var.c();
        if (w0VarC != null) {
            l2(sb2, w0VarC);
            sb2.append('.');
            gb.f name = w0Var.b().getName();
            m9.t.d(name, "getName(...)");
            sb2.append(R(name, false));
        } else {
            u1 u1VarO = w0Var.b().o();
            m9.t.d(u1VarO, "getTypeConstructor(...)");
            sb2.append(x2(u1VarO));
        }
        sb2.append(w2(w0Var.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m2(y0 y0Var, StringBuilder sb2) throws IOException {
        y0 y0Var2;
        StringBuilder sb3;
        if (g1()) {
            y0Var2 = y0Var;
            sb3 = sb2;
        } else {
            if (!f1()) {
                List listV0 = y0Var.v0();
                m9.t.d(listV0, "getContextReceiverParameters(...)");
                M1(listV0, sb2);
                n2(y0Var, sb2);
                ca.u uVarH = y0Var.h();
                m9.t.d(uVarH, "getVisibility(...)");
                J2(uVarH, sb2);
                boolean z10 = false;
                d2(sb2, L0().contains(x.CONST) && y0Var.F(), "const");
                Z1(y0Var, sb2);
                c2(y0Var, sb2);
                h2(y0Var, sb2);
                if (L0().contains(x.LATEINIT) && y0Var.w0()) {
                    z10 = true;
                }
                d2(sb2, z10, "lateinit");
                Y1(y0Var, sb2);
            }
            y0Var2 = y0Var;
            sb3 = sb2;
            F2(this, y0Var2, sb3, false, 4, null);
            List typeParameters = y0Var2.getTypeParameters();
            m9.t.d(typeParameters, "getTypeParameters(...)");
            D2(typeParameters, sb3, true);
            o2(y0Var2, sb3);
        }
        e2(y0Var2, sb3, true);
        sb3.append(": ");
        r0 type = y0Var2.getType();
        m9.t.d(type, "getType(...)");
        sb3.append(S(type));
        p2(y0Var2, sb3);
        W1(y0Var2, sb3);
        List typeParameters2 = y0Var2.getTypeParameters();
        m9.t.d(typeParameters2, "getTypeParameters(...)");
        K2(typeParameters2, sb3);
    }

    private final void n2(y0 y0Var, StringBuilder sb2) throws IOException {
        if (L0().contains(x.ANNOTATIONS)) {
            D1(this, sb2, y0Var, null, 2, null);
            ca.w wVarT0 = y0Var.t0();
            if (wVarT0 != null) {
                C1(sb2, wVarT0, da.e.FIELD);
            }
            ca.w wVarP0 = y0Var.p0();
            if (wVarP0 != null) {
                C1(sb2, wVarP0, da.e.PROPERTY_DELEGATE_FIELD);
            }
            if (S0() == g0.NONE) {
                z0 z0VarD = y0Var.d();
                if (z0VarD != null) {
                    C1(sb2, z0VarD, da.e.PROPERTY_GETTER);
                }
                a1 a1VarJ = y0Var.j();
                if (a1VarJ != null) {
                    C1(sb2, a1VarJ, da.e.PROPERTY_SETTER);
                    List listL = a1VarJ.l();
                    m9.t.d(listL, "getValueParameters(...)");
                    s1 s1Var = (s1) z8.u.x0(listL);
                    m9.t.b(s1Var);
                    C1(sb2, s1Var, da.e.SETTER_PARAMETER);
                }
            }
        }
    }

    private final void o2(ca.a aVar, StringBuilder sb2) throws IOException {
        b1 b1VarN0 = aVar.n0();
        if (b1VarN0 != null) {
            C1(sb2, b1VarN0, da.e.RECEIVER);
            r0 type = b1VarN0.getType();
            m9.t.d(type, "getType(...)");
            sb2.append(S1(type));
            sb2.append(".");
        }
    }

    private final void p0(StringBuilder sb2, ca.m mVar) throws IOException {
        ca.m mVarB;
        String name;
        if ((mVar instanceof ca.n0) || (mVar instanceof u0) || (mVarB = mVar.b()) == null || (mVarB instanceof ca.h0)) {
            return;
        }
        sb2.append(" ");
        sb2.append(a2("defined in"));
        sb2.append(" ");
        gb.d dVarM = kb.i.m(mVarB);
        m9.t.d(dVarM, "getFqName(...)");
        sb2.append(dVarM.e() ? "root package" : Q(dVarM));
        if (o1() && (mVarB instanceof ca.n0) && (mVar instanceof ca.p) && (name = ((ca.p) mVar).n().a().getName()) != null) {
            sb2.append(" ");
            sb2.append(a2("in file"));
            sb2.append(" ");
            sb2.append(name);
        }
    }

    private final void p2(ca.a aVar, StringBuilder sb2) throws IOException {
        b1 b1VarN0;
        if (T0() && (b1VarN0 = aVar.n0()) != null) {
            sb2.append(" on ");
            r0 type = b1VarN0.getType();
            m9.t.d(type, "getType(...)");
            sb2.append(S(type));
        }
    }

    private final void q0(StringBuilder sb2, List list) {
        z8.u.i0(list, sb2, ", ", null, null, 0, null, new s(this), 0x3c, null);
    }

    private final void q2(StringBuilder sb2, c1 c1Var) {
        if (m9.t.a(c1Var, i2.f23922b) || i2.k(c1Var)) {
            sb2.append("???");
            return;
        }
        if (ac.l.o(c1Var)) {
            if (!j1()) {
                sb2.append("???");
                return;
            }
            u1 u1VarT0 = c1Var.T0();
            m9.t.c(u1VarT0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(O1(((ac.j) u1VarT0).h(0)));
            return;
        }
        if (v0.a(c1Var)) {
            N1(sb2, c1Var);
        } else if (L2(c1Var)) {
            V1(sb2, c1Var);
        } else {
            N1(sb2, c1Var);
        }
    }

    /* R967 B88 source projection of DEX static synthetic accessor l0. */
    @SuppressWarnings("unchecked")
    static <T extends Throwable> CharSequence l0(w wVar, a2 a2Var) throws T {
        try {
            return r0(wVar, a2Var);
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final CharSequence r0(w wVar, a2 a2Var) throws IOException {
        m9.t.e(a2Var, "it");
        if (a2Var.c()) {
            return "*";
        }
        r0 type = a2Var.getType();
        m9.t.d(type, "getType(...)");
        String strS = wVar.S(type);
        if (a2Var.a() == m2.INVARIANT) {
            return strS;
        }
        return new StringBuilder().append(a2Var.a()).append(' ').append(strS).toString();
    }

    private final void r2(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    private final String s0() {
        int i10 = b.f13015a[h1().ordinal()];
        if (i10 == 1) {
            return t0("->");
        }
        if (i10 == 2) {
            return "&rarr;";
        }
        throw new y8.t();
    }

    private final String s1() {
        return t0(">");
    }

    private final void s2(ca.e eVar, StringBuilder sb2) throws IOException {
        if (q1() || z9.i.o0(eVar.w())) {
            return;
        }
        Collection collectionC = eVar.o().c();
        m9.t.d(collectionC, "getSupertypes(...)");
        if (collectionC.isEmpty()) {
            return;
        }
        if (collectionC.size() == 1 && z9.i.c0((r0) collectionC.iterator().next())) {
            return;
        }
        r2(sb2);
        sb2.append(": ");
        z8.u.i0(collectionC, sb2, ", ", null, null, 0, null, new u(this), 0x3c, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String t0(String str) {
        return h1().f(str);
    }

    private final boolean t1(r0 r0Var) {
        return z9.h.s(r0Var) || !r0Var.getAnnotations().isEmpty();
    }

    /* R967 B89 source projection of DEX static synthetic accessor n0. */
    @SuppressWarnings("unchecked")
    static <T extends Throwable> CharSequence n0(w wVar, r0 r0Var) throws T {
        try {
            return t2(wVar, r0Var);
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final CharSequence t2(w wVar, r0 r0Var) throws IOException {
        m9.t.b(r0Var);
        return wVar.S(r0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w u0(w wVar) {
        n nVarU = wVar.U(v.f13010p);
        m9.t.c(nVarU, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (w) nVarU;
    }

    private final ca.e0 u1(ca.d0 d0Var) {
        if (d0Var instanceof ca.e) {
            return ((ca.e) d0Var).k() == ca.f.INTERFACE ? ca.e0.ABSTRACT : ca.e0.FINAL;
        }
        ca.m mVarB = d0Var.b();
        ca.e eVar = mVarB instanceof ca.e ? (ca.e) mVarB : null;
        if (eVar == null) {
            return ca.e0.FINAL;
        }
        if (!(d0Var instanceof ca.b)) {
            return ca.e0.FINAL;
        }
        ca.b bVar = (ca.b) d0Var;
        Collection collectionF = bVar.f();
        m9.t.d(collectionF, "getOverriddenDescriptors(...)");
        if (!collectionF.isEmpty() && eVar.q() != ca.e0.FINAL) {
            return ca.e0.OPEN;
        }
        if (eVar.k() != ca.f.INTERFACE || m9.t.a(bVar.h(), ca.t.f7185a)) {
            return ca.e0.FINAL;
        }
        ca.e0 e0VarQ = bVar.q();
        ca.e0 e0Var = ca.e0.ABSTRACT;
        return e0VarQ == e0Var ? e0Var : ca.e0.OPEN;
    }

    private final void u2(ca.z zVar, StringBuilder sb2) throws IOException {
        d2(sb2, zVar.x(), "suspend");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 v0(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.b(z8.x0.j(yVar.m(), z8.u.o(z9.o.a.C, z9.o.a.D)));
        return n0.f23721a;
    }

    private final boolean v1(da.c cVar) {
        return m9.t.a(cVar.e(), z9.o.a.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v2(k1 k1Var, StringBuilder sb2) {
        D1(this, sb2, k1Var, null, 2, null);
        ca.u uVarH = k1Var.h();
        m9.t.d(uVarH, "getVisibility(...)");
        J2(uVarH, sb2);
        Z1(k1Var, sb2);
        sb2.append(X1("typealias"));
        sb2.append(" ");
        e2(k1Var, sb2, true);
        List listZ = k1Var.z();
        m9.t.d(listZ, "getDeclaredTypeParameters(...)");
        D2(listZ, sb2, false);
        E1(k1Var, sb2);
        sb2.append(" = ");
        sb2.append(S(k1Var.j0()));
    }

    private final String w1() {
        return t0("<");
    }

    private final boolean x1(ca.b bVar) {
        return !bVar.f().isEmpty();
    }

    private final void y1(StringBuilder sb2, yb.a aVar) {
        h0 h0VarH1 = h1();
        h0 h0Var = h0.HTML;
        if (h0VarH1 == h0Var) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("from: ");
        g2(sb2, aVar.f1());
        sb2.append(" */");
        if (h1() == h0Var) {
            sb2.append("</i></font>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object y2(r0 r0Var) {
        m9.t.e(r0Var, "it");
        return r0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z1(x0 x0Var, StringBuilder sb2) throws IOException {
        Z1(x0Var, sb2);
    }

    private final void z2(StringBuilder sb2, r0 r0Var, u1 u1Var) {
        w0 w0VarD = p1.d(r0Var);
        if (w0VarD != null) {
            l2(sb2, w0VarD);
        } else {
            sb2.append(x2(u1Var));
            sb2.append(w2(r0Var.R0()));
        }
    }

    public boolean A0() {
        return this.f13011m.y();
    }

    public jb.b B0() {
        return this.f13011m.z();
    }

    public l9.l C0() {
        return this.f13011m.A();
    }

    public boolean D0() {
        return this.f13011m.B();
    }

    public Set E0() {
        return this.f13011m.C();
    }

    public boolean G0() {
        return this.f13011m.D();
    }

    public boolean H0() {
        return this.f13011m.E();
    }

    public String H1(ca.h hVar) {
        m9.t.e(hVar, "klass");
        return ac.l.m(hVar) ? hVar.o().toString() : B0().a(hVar, this);
    }

    public boolean I0() {
        return this.f13011m.F();
    }

    public boolean J0() {
        return this.f13011m.G();
    }

    public boolean K0() {
        return this.f13011m.H();
    }

    public Set L0() {
        return this.f13011m.I();
    }

    @Override // jb.n
    public String M(ca.m mVar) throws IOException {
        m9.t.e(mVar, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        mVar.s0(new a(), sb2);
        if (n1()) {
            p0(sb2, mVar);
        }
        return sb2.toString();
    }

    public boolean M0() {
        return this.f13011m.J();
    }

    @Override // jb.n
    public String N(da.c cVar, da.e eVar) {
        m9.t.e(cVar, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (eVar != null) {
            sb2.append(eVar.f() + ':');
        }
        r0 type = cVar.getType();
        sb2.append(S(type));
        if (H0()) {
            List listB1 = B1(cVar);
            if (I0() || !listB1.isEmpty()) {
                z8.u.i0(listB1, sb2, ", ", "(", ")", 0, null, null, 0x70, null);
            }
        }
        if (m1() && (v0.a(type) || (type.T0().d() instanceof m0.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    public final b0 N0() {
        return this.f13011m;
    }

    public e0 O0() {
        return this.f13011m.K();
    }

    @Override // jb.n
    public String P(String str, String str2, z9.i iVar) {
        m9.t.e(str, "lowerRendered");
        m9.t.e(str2, "upperRendered");
        m9.t.e(iVar, "builtIns");
        if (j0.j(str, str2)) {
            if (!lc.p.O(str2, "(", false, 2, null)) {
                return str + '!';
            }
            return '(' + str + ")!";
        }
        String strD = j0.d(str, str2, new p(this, iVar), new q(this, iVar), new c(this));
        if (strD != null) {
            return strD;
        }
        return '(' + str + ".." + str2 + ')';
    }

    public f0 P0() {
        return this.f13011m.L();
    }

    @Override // jb.n
    public String Q(gb.d dVar) {
        m9.t.e(dVar, "fqName");
        return T1(dVar.h());
    }

    public boolean Q0() {
        return this.f13011m.M();
    }

    @Override // jb.n
    public String R(gb.f fVar, boolean z10) {
        m9.t.e(fVar, "name");
        String strT0 = t0(j0.c(fVar));
        if (!z0() || h1() != h0.HTML || !z10) {
            return strT0;
        }
        return "<b>" + strT0 + "</b>";
    }

    public boolean R0() {
        return this.f13011m.N();
    }

    @Override // jb.n
    public String S(r0 r0Var) {
        m9.t.e(r0Var, "type");
        StringBuilder sb2 = new StringBuilder();
        f2(sb2, (r0) i1().m(r0Var));
        return sb2.toString();
    }

    public g0 S0() {
        return this.f13011m.O();
    }

    @Override // jb.n
    public String T(a2 a2Var) {
        m9.t.e(a2Var, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        q0(sb2, z8.u.e(a2Var));
        return sb2.toString();
    }

    public boolean T0() {
        return this.f13011m.Q();
    }

    public boolean U0() {
        return this.f13011m.R();
    }

    public boolean V0() {
        return this.f13011m.S();
    }

    public boolean W0() {
        return this.f13011m.T();
    }

    public boolean X0() {
        return this.f13011m.U();
    }

    public boolean Y0() {
        return this.f13011m.V();
    }

    public boolean Z0() {
        return this.f13011m.W();
    }

    @Override // jb.y
    public void a(h0 h0Var) {
        m9.t.e(h0Var, "<set-?>");
        this.f13011m.a(h0Var);
    }

    public boolean a1() {
        return this.f13011m.X();
    }

    public String a2(String str) {
        m9.t.e(str, "message");
        int i10 = b.f13015a[h1().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new y8.t();
        }
        return "<i>" + str + "</i>";
    }

    @Override // jb.y
    public void b(Set set) {
        m9.t.e(set, "<set-?>");
        this.f13011m.b(set);
    }

    public boolean b1() {
        return this.f13011m.Y();
    }

    @Override // jb.y
    public void c(boolean z10) {
        this.f13011m.c(z10);
    }

    public boolean c1() {
        return this.f13011m.Z();
    }

    @Override // jb.y
    public void d(Set set) {
        m9.t.e(set, "<set-?>");
        this.f13011m.d(set);
    }

    public boolean d1() {
        return this.f13011m.a0();
    }

    @Override // jb.y
    public void e(boolean z10) {
        this.f13011m.e(z10);
    }

    public boolean e1() {
        return this.f13011m.b0();
    }

    @Override // jb.y
    public boolean f() {
        return this.f13011m.f();
    }

    public boolean f1() {
        return this.f13011m.c0();
    }

    @Override // jb.y
    public void g(jb.b bVar) {
        m9.t.e(bVar, "<set-?>");
        this.f13011m.g(bVar);
    }

    public boolean g1() {
        return this.f13011m.d0();
    }

    @Override // jb.y
    public void h(boolean z10) {
        this.f13011m.h(z10);
    }

    public h0 h1() {
        return this.f13011m.e0();
    }

    @Override // jb.y
    public void i(boolean z10) {
        this.f13011m.i(z10);
    }

    public l9.l i1() {
        return this.f13011m.f0();
    }

    @Override // jb.y
    public void j(boolean z10) {
        this.f13011m.j(z10);
    }

    public boolean j1() {
        return this.f13011m.g0();
    }

    @Override // jb.y
    public void k(boolean z10) {
        this.f13011m.k(z10);
    }

    public boolean k1() {
        return this.f13011m.h0();
    }

    @Override // jb.y
    public void l(f0 f0Var) {
        m9.t.e(f0Var, "<set-?>");
        this.f13011m.l(f0Var);
    }

    public n.b l1() {
        return this.f13011m.i0();
    }

    @Override // jb.y
    public Set m() {
        return this.f13011m.m();
    }

    public boolean m1() {
        return this.f13011m.j0();
    }

    @Override // jb.y
    public boolean n() {
        return this.f13011m.n();
    }

    public boolean n1() {
        return this.f13011m.k0();
    }

    @Override // jb.y
    public jb.a o() {
        return this.f13011m.o();
    }

    public boolean o1() {
        return this.f13011m.l0();
    }

    @Override // jb.y
    public void p(boolean z10) {
        this.f13011m.p(z10);
    }

    public boolean p1() {
        return this.f13011m.m0();
    }

    public boolean q1() {
        return this.f13011m.n0();
    }

    public boolean r1() {
        return this.f13011m.o0();
    }

    public boolean w0() {
        return this.f13011m.u();
    }

    public String w2(List list) {
        m9.t.e(list, "typeArguments");
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(w1());
        q0(sb2, list);
        sb2.append(s1());
        return sb2.toString();
    }

    public boolean x0() {
        return this.f13011m.v();
    }

    public String x2(u1 u1Var) {
        m9.t.e(u1Var, "typeConstructor");
        ca.h hVarD = u1Var.d();
        if ((hVarD instanceof l1) || (hVarD instanceof ca.e) || (hVarD instanceof k1)) {
            return H1(hVarD);
        }
        if (hVarD == null) {
            return u1Var instanceof q0 ? ((q0) u1Var).o(r.f13006p) : u1Var.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + hVarD.getClass()).toString());
    }

    public l9.l y0() {
        return this.f13011m.w();
    }

    public boolean z0() {
        return this.f13011m.x();
    }
}
