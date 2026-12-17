package androidx.compose.foundation.gestures;

import c2.f;
import c9.i;
import d2.d0;
import f3.m;
import k1.n;
import k1.q;
import k1.r;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import l9.l;
import l9.p;
import m9.l0;
import s.y1;
import u.a1;
import u.__NativeAlias_h1_51e698;
import w.__NativeAlias_b0_aff024;
import w.g1;
import w.__NativeAlias_k1_aff024;
import w.m0;
import w.o0;
import w.u0;
import w.w0;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f2130a = new l() { // from class: w.y0
        @Override // l9.l
        public final Object m(Object obj) {
            return Boolean.valueOf(androidx.compose.foundation.gestures.a.b((d2.d0) obj));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u0 f2131b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f2132c = new C0030a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f3.e f2133d = new c();

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0030a implements r {
        C0030a() {
        }

        @Override // __NativeAlias_k1_aff024.r
        public float A() {
            return 1.0f;
        }

        @Override // c9.i
        public i R(i.c cVar) {
            return r.a.c(this, cVar);
        }

        @Override // c9.i
        public Object U(Object obj, p pVar) {
            return r.a.a(this, obj, pVar);
        }

        @Override // c9.i.b, c9.i
        public i.b c(i.c cVar) {
            return r.a.b(this, cVar);
        }

        @Override // c9.i.b
        public /* synthetic */ i.c getKey() {
            return q.a(this);
        }

        @Override // c9.i
        public i y(i iVar) {
            return r.a.d(this, iVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements u0 {
        b() {
        }

        @Override // w.u0
        public float a(float f10) {
            return f10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements f3.e {
        c() {
        }

        @Override // f3.e
        public /* synthetic */ float A0(int i10) {
            return f3.d.c(this, i10);
        }

        @Override // f3.e
        public /* synthetic */ float C0(float f10) {
            return f3.d.b(this, f10);
        }

        @Override // f3.n
        public float L0() {
            return 1.0f;
        }

        @Override // f3.e
        public /* synthetic */ float R0(float f10) {
            return f3.d.f(this, f10);
        }

        @Override // f3.n
        public /* synthetic */ long Z(float f10) {
            return m.b(this, f10);
        }

        @Override // f3.e
        public /* synthetic */ long a0(long j10) {
            return f3.d.d(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ int b1(float f10) {
            return f3.d.a(this, f10);
        }

        @Override // f3.e
        public float getDensity() {
            return 1.0f;
        }

        @Override // f3.n
        public /* synthetic */ float j0(long j10) {
            return m.a(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ long k1(long j10) {
            return f3.d.g(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ float o1(long j10) {
            return f3.d.e(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ long v0(float f10) {
            return f3.d.h(this, f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f2134s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f2135t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f2136u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f2137v;

        d(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f2136u = obj;
            this.f2137v |= IntCompanionObject.MIN_VALUE;
            return a.n(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f2138t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f2139u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_k1_aff024 f2140v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ long f2141w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l0 f2142x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(__NativeAlias_k1_aff024 k1Var, long j10, l0 l0Var, c9.e eVar) {
            super(2, eVar);
            this.f2140v = k1Var;
            this.f2141w = j10;
            this.f2142x = l0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n0 F(l0 l0Var, __NativeAlias_k1_aff024 k1Var, m0 m0Var, float f10, float f11) {
            l0Var.f14418p += k1Var.A(k1Var.I(m0Var.b(k1Var.J(k1Var.A(f10 - l0Var.f14418p)), f.f7005a.b())));
            return n0.f23721a;
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(m0 m0Var, c9.e eVar) {
            return ((e) a(m0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return E((m0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f2140v, this.f2141w, this.f2142x, eVar);
            eVar2.f2139u = obj;
            return eVar2;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f2138t;
            if (i10 == 0) {
                y.b(obj);
                final m0 m0Var = (m0) this.f2139u;
                float fI = this.f2140v.I(this.f2141w);
                final l0 l0Var = this.f2142x;
                final __NativeAlias_k1_aff024 k1Var = this.f2140v;
                p pVar = new p() { // from class: androidx.compose.foundation.gestures.b
                    @Override // l9.p
                    public final Object u(Object obj2, Object obj3) {
                        return a.e.F(l0Var, k1Var, m0Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f2138t = 1;
                if (y1.l(0.0f, fI, 0.0f, null, pVar, this, 12, null) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(d0 d0Var) {
        return !d2.m0.g(d0Var.n(), d2.m0.f9120a.b());
    }

    public static final l f() {
        return f2130a;
    }

    public static final r g() {
        return f2132c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(__NativeAlias_b0_aff024 b0Var) {
        return !(b0Var instanceof w0);
    }

    public static final f3.e i() {
        return f2133d;
    }

    public static final n j(n nVar, g1 g1Var, o0 o0Var, __NativeAlias_h1_51e698 h1Var, boolean z10, boolean z11, __NativeAlias_b0_aff024 b0Var, x.l lVar, w.f fVar) {
        return nVar.e(new ScrollableElement(g1Var, o0Var, h1Var, z10, z11, b0Var, lVar, fVar));
    }

    public static final n k(n nVar, g1 g1Var, o0 o0Var, boolean z10, boolean z11, __NativeAlias_b0_aff024 b0Var, x.l lVar) {
        return l(nVar, g1Var, o0Var, null, z10, z11, b0Var, lVar, null, Uuid.SIZE_BITS, null);
    }

    public static /* synthetic */ n l(n nVar, g1 g1Var, o0 o0Var, __NativeAlias_h1_51e698 h1Var, boolean z10, boolean z11, __NativeAlias_b0_aff024 b0Var, x.l lVar, w.f fVar, int i10, Object obj) {
        return j(nVar, g1Var, o0Var, h1Var, (i10 & 8) != 0 ? true : z10, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? null : b0Var, (i10 & 64) != 0 ? null : lVar, (i10 & Uuid.SIZE_BITS) != 0 ? null : fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object n(__NativeAlias_k1_aff024 k1Var, long j10, c9.e eVar) {
        d dVar;
        l0 l0Var;
        __NativeAlias_k1_aff024 k1Var2;
        if (eVar instanceof d) {
            dVar = (d) eVar;
            int i10 = dVar.f2137v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar.f2137v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar = new d(eVar);
            }
        } else {
            dVar = new d(eVar);
        }
        Object obj = dVar.f2136u;
        Object objF = d9.b.f();
        int i11 = dVar.f2137v;
        if (i11 == 0) {
            y.b(obj);
            l0Var = new l0();
            a1 a1Var = a1.Default;
            e eVar2 = new e(k1Var, j10, l0Var, null);
            dVar.f2134s = k1Var;
            dVar.f2135t = l0Var;
            dVar.f2137v = 1;
            if (k1Var.C(a1Var, eVar2, dVar) == objF) {
                return objF;
            }
            k1Var2 = k1Var;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l0 l0Var2 = (l0) dVar.f2135t;
            __NativeAlias_k1_aff024 k1Var3 = (__NativeAlias_k1_aff024) dVar.f2134s;
            y.b(obj);
            l0Var = l0Var2;
            k1Var2 = k1Var3;
        }
        return q1.e.d(k1Var2.J(l0Var.f14418p));
    }
    public static final u0 c() {
        return f2131b;
    }

}
