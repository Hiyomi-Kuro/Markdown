package androidx.compose.ui.layout;

import j2.__NativeAlias_t1_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class r extends s.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final __NativeAlias_t1_bf2635 f2623q;

    public r(__NativeAlias_t1_bf2635 t1Var) {
        this.f2623q = t1Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s.a
    public int B() {
        return this.f2623q.getRoot().E0();
    }

    @Override // f3.n
    public float L0() {
        return this.f2623q.getDensity().L0();
    }

    @Override // f3.e
    public float getDensity() {
        return this.f2623q.getDensity().getDensity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s.a
    public f3.v y() {
        return this.f2623q.getLayoutDirectionEnum();
    }
}
