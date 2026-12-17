package d0;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a4 implements h2.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l3 f8523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y2.f1 f8525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.a f8526e;

    public a4(l3 l3Var, int i10, y2.f1 f1Var, l9.a aVar) {
        this.f8523b = l3Var;
        this.f8524c = i10;
        this.f8525d = f1Var;
        this.f8526e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(a4 a4Var, androidx.compose.ui.layout.s sVar, int i10, androidx.compose.ui.layout.s.a aVar) {
        int i11 = a4Var.f8524c;
        y2.f1 f1Var = a4Var.f8525d;
        r3 r3Var = (r3) a4Var.f8526e.b();
        a4Var.f8523b.o(w.o0.Vertical, __NativeAlias_e3_98c4c2.c(aVar, i11, f1Var, r3Var != null ? r3Var.f() : null, false, sVar.E0()), i10, sVar.w0());
        androidx.compose.ui.layout.s.a.P(aVar, sVar, 0, Math.round(-a4Var.f8523b.h()), 0.0f, 4, null);
        return y8.n0.f23721a;
    }

    @Override // h2.w
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.d(this, mVar, lVar, i10);
    }

    @Override // k1.n
    public /* synthetic */ boolean a(l9.l lVar) {
        return k1.o.a(this, lVar);
    }

    @Override // k1.n
    public /* synthetic */ Object b(Object obj, l9.p pVar) {
        return k1.o.b(this, obj, pVar);
    }

    @Override // k1.n
    public /* synthetic */ k1.n e(k1.n nVar) {
        return k1.m.a(this, nVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) obj;
        return m9.t.a(this.f8523b, a4Var.f8523b) && this.f8524c == a4Var.f8524c && m9.t.a(this.f8525d, a4Var.f8525d) && m9.t.a(this.f8526e, a4Var.f8526e);
    }

    @Override // h2.w
    public h2.e0 f(androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10) {
        final androidx.compose.ui.layout.s sVarT = b0Var.T(f3.b.d(j10, 0, 0, 0, IntCompanionObject.MAX_VALUE, 7, null));
        final int iMin = Math.min(sVarT.w0(), f3.b.k(j10));
        return h2.f0.b(lVar, sVarT.E0(), iMin, null, new l9.l() { // from class: d0.z3
            @Override // l9.l
            public final Object m(Object obj) {
                return a4.i(a4.this, sVarT, iMin, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    public int hashCode() {
        return (((((this.f8523b.hashCode() * 31) + this.f8524c) * 31) + this.f8525d.hashCode()) * 31) + this.f8526e.hashCode();
    }

    @Override // h2.w
    public /* synthetic */ int o(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.a(this, mVar, lVar, i10);
    }

    public String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f8523b + ", cursorOffset=" + this.f8524c + ", transformedText=" + this.f8525d + ", textLayoutResultProvider=" + this.f8526e + ')';
    }

    @Override // h2.w
    public /* synthetic */ int u(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.c(this, mVar, lVar, i10);
    }

    @Override // h2.w
    public /* synthetic */ int y(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.b(this, mVar, lVar, i10);
    }
}
