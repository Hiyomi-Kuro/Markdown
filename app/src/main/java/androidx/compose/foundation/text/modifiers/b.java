package androidx.compose.foundation.text.modifiers;

import u.__NativeAlias_w_51e698;

import android.os.Trace;
import androidx.compose.ui.layout.s;
import d0.a2;
import e3.j;
import f3.x;
import h2.b0;
import h2.e0;
import h2.m;

import java.util.Spliterator;
import j2.e2;
import j2.f2;
import j2.g2;
import j2.i0;
import j2.l0;
import j2.v;
import j2.w;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k1.n;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import l9.l;
import m9.k;
import m9.t;
import o0.f;
import q1.g;
import q2.z;
import r1.d1;
import r1.f1;
import r1.g1;
import r1.o1;
import r1.__NativeAlias_q1_5573e3;
import r1.t3;
import t1.c;
import t2.e;
import t2.r2;
import t2.s2;
import t2.__NativeAlias_x2_2a5bd0;
import x2.h;
import y8.n0;
import z8.u;

import java.util.Spliterator;
import j2.e2;
import j2.f2;
import j2.g2;
import j2.i0;
import j2.l0;
import j2.v;
import j2.w;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k1.n;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import l9.l;
import m9.k;
import m9.t;
import o0.f;
import q1.g;
import q2.z;
import r1.d1;
import r1.f1;
import r1.g1;
import r1.o1;
import r1.__NativeAlias_q1_5573e3;
import r1.t3;
import t1.c;
import t2.e;
import t2.r2;
import t2.s2;
import t2.__NativeAlias_x2_2a5bd0;
import x2.h;
import y8.n0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n.c implements i0, v, f2 {
    private e D;
    private __NativeAlias_x2_2a5bd0 E;
    private h.b F;
    private l G;
    private int H;
    private boolean I;
    private int J;
    private int K;
    private List L;
    private l M;
    private o0.h N;
    private __NativeAlias_q1_5573e3 O;
    private l P;
    private Map Q;
    private f R;
    private l S;
    private a T;

    public /* synthetic */ b(e eVar, __NativeAlias_x2_2a5bd0 x2Var, h.b bVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, o0.h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var, l lVar3, k kVar) {
        this(eVar, x2Var, bVar, lVar, i10, z10, i11, i12, list, lVar2, hVar, q1Var, a2Var, lVar3);
    }

    public static boolean e2(b owner, List list) {
        return j2(owner, list);
    }

    public static boolean g2(b owner, boolean value) {
        return l2(owner, value);
    }

    public static boolean h2(b owner) {
        return m2(owner);
    }

    public static boolean i2(b owner, e value) {
        return k2(owner, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x00af  */
    public static final boolean j2(b bVar, List list) {
        s2 s2VarB;
        s2 s2VarB2 = bVar.q2().b();
        if (s2VarB2 != null) {
            e eVarJ = s2VarB2.l().j();
            __NativeAlias_x2_2a5bd0 x2Var = bVar.E;
            __NativeAlias_q1_5573e3 q1Var = bVar.O;
            s2VarB = s2.b(s2VarB2, new r2(eVarJ, x2Var.J((16777214 & 1) != 0 ? o1.f17182b.e() : q1Var != null ? q1Var.a() : o1.f17182b.e(), (16777214 & 2) != 0 ? x.f10023b.a() : 0L, (16777214 & 4) != 0 ? null : null, (16777214 & 8) != 0 ? null : null, (16777214 & 16) != 0 ? null : null, (16777214 & 32) != 0 ? null : null, (16777214 & 64) != 0 ? null : null, (16777214 & Uuid.SIZE_BITS) != 0 ? x.f10023b.a() : 0L, (16777214 & Spliterator.NONNULL) != 0 ? null : null, (16777214 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : null, (16777214 & Spliterator.IMMUTABLE) != 0 ? null : null, (16777214 & 2048) != 0 ? o1.f17182b.e() : 0L, (16777214 & 4096) != 0 ? null : null, (16777214 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : null, (16777214 & Spliterator.SUBSIZED) != 0 ? null : null, (16777214 & 32768) != 0 ? j.f9616b.g() : 0, (16777214 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 0 ? e3.l.f9630b.f() : 0, (16777214 & 131072) != 0 ? x.f10023b.a() : 0L, (16777214 & 262144) != 0 ? null : null, (16777214 & 524288) != 0 ? null : null, (16777214 & 1048576) != 0 ? e3.f.f9570b.b() : 0, (16777214 & 2097152) != 0 ? e3.e.f9565b.c() : 0, (16777214 & 4194304) != 0 ? null : null, (16777214 & 8388608) != 0 ? null : null), s2VarB2.l().g(), s2VarB2.l().e(), s2VarB2.l().h(), s2VarB2.l().f(), s2VarB2.l().b(), s2VarB2.l().d(), s2VarB2.l().c(), s2VarB2.l().a(), (k) null), 0L, 2, null);
            if (s2VarB != null) {
                list.add(s2VarB);
            } else {
                s2VarB = null;
            }
        } else {
            s2VarB = null;
        }
        return s2VarB != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k2(b bVar, e eVar) {
        bVar.z2(eVar);
        bVar.s2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l2(b bVar, boolean z10) {
        a aVar = bVar.T;
        if (aVar == null) {
            return false;
        }
        l lVar = bVar.P;
        if (lVar != null) {
            t.b(aVar);
            lVar.m(aVar);
        }
        a aVar2 = bVar.T;
        if (aVar2 != null) {
            aVar2.e(z10);
        }
        bVar.s2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m2(b bVar) {
        bVar.n2();
        bVar.s2();
        return true;
    }

    private final f q2() {
        if (this.R == null) {
            this.R = new f(this.D, this.E, this.F, this.H, this.I, this.J, this.K, this.L, null, null);
        }
        f fVar = this.R;
        t.b(fVar);
        return fVar;
    }

    private final f r2(f3.e eVar) {
        f fVarA;
        a aVar = this.T;
        if (aVar != null && aVar.c() && (fVarA = aVar.a()) != null) {
            fVarA.m(eVar);
            return fVarA;
        }
        f fVarQ2 = q2();
        fVarQ2.m(eVar);
        return fVarQ2;
    }

    private final void s2() {
        g2.b(this);
        l0.b(this);
        w.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 w2(s sVar, s.a aVar) {
        s.a.K(aVar, sVar, 0, 0, 0.0f, 4, null);
        return n0.f23721a;
    }

    private final boolean z2(e eVar) {
        a aVar = this.T;
        if (aVar != null) {
            if (t.a(eVar, aVar.b())) {
                return false;
            }
            aVar.f(eVar);
            f fVarA = aVar.a();
            if (fVarA == null) {
                return false;
            }
            fVarA.q(eVar, this.E, this.F, this.H, this.I, this.J, this.K, u.l(), null);
            return true;
        }
        a aVar2 = new a(this.D, eVar, false, null, 12, null);
        f fVar = new f(eVar, this.E, this.F, this.H, this.I, this.J, this.K, u.l(), null, null);
        fVar.m(q2().a());
        aVar2.d(fVar);
        this.T = aVar2;
        return true;
    }

    public final boolean A2(l lVar, l lVar2, o0.h hVar, l lVar3) {
        boolean z10;
        if (this.G != lVar) {
            this.G = lVar;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.M != lVar2) {
            this.M = lVar2;
            z10 = true;
        }
        if (!t.a(this.N, hVar)) {
            this.N = hVar;
            z10 = true;
        }
        if (this.P == lVar3) {
            return z10;
        }
        this.P = lVar3;
        return true;
    }

    public final boolean B2(__NativeAlias_q1_5573e3 q1Var, __NativeAlias_x2_2a5bd0 x2Var) {
        boolean zA = t.a(q1Var, this.O);
        this.O = q1Var;
        return (zA && x2Var.F(this.E)) ? false : true;
    }

    public final boolean C2(__NativeAlias_x2_2a5bd0 x2Var, List list, int i10, int i11, boolean z10, h.b bVar, int i12, a2 a2Var) {
        boolean z11 = !this.E.G(x2Var);
        this.E = x2Var;
        if (!t.a(this.L, list)) {
            this.L = list;
            z11 = true;
        }
        if (this.K != i10) {
            this.K = i10;
            z11 = true;
        }
        if (this.J != i11) {
            this.J = i11;
            z11 = true;
        }
        if (this.I != z10) {
            this.I = z10;
            z11 = true;
        }
        if (!t.a(this.F, bVar)) {
            this.F = bVar;
            z11 = true;
        }
        if (!e3.w.g(this.H, i12)) {
            this.H = i12;
            z11 = true;
        }
        if (t.a(null, a2Var)) {
            return z11;
        }
        return true;
    }

    public final boolean D2(e eVar) {
        boolean zA = t.a(this.D.h(), eVar.h());
        boolean z10 = (zA && this.D.k(eVar)) ? false : true;
        if (z10) {
            this.D = eVar;
        }
        if (!zA) {
            n2();
        }
        return z10;
    }

    @Override // k1.n.c
    public boolean G1() {
        return false;
    }

    @Override // j2.i0
    public int H(m mVar, h2.l lVar, int i10) {
        return r2(mVar).j(mVar.getLayoutDirection());
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return e2.c(this);
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            f fVarR2 = r2(lVar);
            boolean zF = fVarR2.f(j10, lVar.getLayoutDirection());
            s2 s2VarC = fVarR2.c();
            s2VarC.w().m().a();
            if (zF) {
                l0.a(this);
                l lVar2 = this.G;
                if (lVar2 != null) {
                    lVar2.m(s2VarC);
                }
                Map linkedHashMap = this.Q;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(h2.b.a(), Integer.valueOf(Math.round(s2VarC.h())));
                linkedHashMap.put(h2.b.b(), Integer.valueOf(Math.round(s2VarC.k())));
                this.Q = linkedHashMap;
            }
            l lVar3 = this.M;
            if (lVar3 != null) {
                lVar3.m(s2VarC.A());
            }
            final s sVarT = b0Var.T(f3.b.f9985b.b((int) (s2VarC.B() >> 32), (int) (s2VarC.B() >> 32), (int) (s2VarC.B() & 4294967295L), (int) (s2VarC.B() & 4294967295L)));
            int iB = (int) (s2VarC.B() >> 32);
            int iB2 = (int) (s2VarC.B() & 4294967295L);
            Map map = this.Q;
            t.b(map);
            return lVar.O(iB, iB2, map, new l() { // from class: o0.i
                @Override // l9.l
                public final Object m(Object obj) {
                    return androidx.compose.foundation.text.modifiers.b.w2(sVarT, (androidx.compose.ui.layout.s.a) obj);
                }
            });
        } finally {
            Trace.endSection();
        }
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
        l lVar = this.S;
        if (lVar == null) {
            lVar = new o0.j(this);
            this.S = lVar;
        }
        z.R(b0Var, this.D);
        a aVar = this.T;
        if (aVar != null) {
            z.V(b0Var, aVar.b());
            z.P(b0Var, aVar.c());
        }
        z.W(b0Var, null, new o0.k(this), 1, null);
        z.a0(b0Var, null, new o0.l(this), 1, null);
        z.b(b0Var, null, new o0.m(this), 1, null);
        z.j(b0Var, null, lVar, 1, null);
    }

    @Override // j2.v
    public void h(c cVar) {
        if (I1()) {
            g1 g1VarI = cVar.U0().i();
            s2 s2VarC = r2(cVar).c();
            t2.n nVarW = s2VarC.w();
            boolean z10 = true;
            boolean z11 = s2VarC.i() && !e3.w.g(this.H, e3.w.f9661a.e());
            if (z11) {
                g gVarB = q1.h.b(q1.e.f16606b.c(), q1.k.d((((long) Float.floatToRawIntBits((int) (s2VarC.B() >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (s2VarC.B() & 4294967295L))) & 4294967295L)));
                g1VarI.i();
                f1.d(g1VarI, gVarB, 0, 2, null);
            }
            try {
                e3.k kVarA = this.E.A();
                if (kVarA == null) {
                    kVarA = e3.k.f9625b.c();
                }
                e3.k kVar = kVarA;
                t3 t3VarX = this.E.x();
                if (t3VarX == null) {
                    t3VarX = t3.f17214d.a();
                }
                t3 t3Var = t3VarX;
                t1.h hVarI = this.E.i();
                if (hVarI == null) {
                    hVarI = t1.l.f19099a;
                }
                t1.h hVar = hVarI;
                d1 d1VarG = this.E.g();
                if (d1VarG != null) {
                    nVarW.L(g1VarI, d1VarG, (64 & 4) != 0 ? Float.NaN : this.E.d(), (64 & 8) != 0 ? null : t3Var, (64 & 16) != 0 ? null : kVar, (64 & 32) != 0 ? null : hVar, (64 & 64) != 0 ? t1.g.f19094m.a() : 0);
                } else {
                    __NativeAlias_q1_5573e3 q1Var = this.O;
                    long jA = q1Var != null ? q1Var.a() : o1.f17182b.e();
                    if (jA == 16) {
                        jA = this.E.h() != 16 ? this.E.h() : o1.f17182b.a();
                    }
                    nVarW.J(g1VarI, (32 & 2) != 0 ? o1.f17182b.e() : jA, (32 & 4) != 0 ? null : t3Var, (32 & 8) != 0 ? null : kVar, (32 & 16) == 0 ? hVar : null, (32 & 32) != 0 ? t1.g.f19094m.a() : 0);
                }
                if (z11) {
                    g1VarI.q();
                }
                a aVar = this.T;
                if (!((aVar == null || !aVar.c()) ? o0.n.a(this.D) : false)) {
                    List list = this.L;
                    if (list != null && !list.isEmpty()) {
                        z10 = false;
                    }
                    if (z10) {
                        return;
                    }
                }
                cVar.u1();
            } catch (Throwable th) {
                if (z11) {
                    g1VarI.q();
                }
                throw th;
            }
        }
    }

    public final void n2() {
        this.T = null;
    }

    @Override // j2.i0
    public int o(m mVar, h2.l lVar, int i10) {
        return r2(mVar).d(i10, mVar.getLayoutDirection());
    }

    public final void o2(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (z11 || z12 || z13) {
            q2().q(this.D, this.E, this.F, this.H, this.I, this.J, this.K, this.L, null);
        }
        if (I1()) {
            if (z11 || (z10 && this.S != null)) {
                g2.b(this);
            }
            if (z11 || z12 || z13) {
                l0.b(this);
                w.a(this);
            }
            if (z10) {
                w.a(this);
            }
        }
    }

    public final void p2(c cVar) {
        h(cVar);
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return e2.a(this);
    }

    public final int t2(m mVar, h2.l lVar, int i10) {
        return o(mVar, lVar, i10);
    }

    @Override // j2.i0
    public int u(m mVar, h2.l lVar, int i10) {
        return r2(mVar).d(i10, mVar.getLayoutDirection());
    }

    public final int u2(m mVar, h2.l lVar, int i10) {
        return y(mVar, lVar, i10);
    }

    public final e0 v2(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        return f(lVar, b0Var, j10);
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        j2.u.a(this);
    }

    public final int x2(m mVar, h2.l lVar, int i10) {
        return u(mVar, lVar, i10);
    }

    @Override // j2.i0
    public int y(m mVar, h2.l lVar, int i10) {
        return r2(mVar).i(mVar.getLayoutDirection());
    }

    public final int y2(m mVar, h2.l lVar, int i10) {
        return H(mVar, lVar, i10);
    }

    private b(e eVar, __NativeAlias_x2_2a5bd0 x2Var, h.b bVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, o0.h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var, l lVar3) {
        this.D = eVar;
        this.E = x2Var;
        this.F = bVar;
        this.G = lVar;
        this.H = i10;
        this.I = z10;
        this.J = i11;
        this.K = i12;
        this.L = list;
        this.M = lVar2;
        this.N = hVar;
        this.O = q1Var;
        this.P = lVar3;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f2293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f2294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f2296d;

        public a(e eVar, e eVar2, boolean z10, f fVar) {
            this.f2293a = eVar;
            this.f2294b = eVar2;
            this.f2295c = z10;
            this.f2296d = fVar;
        }

        public final f a() {
            return this.f2296d;
        }

        public final e b() {
            return this.f2294b;
        }

        public final boolean c() {
            return this.f2295c;
        }

        public final void d(f fVar) {
            this.f2296d = fVar;
        }

        public final void e(boolean z10) {
            this.f2295c = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t.a(this.f2293a, aVar.f2293a) && t.a(this.f2294b, aVar.f2294b) && this.f2295c == aVar.f2295c && t.a(this.f2296d, aVar.f2296d);
        }

        public final void f(e eVar) {
            this.f2294b = eVar;
        }

        public int hashCode() {
            int iHashCode = ((((this.f2293a.hashCode() * 31) + this.f2294b.hashCode()) * 31) + __NativeAlias_w_51e698.a(this.f2295c)) * 31;
            f fVar = this.f2296d;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.f2293a) + ", substitution=" + ((Object) this.f2294b) + ", isShowingSubstitution=" + this.f2295c + ", layoutCache=" + this.f2296d + ')';
        }

        public /* synthetic */ a(e eVar, e eVar2, boolean z10, f fVar, int i10, k kVar) {
            this(eVar, eVar2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : fVar);
        }
    }
}
