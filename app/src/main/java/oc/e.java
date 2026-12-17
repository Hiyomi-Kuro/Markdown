package oc;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14961b = AtomicIntegerFieldUpdater.newUpdater(e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0[] f14962a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a extends w1 {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f14963w = AtomicReferenceFieldUpdater.newUpdater(oc.e.a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final m f14964t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public y0 f14965u;

        public a(m mVar) {
            this.f14964t = mVar;
        }

        public final void B(b bVar) {
            f14963w.set(this, bVar);
        }

        public final void C(y0 y0Var) {
            this.f14965u = y0Var;
        }

        @Override // oc.n1
        public void c(Throwable th) {
            if (th != null) {
                Object objJ = this.f14964t.J(th);
                if (objJ != null) {
                    this.f14964t.Y(objJ);
                    b bVarY = y();
                    if (bVarY != null) {
                        bVarY.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (e.d().decrementAndGet(e.this) == 0) {
                m mVar = this.f14964t;
                q0[] q0VarArr = e.this.f14962a;
                ArrayList arrayList = new ArrayList(q0VarArr.length);
                for (q0 q0Var : q0VarArr) {
                    arrayList.add(q0Var.i());
                }
                mVar.o(y8.x.b(arrayList));
            }
        }

        public final b y() {
            return (b) f14963w.get(this);
        }

        public final y0 z() {
            y0 y0Var = this.f14965u;
            if (y0Var != null) {
                return y0Var;
            }
            m9.t.r("handle");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final oc.e.a[] f14967a;

        public b(oc.e.a[] aVarArr) {
            this.f14967a = aVarArr;
        }

        public final void a() {
            for (oc.e.a aVar : this.f14967a) {
                aVar.z().a();
            }
        }

        @Override // oc.l
        public void c(Throwable th) {
            a();
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f14967a + ']';
        }
    }

    public e(q0[] q0VarArr) {
        this.f14962a = q0VarArr;
        this.notCompletedCount$volatile = q0VarArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater d() {
        return f14961b;
    }

    public final Object c(c9.e eVar) {
        n nVar = new n(d9.b.c(eVar), 1);
        nVar.C();
        int length = this.f14962a.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            q0 q0Var = this.f14962a[i10];
            q0Var.start();
            a aVar = new a(nVar);
            aVar.C(v1.m(q0Var, false, false, aVar, 3, null));
            y8.n0 n0Var = y8.n0.f23721a;
            aVarArr[i10] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11].B(bVar);
        }
        if (nVar.f()) {
            bVar.a();
        } else {
            p.c(nVar, bVar);
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV;
    }
}
