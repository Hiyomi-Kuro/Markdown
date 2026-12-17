package o0;

import u.__NativeAlias_w_51e698;

import android.os.Trace;
import f3.x;
import h2.b0;
import h2.e0;

import java.util.Spliterator;
import j2.e2;
import j2.f2;
import j2.g2;
import j2.i0;
import j2.l0;
import j2.u;
import j2.v;
import j2.w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import q2.z;
import r1.d1;
import r1.f1;
import r1.g1;
import r1.o1;
import r1.__NativeAlias_q1_5573e3;
import r1.t3;
import t2.s2;
import t2.__NativeAlias_x2_2a5bd0;
import y8.n0;

import java.util.Spliterator;
import j2.e2;
import j2.f2;
import j2.g2;
import j2.i0;
import j2.l0;
import j2.u;
import j2.v;
import j2.w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import q2.z;
import r1.d1;
import r1.f1;
import r1.g1;
import r1.o1;
import r1.__NativeAlias_q1_5573e3;
import r1.t3;
import t2.s2;
import t2.__NativeAlias_x2_2a5bd0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends k1.n.c implements i0, v, f2 {
    private String D;
    private __NativeAlias_x2_2a5bd0 E;
    private x2.h.b F;
    private int G;
    private boolean H;
    private int I;
    private int J;
    private __NativeAlias_q1_5573e3 K;
    private Map L;
    private g M;
    private l9.l N;
    private a O;

    public /* synthetic */ t(String str, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12, __NativeAlias_q1_5573e3 q1Var, m9.k kVar) {
        this(str, x2Var, bVar, i10, z10, i11, i12, q1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final boolean j2(t tVar, List list) {
        g gVarP2 = tVar.p2();
        __NativeAlias_x2_2a5bd0 x2Var = tVar.E;
        __NativeAlias_q1_5573e3 q1Var = tVar.K;
        s2 s2VarP = gVarP2.p(x2Var.J((16777214 & 1) != 0 ? o1.f17182b.e() : q1Var != null ? q1Var.a() : o1.f17182b.e(), (16777214 & 2) != 0 ? x.f10023b.a() : 0L, (16777214 & 4) != 0 ? null : null, (16777214 & 8) != 0 ? null : null, (16777214 & 16) != 0 ? null : null, (16777214 & 32) != 0 ? null : null, (16777214 & 64) != 0 ? null : null, (16777214 & Uuid.SIZE_BITS) != 0 ? x.f10023b.a() : 0L, (16777214 & Spliterator.NONNULL) != 0 ? null : null, (16777214 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : null, (16777214 & Spliterator.IMMUTABLE) != 0 ? null : null, (16777214 & 2048) != 0 ? o1.f17182b.e() : 0L, (16777214 & 4096) != 0 ? null : null, (16777214 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : null, (16777214 & Spliterator.SUBSIZED) != 0 ? null : null, (16777214 & 32768) != 0 ? e3.j.f9616b.g() : 0, (16777214 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 0 ? e3.l.f9630b.f() : 0, (16777214 & 131072) != 0 ? x.f10023b.a() : 0L, (16777214 & 262144) != 0 ? null : null, (16777214 & 524288) != 0 ? null : null, (16777214 & 1048576) != 0 ? e3.f.f9570b.b() : 0, (16777214 & 2097152) != 0 ? e3.e.f9565b.c() : 0, (16777214 & 4194304) != 0 ? null : null, (16777214 & 8388608) != 0 ? null : null));
        if (s2VarP != null) {
            list.add(s2VarP);
        } else {
            s2VarP = null;
        }
        return s2VarP != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final boolean k2(t tVar, t2.e eVar) {
        tVar.u2(eVar.h());
        tVar.s2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final boolean l2(t tVar, boolean z10) {
        a aVar = tVar.O;
        if (aVar == null) {
            return false;
        }
        if (aVar != null) {
            aVar.e(z10);
        }
        tVar.s2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final boolean m2(t tVar) {
        tVar.n2();
        tVar.s2();
        return true;
    }

    private final void n2() {
        this.O = null;
    }

    private final g p2() {
        if (this.M == null) {
            this.M = new g(this.D, this.E, this.F, this.G, this.H, this.I, this.J, null);
        }
        g gVar = this.M;
        m9.t.b(gVar);
        return gVar;
    }

    private final g q2(h2.m mVar) {
        g gVarR2 = r2();
        gVarR2.n(mVar);
        return gVarR2;
    }

    private final g r2() {
        g gVarA;
        a aVar = this.O;
        if (aVar != null) {
            if (!aVar.c()) {
                aVar = null;
            }
            if (aVar != null && (gVarA = aVar.a()) != null) {
                return gVarA;
            }
        }
        return p2();
    }

    private final void s2() {
        g2.b(this);
        l0.b(this);
        w.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final n0 t2(androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s.a aVar) {
        androidx.compose.ui.layout.s.a.K(aVar, sVar, 0, 0, 0.0f, 4, null);
        return n0.f23721a;
    }

    private final boolean u2(String str) {
        a aVar = this.O;
        if (aVar != null) {
            if (m9.t.a(str, aVar.b())) {
                return false;
            }
            aVar.f(str);
            g gVarA = aVar.a();
            if (gVarA == null) {
                return false;
            }
            gVarA.q(str, this.E, this.F, this.G, this.H, this.I, this.J);
            return true;
        }
        a aVar2 = new a(this.D, str, false, null, 12, null);
        g gVar = new g(str, this.E, this.F, this.G, this.H, this.I, this.J, null);
        gVar.n(p2().a());
        aVar2.d(gVar);
        this.O = aVar2;
        return true;
    }

    @Override // k1.n.c
    public boolean G1() {
        return false;
    }

    @Override // j2.i0
    public int H(h2.m mVar, h2.l lVar, int i10) {
        return q2(mVar).k(mVar.getLayoutDirection());
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return e2.c(this);
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            g gVarQ2 = q2(lVar);
            boolean zH = gVarQ2.h(j10, lVar.getLayoutDirection());
            gVarQ2.d();
            t2.w wVarE = gVarQ2.e();
            m9.t.b(wVarE);
            long jC = gVarQ2.c();
            if (zH) {
                l0.a(this);
                Map map = this.L;
                if (map == null) {
                    map = new HashMap(2);
                    this.L = map;
                }
                map.put(h2.b.a(), Integer.valueOf(Math.round(wVarE.l())));
                map.put(h2.b.b(), Integer.valueOf(Math.round(wVarE.h())));
            }
            int i10 = (int) (jC >> 32);
            int i11 = (int) (jC & 4294967295L);
            final androidx.compose.ui.layout.s sVarT = b0Var.T(f3.b.f9985b.b(i10, i10, i11, i11));
            Map map2 = this.L;
            m9.t.b(map2);
            return lVar.O(i10, i11, map2, new s(sVarT));
        } finally {
            Trace.endSection();
        }
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
        l9.l lVar = this.N;
        if (lVar == null) {
            lVar = new o(this);
            this.N = lVar;
        }
        z.R(b0Var, new t2.e(this.D, null, 2, null));
        a aVar = this.O;
        if (aVar != null) {
            z.P(b0Var, aVar.c());
            z.V(b0Var, new t2.e(aVar.b(), null, 2, null));
        }
        z.W(b0Var, null, new p(this), 1, null);
        z.a0(b0Var, null, new q(this), 1, null);
        z.b(b0Var, null, new r(this), 1, null);
        z.j(b0Var, null, lVar, 1, null);
    }

    public static boolean i2(t tVar, List list) {
        return j2(tVar, list);
    }

    public static boolean h2(t tVar, t2.e eVar) {
        return k2(tVar, eVar);
    }

    public static boolean g2(t tVar, boolean z10) {
        return l2(tVar, z10);
    }

    public static boolean e2(t tVar) {
        return m2(tVar);
    }

    public static n0 f2(androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s.a aVar) {
        return t2(sVar, aVar);
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        if (I1()) {
            g gVarR2 = r2();
            t2.w wVarE = gVarR2.e();
            if (wVarE == null) {
                y.e.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.M + ", textSubstitution=" + this.O + ')');
                throw new y8.k();
            }
            g1 g1VarI = cVar.U0().i();
            boolean zB = gVarR2.b();
            if (zB) {
                float fC = (int) (gVarR2.c() >> 32);
                float fC2 = (int) (gVarR2.c() & 4294967295L);
                g1VarI.i();
                f1.c(g1VarI, 0.0f, 0.0f, fC, fC2, 0, 16, null);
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
                    t2.v.b(wVarE, g1VarI, d1VarG, this.E.d(), t3Var, kVar, hVar, 0, 64, null);
                } else {
                    __NativeAlias_q1_5573e3 q1Var = this.K;
                    long jA = q1Var != null ? q1Var.a() : o1.f17182b.e();
                    if (jA == 16) {
                        jA = this.E.h() != 16 ? this.E.h() : o1.f17182b.a();
                    }
                    t2.v.a(wVarE, g1VarI, jA, t3Var, kVar, hVar, 0, 32, null);
                }
            } finally {
                if (zB) {
                    g1VarI.q();
                }
            }
        }
    }

    @Override // j2.i0
    public int o(h2.m mVar, h2.l lVar, int i10) {
        return q2(mVar).f(i10, mVar.getLayoutDirection());
    }

    public final void o2(boolean z10, boolean z11, boolean z12) {
        if (z11 || z12) {
            p2().q(this.D, this.E, this.F, this.G, this.H, this.I, this.J);
        }
        if (I1()) {
            if (z11 || (z10 && this.N != null)) {
                g2.b(this);
            }
            if (z11 || z12) {
                l0.b(this);
                w.a(this);
            }
            if (z10) {
                w.a(this);
            }
        }
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return e2.a(this);
    }

    @Override // j2.i0
    public int u(h2.m mVar, h2.l lVar, int i10) {
        return q2(mVar).f(i10, mVar.getLayoutDirection());
    }

    public final boolean v2(__NativeAlias_q1_5573e3 q1Var, __NativeAlias_x2_2a5bd0 x2Var) {
        boolean zA = m9.t.a(q1Var, this.K);
        this.K = q1Var;
        return (zA && x2Var.F(this.E)) ? false : true;
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        u.a(this);
    }

    public final boolean w2(__NativeAlias_x2_2a5bd0 x2Var, int i10, int i11, boolean z10, x2.h.b bVar, int i12) {
        boolean z11 = !this.E.G(x2Var);
        this.E = x2Var;
        if (this.J != i10) {
            this.J = i10;
            z11 = true;
        }
        if (this.I != i11) {
            this.I = i11;
            z11 = true;
        }
        if (this.H != z10) {
            this.H = z10;
            z11 = true;
        }
        if (!m9.t.a(this.F, bVar)) {
            this.F = bVar;
            z11 = true;
        }
        if (e3.w.g(this.G, i12)) {
            return z11;
        }
        this.G = i12;
        return true;
    }

    public final boolean x2(String str) {
        if (m9.t.a(this.D, str)) {
            return false;
        }
        this.D = str;
        n2();
        return true;
    }

    @Override // j2.i0
    public int y(h2.m mVar, h2.l lVar, int i10) {
        return q2(mVar).j(mVar.getLayoutDirection());
    }

    private t(String str, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12, __NativeAlias_q1_5573e3 q1Var) {
        this.D = str;
        this.E = x2Var;
        this.F = bVar;
        this.G = i10;
        this.H = z10;
        this.I = i11;
        this.J = i12;
        this.K = q1Var;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f14853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g f14855d;

        public a(String str, String str2, boolean z10, g gVar) {
            this.f14852a = str;
            this.f14853b = str2;
            this.f14854c = z10;
            this.f14855d = gVar;
        }

        public final g a() {
            return this.f14855d;
        }

        public final String b() {
            return this.f14853b;
        }

        public final boolean c() {
            return this.f14854c;
        }

        public final void d(g gVar) {
            this.f14855d = gVar;
        }

        public final void e(boolean z10) {
            this.f14854c = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m9.t.a(this.f14852a, aVar.f14852a) && m9.t.a(this.f14853b, aVar.f14853b) && this.f14854c == aVar.f14854c && m9.t.a(this.f14855d, aVar.f14855d);
        }

        public final void f(String str) {
            this.f14853b = str;
        }

        public int hashCode() {
            int iHashCode = ((((this.f14852a.hashCode() * 31) + this.f14853b.hashCode()) * 31) + __NativeAlias_w_51e698.a(this.f14854c)) * 31;
            g gVar = this.f14855d;
            return iHashCode + (gVar == null ? 0 : gVar.hashCode());
        }

        public String toString() {
            return "TextSubstitution(layoutCache=" + this.f14855d + ", isShowingSubstitution=" + this.f14854c + ')';
        }

        public /* synthetic */ a(String str, String str2, boolean z10, g gVar, int i10, m9.k kVar) {
            this(str, str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : gVar);
        }
    }
}
