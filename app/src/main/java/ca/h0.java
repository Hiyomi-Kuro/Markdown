package ca;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface h0 extends m {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static Object a(h0 h0Var, o oVar, Object obj) {
            m9.t.e(oVar, "visitor");
            return oVar.h(h0Var, obj);
        }

        public static m b(h0 h0Var) {
            return null;
        }
    }

    boolean B0(h0 h0Var);

    z9.i i();

    Collection p(gb.c cVar, l9.l lVar);

    Object u0(g0 g0Var);

    List x0();

    u0 z0(gb.c cVar);
}
