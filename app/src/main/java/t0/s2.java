package t0;

import u.k;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import u.r;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.r5;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f18945a = x0.j0.h(null, new l9.a() { // from class: t0.q2
        @Override // l9.a
        public final Object b() {
            return s2.b();
        }
    }, 1, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k1.n f18946p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r1.v3 f18947q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f18948r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ float f18949s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ r f18950t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ float f18951u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f18952v;

        /* JADX INFO: renamed from: t0.s2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0347a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0347a f18953a = new C0347a();

            C0347a() {
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(d2.k0 k0Var, c9.e eVar) {
                return y8.n0.f23721a;
            }
        }

        a(k1.n nVar, r1.v3 v3Var, long j10, float f10, r rVar, float f11, l9.p pVar) {
            this.f18946p = nVar;
            this.f18947q = v3Var;
            this.f18948r = j10;
            this.f18949s = f10;
            this.f18950t = rVar;
            this.f18951u = f11;
            this.f18952v = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 f(q2.b0 b0Var) {
            q2.z.D(b0Var, true);
            return y8.n0.f23721a;
        }

        public final void c(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(421772006, i10, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:110)");
            }
            k1.n nVarF = s2.f(this.f18946p, this.f18947q, s2.g(this.f18948r, this.f18949s, oVar, 0), this.f18950t, ((f3.e) oVar.A(androidx.compose.ui.platform.c2.e())).R0(this.f18951u));
            Object objG = oVar.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG == aVar.a()) {
                objG = new l9.l() { // from class: t0.r2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return s2.a.f((q2.b0) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarC = q2.q.c(nVarF, false, (l9.l) objG);
            y8.n0 n0Var = y8.n0.f23721a;
            Object objG2 = oVar.g();
            if (objG2 == aVar.a()) {
                objG2 = C0347a.f18953a;
                oVar.L(objG2);
            }
            k1.n nVarC2 = d2.q0.c(nVarC, n0Var, (PointerInputEventHandler) objG2);
            l9.p pVar = this.f18952v;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), true);
            int iA = x0.i.a(oVar, 0);
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarC2);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!c.j0.a(oVar.u())) {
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
            pVar.u(oVar, 0);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            c((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.i b() {
        return f3.i.i(f3.i.m(0));
    }

    public static final void c(k1.n nVar, r1.v3 v3Var, long j10, long j11, float f10, float f11, r rVar, l9.p pVar, x0.o oVar, int i10, int i11) {
        if ((i11 & 1) != 0) {
            nVar = k1.n.f13140a;
        }
        if ((i11 & 2) != 0) {
            v3Var = r1.q3.a();
        }
        if ((i11 & 4) != 0) {
            j10 = __NativeAlias_s0_f503cc.f18934a.a(oVar, 6).L();
        }
        if ((i11 & 8) != 0) {
            j11 = p.g(j10, oVar, (i10 >> 6) & 14);
        }
        if ((i11 & 16) != 0) {
            f10 = f3.i.m(0);
        }
        if ((i11 & 32) != 0) {
            f11 = f3.i.m(0);
        }
        if ((i11 & 64) != 0) {
            rVar = null;
        }
        if (x0.y.L()) {
            x0.y.U(-1093433818, i10, -1, "androidx.compose.material3.Surface (Surface.kt:104)");
        }
        x0.g3 g3Var = f18945a;
        float fM = f3.i.m(((f3.i) oVar.A(g3Var)).r() + f10);
        x0.j0.d(new x0.h3[]{__NativeAlias_s_f503cc.a().d(r1.o1.g(j11)), g3Var.d(f3.i.i(fM))}, f1.g.e(421772006, true, new a(nVar, v3Var, j10, fM, rVar, f11, pVar), oVar, 54), oVar, x0.h3.f22623i | 48);
        if (x0.y.L()) {
            x0.y.T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.n f(k1.n nVar, r1.v3 v3Var, long j10, r rVar, float f10) {
        r1.v3 v3Var2;
        k1.n nVarB;
        if (f10 > 0.0f) {
            v3Var2 = v3Var;
            nVarB = androidx.compose.ui.graphics.f.b(k1.n.f13140a, (124895 & 1) != 0 ? 1.0f : 0.0f, (124895 & 2) != 0 ? 1.0f : 0.0f, (124895 & 4) == 0 ? 0.0f : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : f10, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & Uuid.SIZE_BITS) != 0 ? 0.0f : 0.0f, (124895 & Spliterator.NONNULL) == 0 ? 0.0f : 0.0f, (124895 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 8.0f : 0.0f, (124895 & Spliterator.IMMUTABLE) != 0 ? androidx.compose.ui.graphics.j.f2472a.a() : 0L, (124895 & 2048) != 0 ? r1.q3.a() : v3Var2, (124895 & 4096) != 0 ? false : false, (124895 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : null, (124895 & Spliterator.SUBSIZED) != 0 ? r1.x2.a() : 0L, (32768 & 124895) != 0 ? r1.x2.a() : 0L, (124895 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 0 ? androidx.compose.ui.graphics.e.f2454a.a() : 0);
        } else {
            v3Var2 = v3Var;
            nVarB = k1.n.f13140a;
        }
        return o1.e.a(androidx.compose.foundation.a.a(nVar.e(nVarB).e(rVar != null ? k.g(k1.n.f13140a, rVar, v3Var2) : k1.n.f13140a), j10, v3Var2), v3Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long g(long j10, float f10, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-2079918090, i10, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:478)");
        }
        long jE = p.e(__NativeAlias_s0_f503cc.f18934a.a(oVar, 6), j10, f10, oVar, (i10 << 3) & 1008);
        if (x0.y.L()) {
            x0.y.T();
        }
        return jE;
    }
}
