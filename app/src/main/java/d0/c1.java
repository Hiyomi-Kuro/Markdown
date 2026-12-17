package d0;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c1 implements h2.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l3 f8557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y2.f1 f8559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.a f8560e;

    public c1(l3 l3Var, int i10, y2.f1 f1Var, l9.a aVar) {
        this.f8557b = l3Var;
        this.f8558c = i10;
        this.f8559d = f1Var;
        this.f8560e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(c1 c1Var, androidx.compose.ui.layout.l lVar, androidx.compose.ui.layout.s sVar, int i10, androidx.compose.ui.layout.s.a aVar) {
        int i11 = c1Var.f8558c;
        y2.f1 f1Var = c1Var.f8559d;
        r3 r3Var = (r3) c1Var.f8560e.b();
        c1Var.f8557b.o(w.o0.Horizontal, __NativeAlias_e3_98c4c2.c(aVar, i11, f1Var, r3Var != null ? r3Var.f() : null, lVar.getLayoutDirection() == f3.v.Rtl, sVar.E0()), i10, sVar.E0());
        androidx.compose.ui.layout.s.a.P(aVar, sVar, Math.round(-c1Var.f8557b.h()), 0, 0.0f, 4, null);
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
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return m9.t.a(this.f8557b, c1Var.f8557b) && this.f8558c == c1Var.f8558c && m9.t.a(this.f8559d, c1Var.f8559d) && m9.t.a(this.f8560e, c1Var.f8560e);
    }

    @Override // h2.w
    public h2.e0 f(final androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10) {
        long j11;
        if (b0Var.S(f3.b.k(j10)) < f3.b.l(j10)) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = f3.b.d(j11, 0, IntCompanionObject.MAX_VALUE, 0, 0, 13, null);
        }
        final androidx.compose.ui.layout.s sVarT = b0Var.T(j10);
        final int iMin = Math.min(sVarT.E0(), f3.b.l(j11));
        return h2.f0.b(lVar, iMin, sVarT.w0(), null, new l9.l() { // from class: d0.b1
            @Override // l9.l
            public final Object m(Object obj) {
                return c1.i(c1.this, lVar, sVarT, iMin, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    public int hashCode() {
        return (((((this.f8557b.hashCode() * 31) + this.f8558c) * 31) + this.f8559d.hashCode()) * 31) + this.f8560e.hashCode();
    }

    @Override // h2.w
    public /* synthetic */ int o(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.a(this, mVar, lVar, i10);
    }

    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f8557b + ", cursorOffset=" + this.f8558c + ", transformedText=" + this.f8559d + ", textLayoutResultProvider=" + this.f8560e + ')';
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
