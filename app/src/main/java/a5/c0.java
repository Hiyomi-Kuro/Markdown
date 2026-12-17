package a5;

import c.j0;
import java.util.Iterator;
import java.util.List;
import x0.g4;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.a f139q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l9.a aVar) {
            super(0);
            this.f139q = aVar;
        }

        @Override // l9.a
        public final Object b() {
            return this.f139q.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.q implements l9.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f140y = new b();

        b() {
            super(0, s.class, "<init>", "<init>()V", 0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final s b() {
            return new s();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f141q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10) {
            super(2);
            this.f141q = i10;
        }

        public final void a(x0.o oVar, int i10) {
            c0.a(oVar, this.f141q | 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    public static final void a(x0.o oVar, int i10) {
        x0.o oVarP = oVar.p(1257244356);
        if (i10 == 0 && oVarP.t()) {
            oVarP.z();
        } else {
            if (x0.y.L()) {
                x0.y.U(1257244356, i10, -1, "androidx.glance.appwidget.IgnoreResult (IgnoreResult.kt:34)");
            }
            b bVar = b.f140y;
            oVarP.e(-1115894518);
            oVarP.e(1886828752);
            if (!(oVarP.u() instanceof y4.b)) {
                x0.i.d();
            }
            oVarP.x();
            if (oVarP.m()) {
                oVarP.f(new a(bVar));
            } else {
                oVarP.I();
            }
            r5.a(oVarP);
            oVarP.R();
            oVarP.Q();
            oVarP.Q();
            if (x0.y.L()) {
                x0.y.T();
            }
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new c(i10));
        }
    }

    public static final boolean b(y4.i iVar) {
        if (iVar instanceof s) {
            return true;
        }
        if (!(iVar instanceof y4.k)) {
            return false;
        }
        List listE = ((y4.k) iVar).e();
        if (j0.a(listE) && listE.isEmpty()) {
            return false;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            if (b((y4.i) it.next())) {
                return true;
            }
        }
        return false;
    }
}
