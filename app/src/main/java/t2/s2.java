package t2;

import java.util.List;
import r1.j3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f19270g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r2 f19271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f19272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f19274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f19275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f19276f;

    public /* synthetic */ s2(r2 r2Var, n nVar, long j10, m9.k kVar) {
        this(r2Var, nVar, j10);
    }

    public static /* synthetic */ s2 b(s2 s2Var, r2 r2Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            r2Var = s2Var.f19271a;
        }
        if ((i10 & 2) != 0) {
            j10 = s2Var.f19273c;
        }
        return s2Var.a(r2Var, j10);
    }

    public static /* synthetic */ int p(s2 s2Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return s2Var.o(i10, z10);
    }

    public final List A() {
        return this.f19276f;
    }

    public final long B() {
        return this.f19273c;
    }

    public final long C(int i10) {
        return this.f19272b.I(i10);
    }

    public final s2 a(r2 r2Var, long j10) {
        return new s2(r2Var, this.f19272b, j10, null);
    }

    public final e3.i c(int i10) {
        return this.f19272b.f(i10);
    }

    public final q1.g d(int i10) {
        return this.f19272b.g(i10);
    }

    public final q1.g e(int i10) {
        return this.f19272b.h(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return m9.t.a(this.f19271a, s2Var.f19271a) && m9.t.a(this.f19272b, s2Var.f19272b) && f3.t.e(this.f19273c, s2Var.f19273c) && this.f19274d == s2Var.f19274d && this.f19275e == s2Var.f19275e && m9.t.a(this.f19276f, s2Var.f19276f);
    }

    public final boolean f() {
        return this.f19272b.i() || ((float) ((int) (this.f19273c & 4294967295L))) < this.f19272b.k();
    }

    public final boolean g() {
        return ((float) ((int) (this.f19273c >> 32))) < this.f19272b.H();
    }

    public final float h() {
        return this.f19274d;
    }

    public int hashCode() {
        return (((((((((this.f19271a.hashCode() * 31) + this.f19272b.hashCode()) * 31) + f3.t.f(this.f19273c)) * 31) + Float.floatToIntBits(this.f19274d)) * 31) + Float.floatToIntBits(this.f19275e)) * 31) + this.f19276f.hashCode();
    }

    public final boolean i() {
        return g() || f();
    }

    public final float j(int i10, boolean z10) {
        return this.f19272b.l(i10, z10);
    }

    public final float k() {
        return this.f19275e;
    }

    public final r2 l() {
        return this.f19271a;
    }

    public final float m(int i10) {
        return this.f19272b.o(i10);
    }

    public final int n() {
        return this.f19272b.p();
    }

    public final int o(int i10, boolean z10) {
        return this.f19272b.q(i10, z10);
    }

    public final int q(int i10) {
        return this.f19272b.s(i10);
    }

    public final int r(float f10) {
        return this.f19272b.t(f10);
    }

    public final float s(int i10) {
        return this.f19272b.v(i10);
    }

    public final float t(int i10) {
        return this.f19272b.w(i10);
    }

    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.f19271a + ", multiParagraph=" + this.f19272b + ", size=" + ((Object) f3.t.g(this.f19273c)) + ", firstBaseline=" + this.f19274d + ", lastBaseline=" + this.f19275e + ", placeholderRects=" + this.f19276f + ')';
    }

    public final int u(int i10) {
        return this.f19272b.x(i10);
    }

    public final float v(int i10) {
        return this.f19272b.y(i10);
    }

    public final n w() {
        return this.f19272b;
    }

    public final int x(long j10) {
        return this.f19272b.A(j10);
    }

    public final e3.i y(int i10) {
        return this.f19272b.B(i10);
    }

    public final j3 z(int i10, int i11) {
        return this.f19272b.D(i10, i11);
    }

    private s2(r2 r2Var, n nVar, long j10) {
        this.f19271a = r2Var;
        this.f19272b = nVar;
        this.f19273c = j10;
        this.f19274d = nVar.j();
        this.f19275e = nVar.n();
        this.f19276f = nVar.F();
    }
}
