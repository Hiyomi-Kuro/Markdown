package androidx.compose.foundation;

import androidx.appcompat.app.g0;
import androidx.compose.ui.platform.y2;
import k1.n;
import l9.q;
import m9.v;
import u.q0;
import u.r0;
import u.t0;
import x0.g3;
import x0.j0;
import x0.o;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f2117a = j0.h(null, new l9.a() { // from class: u.s0
        @Override // l9.a
        public final Object b() {
            return androidx.compose.foundation.g.b();
        }
    }, 1, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x.j f2118q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q0 f2119r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(x.j jVar, q0 q0Var) {
            super(1);
            this.f2118q = jVar;
            this.f2119r = q0Var;
        }

        public final void a(y2 y2Var) {
            throw null;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            g0.a(obj);
            a(null);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ q0 f2120p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x.j f2121q;

        b(q0 q0Var, x.j jVar) {
            this.f2120p = q0Var;
            this.f2121q = jVar;
        }

        public final n a(n nVar, o oVar, int i10) {
            oVar.V(-353972293);
            if (y.L()) {
                y.U(-353972293, i10, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)");
            }
            r0 r0VarB = this.f2120p.b(this.f2121q, oVar, 0);
            boolean zU = oVar.U(r0VarB);
            Object objG = oVar.g();
            if (zU || objG == o.f22761a.a()) {
                objG = new h(r0VarB);
                oVar.L(objG);
            }
            h hVar = (h) objG;
            if (y.L()) {
                y.T();
            }
            oVar.K();
            return hVar;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return a((n) obj, (o) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q0 b() {
        return e.f2110a;
    }

    public static final g3 c() {
        return f2117a;
    }

    public static final n d(n nVar, x.j jVar, q0 q0Var) {
        if (q0Var == null) {
            return nVar;
        }
        if (q0Var instanceof t0) {
            return nVar.e(new IndicationModifierElement(jVar, (t0) q0Var));
        }
        return k1.k.b(nVar, androidx.compose.ui.platform.__NativeProbePlatformX2.b() ? new a(jVar, q0Var) : androidx.compose.ui.platform.__NativeProbePlatformX2.a(), new b(q0Var, jVar));
    }
}
