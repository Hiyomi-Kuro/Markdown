package androidx.compose.ui.layout;

import android.graphics.Rect;
import h2.l0;
import h2.s0;
import j2.i0;
import j2.__NativeAlias_n2_bf2635;
import java.util.List;
import p.y0;
import x0.d2;
import x0.g2;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a0 extends k1.n.c implements i0, __NativeAlias_n2_bf2635 {
    private int D = -1;
    private f E;
    private final l9.l F;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s f2493q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s sVar) {
            super(1);
            this.f2493q = sVar;
        }

        public final void a(s.a aVar) {
            s.a.K(aVar, this.f2493q, 0, 0, 0.0f, 4, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        final /* synthetic */ a0 q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ f f2495r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0 a0Var, f fVar) {
            super(1);
            this.q = a0Var;
            this.f2495r = fVar;
        }

        public final void a(l0 l0Var) {
            a0 a0Var = this.q;
            a0Var.j2(a0Var.g2().d());
            if (this.q.h2() > 0) {
                long jA = l0Var.t().a();
                y0 y0VarJ = this.f2495r.j();
                int i10 = (int) (jA >> 32);
                int i11 = (int) (jA & 4294967295L);
                f0[] f0VarArr = h0.a();
                int length = f0VarArr.length;
                int i12 = 0;
                while (i12 < length) {
                    f0 f0Var = f0VarArr[i12];
                    Object objE = y0VarJ.e(f0Var);
                    m9.t.b(objE);
                    s0 s0Var = (s0) objE;
                    l0 l0Var2 = l0Var;
                    h0.f(l0Var2, f0Var.a(), s0Var.a(), i10, i11);
                    if (s0Var.g()) {
                        h0.f(l0Var2, s0Var.c(), s0Var.d(), i10, i11);
                        h0.f(l0Var2, s0Var.e(), s0Var.f(), i10, i11);
                    }
                    h0.f(l0Var2, f0Var.b(), s0Var.b(), i10, i11);
                    i12++;
                    l0Var = l0Var2;
                }
                l0 l0Var3 = l0Var;
                if (this.q.e2().h()) {
                    p.l0 l0VarE2 = this.q.e2();
                    a0 a0Var2 = this.q;
                    Object[] objArr = l0VarE2.f15388a;
                    int i13 = l0VarE2.f15389b;
                    for (int i14 = 0; i14 < i13; i14++) {
                        g2 g2Var = (g2) objArr[i14];
                        u uVar = (u) a0Var2.f2().get(i14);
                        Rect rect = (Rect) g2Var.getValue();
                        l0Var3.p1(uVar.h(), rect.left);
                        l0Var3.p1(uVar.s(), rect.top);
                        l0Var3.p1(uVar.o(), rect.right);
                        l0Var3.p1(uVar.r(), rect.bottom);
                    }
                }
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((l0) obj);
            return n0.f23721a;
        }
    }

    public a0(f fVar) {
        this.E = fVar;
        this.F = new b(this, fVar);
    }

    @Override // j2.i0
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.d(this, mVar, lVar, i10);
    }

    @Override // j2.n2
    public Object T() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    public final p.l0 e2() {
        return this.E.h();
    }

    @Override // j2.i0
    public h2.e0 f(l lVar, h2.b0 b0Var, long j10) {
        s sVarT = b0Var.T(j10);
        return h2.f0.c(lVar, sVarT.E0(), sVarT.w0(), null, this.F, new a(sVarT), 4, null);
    }

    public final List f2() {
        return this.E.g();
    }

    public final d2 g2() {
        return this.E.i();
    }

    public final int h2() {
        return this.D;
    }

    public final void i2(f fVar) {
        if (this.E != fVar) {
            this.E = fVar;
            j2.l0.c(this);
        }
    }

    public final void j2(int i10) {
        this.D = i10;
    }

    @Override // j2.i0
    public /* synthetic */ int o(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.a(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int u(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.c(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int y(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.b(this, mVar, lVar, i10);
    }
}
