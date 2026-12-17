package p2;

import android.os.CancellationSignal;
import l9.p;
import m9.v;
import oc.j0;
import oc.q1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f15827q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CancellationSignal cancellationSignal) {
            super(1);
            this.f15827q = cancellationSignal;
        }

        public final void a(Throwable th) {
            if (th != null) {
                this.f15827q.cancel();
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1 c(j0 j0Var, CancellationSignal cancellationSignal, p pVar) {
        final q1 q1VarD = oc.k.d(j0Var, null, null, pVar, 3, null);
        q1VarD.V(new a(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: p2.e
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                f.d(q1VarD);
            }
        });
        return q1VarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(q1 q1Var) {
        q1.a.a(q1Var, null, 1, null);
    }
}
