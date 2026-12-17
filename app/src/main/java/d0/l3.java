package d0;

import java.util.List;
import x0.a5;
import x0.o4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8743g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final g1.k f8744h = g1.b.b(new l9.p() { // from class: d0.j3
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return l3.c((g1.o) obj, (l3) obj2);
        }
    }, new l9.l() { // from class: d0.k3
        @Override // l9.l
        public final Object m(Object obj) {
            return l3.d((List) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x0.b2 f8745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0.b2 f8746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x0.d2 f8747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q1.g f8748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f8749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x0.g2 f8750f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final g1.k a() {
            return l3.f8744h;
        }

        private a() {
        }
    }

    public l3(w.o0 o0Var, float f10) {
        this.f8745a = x0.b3.a(f10);
        this.f8746b = x0.b3.a(0.0f);
        this.f8747c = o4.a(0);
        this.f8748d = q1.g.f16611e.a();
        this.f8749e = t2.v2.f19282b.a();
        this.f8750f = a5.f(o0Var, a5.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(g1.o oVar, l3 l3Var) {
        return z8.u.o(Float.valueOf(l3Var.h()), Boolean.valueOf(l3Var.j() == w.o0.Vertical));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l3 d(List list) {
        Object obj = list.get(1);
        m9.t.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
        w.o0 o0Var = ((Boolean) obj).booleanValue() ? w.o0.Vertical : w.o0.Horizontal;
        Object obj2 = list.get(0);
        m9.t.c(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new l3(o0Var, ((Float) obj2).floatValue());
    }

    private final void k(float f10) {
        this.f8746b.g(f10);
    }

    private final void n(int i10) {
        this.f8747c.h(i10);
    }

    public final void f(float f10, float f11, int i10) {
        float f12;
        float fH = h();
        float f13 = i10;
        float f14 = fH + f13;
        if (f11 <= f14 && (f10 >= fH || f11 - f10 <= f13)) {
            f12 = (f10 >= fH || f11 - f10 > f13) ? 0.0f : f10 - fH;
        } else {
            f12 = f11 - f14;
        }
        l(h() + f12);
    }

    public final float g() {
        return this.f8746b.b();
    }

    public final float h() {
        return this.f8745a.b();
    }

    public final int i(long j10) {
        if (t2.v2.n(j10) != t2.v2.n(this.f8749e)) {
            return t2.v2.n(j10);
        }
        return t2.v2.i(j10) != t2.v2.i(this.f8749e) ? t2.v2.i(j10) : t2.v2.l(j10);
    }

    public final w.o0 j() {
        return (w.o0) this.f8750f.getValue();
    }

    public final void l(float f10) {
        this.f8745a.g(f10);
    }

    public final void m(long j10) {
        this.f8749e = j10;
    }

    public final void o(w.o0 o0Var, q1.g gVar, int i10, int i11) {
        float f10 = i11 - i10;
        k(f10);
        if (gVar.h() != this.f8748d.h() || gVar.k() != this.f8748d.k()) {
            boolean z10 = o0Var == w.o0.Vertical;
            f(z10 ? gVar.k() : gVar.h(), z10 ? gVar.e() : gVar.i(), i10);
            this.f8748d = gVar;
        }
        l(s9.g.k(h(), 0.0f, f10));
        n(i10);
    }

    public /* synthetic */ l3(w.o0 o0Var, float f10, int i10, m9.k kVar) {
        this(o0Var, (i10 & 2) != 0 ? 0.0f : f10);
    }
}
