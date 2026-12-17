package h1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p.b1;
import x0.a3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d extends l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f11352p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f11353q = 8;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f11354r = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l9.l f11355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l9.l f11356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p.p0 f11358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f11359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q f11360l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f11361m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11362n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11363o;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public d(long j10, q qVar, l9.l lVar, l9.l lVar2) {
        super(j10, qVar, null);
        this.f11355g = lVar;
        this.f11356h = lVar2;
        this.f11360l = q.f11436t.a();
        this.f11361m = f11354r;
        this.f11362n = 1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[LOOP:0: B:7:0x001e->B:24:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[EDGE_INSN: B:28:0x007f->B:25:0x007f BREAK  A[LOOP:0: B:7:0x001e->B:24:0x007c], SYNTHETIC] */
    private final void A() {
        p.p0 p0VarE = E();
        if (p0VarE != null) {
            S();
            Q(null);
            long jI = i();
            Object[] objArr = p0VarE.f15256b;
            long[] jArr = p0VarE.f15255a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                for (o0 o0VarE = ((m0) objArr[(i10 << 3) + i12]).e(); o0VarE != null; o0VarE = o0VarE.e()) {
                                    if (o0VarE.f() == jI || z8.u.V(this.f11360l, Long.valueOf(o0VarE.f()))) {
                                        o0VarE.h(w.m());
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        b();
    }

    private final void O() {
        int length = this.f11361m.length;
        for (int i10 = 0; i10 < length; i10++) {
            w.f0(this.f11361m[i10]);
        }
    }

    private final void S() {
        if (this.f11363o) {
            a3.b("Unsupported operation on a snapshot that has been applied");
        }
    }

    private final void T() {
        if (!this.f11363o || l.a((l) this) >= 0) {
            return;
        }
        a3.b("Unsupported operation on a disposed or applied snapshot");
    }

    public final void B() {
        long j10;
        K(i());
        y8.n0 n0Var = y8.n0.f23721a;
        if (D() || e()) {
            return;
        }
        long jI = i();
        synchronized (w.O()) {
            long j11 = w.n();
            j10 = 1;
            w.A(w.n() + j10);
            v(j11);
            w.B(w.o().w(i()));
        }
        u(w.E(f(), jI + j10, i()));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017a A[EDGE_INSN: B:102:0x017a->B:77:0x017a BREAK  A[LOOP:4: B:66:0x014b->B:76:0x0177], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[Catch: all -> 0x012d, LOOP:2: B:48:0x0105->B:60:0x0138, LOOP_END, TryCatch #1 {all -> 0x012d, blocks: (B:43:0x00e9, B:45:0x00f9, B:48:0x0105, B:50:0x0111, B:52:0x011b, B:54:0x0121, B:57:0x0130, B:63:0x0141, B:66:0x014b, B:68:0x0155, B:70:0x015f, B:72:0x0165, B:73:0x016f, B:76:0x0177, B:77:0x017a, B:79:0x017e, B:81:0x0185, B:82:0x0191, B:60:0x0138), top: B:92:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177 A[Catch: all -> 0x012d, LOOP:4: B:66:0x014b->B:76:0x0177, LOOP_END, TryCatch #1 {all -> 0x012d, blocks: (B:43:0x00e9, B:45:0x00f9, B:48:0x0105, B:50:0x0111, B:52:0x011b, B:54:0x0121, B:57:0x0130, B:63:0x0141, B:66:0x014b, B:68:0x0155, B:70:0x015f, B:72:0x0165, B:73:0x016f, B:76:0x0177, B:77:0x017a, B:79:0x017e, B:81:0x0185, B:82:0x0191, B:60:0x0138), top: B:92:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x013f A[EDGE_INSN: B:97:0x013f->B:62:0x013f BREAK  A[LOOP:2: B:48:0x0105->B:60:0x0138], SYNTHETIC] */
    public n C() {
        Map mapY;
        List list;
        p.p0 p0VarE;
        long j10;
        long j11;
        p.p0 p0VarE2 = E();
        if (p0VarE2 != null) {
            b bVar = w.k();
            mapY = w.Y(bVar.i(), this, w.o().s(bVar.i()));
        } else {
            mapY = null;
        }
        List listL = z8.u.l();
        synchronized (w.O()) {
            try {
                w.o0(this);
                if (p0VarE2 == null || p0VarE2.c() == 0) {
                    c();
                    b bVar2 = w.k();
                    p.p0 p0VarE3 = bVar2.E();
                    w.h0(bVar2, w.j());
                    if (p0VarE3 == null || !p0VarE3.e()) {
                        list = listL;
                        p0VarE = null;
                    } else {
                        list = w.i();
                        p0VarE = p0VarE3;
                    }
                } else {
                    b bVar3 = w.k();
                    n nVarJ = J(w.n(), p0VarE2, mapY, w.o().s(bVar3.i()));
                    if (!m9.t.a(nVarJ, n.b.f11420a)) {
                        return nVarJ;
                    }
                    c();
                    p0VarE = bVar3.E();
                    w.h0(bVar3, w.j());
                    Q(null);
                    bVar3.Q(null);
                    list = w.i();
                }
                y8.n0 n0Var = y8.n0.f23721a;
                this.f11363o = true;
                if (p0VarE != null) {
                    Set setA = z0.f.a(p0VarE);
                    if (!setA.isEmpty()) {
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((l9.p) list.get(i10)).u(setA, this);
                        }
                    }
                }
                if (p0VarE2 != null && p0VarE2.e()) {
                    Set setA2 = z0.f.a(p0VarE2);
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((l9.p) list.get(i11)).u(setA2, this);
                    }
                }
                i1.b.c(this, p0VarE2);
                synchronized (w.O()) {
                    try {
                        r();
                        w.H();
                        if (p0VarE != null) {
                            Object[] objArr = p0VarE.f15256b;
                            long[] jArr = p0VarE.f15255a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i12 = 0;
                                j10 = 128;
                                while (true) {
                                    long j12 = jArr[i12];
                                    j11 = 255;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length) {
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j12 & 255) < 128) {
                                                w.t((m0) objArr[(i12 << 3) + i14]);
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                        if (i12 != length) {
                                            break;
                                        }
                                        i12++;
                                    }
                                }
                            } else {
                                j10 = 128;
                                j11 = 255;
                            }
                        } else {
                            j10 = 128;
                            j11 = 255;
                        }
                        if (p0VarE2 != null) {
                            Object[] objArr2 = p0VarE2.f15256b;
                            long[] jArr2 = p0VarE2.f15255a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j13 = jArr2[i15];
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i15 != length2) {
                                            break;
                                        }
                                        i15++;
                                    } else {
                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            if ((j13 & j11) < j10) {
                                                w.t((m0) objArr2[(i15 << 3) + i17]);
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i16 != 8) {
                                            break;
                                        }
                                        if (i15 != length2) {
                                            break;
                                        }
                                        i15++;
                                    }
                                }
                            }
                        }
                        List list2 = this.f11359k;
                        if (list2 != null) {
                            int size3 = list2.size();
                            for (int i18 = 0; i18 < size3; i18++) {
                                w.t((m0) list2.get(i18));
                            }
                        }
                        this.f11359k = null;
                        y8.n0 n0Var2 = y8.n0.f23721a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return n.b.f11420a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean D() {
        return this.f11363o;
    }

    public p.p0 E() {
        return this.f11358j;
    }

    public final q F() {
        return this.f11360l;
    }

    public final int[] G() {
        return this.f11361m;
    }

    @Override // h1.l
    /* JADX INFO: renamed from: H */
    public l9.l g() {
        return this.f11355g;
    }

    public boolean I() {
        p.p0 p0VarE = E();
        return p0VarE != null && p0VarE.e();
    }

    public final n J(long j10, p.p0 p0Var, Map map, q qVar) {
        q qVar2;
        Object[] objArr;
        long[] jArr;
        q qVar3;
        Object[] objArr2;
        long[] jArr2;
        long j11;
        int i10;
        char c10;
        o0 o0VarR;
        q qVarV = f().w(i()).v(this.f11360l);
        Object[] objArr3 = p0Var.f15256b;
        long[] jArr3 = p0Var.f15255a;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        List listU0 = null;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j12 = jArr3[i11];
                List arrayList2 = listU0;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j12 & 255) < 128) {
                            c10 = '\b';
                            m0 m0Var = (m0) objArr3[(i11 << 3) + i13];
                            objArr2 = objArr3;
                            o0 o0VarE = m0Var.e();
                            jArr2 = jArr3;
                            ArrayList arrayList3 = arrayList;
                            o0 o0VarD0 = w.d0(o0VarE, j10, qVar);
                            if (o0VarD0 == null) {
                                j11 = j12;
                            } else {
                                j11 = j12;
                                o0 o0VarD1 = w.d0(o0VarE, i(), qVarV);
                                if (o0VarD1 != null && o0VarD1.f() != r.c(1) && !m9.t.a(o0VarD0, o0VarD1)) {
                                    i10 = i13;
                                    qVar3 = qVarV;
                                    o0 o0VarD2 = w.d0(o0VarE, i(), f());
                                    if (o0VarD2 == null) {
                                        w.c0();
                                        throw new y8.k();
                                    }
                                    if (map == null || (o0VarR = (o0) map.get(o0VarD0)) == null) {
                                        o0VarR = m0Var.r(o0VarD1, o0VarD0, o0VarD2);
                                    }
                                    if (o0VarR == null) {
                                        return new n.a(this);
                                    }
                                    if (!m9.t.a(o0VarR, o0VarD2)) {
                                        if (m9.t.a(o0VarR, o0VarD0)) {
                                            ArrayList arrayList4 = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList4.add(y8.c0.a(m0Var, o0VarD0.d(i())));
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            List list = arrayList2;
                                            list.add(m0Var);
                                            arrayList = arrayList4;
                                            arrayList2 = list;
                                        } else {
                                            arrayList = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList.add(!m9.t.a(o0VarR, o0VarD1) ? y8.c0.a(m0Var, o0VarR) : y8.c0.a(m0Var, o0VarD1.d(i())));
                                        }
                                    }
                                }
                                arrayList = arrayList3;
                            }
                            qVar3 = qVarV;
                            i10 = i13;
                            arrayList = arrayList3;
                        } else {
                            qVar3 = qVarV;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            j11 = j12;
                            i10 = i13;
                            c10 = '\b';
                        }
                        j12 = j11 >> c10;
                        i13 = i10 + 1;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        qVarV = qVar3;
                    }
                    qVar2 = qVarV;
                    objArr = objArr3;
                    jArr = jArr3;
                    ArrayList arrayList5 = arrayList;
                    if (i12 != 8) {
                        listU0 = arrayList2;
                        arrayList = arrayList5;
                        break;
                    }
                    arrayList = arrayList5;
                } else {
                    qVar2 = qVarV;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                listU0 = arrayList2;
                if (i11 == length) {
                    break;
                }
                i11++;
                objArr3 = objArr;
                jArr3 = jArr;
                qVarV = qVar2;
            }
        }
        if (arrayList != null) {
            B();
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                y8.v vVar = (y8.v) arrayList.get(i14);
                m0 m0Var2 = (m0) vVar.a();
                o0 o0Var = (o0) vVar.b();
                o0Var.h(j10);
                synchronized (w.O()) {
                    o0Var.g(m0Var2.e());
                    m0Var2.p(o0Var);
                    y8.n0 n0Var = y8.n0.f23721a;
                }
            }
        }
        if (listU0 != null) {
            int size2 = listU0.size();
            for (int i15 = 0; i15 < size2; i15++) {
                p0Var.y((m0) listU0.get(i15));
            }
            List list2 = this.f11359k;
            if (list2 != null) {
                listU0 = z8.u.u0(list2, listU0);
            }
            this.f11359k = listU0;
        }
        return n.b.f11420a;
    }

    public final void K(long j10) {
        synchronized (w.O()) {
            this.f11360l = this.f11360l.w(j10);
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public final void L(q qVar) {
        synchronized (w.O()) {
            this.f11360l = this.f11360l.v(qVar);
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public final void M(int i10) {
        if (i10 >= 0) {
            this.f11361m = z8.n.w(this.f11361m, i10);
        }
    }

    public final void N(int[] iArr) {
        if (iArr.length == 0) {
            return;
        }
        int[] iArr2 = this.f11361m;
        if (iArr2.length != 0) {
            iArr = z8.n.x(iArr2, iArr);
        }
        this.f11361m = iArr;
    }

    public final void P(boolean z10) {
        this.f11363o = z10;
    }

    public void Q(p.p0 p0Var) {
        this.f11358j = p0Var;
    }

    public d R(l9.l lVar, l9.l lVar2) {
        Map map;
        long j10;
        e eVar;
        z();
        T();
        a1.f fVar = i1.b.a();
        l9.l lVar3 = lVar;
        l9.l lVarB = lVar2;
        if (fVar != null) {
            y8.v vVarE = i1.b.e(fVar, this, false, lVar3, lVarB);
            i1.a aVar = (i1.a) vVarE.c();
            l9.l lVarA = aVar.a();
            lVarB = aVar.b();
            map = (Map) vVarE.d();
            lVar3 = lVarA;
        } else {
            map = null;
        }
        K(i());
        synchronized (w.O()) {
            long j11 = w.n();
            j10 = 1;
            w.A(w.n() + j10);
            w.B(w.o().w(j11));
            q qVarF = f();
            u(qVarF.w(j11));
            eVar = new e(j11, w.E(qVarF, i() + j10, j11), w.Q(lVar3, g(), false, 4, null), w.S(lVarB, k()), this);
        }
        if (!D() && !e()) {
            long jI = i();
            synchronized (w.O()) {
                long j12 = w.n();
                w.A(w.n() + j10);
                v(j12);
                w.B(w.o().w(i()));
                y8.n0 n0Var = y8.n0.f23721a;
            }
            u(w.E(f(), jI + j10, i()));
        }
        if (fVar != null) {
            i1.b.b(fVar, this, eVar, map);
        }
        return eVar;
    }

    @Override // h1.l
    public void c() {
        w.B(w.o().s(i()).r(this.f11360l));
    }

    @Override // h1.l
    public void d() {
        if (e()) {
            return;
        }
        super.d();
        n(this);
        i1.b.d(this);
    }

    @Override // h1.l
    public boolean h() {
        return false;
    }

    @Override // h1.l
    public int j() {
        return this.f11357i;
    }

    @Override // h1.l
    public l9.l k() {
        return this.f11356h;
    }

    @Override // h1.l
    public void m(l lVar) {
        this.f11362n++;
    }

    @Override // h1.l
    public void n(l lVar) {
        if (!(this.f11362n > 0)) {
            a3.a("no pending nested snapshots");
        }
        int i10 = this.f11362n - 1;
        this.f11362n = i10;
        if (i10 != 0 || this.f11363o) {
            return;
        }
        A();
    }

    @Override // h1.l
    public void o() {
        if (this.f11363o || e()) {
            return;
        }
        B();
    }

    @Override // h1.l
    public void p(m0 m0Var) {
        p.p0 p0VarE = E();
        if (p0VarE == null) {
            p0VarE = b1.b();
            Q(p0VarE);
        }
        p0VarE.h(m0Var);
    }

    @Override // h1.l
    public void r() {
        O();
        super.r();
    }

    @Override // h1.l
    public void w(int i10) {
        this.f11357i = i10;
    }

    @Override // h1.l
    public l x(l9.l lVar) {
        Map map;
        long j10;
        f fVar;
        z();
        T();
        long jI = i();
        d dVar = this instanceof b ? null : this;
        a1.f fVar2 = i1.b.a();
        l9.l lVar2 = lVar;
        if (fVar2 != null) {
            y8.v vVarE = i1.b.e(fVar2, dVar, true, lVar2, null);
            i1.a aVar = (i1.a) vVarE.c();
            l9.l lVarA = aVar.a();
            aVar.b();
            map = (Map) vVarE.d();
            lVar2 = lVarA;
        } else {
            map = null;
        }
        K(i());
        synchronized (w.O()) {
            long j11 = w.n();
            j10 = 1;
            w.A(w.n() + j10);
            w.B(w.o().w(j11));
            fVar = new f(j11, w.E(f(), jI + j10, j11), w.Q(lVar2, g(), false, 4, null), this);
        }
        if (!D() && !e()) {
            long jI2 = i();
            synchronized (w.O()) {
                long j12 = w.n();
                w.A(w.n() + j10);
                v(j12);
                w.B(w.o().w(i()));
                y8.n0 n0Var = y8.n0.f23721a;
            }
            u(w.E(f(), jI2 + j10, i()));
        }
        if (fVar2 != null) {
            i1.b.b(fVar2, dVar, fVar, map);
        }
        return fVar;
    }
}
