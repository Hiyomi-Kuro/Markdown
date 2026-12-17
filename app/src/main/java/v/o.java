package v;

import h1.b0;
import x0.a5;
import x0.g4;
import x0.l3;
import y8.n0;
import y.e;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f20674a = a5.e();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.p f20675p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f20676q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k1.n f20677r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.q f20678s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l9.a f20679t;

        a(l9.p pVar, boolean z10, k1.n nVar, l9.q qVar, l9.a aVar) {
            this.f20675p = pVar;
            this.f20676q = z10;
            this.f20677r = nVar;
            this.f20678s = qVar;
            this.f20679t = aVar;
        }

        public final void a(h hVar, x0.o oVar, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= oVar.U(hVar) ? 4 : 2;
            }
            if (!oVar.C((i10 & 19) != 18, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(424163756, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.android.kt:290)");
            }
            String str = (String) this.f20675p.u(oVar, 0);
            if (lc.p.g0(str)) {
                e.c("Label must not be blank");
            }
            y.k(str, this.f20676q, hVar, this.f20677r, this.f20678s, this.f20679t, oVar, (i10 << 6) & 896, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a((h) obj, (x0.o) obj2, ((Number) obj3).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(o oVar, h hVar, int i10, x0.o oVar2, int i11) {
        oVar.b(hVar, oVar2, l3.a(i10 | 1));
        return n0.f23721a;
    }

    public static /* synthetic */ void f(o oVar, l9.p pVar, k1.n nVar, boolean z10, l9.q qVar, l9.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = k1.n.f13140a;
        }
        k1.n nVar2 = nVar;
        boolean z11 = (i10 & 4) != 0 ? true : z10;
        if ((i10 & 8) != 0) {
            qVar = null;
        }
        oVar.e(pVar, nVar2, z11, qVar, aVar);
    }

    public final void b(final h hVar, x0.o oVar, final int i10) {
        x0.o oVarP = oVar.p(1320309496);
        int i11 = (i10 & 6) == 0 ? (oVarP.U(hVar) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(this) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(1320309496, i11, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.android.kt:248)");
            }
            b0 b0Var = this.f20674a;
            int size = b0Var.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((l9.q) b0Var.get(i12)).l(hVar, oVarP, Integer.valueOf(i11 & 14));
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: v.n
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return o.c(o.this, hVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void d() {
        this.f20674a.clear();
    }

    public final void e(l9.p pVar, k1.n nVar, boolean z10, l9.q qVar, l9.a aVar) {
        this.f20674a.add(f1.g.c(424163756, true, new a(pVar, z10, nVar, qVar, aVar)));
    }

    public final void g() {
        this.f20674a.add(v.a.f20635a.a());
    }
}
