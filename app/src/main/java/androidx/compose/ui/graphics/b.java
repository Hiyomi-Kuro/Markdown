package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import r1.g3;
import r1.k3;
import r1.q0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f2422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Shader f2424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f2425d;

    public b(Paint paint) {
        this.f2422a = paint;
        this.f2423b = c.f2426a.B();
    }

    @Override // r1.g3
    public long a() {
        return q0.d(this.f2422a);
    }

    @Override // r1.g3
    public void b(int i10) {
        if (c.E(this.f2423b, i10)) {
            return;
        }
        this.f2423b = i10;
        q0.l(this.f2422a, i10);
    }

    @Override // r1.g3
    public d c() {
        return this.f2425d;
    }

    @Override // r1.g3
    public void d(d dVar) {
        this.f2425d = dVar;
        q0.n(this.f2422a, dVar);
    }

    @Override // r1.g3
    public void e(float f10) {
        q0.k(this.f2422a, f10);
    }

    @Override // r1.g3
    public float f() {
        return q0.c(this.f2422a);
    }

    @Override // r1.g3
    public int h() {
        return this.f2423b;
    }

    @Override // r1.g3
    public int i() {
        return q0.g(this.f2422a);
    }

    @Override // r1.g3
    public void j(int i10) {
        q0.r(this.f2422a, i10);
    }

    @Override // r1.g3
    public float k() {
        return q0.h(this.f2422a);
    }

    @Override // r1.g3
    public Paint l() {
        return this.f2422a;
    }

    @Override // r1.g3
    public void m(Shader shader) {
        this.f2424c = shader;
        q0.q(this.f2422a, shader);
    }

    @Override // r1.g3
    public Shader n() {
        return this.f2424c;
    }

    @Override // r1.g3
    public void o(k3 k3Var) {
        q0.p(this.f2422a, k3Var);
    }

    @Override // r1.g3
    public void p(float f10) {
        q0.t(this.f2422a, f10);
    }

    @Override // r1.g3
    public void q(int i10) {
        q0.o(this.f2422a, i10);
    }

    @Override // r1.g3
    public int r() {
        return q0.e(this.f2422a);
    }

    @Override // r1.g3
    public int s() {
        return q0.f(this.f2422a);
    }

    @Override // r1.g3
    public void t(int i10) {
        q0.s(this.f2422a, i10);
    }

    @Override // r1.g3
    public void u(int i10) {
        q0.v(this.f2422a, i10);
    }

    @Override // r1.g3
    public void v(long j10) {
        q0.m(this.f2422a, j10);
    }

    @Override // r1.g3
    public k3 w() {
        return null;
    }

    @Override // r1.g3
    public void x(float f10) {
        q0.u(this.f2422a, f10);
    }

    @Override // r1.g3
    public float y() {
        return q0.i(this.f2422a);
    }

    public b() {
        this(q0.j());
    }
}
