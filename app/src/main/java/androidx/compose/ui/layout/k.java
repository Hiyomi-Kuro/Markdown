package androidx.compose.ui.layout;

import j2.w0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k extends s.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final w0 f2621q;

    public k(w0 w0Var) {
        this.f2621q = w0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s.a
    public int B() {
        return this.f2621q.B0();
    }

    @Override // f3.n
    public float L0() {
        return this.f2621q.L0();
    }

    @Override // f3.e
    public float getDensity() {
        return this.f2621q.getDensity();
    }

    @Override // androidx.compose.ui.layout.s.a
    public float u(y yVar, float f10) {
        return yVar.b() != null ? ((Number) yVar.b().u(this, Float.valueOf(f10))).floatValue() : this.f2621q.l1(yVar, f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s.a
    public f3.v y() {
        return this.f2621q.getLayoutDirection();
    }
}
