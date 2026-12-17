package oc;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface q1 extends c9.i.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f15017k = b.f15018p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static /* synthetic */ void a(q1 q1Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            q1Var.d(cancellationException);
        }

        public static Object b(q1 q1Var, Object obj, l9.p pVar) {
            return c9.i.b.a.a(q1Var, obj, pVar);
        }

        public static c9.i.b c(q1 q1Var, c9.i.c cVar) {
            return c9.i.b.a.b(q1Var, cVar);
        }

        public static c9.i d(q1 q1Var, c9.i.c cVar) {
            return c9.i.b.a.c(q1Var, cVar);
        }

        public static c9.i e(q1 q1Var, c9.i iVar) {
            return c9.i.b.a.d(q1Var, iVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements c9.i.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final /* synthetic */ b f15018p = new b();

        private b() {
        }
    }

    y0 V(l9.l lVar);

    Object X(c9.e eVar);

    boolean b();

    void d(CancellationException cancellationException);

    boolean f();

    q1 getParent();

    kc.h q();

    y0 r(boolean z10, boolean z11, l9.l lVar);

    boolean start();

    s t(u uVar);

    CancellationException v();
}
