package u0;

import j2.e2;
import j2.f2;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends k1.n.c implements f2 {
    private l9.l D;

    public e(l9.l lVar) {
        this.D = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g2(q2.b0 b0Var, __NativeAlias_n2_bf2635 n2Var) {
        m9.t.c(n2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        androidx.appcompat.app.g0.a(n2Var);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h2(__NativeAlias_n2_bf2635 n2Var) {
        m9.t.c(n2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        androidx.appcompat.app.g0.a(n2Var);
        androidx.appcompat.app.g0.a(n2Var);
        throw null;
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return e2.c(this);
    }

    @Override // k1.n.c
    public void N1() {
        super.N1();
        o2.c(this, k.f19944a, new l9.l() { // from class: u0.d
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(e.h2((__NativeAlias_n2_bf2635) obj));
            }
        });
    }

    @Override // j2.f2
    public void f0(final q2.b0 b0Var) {
        o2.c(this, k.f19944a, new l9.l() { // from class: u0.c
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(e.g2(b0Var, (__NativeAlias_n2_bf2635) obj));
            }
        });
        this.D.m(b0Var);
    }

    public final void i2(l9.l lVar) {
        this.D = lVar;
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return e2.a(this);
    }
}
