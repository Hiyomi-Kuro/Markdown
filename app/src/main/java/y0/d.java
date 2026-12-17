package y0;

import java.util.List;
import m9.p0;
import x0.b4;
import x0.j4;
import x0.k3;
import x0.l2;
import x0.m4;
import x0.z1;
import x0.z3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23344b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f23345c = new a();

        private a() {
            super(1, 0, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.A(eVar.getInt(0));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a0 f23346c = new a0();

        private a0() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            z3Var.h((l9.a) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f23347c = new b();

        private b() {
            super(0, 2, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            x0.b bVar = (x0.b) eVar.a(t.a(0));
            Object objA = eVar.a(t.a(1));
            if (objA instanceof b4) {
                z3Var.b((b4) objA);
            }
            m4Var.D(bVar, objA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b0 f23348c = new b0();

        private b0() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.U0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f23349c = new c();

        private c() {
            super(0, 2, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            f1.j jVar = (f1.j) eVar.a(t.a(1));
            int iA = jVar != null ? jVar.a() : 0;
            y0.a aVar = (y0.a) eVar.a(t.a(0));
            if (iA > 0) {
                eVar2 = new l2(eVar2, iA);
            }
            aVar.b(eVar2, m4Var, z3Var, fVar != null ? y0.h.k(fVar, m4Var) : null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c0 f23350c = new c0();

        private c0() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            z3Var.a((k3) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: renamed from: y0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0402d extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0402d f23351c = new C0402d();

        private C0402d() {
            super(0, 2, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            int iA = ((f1.j) eVar.a(t.a(0))).a();
            List list = (List) eVar.a(t.a(1));
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                m9.t.c(eVar2, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i11 = iA + i10;
                eVar2.c(i11, obj);
                eVar2.j(i11, obj);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d0 f23352c = new d0();

        private d0() {
            super(1, 0, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            int i10 = eVar.getInt(0);
            int iA0 = m4Var.a0();
            int iA1 = m4Var.a1(iA0);
            int iZ0 = m4Var.Z0(iA0);
            for (int iMax = Math.max(iA1, iZ0 - i10); iMax < iZ0; iMax++) {
                Object obj = m4.k(m4Var)[m4Var.P(iMax)];
                if (obj instanceof b4) {
                    z3Var.e((b4) obj);
                } else if (obj instanceof k3) {
                    ((k3) obj).A();
                }
            }
            m4Var.h1(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f23353c = new e();

        private e() {
            super(0, 4, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            z1 z1Var = (z1) eVar.a(t.a(2));
            x0.a0 a0Var = (x0.a0) eVar.a(t.a(1));
            a0Var.n(z1Var);
            x0.y.u("Could not resolve state for movable content");
            throw new y8.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e0 f23354c = new e0();

        private e0() {
            super(1, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            Object objA = eVar.a(t.a(0));
            x0.b bVar = (x0.b) eVar.a(t.a(1));
            int i10 = eVar.getInt(0);
            if (objA instanceof b4) {
                z3Var.b((b4) objA);
            }
            Object objQ0 = m4Var.Q0(m4Var.C(bVar), i10, objA);
            if (objQ0 instanceof b4) {
                z3Var.e((b4) objQ0);
            } else if (objQ0 instanceof k3) {
                ((k3) objQ0).A();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f23355c = new f();

        private f() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            x0.y.v(m4Var, z3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f0 f23356c = new f0();

        private f0() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.l1(eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f23357c = new g();

        private g() {
            super(0, 2, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            f1.j jVar = (f1.j) eVar.a(t.a(0));
            x0.b bVar = (x0.b) eVar.a(t.a(1));
            m9.t.c(eVar2, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            jVar.b(y0.h.i(m4Var, bVar, eVar2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class g0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g0 f23358c = new g0();

        private g0() {
            super(0, 2, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            eVar2.g((l9.p) eVar.a(t.a(1)), eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class h extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f23359c = new h();

        private h() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m9.t.c(eVar2, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) eVar.a(t.a(0))) {
                eVar2.d(obj);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class h0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h0 f23360c = new h0();

        private h0() {
            super(1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            Object objA = eVar.a(t.a(0));
            int i10 = eVar.getInt(0);
            if (objA instanceof b4) {
                z3Var.b((b4) objA);
            }
            Object objQ0 = m4Var.Q0(m4Var.Z(), i10, objA);
            if (objQ0 instanceof b4) {
                z3Var.e((b4) objQ0);
            } else if (objQ0 instanceof k3) {
                ((k3) objQ0).A();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class i extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f23361c = new i();

        private i() {
            super(0, 2, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            ((l9.l) eVar.a(t.a(0))).m((x0.z) eVar.a(t.a(1)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class i0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i0 f23362c = new i0();

        private i0() {
            super(1, 0, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            int i10 = eVar.getInt(0);
            for (int i11 = 0; i11 < i10; i11++) {
                eVar2.i();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class j extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final j f23363c = new j();

        private j() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.R();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class j0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final j0 f23364c = new j0();

        private j0() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            eVar2.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class k extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final k f23365c = new k();

        private k() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m9.t.c(eVar2, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            y0.h.j(m4Var, eVar2, 0);
            m4Var.R();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class l extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final l f23366c = new l();

        private l() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            z3Var.c((k3) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class m extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final m f23367c = new m();

        private m() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.U((x0.b) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class n extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final n f23368c = new n();

        private n() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.T(0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class o extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final o f23369c = new o();

        private o() {
            super(1, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            Object objB = ((l9.a) eVar.a(t.a(0))).b();
            x0.b bVar = (x0.b) eVar.a(t.a(1));
            int i10 = eVar.getInt(0);
            m9.t.c(eVar2, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            m4Var.q1(bVar, objB);
            eVar2.j(i10, objB);
            eVar2.d(objB);
        }

        @Override // y0.d
        protected x0.b c(y0.e eVar, m4 m4Var) {
            return (x0.b) eVar.a(t.a(1));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class p extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p f23370c = new p();

        private p() {
            super(0, 2, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            j4 j4Var = (j4) eVar.a(t.a(1));
            x0.b bVar = (x0.b) eVar.a(t.a(0));
            m4Var.F();
            m4Var.t0(j4Var, bVar.d(j4Var), false);
            m4Var.S();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class q extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final q f23371c = new q();

        private q() {
            super(0, 3, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            y0.f fVarK;
            j4 j4Var = (j4) eVar.a(t.a(1));
            x0.b bVar = (x0.b) eVar.a(t.a(0));
            y0.c cVar = (y0.c) eVar.a(t.a(2));
            m4 m4VarE = j4Var.E();
            if (fVar != null) {
                try {
                    fVarK = y0.h.k(fVar, m4Var);
                } catch (Throwable th) {
                    m4VarE.J(false);
                    throw th;
                }
            } else {
                fVarK = null;
            }
            cVar.d(eVar2, m4VarE, z3Var, fVarK);
            n0 n0Var = n0.f23721a;
            m4VarE.J(true);
            m4Var.F();
            m4Var.t0(j4Var, bVar.d(j4Var), false);
            m4Var.S();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class r extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final r f23372c = new r();

        private r() {
            super(1, 0, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.u0(eVar.getInt(0));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class s extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final s f23373c = new s();

        private s() {
            super(3, 0, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            eVar2.h(eVar.getInt(0), eVar.getInt(1), eVar.getInt(2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class t {
        public static int a(int i10) {
            return i10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class u extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final u f23374c = new u();

        private u() {
            super(1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            x0.b bVar = (x0.b) eVar.a(t.a(0));
            int i10 = eVar.getInt(0);
            eVar2.i();
            m9.t.c(eVar2, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            eVar2.c(i10, m4Var.z0(bVar));
        }

        @Override // y0.d
        protected x0.b c(y0.e eVar, m4 m4Var) {
            return (x0.b) eVar.a(t.a(0));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class v extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final v f23375c = new v();

        private v() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            z3Var.b((b4) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class w extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final w f23376c = new w();

        private w() {
            super(0, 1, 1, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            z3Var.d((k3) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class x extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final x f23377c = new x();

        private x() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            x0.y.O(m4Var, z3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class y extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final y f23378c = new y();

        private y() {
            super(2, 0, 2, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            eVar2.b(eVar.getInt(0), eVar.getInt(1));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class z extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final z f23379c = new z();

        private z() {
            super(0, 0, 3, null);
        }

        @Override // y0.d
        protected void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) {
            m4Var.M0();
        }
    }

    public /* synthetic */ d(int i10, int i11, m9.k kVar) {
        this(i10, i11);
    }

    protected abstract void a(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar);

    public final void b(y0.e eVar, x0.e eVar2, m4 m4Var, z3 z3Var, y0.f fVar) throws Throwable {
        x0.b bVarC = c(eVar, m4Var);
        try {
            a(eVar, eVar2, m4Var, z3Var, fVar);
        } catch (Throwable th) {
            throw y0.h.f(th, fVar, m4Var, bVarC);
        }
    }

    protected x0.b c(y0.e eVar, m4 m4Var) {
        return null;
    }

    public final int d() {
        return this.f23343a;
    }

    public final String e() {
        String strC = p0.b(getClass()).c();
        return strC == null ? "" : strC;
    }

    public final int f() {
        return this.f23344b;
    }

    public String toString() {
        return e();
    }

    private d(int i10, int i11) {
        this.f23343a = i10;
        this.f23344b = i11;
    }

    public /* synthetic */ d(int i10, int i11, int i12, m9.k kVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, null);
    }
}
