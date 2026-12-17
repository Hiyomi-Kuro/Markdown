package h5;

import m9.v;
import x0.g4;
import x0.r5;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f11634y = new a();

        a() {
            super(0, j.class, "<init>", "<init>()V", 0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final j b() {
            return new j();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f11635q = new b();

        b() {
            super(2);
        }

        public final void a(j jVar, y4.p pVar) {
            jVar.c(pVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((j) obj, (y4.p) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ y4.p f11636q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f11637r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f11638s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y4.p pVar, int i10, int i11) {
            super(2);
            this.f11636q = pVar;
            this.f11637r = i10;
            this.f11638s = i11;
        }

        public final void a(x0.o oVar, int i10) {
            t.a(this.f11636q, oVar, this.f11637r | 1, this.f11638s);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    public static final void a(y4.p pVar, x0.o oVar, int i10, int i11) {
        int i12;
        x0.o oVarP = oVar.p(1380468206);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(pVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && oVarP.t()) {
            oVarP.z();
        } else {
            if (i13 != 0) {
                pVar = y4.p.f23596a;
            }
            if (y.L()) {
                y.U(1380468206, i12, -1, "androidx.glance.layout.Spacer (Spacer.kt:42)");
            }
            a aVar = a.f11634y;
            oVarP.e(-1115894518);
            oVarP.e(1886828752);
            if (!(oVarP.u() instanceof y4.b)) {
                x0.i.d();
            }
            oVarP.x();
            if (oVarP.m()) {
                oVarP.f(new y4.r(aVar));
            } else {
                oVarP.I();
            }
            r5.b(r5.a(oVarP), pVar, b.f11635q);
            oVarP.R();
            oVarP.Q();
            oVarP.Q();
            if (y.L()) {
                y.T();
            }
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new c(pVar, i10, i11));
        }
    }
}
