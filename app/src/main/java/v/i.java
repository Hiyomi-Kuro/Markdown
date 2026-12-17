package v;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d2.k0;
import d2.q0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l9.l f20666a;

        a(l9.l lVar) {
            this.f20666a = lVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(k0 k0Var, c9.e eVar) {
            Object objC = h0.a.c(k0Var, this.f20666a, eVar);
            return objC == d9.b.f() ? objC : n0.f23721a;
        }
    }

    public static final k1.n a(k1.n nVar, l9.l lVar) {
        return q0.c(nVar, j.f20667a, new a(lVar));
    }
}
