package d0;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_h1_98c4c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f1 f8674a = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements f1 {
        a() {
        }

        @Override // d0.f1
        public d1 a(KeyEvent keyEvent) {
            d1 d1Var = null;
            if (b2.d.f(keyEvent) && b2.d.d(keyEvent)) {
                long jA = b2.d.a(keyEvent);
                v1 v1Var = v1.f8952a;
                if (b2.a.q(jA, v1Var.j())) {
                    d1Var = d1.SELECT_LINE_LEFT;
                } else if (b2.a.q(jA, v1Var.k())) {
                    d1Var = d1.SELECT_LINE_RIGHT;
                } else if (b2.a.q(jA, v1Var.l())) {
                    d1Var = d1.SELECT_HOME;
                } else if (b2.a.q(jA, v1Var.i())) {
                    d1Var = d1.SELECT_END;
                }
            } else if (b2.d.d(keyEvent)) {
                long jA2 = b2.d.a(keyEvent);
                v1 v1Var2 = v1.f8952a;
                if (b2.a.q(jA2, v1Var2.j())) {
                    d1Var = d1.LINE_LEFT;
                } else if (b2.a.q(jA2, v1Var2.k())) {
                    d1Var = d1.LINE_RIGHT;
                } else if (b2.a.q(jA2, v1Var2.l())) {
                    d1Var = d1.HOME;
                } else if (b2.a.q(jA2, v1Var2.i())) {
                    d1Var = d1.END;
                }
            }
            return d1Var == null ? __NativeAlias_g1_98c4c2.b().a(keyEvent) : d1Var;
        }
    }

    public static final f1 a() {
        return f8674a;
    }
}
