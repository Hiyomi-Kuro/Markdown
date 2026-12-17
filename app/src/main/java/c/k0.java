package c;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f6883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e4.a f6884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z8.m f6885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i0 f6886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f6887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f6888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6890h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends m9.v implements l9.l {
        a() {
            super(1);
        }

        public final void a(b bVar) {
            m9.t.e(bVar, "backEvent");
            k0.this.m(bVar);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((b) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* Keep the package type b addressable; an ABI rule must restore this nested owner's k0$b name. */
    final class __NativeAlias_K0B extends m9.v implements l9.l {
        __NativeAlias_K0B() {
            super(1);
        }

        public final void a(b bVar) {
            m9.t.e(bVar, "backEvent");
            k0.this.l(bVar);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((b) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c extends m9.v implements l9.a {
        c() {
            super(0);
        }

        public final void a() {
            k0.this.k();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class d extends m9.v implements l9.a {
        d() {
            super(0);
        }

        public final void a() {
            k0.this.j();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class e extends m9.v implements l9.a {
        e() {
            super(0);
        }

        public final void a() {
            k0.this.k();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f6896a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(l9.a aVar) {
            aVar.b();
        }

        public final OnBackInvokedCallback b(final l9.a aVar) {
            m9.t.e(aVar, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: c.l0
                public final void onBackInvoked() {
                    k0.f.c(aVar);
                }
            };
        }

        public final void d(Object obj, int i10, Object obj2) {
            m9.t.e(obj, "dispatcher");
            m9.t.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) obj2);
        }

        public final void e(Object obj, Object obj2) {
            m9.t.e(obj, "dispatcher");
            m9.t.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f6897a = new g();

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l9.l f6898a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l9.l f6899b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l9.a f6900c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l9.a f6901d;

            a(l9.l lVar, l9.l lVar2, l9.a aVar, l9.a aVar2) {
                this.f6898a = lVar;
                this.f6899b = lVar2;
                this.f6900c = aVar;
                this.f6901d = aVar2;
            }

            public void onBackCancelled() {
                this.f6901d.b();
            }

            public void onBackInvoked() {
                this.f6900c.b();
            }

            public void onBackProgressed(BackEvent backEvent) {
                m9.t.e(backEvent, "backEvent");
                this.f6899b.m(new b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                m9.t.e(backEvent, "backEvent");
                this.f6898a.m(new b(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(l9.l lVar, l9.l lVar2, l9.a aVar, l9.a aVar2) {
            m9.t.e(lVar, "onBackStarted");
            m9.t.e(lVar2, "onBackProgressed");
            m9.t.e(aVar, "onBackInvoked");
            m9.t.e(aVar2, "onBackCancelled");
            return new a(lVar, lVar2, aVar, aVar2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class h implements androidx.lifecycle.n, __NativeAlias_c_84a516 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final androidx.lifecycle.l f6902p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final i0 f6903q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private __NativeAlias_c_84a516 f6904r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k0 f6905s;

        public h(k0 k0Var, androidx.lifecycle.l lVar, i0 i0Var) {
            m9.t.e(lVar, "lifecycle");
            m9.t.e(i0Var, "onBackPressedCallback");
            this.f6905s = k0Var;
            this.f6902p = lVar;
            this.f6903q = i0Var;
            lVar.a(this);
        }

        @Override // c.c
        public void cancel() {
            this.f6902p.c(this);
            this.f6903q.i(this);
            __NativeAlias_c_84a516 cVar = this.f6904r;
            if (cVar != null) {
                cVar.cancel();
            }
            this.f6904r = null;
        }

        @Override // androidx.lifecycle.n
        public void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
            m9.t.e(pVar, "source");
            m9.t.e(aVar, "event");
            if (aVar == androidx.lifecycle.l.a.ON_START) {
                this.f6904r = this.f6905s.i(this.f6903q);
                return;
            }
            if (aVar != androidx.lifecycle.l.a.ON_STOP) {
                if (aVar == androidx.lifecycle.l.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                __NativeAlias_c_84a516 cVar = this.f6904r;
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class i implements __NativeAlias_c_84a516 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final i0 f6906p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k0 f6907q;

        public i(k0 k0Var, i0 i0Var) {
            m9.t.e(i0Var, "onBackPressedCallback");
            this.f6907q = k0Var;
            this.f6906p = i0Var;
        }

        @Override // c.c
        public void cancel() {
            this.f6907q.f6885c.remove(this.f6906p);
            if (m9.t.a(this.f6907q.f6886d, this.f6906p)) {
                this.f6906p.c();
                this.f6907q.f6886d = null;
            }
            this.f6906p.i(this);
            l9.a aVarB = this.f6906p.b();
            if (aVarB != null) {
                aVarB.b();
            }
            this.f6906p.k(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class j extends m9.q implements l9.a {
        j(Object obj) {
            super(0, obj, k0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            y();
            return y8.n0.f23721a;
        }

        public final void y() {
            ((k0) this.f14404q).p();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class k extends m9.q implements l9.a {
        k(Object obj) {
            super(0, obj, k0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            y();
            return y8.n0.f23721a;
        }

        public final void y() {
            ((k0) this.f14404q).p();
        }
    }

    public k0(Runnable runnable, e4.a aVar) {
        this.f6883a = runnable;
        this.f6884b = aVar;
        this.f6885c = new z8.m();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f6887e = i10 >= 34 ? g.f6897a.a(new a(), new __NativeAlias_K0B(), new c(), new d()) : f.f6896a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object objPrevious;
        i0 i0Var = this.f6886d;
        if (i0Var == null) {
            z8.m mVar = this.f6885c;
            ListIterator<?> listIterator = mVar.listIterator(mVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((i0) objPrevious).g());
            i0Var = (i0) objPrevious;
        }
        this.f6886d = null;
        if (i0Var != null) {
            i0Var.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(b bVar) {
        Object objPrevious;
        i0 i0Var = this.f6886d;
        if (i0Var == null) {
            z8.m mVar = this.f6885c;
            ListIterator<?> listIterator = mVar.listIterator(mVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((i0) objPrevious).g());
            i0Var = (i0) objPrevious;
        }
        if (i0Var != null) {
            i0Var.e(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(b bVar) {
        Object objPrevious;
        z8.m mVar = this.f6885c;
        ListIterator<?> listIterator = mVar.listIterator(mVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((i0) objPrevious).g());
        i0 i0Var = (i0) objPrevious;
        if (this.f6886d != null) {
            j();
        }
        this.f6886d = i0Var;
        if (i0Var != null) {
            i0Var.f(bVar);
        }
    }

    private final void o(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f6888f;
        OnBackInvokedCallback onBackInvokedCallback = this.f6887e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f6889g) {
            f.f6896a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f6889g = true;
        } else {
            if (z10 || !this.f6889g) {
                return;
            }
            f.f6896a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f6889g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z10 = this.f6890h;
        z8.m mVar = this.f6885c;
        boolean z11 = false;
        if (!j0.a(mVar) || !mVar.isEmpty()) {
            Iterator<?> it = mVar.iterator();
            while (it.hasNext()) {
                if (((i0) it.next()).g()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f6890h = z11;
        if (z11 != z10) {
            e4.a aVar = this.f6884b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z11);
            }
        }
    }

    public final void h(androidx.lifecycle.p pVar, i0 i0Var) {
        m9.t.e(pVar, "owner");
        m9.t.e(i0Var, "onBackPressedCallback");
        androidx.lifecycle.l lVarW = pVar.w();
        if (lVarW.b() == androidx.lifecycle.l.b.DESTROYED) {
            return;
        }
        i0Var.a(new h(this, lVarW, i0Var));
        p();
        i0Var.k(new j(this));
    }

    public final __NativeAlias_c_84a516 i(i0 i0Var) {
        m9.t.e(i0Var, "onBackPressedCallback");
        this.f6885c.add(i0Var);
        i iVar = new i(this, i0Var);
        i0Var.a(iVar);
        p();
        i0Var.k(new k(this));
        return iVar;
    }

    public final void k() {
        Object objPrevious;
        i0 i0Var = this.f6886d;
        if (i0Var == null) {
            z8.m mVar = this.f6885c;
            ListIterator<?> listIterator = mVar.listIterator(mVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((i0) objPrevious).g());
            i0Var = (i0) objPrevious;
        }
        this.f6886d = null;
        if (i0Var != null) {
            i0Var.d();
            return;
        }
        Runnable runnable = this.f6883a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        m9.t.e(onBackInvokedDispatcher, "invoker");
        this.f6888f = onBackInvokedDispatcher;
        o(this.f6890h);
    }

    public k0(Runnable runnable) {
        this(runnable, null);
    }
}
