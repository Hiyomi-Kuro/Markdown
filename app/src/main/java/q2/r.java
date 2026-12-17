package q2;

import j2.e2;
import j2.f1;
import j2.f2;
import j2.g2;
import j2.__NativeAlias_h1_bf2635;
import j2.__NativeAlias_j1_bf2635;
import j2.n0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k1.n.c f16704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n0 f16706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f16707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f16709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f16710g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f f16711q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f fVar) {
            super(1);
            this.f16711q = fVar;
        }

        public final void a(b0 b0Var) {
            z.M(b0Var, this.f16711q.p());
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((b0) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f16712q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f16712q = str;
        }

        public final void a(b0 b0Var) {
            z.F(b0Var, this.f16712q);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((b0) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends k1.n.c implements j2.f2 {
        final /* synthetic */ l9.l D;

        c(l9.l lVar) {
            this.D = lVar;
        }

        @Override // j2.f2
        public /* synthetic */ boolean L() {
            return e2.c(this);
        }

        @Override // j2.f2
        public void f0(b0 b0Var) {
            this.D.m(b0Var);
        }

        @Override // j2.f2
        public /* synthetic */ boolean s1() {
            return e2.b(this);
        }

        @Override // j2.f2
        public /* synthetic */ boolean t0() {
            return e2.a(this);
        }
    }

    public r(k1.n.c cVar, boolean z10, n0 n0Var, k kVar) {
        this.f16704a = cVar;
        this.f16705b = z10;
        this.f16706c = n0Var;
        this.f16707d = kVar;
        this.f16710g = n0Var.v();
    }

    private final boolean A() {
        return this.f16705b && this.f16707d.x();
    }

    private final void D(List list, k kVar) {
        if (this.f16707d.w()) {
            return;
        }
        F(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            r rVar = (r) list.get(size2);
            if (!rVar.A()) {
                kVar.y(rVar.f16707d);
                rVar.D(list, kVar);
            }
        }
    }

    public static /* synthetic */ List F(r rVar, List list, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return rVar.E(list, z10, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v7 */
    private final q1.g a(h2.q qVar) {
        r rVarT = t();
        if (rVarT == null) {
            return q1.g.f16611e.a();
        }
        f1 f1VarS0 = rVarT.f16706c.s0();
        int iA = __NativeAlias_j1_bf2635.a(8);
        j2.f2 f2Var = null;
        if ((j2.f1.c(f1VarS0) & iA) != 0) {
            k1.n.c cVarK = f1VarS0.k();
            search: while (cVarK != null) {
                if ((cVarK.D1() & iA) != 0) {
                    k1.n.c current = cVarK;
                    z0.c pending = null;
                    while (current != null) {
                        if (current instanceof j2.f2) {
                            j2.f2 candidate = (j2.f2) current;
                            if (candidate.L()) {
                                f2Var = candidate;
                                break search;
                            }
                        } else if ((current.D1() & iA) != 0 && current instanceof j2.n) {
                            k1.n.c child = ((j2.n) current).f2();
                            int childCount = 0;
                            while (child != null) {
                                if ((child.D1() & iA) != 0) {
                                    childCount++;
                                    if (childCount == 1) {
                                        current = child;
                                    } else {
                                        if (pending == null) {
                                            pending = new z0.c(new k1.n.c[16], 0);
                                        }
                                        if (current != null) {
                                            pending.b(current);
                                            current = null;
                                        }
                                        pending.b(child);
                                    }
                                }
                                child = child.z1();
                            }
                            if (childCount == 1) {
                                continue;
                            }
                        }
                        current = j2.l.i(pending);
                    }
                }
                if ((cVarK.y1() & iA) == 0) {
                    break;
                }
                cVarK = cVarK.z1();
            }
        }
        __NativeAlias_h1_bf2635 h1VarK = f2Var != null ? j2.l.k(f2Var, __NativeAlias_j1_bf2635.a(8)) : null;
        return h1VarK == null ? rVarT.a(qVar) : h2.p.a(h1VarK, qVar, false, 2, null);
    }

    private final void c(List list) {
        f fVarF = s.f(this);
        if (fVarF != null && this.f16707d.x() && !list.isEmpty()) {
            list.add(d(fVarF, new a(fVarF)));
        }
        k kVar = this.f16707d;
        w wVar = w.f16720a;
        if (kVar.j(wVar.d()) && !list.isEmpty() && this.f16707d.x()) {
            List list2 = (List) l.a(this.f16707d, wVar.d());
            String str = list2 != null ? (String) z8.u.d0(list2) : null;
            if (str != null) {
                list.add(0, d(null, new b(str)));
            }
        }
    }

    private final r d(f fVar, l9.l lVar) {
        k kVar = new k();
        kVar.A(false);
        kVar.z(false);
        lVar.m(kVar);
        r rVar = new r(new c(lVar), false, new n0(true, fVar != null ? s.g(this) : s.e(this)), kVar);
        rVar.f16708e = true;
        rVar.f16709f = this;
        return rVar;
    }

    private final void e(n0 n0Var, List list, boolean z10) {
        z0.c cVarG0 = n0Var.G0();
        Object[] objArr = cVarG0.f24249p;
        int iN = cVarG0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var2 = (n0) objArr[i10];
            if (n0Var2.f() && (z10 || !n0Var2.w())) {
                if (n0Var2.s0().p(__NativeAlias_j1_bf2635.a(8))) {
                    list.add(s.a(n0Var2, this.f16705b));
                } else {
                    e(n0Var2, list, z10);
                }
            }
        }
    }

    private final List g(List list, List list2) {
        F(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            r rVar = (r) list.get(size2);
            if (rVar.A()) {
                list2.add(rVar);
            } else if (!rVar.f16707d.w()) {
                rVar.g(list, list2);
            }
        }
        return list2;
    }

    static /* synthetic */ List h(r rVar, List list, List list2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list2 = new ArrayList();
        }
        return rVar.g(list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v10 */
    private final j2.f2 i() {
        f1 f1VarS0 = this.f16706c.s0();
        int iA = __NativeAlias_j1_bf2635.a(8);
        if ((j2.f1.c(f1VarS0) & iA) == 0) {
            return null;
        }
        boolean preferSemanticsNode = this.f16707d.x();
        j2.f2 first = null;
        k1.n.c currentRoot = f1VarS0.k();
        while (currentRoot != null) {
            if ((currentRoot.D1() & iA) != 0) {
                k1.n.c current = currentRoot;
                z0.c pending = null;
                while (current != null) {
                    if (current instanceof j2.f2) {
                        j2.f2 candidate = (j2.f2) current;
                        if (candidate.L()) {
                            if (!preferSemanticsNode || candidate.s1()) {
                                return candidate;
                            }
                            if (first == null) {
                                first = candidate;
                            }
                        }
                    } else if ((current.D1() & iA) != 0 && current instanceof j2.n) {
                        k1.n.c child = ((j2.n) current).f2();
                        int childCount = 0;
                        while (child != null) {
                            if ((child.D1() & iA) != 0) {
                                childCount++;
                                if (childCount == 1) {
                                    current = child;
                                } else {
                                    if (pending == null) {
                                        pending = new z0.c(new k1.n.c[16], 0);
                                    }
                                    if (current != null) {
                                        pending.b(current);
                                        current = null;
                                    }
                                    pending.b(child);
                                }
                            }
                            child = child.z1();
                        }
                        if (childCount == 1) {
                            continue;
                        }
                    }
                    current = j2.l.i(pending);
                }
            }
            if ((currentRoot.y1() & iA) == 0) {
                break;
            }
            currentRoot = currentRoot.z1();
        }
        return first;
    }

    public static /* synthetic */ List o(r rVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = !rVar.f16705b;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return rVar.n(z10, z11, z12);
    }

    public final boolean B() {
        __NativeAlias_h1_bf2635 h1VarF = f();
        if (h1VarF != null) {
            return h1VarF.K2();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final boolean C() {
        if (this.f16708e || !v().isEmpty()) {
            return false;
        }
        n0 n0VarZ0 = this.f16706c.z0();
        while (n0VarZ0 != null) {
            k kVarC = n0VarZ0.c();
            if (kVarC != null && kVarC.x()) {
                if (n0VarZ0 == null) {
                    return true;
                }
                return false;
            }
            n0VarZ0 = n0VarZ0.z0();
        }
        n0VarZ0 = null;
        if (n0VarZ0 == null) {
            return true;
        }
        return false;
    }

    public final List E(List list, boolean z10, boolean z11) {
        if (this.f16708e) {
            return z8.u.l();
        }
        e(this.f16706c, list, z11);
        if (z10) {
            c(list);
        }
        return list;
    }

    public final r b() {
        return new r(this.f16704a, true, this.f16706c, this.f16707d);
    }

    public final __NativeAlias_h1_bf2635 f() {
        __NativeAlias_h1_bf2635 h1VarK;
        if (!this.f16708e) {
            j2.f2 f2VarI = i();
            return (f2VarI == null || (h1VarK = j2.l.k(f2VarI, __NativeAlias_j1_bf2635.a(8))) == null) ? this.f16706c.X() : h1VarK;
        }
        r rVarT = t();
        if (rVarT != null) {
            return rVarT.f();
        }
        return null;
    }

    public final q1.g j() {
        h2.q qVarT;
        __NativeAlias_h1_bf2635 h1VarF = f();
        if (h1VarF != null) {
            if (!h1VarF.f()) {
                h1VarF = null;
            }
            if (h1VarF != null && (qVarT = h1VarF.t()) != null) {
                return a(qVarT);
            }
        }
        return q1.g.f16611e.a();
    }

    public final q1.g k() {
        q1.g gVarB;
        __NativeAlias_h1_bf2635 h1VarF = f();
        if (h1VarF != null) {
            if (!h1VarF.f()) {
                h1VarF = null;
            }
            if (h1VarF != null && (gVarB = h2.r.b(h1VarF)) != null) {
                return gVarB;
            }
        }
        return q1.g.f16611e.a();
    }

    public final q1.g l() {
        q1.g gVarC;
        __NativeAlias_h1_bf2635 h1VarF = f();
        if (h1VarF != null) {
            if (!h1VarF.f()) {
                h1VarF = null;
            }
            if (h1VarF != null && (gVarC = h2.r.c(h1VarF)) != null) {
                return gVarC;
            }
        }
        return q1.g.f16611e.a();
    }

    public final List m() {
        return o(this, false, false, false, 7, null);
    }

    public final List n(boolean z10, boolean z11, boolean z12) {
        if (!z10 && this.f16707d.w()) {
            return z8.u.l();
        }
        ArrayList arrayList = new ArrayList();
        return A() ? h(this, arrayList, null, 2, null) : E(arrayList, z11, z12);
    }

    public final k p() {
        if (!A()) {
            return this.f16707d;
        }
        k kVarP = this.f16707d.p();
        D(new ArrayList(), kVarP);
        return kVarP;
    }

    public final int q() {
        return this.f16710g;
    }

    public final h2.u r() {
        return this.f16706c;
    }

    public final n0 s() {
        return this.f16706c;
    }

    public final r t() {
        r rVar = this.f16709f;
        if (rVar != null) {
            return rVar;
        }
        n0 n0Var = null;
        if (this.f16705b) {
            n0Var = this.f16706c.z0();
            while (n0Var != null) {
                k kVar = n0Var.c();
                if (kVar != null && kVar.x()) {
                    break;
                }
                n0Var = n0Var.z0();
            }
        }
        if (n0Var == null) {
            n0Var = this.f16706c.z0();
            int iA = __NativeAlias_j1_bf2635.a(8);
            while (n0Var != null && !n0Var.s0().p(iA)) {
                n0Var = n0Var.z0();
            }
        }
        if (n0Var == null) {
            return null;
        }
        return s.a(n0Var, this.f16705b);
    }

    public final long u() {
        __NativeAlias_h1_bf2635 h1VarF = f();
        if (h1VarF != null) {
            if (!h1VarF.f()) {
                h1VarF = null;
            }
            if (h1VarF != null) {
                return h2.r.e(h1VarF);
            }
        }
        return q1.e.f16606b.c();
    }

    public final List v() {
        return o(this, false, true, false, 4, null);
    }

    public final long w() {
        __NativeAlias_h1_bf2635 h1VarF = f();
        return h1VarF != null ? h1VarF.a() : f3.t.f10015b.a();
    }

    public final q1.g x() {
        j2.f2 f2VarI = i();
        return f2VarI == null ? this.f16706c.X().l3() : g2.c(f2VarI.B(), g2.a(this.f16707d));
    }

    public final k y() {
        return this.f16707d;
    }

    public final boolean z() {
        return this.f16708e;
    }
}
