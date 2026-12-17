package u0;

import c.j0;

import androidx.compose.ui.platform.c2;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.e3;
import r1.__NativeAlias_f3_5573e3;
import r1.__NativeAlias_q1_5573e3;
import r1.v3;
import s.f2;
import s.k3;
import s.n2;
import t0.a3;
import t0.b1;
import t0.__NativeAlias_k1_f503cc;
import t0.r0;
import t0.__NativeAlias_s0_f503cc;
import t0.t3;
import t0.u2;
import t0.z2;
import t2.__NativeAlias_x2_2a5bd0;
import t2.y2;
import x0.a5;
import x0.g2;
import x0.g4;
import x0.h3;
import x0.l3;
import x0.n5;
import x0.r5;
import y8.n0;
import z.p0;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.e3;
import r1.__NativeAlias_f3_5573e3;
import r1.__NativeAlias_q1_5573e3;
import r1.v3;
import s.f2;
import s.k3;
import s.n2;
import t0.a3;
import t0.b1;
import t0.__NativeAlias_k1_f503cc;
import t0.r0;
import t0.__NativeAlias_s0_f503cc;
import t0.t3;
import t0.u2;
import t0.z2;
import t2.__NativeAlias_x2_2a5bd0;
import t2.y2;
import x0.a5;
import x0.g2;
import x0.g4;
import x0.h3;
import x0.l3;
import x0.n5;
import x0.r5;
import y8.n0;
import z.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f19886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f19887e = f3.i.m(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f19888f = f3.i.m(24);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f19889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f19890h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g2 f19891p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z2 f19892q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p0 f19893r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f19894s;

        c(g2 g2Var, z2 z2Var, p0 p0Var, l9.p pVar) {
            this.f19891p = g2Var;
            this.f19892q = z2Var;
            this.f19893r = p0Var;
            this.f19894s = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(528115858, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
            }
            k1.n nVarJ = __NativeAlias_k1_f503cc.j(androidx.compose.ui.layout.h.b(k1.n.f13140a, "Container"), new m9.y(this.f19891p, g2.class, "value", "getValue()Ljava/lang/Object;", 0) { // from class: u0.c0.c.a
                @Override // t9.l
                public Object get() {
                    return ((g2) this.f14404q).getValue();
                }
            }, c0.F(this.f19892q), this.f19893r);
            l9.p pVar = this.f19894s;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), true);
            int iA = x0.i.a(oVar, 0);
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarJ);
            j2.g.a aVar = j2.g.f12423f;
            l9.a aVarA = aVar.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar.d());
            z.o oVar2 = z.o.f24186a;
            pVar.u(oVar, 0);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.p f19895p;

        d(l9.p pVar) {
            this.f19895p = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1729858187, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
            }
            k1.n nVarB = androidx.compose.ui.layout.h.b(k1.n.f13140a, "Container");
            l9.p pVar = this.f19895p;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), true);
            int iA = x0.i.a(oVar, 0);
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarB);
            j2.g.a aVar = j2.g.f12423f;
            l9.a aVarA = aVar.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar.d());
            z.o oVar2 = z.o.f24186a;
            pVar.u(oVar, 0);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x2_2a5bd0 f19896p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x2_2a5bd0 f19897q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ n5 f19898r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ n5 f19899s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ boolean f19900t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ n5 f19901u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.q f19902v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l f19903w;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a implements l9.p {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ l9.q f19904p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ l f19905q;

            a(l9.q qVar, l lVar) {
                this.f19904p = qVar;
                this.f19905q = lVar;
            }

            public final void a(x0.o oVar, int i10) {
                if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                    oVar.z();
                    return;
                }
                if (x0.y.L()) {
                    x0.y.U(1157484991, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:147)");
                }
                this.f19904p.l(this.f19905q, oVar, 6);
                if (x0.y.L()) {
                    x0.y.T();
                }
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                a((x0.o) obj, ((Number) obj2).intValue());
                return n0.f23721a;
            }
        }

        e(__NativeAlias_x2_2a5bd0 x2Var, __NativeAlias_x2_2a5bd0 x2Var2, n5 n5Var, n5 n5Var2, boolean z10, n5 n5Var3, l9.q qVar, l lVar) {
            this.f19896p = x2Var;
            this.f19897q = x2Var2;
            this.f19898r = n5Var;
            this.f19899s = n5Var2;
            this.f19900t = z10;
            this.f19901u = n5Var3;
            this.f19902v = qVar;
            this.f19903w = lVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1076580032, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
            }
            __NativeAlias_x2_2a5bd0 x2VarC = y2.c(this.f19896p, this.f19897q, ((Number) this.f19898r.getValue()).floatValue());
            boolean z10 = this.f19900t;
            n5 n5Var = this.f19901u;
            if (z10) {
                x2VarC = __NativeAlias_x2_2a5bd0.c(x2VarC, ((r1.o1) n5Var.getValue()).u(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
            c0.s(((r1.o1) this.f19899s.getValue()).u(), x2VarC, f1.g.e(1157484991, true, new a(this.f19902v, this.f19903w), oVar, 54), oVar, 384);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f19906p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.p f19907q;

        f(long j10, l9.p pVar) {
            this.f19906p = j10;
            this.f19907q = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1736293487, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
            }
            c0.t(this.f19906p, this.f19907q, oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ n5 f19908p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f19909q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x2_2a5bd0 f19910r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f19911s;

        g(n5 n5Var, long j10, __NativeAlias_x2_2a5bd0 x2Var, l9.p pVar) {
            this.f19908p = n5Var;
            this.f19909q = j10;
            this.f19910r = x2Var;
            this.f19911s = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n0 f(n5 n5Var, androidx.compose.ui.graphics.g gVar) {
            gVar.e(((Number) n5Var.getValue()).floatValue());
            return n0.f23721a;
        }

        public final void c(k1.n nVar, x0.o oVar, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= oVar.U(nVar) ? 4 : 2;
            }
            if (!oVar.C((i10 & 19) != 18, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(1405547205, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:161)");
            }
            boolean zU = oVar.U(this.f19908p);
            final n5 n5Var = this.f19908p;
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: u0.d0
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return c0.g.f(n5Var, (androidx.compose.ui.graphics.g) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarA = androidx.compose.ui.graphics.f.a(nVar, (l9.l) objG);
            long j10 = this.f19909q;
            __NativeAlias_x2_2a5bd0 x2Var = this.f19910r;
            l9.p pVar = this.f19911s;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), false);
            int iA = x0.i.a(oVar, 0);
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarA);
            j2.g.a aVar = j2.g.f12423f;
            l9.a aVarA = aVar.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar.d());
            z.o oVar2 = z.o.f24186a;
            c0.s(j10, x2Var, pVar, oVar, 0);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            c((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ n5 f19912p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f19913q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x2_2a5bd0 f19914r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f19915s;

        h(n5 n5Var, long j10, __NativeAlias_x2_2a5bd0 x2Var, l9.p pVar) {
            this.f19912p = n5Var;
            this.f19913q = j10;
            this.f19914r = x2Var;
            this.f19915s = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n0 f(n5 n5Var, androidx.compose.ui.graphics.g gVar) {
            gVar.e(((Number) n5Var.getValue()).floatValue());
            return n0.f23721a;
        }

        public final void c(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(606594655, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:178)");
            }
            k1.n.a aVar = k1.n.f13140a;
            boolean zU = oVar.U(this.f19912p);
            final n5 n5Var = this.f19912p;
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: u0.e0
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return c0.h.f(n5Var, (androidx.compose.ui.graphics.g) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarA = androidx.compose.ui.graphics.f.a(aVar, (l9.l) objG);
            long j10 = this.f19913q;
            __NativeAlias_x2_2a5bd0 x2Var = this.f19914r;
            l9.p pVar = this.f19915s;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), false);
            int iA = x0.i.a(oVar, 0);
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarA);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar2.c());
            r5.b(oVarA, k0VarG, aVar2.e());
            l9.p pVarB = aVar2.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar2.d());
            z.o oVar2 = z.o.f24186a;
            c0.s(j10, x2Var, pVar, oVar, 0);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            c((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ n5 f19916p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f19917q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x2_2a5bd0 f19918r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f19919s;

        i(n5 n5Var, long j10, __NativeAlias_x2_2a5bd0 x2Var, l9.p pVar) {
            this.f19916p = n5Var;
            this.f19917q = j10;
            this.f19918r = x2Var;
            this.f19919s = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n0 f(n5 n5Var, androidx.compose.ui.graphics.g gVar) {
            gVar.e(((Number) n5Var.getValue()).floatValue());
            return n0.f23721a;
        }

        public final void c(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-45078754, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:192)");
            }
            k1.n.a aVar = k1.n.f13140a;
            boolean zU = oVar.U(this.f19916p);
            final n5 n5Var = this.f19916p;
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: u0.f0
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return c0.i.f(n5Var, (androidx.compose.ui.graphics.g) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarA = androidx.compose.ui.graphics.f.a(aVar, (l9.l) objG);
            long j10 = this.f19917q;
            __NativeAlias_x2_2a5bd0 x2Var = this.f19918r;
            l9.p pVar = this.f19919s;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), false);
            int iA = x0.i.a(oVar, 0);
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarA);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar2.c());
            r5.b(oVarA, k0VarG, aVar2.e());
            l9.p pVarB = aVar2.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar2.d());
            z.o oVar2 = z.o.f24186a;
            c0.s(j10, x2Var, pVar, oVar, 0);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            c((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f19920p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x2_2a5bd0 f19921q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f19922r;

        j(long j10, __NativeAlias_x2_2a5bd0 x2Var, l9.p pVar) {
            this.f19920p = j10;
            this.f19921q = x2Var;
            this.f19922r = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(837168720, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
            }
            c0.s(this.f19920p, this.f19921q, this.f19922r, oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class k implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f19923p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.p f19924q;

        k(long j10, l9.p pVar) {
            this.f19923p = j10;
            this.f19924q = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(1334518521, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
            }
            c0.t(this.f19923p, this.f19924q, oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class l implements a3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n5 f19925a;

        l(n5 n5Var) {
            this.f19925a = n5Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f19927b;

        static {
            int[] iArr = new int[l0.values().length];
            try {
                iArr[l0.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19926a = iArr;
            int[] iArr2 = new int[u0.h.values().length];
            try {
                iArr2[u0.h.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[u0.h.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[u0.h.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f19927b = iArr2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class n implements u0.g, m9.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l9.a f19928a;

        n(l9.a aVar) {
            this.f19928a = aVar;
        }

        @Override // u0.g
        public final /* synthetic */ float b() {
            return ((Number) this.f19928a.b()).floatValue();
        }

        @Override // m9.n
        public final y8.i c() {
            return this.f19928a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u0.g) && (obj instanceof m9.n)) {
                return m9.t.a(c(), ((m9.n) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }
    }

    static {
        float f10 = 16;
        f19883a = f3.i.m(f10);
        float f11 = 4;
        f19884b = f3.i.m(f11);
        f19885c = f3.i.m(f11);
        f19886d = f3.i.m(f11);
        f19889g = f3.i.m(f10);
        f19890h = f3.i.m(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 A(String str, q2.b0 b0Var) {
        q2.z.h(b0Var, str);
        return n0.f23721a;
    }

    public static final k1.e.b B(z2 z2Var) {
        if (z2Var instanceof z2.a) {
            return ((z2.a) z2Var).b();
        }
        throw new IllegalArgumentException("Unknown position: " + z2Var);
    }

    public static final float C() {
        return f19889g;
    }

    public static final float D() {
        return f19890h;
    }

    public static final float E() {
        return f19888f;
    }

    public static final k1.e.b F(z2 z2Var) {
        if (z2Var instanceof z2.a) {
            return ((z2.a) z2Var).c();
        }
        throw new IllegalArgumentException("Unknown position: " + z2Var);
    }

    public static final float G() {
        return f19887e;
    }

    private static final boolean H(z2 z2Var) {
        return (z2Var instanceof z2.a) && !((z2.a) z2Var).a();
    }

    public static final float I() {
        return f19886d;
    }

    public static final float J() {
        return f19883a;
    }

    public static final float K(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(1251545215, i10, -1, "androidx.compose.material3.internal.minimizedLabelHalfHeight (TextFieldImpl.kt:527)");
        }
        long jS = __NativeAlias_s0_f503cc.f18934a.e(oVar, 6).e().s();
        long jA = w0.w.f21718a.A();
        if (!f3.x.j(jS)) {
            jS = jA;
        }
        float fM = f3.i.m(((f3.e) oVar.A(c2.e())).j0(jS) / 2);
        if (x0.y.L()) {
            x0.y.T();
        }
        return fM;
    }

    public static final k1.n L(k1.n nVar, final __NativeAlias_q1_5573e3 q1Var, final v3 v3Var) {
        return androidx.compose.ui.draw.b.c(nVar, new l9.l() { // from class: u0.x
            @Override // l9.l
            public final Object m(Object obj) {
                return c0.M(v3Var, q1Var, (o1.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1.h M(v3 v3Var, final __NativeAlias_q1_5573e3 q1Var, o1.d dVar) {
        final e3 e3VarA = v3Var.a(dVar.c(), dVar.getLayoutDirection(), dVar);
        return dVar.h(new l9.l() { // from class: u0.y
            @Override // l9.l
            public final Object m(Object obj) {
                return c0.N(e3VarA, q1Var, (t1.g) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 N(e3 e3Var, __NativeAlias_q1_5573e3 q1Var, t1.g gVar) {
        __NativeAlias_f3_5573e3.d(gVar, e3Var, q1Var.a(), 0.0f, null, null, 0, 60, null);
        return n0.f23721a;
    }

    public static final float O(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(1986450462, i10, -1, "androidx.compose.material3.internal.textFieldHorizontalIconPadding (TextFieldImpl.kt:520)");
        }
        float fR = ((f3.i) oVar.A(r0.e())).r();
        if (Float.isNaN(fR)) {
            fR = f3.i.m(0);
        }
        float fM = f3.i.m(s9.g.d(f3.i.m(f3.i.m(fR - w0.t.f21675a.d()) / 2), f3.i.m(0)));
        if (x0.y.L()) {
            x0.y.T();
        }
        return fM;
    }

    public static final k1.n P(k1.n nVar, final l9.a aVar) {
        return androidx.compose.ui.layout.i.a(nVar, new l9.q() { // from class: u0.b0
            @Override // l9.q
            public final Object l(Object obj, Object obj2, Object obj3) {
                return c0.Q(aVar, (androidx.compose.ui.layout.l) obj, (h2.b0) obj2, (f3.b) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.e0 Q(l9.a aVar, androidx.compose.ui.layout.l lVar, h2.b0 b0Var, f3.b bVar) {
        float fR = ((f3.i) aVar.b()).r();
        final androidx.compose.ui.layout.s sVarT = b0Var.T(f3.b.d(bVar.q(), 0, 0, f3.c.f(bVar.q(), !f3.i.o(fR, f3.i.f9992q.c()) ? lVar.b1(fR) : 0), 0, 11, null));
        return h2.f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new l9.l() { // from class: u0.s
            @Override // l9.l
            public final Object m(Object obj) {
                return c0.R(sVarT, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 R(androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s.a aVar) {
        androidx.compose.ui.layout.s.a.K(aVar, sVar, 0, 0, 0.0f, 4, null);
        return n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:222:0x0383  */
    /* JADX WARN: Code duplicated, block: B:240:0x03c5  */
    public static final void l(final l0 l0Var, final CharSequence charSequence, final l9.p pVar, final z2 z2Var, final l9.q qVar, final l9.p pVar2, final l9.p pVar3, final l9.p pVar4, final l9.p pVar5, final l9.p pVar6, final l9.p pVar7, final boolean z10, final boolean z11, final boolean z12, final x.j jVar, final p0 p0Var, final u2 u2Var, final l9.p pVar8, x0.o oVar, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        u2 u2Var2;
        x0.o oVar2;
        u0.h hVar;
        float f10 = 1.0f;
        float f11 = 1.0f;
        float f12;
        float f13;
        float f14 = 1.0f;
        x0.o oVar3;
        int i15;
        __NativeAlias_x2_2a5bd0 x2Var;
        __NativeAlias_x2_2a5bd0 x2Var2;
        final n5 n5Var;
        f1.b bVar;
        final n5 n5Var2;
        n5 n5Var3;
        f1.b bVar2;
        f1.b bVarE;
        f1.b bVarE2;
        f1.b bVar3;
        int i16;
        f1.b bVarE3;
        x0.o oVarP = oVar.p(546805032);
        if ((i10 & 6) == 0) {
            i12 = (oVarP.i(l0Var.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 = i12 | (oVarP.l(charSequence) ? 32 : 16);
        } else {
            i13 = i12;
        }
        int i17 = i10 & 384;
        int i18 = Uuid.SIZE_BITS;
        if (i17 == 0) {
            i13 |= oVarP.l(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        int i19 = i10 & 3072;
        int i20 = Spliterator.IMMUTABLE;
        if (i19 == 0) {
            i13 |= oVarP.U(z2Var) ? 2048 : Spliterator.IMMUTABLE;
        }
        int i21 = i10 & 24576;
        int i22 = ConstantsKt.DEFAULT_BUFFER_SIZE;
        if (i21 == 0) {
            i13 |= oVarP.l(qVar) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        int i23 = i10 & 196608;
        int i24 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
        if (i23 == 0) {
            i13 |= oVarP.l(pVar2) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= oVarP.l(pVar3) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= oVarP.l(pVar4) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= oVarP.l(pVar5) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i13 |= oVarP.l(pVar6) ? 536870912 : 268435456;
        }
        int i25 = i13;
        if ((i11 & 6) == 0) {
            i14 = i11 | (oVarP.l(pVar7) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= oVarP.c(z10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            if (oVarP.c(z11)) {
                i18 = Spliterator.NONNULL;
            }
            i14 |= i18;
        }
        if ((i11 & 3072) == 0) {
            if (oVarP.c(z12)) {
                i20 = 2048;
            }
            i14 |= i20;
        }
        if ((i11 & 24576) == 0) {
            if (oVarP.U(jVar)) {
                i22 = Spliterator.SUBSIZED;
            }
            i14 |= i22;
        }
        if ((i11 & 196608) == 0) {
            if (oVarP.U(p0Var)) {
                i24 = 131072;
            }
            i14 |= i24;
        }
        if ((i11 & 1572864) == 0) {
            u2Var2 = u2Var;
            i14 |= oVarP.U(u2Var2) ? 1048576 : 524288;
        } else {
            u2Var2 = u2Var;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= oVarP.l(pVar8) ? 8388608 : 4194304;
        }
        int i26 = i14;
        if (oVarP.C(((i25 & 306783379) == 306783378 && (4793491 & i26) == 4793490) ? false : true, i25 & 1)) {
            if (x0.y.L()) {
                x0.y.U(546805032, i25, i26, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:98)");
            }
            boolean zBooleanValue = ((Boolean) x.f.a(jVar, oVarP, (i26 >> 12) & 14).getValue()).booleanValue();
            if (zBooleanValue) {
                hVar = u0.h.Focused;
            } else {
                hVar = charSequence.length() == 0 ? u0.h.UnfocusedEmpty : u0.h.UnfocusedNotEmpty;
            }
            long jI = u2Var2.i(z11, z12, zBooleanValue);
            t3 t3VarE = __NativeAlias_s0_f503cc.f18934a.e(oVarP, 6);
            __NativeAlias_x2_2a5bd0 x2VarA = t3VarE.a();
            __NativeAlias_x2_2a5bd0 x2VarE = t3VarE.e();
            long jH = x2VarA.h();
            r1.o1.a aVar = r1.o1.f17182b;
            boolean z13 = (r1.o1.m(jH, aVar.e()) && !r1.o1.m(x2VarE.h(), aVar.e())) || (!r1.o1.m(x2VarA.h(), aVar.e()) && r1.o1.m(x2VarE.h(), aVar.e()));
            long jH2 = x2VarE.h();
            if (z13 && jH2 == 16) {
                jH2 = jI;
            }
            long jH3 = x2VarA.h();
            long j10 = (z13 && jH3 == 16) ? jI : jH3;
            boolean z14 = qVar != null && H(z2Var);
            boolean z15 = z13;
            long j11 = jH2;
            f2 f2VarN = n2.n(hVar, "TextFieldInputState", oVarP, 48, 0);
            h0 h0Var = new h0(b1.b(w0.m.FastSpatial, oVarP, 6));
            m9.m mVar = m9.m.f14419a;
            s.q2 q2VarP = k3.P(mVar);
            u0.h hVar2 = (u0.h) f2VarN.n();
            oVarP.V(-1436405362);
            boolean z16 = z14;
            if (x0.y.L()) {
                x0.y.U(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
            }
            int[] iArr = m.f19927b;
            int i27 = iArr[hVar2.ordinal()];
            float f15 = 1.0f;
            if (i27 != 1) {
                if (i27 == 2) {
                    f10 = z16 ? 0.0f : 1.0f;
                } else if (i27 != 3) {
                    throw new y8.t();
                }
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            Float fValueOf = Float.valueOf(f10);
            u0.h hVar3 = (u0.h) f2VarN.r();
            oVarP.V(-1436405362);
            if (x0.y.L()) {
                x0.y.U(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
            }
            int i28 = iArr[hVar3.ordinal()];
            if (i28 != 1) {
                if (i28 == 2) {
                    f11 = z16 ? 0.0f : 1.0f;
                } else if (i28 != 3) {
                    throw new y8.t();
                }
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            n5 n5VarL = n2.l(f2VarN, fValueOf, Float.valueOf(f11), (s.i0) h0Var.l(f2VarN.p(), oVarP, 0), q2VarP, "LabelProgress", oVarP, 196608);
            w0.m mVar2 = w0.m.FastEffects;
            s.i0 i0VarB = b1.b(mVar2, oVarP, 6);
            u0.j0 j0Var = new u0.j0(i0VarB, b1.b(w0.m.SlowEffects, oVarP, 6));
            s.q2 q2VarP2 = k3.P(mVar);
            u0.h hVar4 = (u0.h) f2VarN.n();
            oVarP.V(-1093194547);
            if (x0.y.L()) {
                x0.y.U(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
            }
            int i29 = iArr[hVar4.ordinal()];
            if (i29 == 1) {
                f12 = 1.0f;
            } else {
                if (i29 != 2) {
                    if (i29 != 3) {
                        throw new y8.t();
                    }
                } else if (!z16) {
                    f12 = 1.0f;
                }
                f12 = 0.0f;
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            Float fValueOf2 = Float.valueOf(f12);
            u0.h hVar5 = (u0.h) f2VarN.r();
            oVarP.V(-1093194547);
            if (x0.y.L()) {
                x0.y.U(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
            }
            int i30 = iArr[hVar5.ordinal()];
            if (i30 == 1) {
                f13 = 1.0f;
            } else {
                if (i30 != 2) {
                    if (i30 != 3) {
                        throw new y8.t();
                    }
                } else if (!z16) {
                    f13 = 1.0f;
                }
                f13 = 0.0f;
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            final n5 n5VarL2 = n2.l(f2VarN, fValueOf2, Float.valueOf(f13), (s.i0) j0Var.a(f2VarN.p(), oVarP, 0), q2VarP2, "PlaceholderOpacity", oVarP, 196608);
            k0 k0Var = new k0(i0VarB);
            s.q2 q2VarP3 = k3.P(mVar);
            u0.h hVar6 = (u0.h) f2VarN.n();
            oVarP.V(-1258455321);
            if (x0.y.L()) {
                x0.y.U(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
            }
            int i31 = iArr[hVar6.ordinal()];
            if (i31 != 1) {
                if (i31 == 2) {
                    f14 = z16 ? 0.0f : 1.0f;
                } else if (i31 != 3) {
                    throw new y8.t();
                }
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            Float fValueOf3 = Float.valueOf(f14);
            u0.h hVar7 = (u0.h) f2VarN.r();
            oVarP.V(-1258455321);
            if (x0.y.L()) {
                x0.y.U(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
            }
            int i32 = iArr[hVar7.ordinal()];
            if (i32 != 1) {
                if (i32 != 2) {
                    if (i32 != 3) {
                        throw new y8.t();
                    }
                } else if (z16) {
                    f15 = 0.0f;
                }
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            n5 n5VarL3 = n2.l(f2VarN, fValueOf3, Float.valueOf(f15), (s.i0) k0Var.l(f2VarN.p(), oVarP, 0), q2VarP3, "PrefixSuffixOpacity", oVarP, 196608);
            s.i0 i0VarB2 = b1.b(mVar2, oVarP, 6);
            i0 i0Var = new i0(i0VarB2);
            u0.h hVar8 = (u0.h) f2VarN.r();
            oVarP.V(-12973394);
            if (x0.y.L()) {
                x0.y.U(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            long j12 = iArr[hVar8.ordinal()] == 1 ? j11 : j10;
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            s1.c cVarP = r1.o1.p(j12);
            boolean zU = oVarP.U(cVarP);
            Object objG = oVarP.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = (s.q2) r.b.a(aVar).m(cVarP);
                oVarP.L(objG);
            }
            s.q2 q2Var = (s.q2) objG;
            u0.h hVar9 = (u0.h) f2VarN.n();
            oVarP.V(-12973394);
            if (x0.y.L()) {
                x0.y.U(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            long j13 = iArr[hVar9.ordinal()] == 1 ? j11 : j10;
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            r1.o1 o1VarG = r1.o1.g(j13);
            u0.h hVar10 = (u0.h) f2VarN.r();
            oVarP.V(-12973394);
            if (x0.y.L()) {
                x0.y.U(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
            }
            if (iArr[hVar10.ordinal()] == 1) {
                j10 = j11;
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            n5 n5VarL4 = n2.l(f2VarN, o1VarG, r1.o1.g(j10), (s.i0) i0Var.l(f2VarN.p(), oVarP, 0), q2Var, "LabelTextStyleColor", oVarP, 196608);
            g0 g0Var = new g0(i0VarB2);
            oVarP.V(-464752477);
            if (x0.y.L()) {
                x0.y.U(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            s1.c cVarP2 = r1.o1.p(jI);
            boolean zU2 = oVarP.U(cVarP2);
            Object objG2 = oVarP.g();
            if (zU2 || objG2 == x0.o.f22761a.a()) {
                objG2 = (s.q2) r.b.a(aVar).m(cVarP2);
                oVarP.L(objG2);
            }
            s.q2 q2Var2 = (s.q2) objG2;
            oVarP.V(-464752477);
            if (x0.y.L()) {
                x0.y.U(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            r1.o1 o1VarG2 = r1.o1.g(jI);
            oVarP.V(-464752477);
            if (x0.y.L()) {
                x0.y.U(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVarP.K();
            n5 n5VarL5 = n2.l(f2VarN, o1VarG2, r1.o1.g(jI), (s.i0) g0Var.l(f2VarN.p(), oVarP, 0), q2Var2, "LabelContentColor", oVarP, 196608);
            Object objG3 = oVarP.g();
            x0.o.a aVar2 = x0.o.f22761a;
            if (objG3 == aVar2.a()) {
                objG3 = new l(n5VarL);
                oVarP.L(objG3);
            }
            l lVar = (l) objG3;
            f1.b bVarE4 = null;
            if (qVar == null) {
                oVarP.V(-1891724857);
                oVarP.K();
                n5Var = n5VarL;
                oVar3 = oVarP;
                x2Var2 = x2VarE;
                x2Var = x2VarA;
                i15 = 54;
            } else {
                oVarP.V(-1891724856);
                oVar3 = oVarP;
                i15 = 54;
                e eVar = new e(x2VarA, x2VarE, n5VarL, n5VarL5, z15, n5VarL4, qVar, lVar);
                x2Var = x2VarA;
                x2Var2 = x2VarE;
                n5Var = n5VarL;
                bVarE4 = f1.g.e(-1076580032, true, eVar, oVar3, 54);
                oVar3.K();
            }
            f1.b bVar4 = bVarE4;
            long jK = u2Var.k(z11, z12, zBooleanValue);
            Object objG4 = oVar3.g();
            if (objG4 == aVar2.a()) {
                objG4 = a5.d(a5.n(), new l9.a() { // from class: u0.t
                    @Override // l9.a
                    public final Object b() {
                        return Boolean.valueOf(c0.p(n5VarL2));
                    }
                });
                oVar3.L(objG4);
            }
            n5 n5Var4 = (n5) objG4;
            if (pVar2 != null && charSequence.length() == 0 && q(n5Var4)) {
                oVar3.V(-1890614312);
                f1.b bVarE5 = f1.g.e(1405547205, true, new g(n5VarL2, jK, x2Var, pVar2), oVar3, i15);
                oVar3.K();
                bVar = bVarE5;
            } else {
                oVar3.V(-1890217110);
                oVar3.K();
                bVar = null;
            }
            long jL = u2Var.l(z11, z12, zBooleanValue);
            Object objG5 = oVar3.g();
            if (objG5 == aVar2.a()) {
                n5Var2 = n5VarL3;
                objG5 = a5.d(a5.n(), new l9.a() { // from class: u0.u
                    @Override // l9.a
                    public final Object b() {
                        return Boolean.valueOf(c0.m(n5Var2));
                    }
                });
                oVar3.L(objG5);
            } else {
                n5Var2 = n5VarL3;
            }
            n5 n5Var5 = (n5) objG5;
            if (pVar5 == null || !n(n5Var5)) {
                n5Var3 = n5Var2;
                oVar3.V(-1889500886);
                oVar3.K();
                bVar2 = null;
            } else {
                oVar3.V(-1889877907);
                n5Var3 = n5Var2;
                f1.b bVarE6 = f1.g.e(606594655, true, new h(n5Var3, jL, x2Var, pVar5), oVar3, i15);
                oVar3.K();
                bVar2 = bVarE6;
            }
            long jM = u2Var.m(z11, z12, zBooleanValue);
            if (pVar6 == null || !n(n5Var5)) {
                oVar3.V(-1888924534);
                oVar3.K();
                bVarE = null;
            } else {
                oVar3.V(-1889301555);
                bVarE = f1.g.e(-45078754, true, new i(n5Var3, jM, x2Var, pVar6), oVar3, i15);
                oVar3.K();
            }
            long j14 = u2Var.j(z11, z12, zBooleanValue);
            if (pVar3 == null) {
                oVar3.V(-1888749663);
                oVar3.K();
                bVarE2 = null;
            } else {
                oVar3.V(-1888749662);
                bVarE2 = f1.g.e(-1736293487, true, new f(j14, pVar3), oVar3, i15);
                oVar3.K();
            }
            long jQ = u2Var.q(z11, z12, zBooleanValue);
            if (pVar4 == null) {
                oVar3.V(-1888469888);
                oVar3.K();
                bVar3 = null;
            } else {
                oVar3.V(-1888469887);
                f1.b bVarE7 = f1.g.e(1334518521, true, new k(jQ, pVar4), oVar3, 54);
                oVar3.K();
                bVar3 = bVarE7;
            }
            long jN = u2Var.n(z11, z12, zBooleanValue);
            if (pVar7 == null) {
                oVar3.V(-1888176380);
                oVar3.K();
                bVarE3 = null;
                i16 = 1;
            } else {
                oVar3.V(-1888176379);
                j jVar2 = new j(jN, x2Var2, pVar7);
                i16 = 1;
                bVarE3 = f1.g.e(837168720, true, jVar2, oVar3, 54);
                oVar3.K();
            }
            int i33 = m.f19926a[l0Var.ordinal()];
            if (i33 == i16) {
                x0.o oVar4 = oVar3;
                oVar4.V(-1887830698);
                t0.__NativeAlias_y2_f503cc.c(k1.n.f13140a, pVar, bVar4, bVar, bVarE2, bVar3, bVar2, bVarE, z10, z2Var, new n(new m9.e0(n5Var, n5.class, "value", "getValue()Ljava/lang/Object;", 0) { // from class: u0.c0.a
                    @Override // t9.l
                    public Object get() {
                        return ((n5) this.f14404q).getValue();
                    }
                }), f1.g.e(-1729858187, true, new d(pVar8), oVar4, 54), bVarE3, p0Var, oVar4, ((i25 >> 3) & 112) | 6 | ((i26 << 21) & 234881024) | ((i25 << 18) & 1879048192), ((i26 >> 6) & 7168) | 48);
                oVar2 = oVar4;
                oVar2.K();
                n0 n0Var = n0.f23721a;
            } else {
                if (i33 != 2) {
                    x0.o oVar5 = oVar3;
                    oVar5.V(493292232);
                    oVar5.K();
                    throw new y8.t();
                }
                oVar3.V(-1886778186);
                Object objG6 = oVar3.g();
                if (objG6 == aVar2.a()) {
                    objG6 = x0.a5.f(q1.k.c(q1.k.f16627b.b()), x0.a5.n());
                    oVar3.L(objG6);
                }
                final g2 g2Var = (g2) objG6;
                f1.b bVar5 = bVarE3;
                f1.b bVar6 = bVar;
                f1.b bVar7 = bVarE;
                f1.b bVarE8 = f1.g.e(528115858, true, new c(g2Var, z2Var, p0Var, pVar8), oVar3, 54);
                k1.n.a aVar3 = k1.n.f13140a;
                n nVar = new n(new m9.e0(n5Var, n5.class, "value", "getValue()Ljava/lang/Object;", 0) { // from class: u0.c0.b
                    @Override // t9.l
                    public Object get() {
                        return ((n5) this.f14404q).getValue();
                    }
                });
                boolean zU3 = ((i25 & 7168) == 2048) | oVar3.U(n5Var);
                Object objG7 = oVar3.g();
                if (zU3 || objG7 == aVar2.a()) {
                    objG7 = new l9.l() { // from class: u0.v
                        @Override // l9.l
                        public final Object m(Object obj) {
                            return c0.o(z2Var, n5Var, g2Var, (q1.k) obj);
                        }
                    };
                    oVar3.L(objG7);
                }
                x0.o oVar6 = oVar3;
                __NativeAlias_k1_f503cc.g(aVar3, pVar, bVar6, bVar4, bVarE2, bVar3, bVar2, bVar7, z10, z2Var, nVar, (l9.l) objG7, bVarE8, bVar5, p0Var, oVar6, ((i25 >> 3) & 112) | 6 | ((i26 << 21) & 234881024) | ((i25 << 18) & 1879048192), (57344 & (i26 >> 3)) | 384);
                oVar2 = oVar6;
                oVar2.K();
                n0 n0Var2 = n0.f23721a;
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVar2 = oVarP;
            oVar2.z();
        }
        g4 g4VarW = oVar2.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: u0.w
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c0.r(l0Var, charSequence, pVar, z2Var, qVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, z10, z11, z12, jVar, p0Var, u2Var, pVar8, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(n5 n5Var) {
        return ((Number) n5Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean n(n5 n5Var) {
        return ((Boolean) n5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 o(z2 z2Var, n5 n5Var, g2 g2Var, q1.k kVar) {
        float fFloatValue = ((Number) n5Var.getValue()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.m() >> 32)) * fFloatValue;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kVar.m() & 4294967295L)) * fFloatValue;
        if (Float.intBitsToFloat((int) (((q1.k) g2Var.getValue()).m() >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((q1.k) g2Var.getValue()).m() & 4294967295L)) != fIntBitsToFloat2) {
            g2Var.setValue(q1.k.c(q1.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L))));
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(n5 n5Var) {
        return ((Number) n5Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean q(n5 n5Var) {
        return ((Boolean) n5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 r(l0 l0Var, CharSequence charSequence, l9.p pVar, z2 z2Var, l9.q qVar, l9.p pVar2, l9.p pVar3, l9.p pVar4, l9.p pVar5, l9.p pVar6, l9.p pVar7, boolean z10, boolean z11, boolean z12, x.j jVar, p0 p0Var, u2 u2Var, l9.p pVar8, int i10, int i11, x0.o oVar, int i12) {
        l(l0Var, charSequence, pVar, z2Var, qVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, z10, z11, z12, jVar, p0Var, u2Var, pVar8, oVar, l3.a(i10 | 1), l3.a(i11));
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(long j10, __NativeAlias_x2_2a5bd0 x2Var, l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        final l9.p pVar2;
        final __NativeAlias_x2_2a5bd0 x2Var2;
        final long j11;
        x0.o oVarP = oVar.p(396611577);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.j(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(x2Var) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.l(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i11 & 147) != 146, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(396611577, i11, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:325)");
            }
            u0.m.b(j10, x2Var, pVar, oVarP, i11 & 1022);
            j11 = j10;
            x2Var2 = x2Var;
            pVar2 = pVar;
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            pVar2 = pVar;
            x2Var2 = x2Var;
            j11 = j10;
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: u0.z
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c0.u(j11, x2Var2, pVar2, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final long j10, final l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(590397809);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.j(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(pVar) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(590397809, i11, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:330)");
            }
            x0.j0.c(t0.__NativeAlias_s_f503cc.a().d(r1.o1.g(j10)), pVar, oVarP, (i11 & 112) | h3.f22623i);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: u0.a0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c0.v(j10, pVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 u(long j10, __NativeAlias_x2_2a5bd0 x2Var, l9.p pVar, int i10, x0.o oVar, int i11) {
        s(j10, x2Var, pVar, oVar, l3.a(i10 | 1));
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 v(long j10, l9.p pVar, int i10, x0.o oVar, int i11) {
        t(j10, pVar, oVar, l3.a(i10 | 1));
        return n0.f23721a;
    }

    public static final n5 y(boolean z10, boolean z11, boolean z12, u2 u2Var, float f10, float f11, x0.o oVar, int i10) {
        n5 n5VarL;
        n5 n5VarL2;
        x0.o oVar2 = oVar;
        if (x0.y.L()) {
            x0.y.U(2047013045, i10, -1, "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:472)");
        }
        long jH = u2Var.h(z10, z11, z12);
        s.i0 i0VarB = b1.b(w0.m.FastEffects, oVar2, 6);
        if (z10) {
            oVar2.V(-1674507999);
            n5VarL = r.e.a(jH, i0VarB, null, null, oVar, 0, 12);
            oVar2 = oVar;
            oVar2.K();
        } else {
            oVar2.V(-1674427244);
            n5VarL = a5.l(r1.o1.g(jH), oVar2, 0);
            oVar2.K();
        }
        n5 n5Var = n5VarL;
        s.i0 i0VarB2 = b1.b(w0.m.FastSpatial, oVar2, 6);
        if (z10) {
            oVar2.V(-1674245832);
            n5VarL2 = s.e.d(z12 ? f10 : f11, i0VarB2, null, null, oVar2, 0, 12);
            oVar2.K();
        } else {
            oVar2.V(-1674063769);
            n5VarL2 = a5.l(f3.i.i(f11), oVar2, (i10 >> 15) & 14);
            oVar2.K();
        }
        n5 n5VarL3 = a5.l(u.s.a(((f3.i) n5VarL2.getValue()).r(), ((r1.o1) n5Var.getValue()).u()), oVar2, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return n5VarL3;
    }

    public static final k1.n z(k1.n nVar, boolean z10, final String str) {
        return z10 ? q2.q.d(nVar, false, new l9.l() { // from class: u0.r
            @Override // l9.l
            public final Object m(Object obj) {
                return c0.A(str, (q2.b0) obj);
            }
        }, 1, null) : nVar;
    }
}
