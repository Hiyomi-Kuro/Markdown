package androidx.compose.ui.layout;

import c.j0;
import java.util.Spliterator;
import kotlin.uuid.Uuid;
import x0.b1;
import x0.g4;
import x0.k0;
import x0.l3;
import x0.r5;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f2503a = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        a() {
        }

        public String toString() {
            return "ReusedSlotId";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k1.n f2504q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f2505r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f2506s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f2507t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k1.n nVar, l9.p pVar, int i10, int i11) {
            super(2);
            this.f2504q = nVar;
            this.f2505r = pVar;
            this.f2506s = i10;
            this.f2507t = i11;
        }

        public final void a(x0.o oVar, int i10) {
            b0.b(this.f2504q, this.f2505r, oVar, l3.a(this.f2506s | 1), this.f2507t);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ c0 f2508q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(c0 c0Var) {
            super(0);
            this.f2508q = c0Var;
        }

        public final void a() {
            this.f2508q.d();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ c0 f2509q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k1.n f2510r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f2511s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f2512t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f2513u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(c0 c0Var, k1.n nVar, l9.p pVar, int i10, int i11) {
            super(2);
            this.f2509q = c0Var;
            this.f2510r = nVar;
            this.f2511s = pVar;
            this.f2512t = i10;
            this.f2513u = i11;
        }

        public final void a(x0.o oVar, int i10) {
            b0.a(this.f2509q, this.f2510r, this.f2511s, oVar, l3.a(this.f2512t | 1), this.f2513u);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    public static final void a(c0 c0Var, k1.n nVar, l9.p pVar, x0.o oVar, int i10, int i11) {
        int i12;
        x0.o oVarP = oVar.p(-511989831);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.l(c0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.U(nVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.l(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i12 & 147) != 146, i12 & 1)) {
            if (i13 != 0) {
                nVar = k1.n.f13140a;
            }
            if (x0.y.L()) {
                x0.y.U(-511989831, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:125)");
            }
            int iA = p.r.a(x0.i.b(oVarP, 0));
            x0.a0 a0VarE = x0.i.e(oVarP, 0);
            k1.n nVarE = k1.k.e(oVarP, nVar);
            k0 k0VarG = oVarP.G();
            l9.a aVarA = j2.n0.f12508g0.a();
            if (!j0.a(oVarP.u())) {
                x0.i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, c0Var, c0Var.g());
            r5.b(oVarA, a0VarE, c0Var.e());
            r5.b(oVarA, pVar, c0Var.f());
            j2.g.a aVar = j2.g.f12423f;
            r5.b(oVarA, k0VarG, aVar.e());
            r5.b(oVarA, nVarE, aVar.d());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            oVarP.R();
            if (oVarP.t()) {
                oVarP.V(-1259216055);
                oVarP.K();
            } else {
                oVarP.V(-1259274676);
                boolean zL = oVarP.l(c0Var);
                Object objG = oVarP.g();
                if (zL || objG == x0.o.f22761a.a()) {
                    objG = new c(c0Var);
                    oVarP.L(objG);
                }
                b1.e((l9.a) objG, oVarP, 0);
                oVarP.K();
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        k1.n nVar2 = nVar;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new d(c0Var, nVar2, pVar, i10, i11));
        }
    }

    public static final void b(k1.n nVar, l9.p pVar, x0.o oVar, int i10, int i11) {
        int i12;
        l9.p pVar2;
        x0.o oVarP = oVar.p(-1298353104);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.l(pVar) ? 32 : 16;
        }
        if (oVarP.C((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                nVar = k1.n.f13140a;
            }
            k1.n nVar2 = nVar;
            if (x0.y.L()) {
                x0.y.U(-1298353104, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:92)");
            }
            Object objG = oVarP.g();
            if (objG == x0.o.f22761a.a()) {
                objG = new c0();
                oVarP.L(objG);
            }
            pVar2 = pVar;
            a((c0) objG, nVar2, pVar2, oVarP, (i12 << 3) & 1008, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
            nVar = nVar2;
        } else {
            pVar2 = pVar;
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new b(nVar, pVar2, i10, i11));
        }
    }


    public static final a c() {
        return f2503a;
    }
}
