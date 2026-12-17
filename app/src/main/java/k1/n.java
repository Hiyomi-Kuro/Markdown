package k1;

import j2.__NativeAlias_h1_bf2635;
import j2.__NativeAlias_o1_bf2635;
import oc.j0;
import oc.k0;
import oc.q1;
import oc.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13140a = a.f13141b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ a f13141b = new a();

        private a() {
        }

        @Override // k1.n
        public boolean a(l9.l lVar) {
            return true;
        }

        @Override // k1.n
        public Object b(Object obj, l9.p pVar) {
            return obj;
        }

        @Override // k1.n
        public n e(n nVar) {
            return nVar;
        }

        public String toString() {
            return "Modifier";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b extends n {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c implements j2.k {
        private boolean A;
        private l9.a B;
        private boolean C;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private j0 f13143q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f13144r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private c f13146t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private c f13147u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private __NativeAlias_o1_bf2635 f13148v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private __NativeAlias_h1_bf2635 f13149w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f13150x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f13151y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f13152z;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private c f13142p = this;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f13145s = -1;

        public final __NativeAlias_h1_bf2635 A1() {
            return this.f13149w;
        }

        @Override // j2.k
        public final c B() {
            return this.f13142p;
        }

        public final j0 B1() {
            j0 j0Var = this.f13143q;
            if (j0Var != null) {
                return j0Var;
            }
            j0 j0VarA = k0.a(j2.l.q(this).getCoroutineContext().y(u1.a((q1) j2.l.q(this).getCoroutineContext().c(q1.f15017k))));
            this.f13143q = j0VarA;
            return j0VarA;
        }

        public final boolean C1() {
            return this.f13150x;
        }

        public final int D1() {
            return this.f13144r;
        }

        public final __NativeAlias_o1_bf2635 E1() {
            return this.f13148v;
        }

        public final c F1() {
            return this.f13146t;
        }

        public boolean G1() {
            return true;
        }

        public final boolean H1() {
            return this.f13151y;
        }

        public final boolean I1() {
            return this.C;
        }

        public void J1() {
            if (this.C) {
                g2.a.b("node attached multiple times");
            }
            if (!(this.f13149w != null)) {
                g2.a.b("attach invoked on a node without a coordinator");
            }
            this.C = true;
            this.f13152z = true;
        }

        public void K1() {
            if (!this.C) {
                g2.a.b("Cannot detach a node that is not attached");
            }
            if (this.f13152z) {
                g2.a.b("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.A) {
                g2.a.b("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.C = false;
            j0 j0Var = this.f13143q;
            if (j0Var != null) {
                k0.d(j0Var, new p());
                this.f13143q = null;
            }
        }

        public void L1() {
        }

        public /* synthetic */ void M1() {
            j2.j.a(this);
        }

        public void N1() {
        }

        public /* synthetic */ void O1() {
            j2.j.b(this);
        }

        public void P1() {
        }

        public void Q1() {
            if (!this.C) {
                g2.a.b("reset() called on an unattached node");
            }
            P1();
        }

        public void R1() {
            if (!this.C) {
                g2.a.b("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.f13152z) {
                g2.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.f13152z = false;
            L1();
            this.A = true;
        }

        public void S1() {
            if (!this.C) {
                g2.a.b("node detached multiple times");
            }
            if (!(this.f13149w != null)) {
                g2.a.b("detach invoked on a node without a coordinator");
            }
            if (!this.A) {
                g2.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.A = false;
            l9.a aVar = this.B;
            if (aVar != null) {
                aVar.b();
            }
            N1();
        }

        public final void T1(int i10) {
            this.f13145s = i10;
        }

        public void U1(c cVar) {
            this.f13142p = cVar;
        }

        public final void V1(c cVar) {
            this.f13147u = cVar;
        }

        public final void W1(l9.a aVar) {
            this.B = aVar;
        }

        public final void X1(boolean z10) {
            this.f13150x = z10;
        }

        public final void Y1(int i10) {
            this.f13144r = i10;
        }

        public final void Z1(__NativeAlias_o1_bf2635 o1Var) {
            this.f13148v = o1Var;
        }

        public final void a2(c cVar) {
            this.f13146t = cVar;
        }

        public final void b2(boolean z10) {
            this.f13151y = z10;
        }

        public final void c2(l9.a aVar) {
            j2.l.q(this).J(aVar);
        }

        public void d2(__NativeAlias_h1_bf2635 h1Var) {
            this.f13149w = h1Var;
        }

        public final int y1() {
            return this.f13145s;
        }

        public final c z1() {
            return this.f13147u;
        }
    }

    boolean a(l9.l lVar);

    Object b(Object obj, l9.p pVar);

    n e(n nVar);
}
