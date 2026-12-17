package i0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements k0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f11736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f11737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.a f11738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u.c1 f11739d = new u.c1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h1.h0 f11740e = new h1.h0(new l9.l() { // from class: i0.a
        @Override // l9.l
        public final Object m(Object obj) {
                return k.E(k.this, (l9.a) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l9.l f11741f = new l9.l() { // from class: i0.b
        @Override // l9.l
        public final Object m(Object obj) {
                return k.C(k.this, obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l9.l f11742g = new l9.l() { // from class: i0.c
        @Override // l9.l
        public final Object m(Object obj) {
                return k.D(k.this, obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ActionMode f11743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f11744i;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g0.g f11745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l9.a f11746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private l9.a f11747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final View f11748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g0.c f11749e;

        public a(g0.g gVar, l9.a aVar, l9.a aVar2, View view) {
            this.f11745a = gVar;
            this.f11746b = aVar;
            this.f11747c = aVar2;
            this.f11748d = view;
        }

        private final boolean c(Menu menu) {
            g0.c cVar = (g0.c) this.f11746b.b();
            if (m9.t.a(cVar, this.f11749e)) {
                return false;
            }
            menu.clear();
            List listB = cVar.b();
            int size = listB.size();
            int i10 = 1;
            int i11 = 1;
            for (int i12 = 0; i12 < size; i12++) {
                final g0.b bVar = (g0.b) listB.get(i12);
                if (bVar instanceof g0.d) {
                    int i13 = i10 + 1;
                    MenuItem menuItemAdd = menu.add(i11, i10, i10, ((g0.d) bVar).b());
                    menuItemAdd.setShowAsAction(2);
                    menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: i0.j
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            return k.a.d(bVar, a.this, menuItem);
                        }
                    });
                    i10 = i13;
                } else if (bVar instanceof g0.h) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        g0.h hVar = (g0.h) bVar;
                        p1.f11774a.e(menu, i10, this.f11748d.getContext(), hVar.c(), hVar.b());
                        i10++;
                    }
                } else if (bVar instanceof g0.f) {
                    i11++;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(g0.b bVar, a aVar, MenuItem menuItem) {
            ((g0.d) bVar).d().m(aVar.f11745a);
            return true;
        }

        @Override // i0.l0
        public q1.g a(ActionMode actionMode, View view) {
            return (q1.g) this.f11747c.b();
        }

        @Override // i0.l0
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // i0.l0
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            c(menu);
            return menu.size() > 0;
        }

        @Override // i0.l0
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f11745a.close();
        }

        @Override // i0.l0
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return c(menu);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements g0.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qc.d f11750a = qc.g.b(0, null, null, 7, null);

        public final Object a(c9.e eVar) {
            Object objK = this.f11750a.k(eVar);
            return objK == d9.b.f() ? objK : y8.n0.f23721a;
        }

        @Override // g0.g
        public void close() {
            this.f11750a.n(y8.n0.f23721a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11751t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ k f11752u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ k0.i f11753v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k kVar, k0.i iVar, c9.e eVar) {
            super(1, eVar);
            this.f11752u = kVar;
            this.f11753v = iVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void G(k kVar, l0 l0Var, b bVar) {
            ActionMode actionModeB = j1.f11735a.b(kVar.f11736a, l0Var);
            m9.t.a(kVar.f11743h, actionModeB);
            if (actionModeB == null) {
                bVar.close();
            }
        }

        public final c9.e E(c9.e eVar) {
            return new c(this.f11752u, this.f11753v, eVar);
        }

        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final Object F(c9.e eVar) {
            return ((c) E(eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.l
        public final Object m(Object obj) {
            return F((c9.e) obj);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f11751t;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    final b bVar = new b();
                    final l0 l0VarS = this.f11752u.s(bVar, this.f11753v);
                    Looper looperMyLooper = Looper.myLooper();
                    Handler handler = this.f11752u.f11736a.getHandler();
                    if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                        Runnable runnable = this.f11752u.f11744i;
                        if (runnable == null) {
                            final k kVar = this.f11752u;
                            Runnable runnable2 = new Runnable() { // from class: i0.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k.c.G(kVar, l0VarS, bVar);
                                }
                            };
                            this.f11752u.f11744i = runnable2;
                            runnable = runnable2;
                        }
                        e9.b.a(this.f11752u.f11736a.post(runnable));
                    } else {
                        k kVar2 = this.f11752u;
                        ActionMode actionModeB = j1.f11735a.b(kVar2.f11736a, l0VarS);
                        if (actionModeB == null) {
                            return y8.n0.f23721a;
                        }
                        kVar2.f11743h = actionModeB;
                    }
                    this.f11751t = 1;
                    if (bVar.a(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                this.f11752u.f11740e.f();
                ActionMode actionMode = this.f11752u.f11743h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                Runnable runnable3 = this.f11752u.f11744i;
                if (runnable3 != null) {
                    e9.b.a(this.f11752u.f11736a.removeCallbacks(runnable3));
                }
                this.f11752u.f11743h = null;
                return y8.n0.f23721a;
            } catch (Throwable th) {
                this.f11752u.f11740e.f();
                ActionMode actionMode2 = this.f11752u.f11743h;
                if (actionMode2 != null) {
                    actionMode2.finish();
                }
                Runnable runnable4 = this.f11752u.f11744i;
                if (runnable4 != null) {
                    e9.b.a(this.f11752u.f11736a.removeCallbacks(runnable4));
                }
                this.f11752u.f11743h = null;
                throw th;
            }
        }
    }

    public k(View view, l9.l lVar, l9.a aVar) {
        this.f11736a = view;
        this.f11737b = lVar;
        this.f11738c = aVar;
    }

    private final Object A(Object obj, l9.l lVar, final l9.a aVar) {
        final m9.o0 o0Var = new m9.o0();
        this.f11740e.j(obj, lVar, new l9.a() { // from class: i0.i
            @Override // l9.a
            public final Object b() {
                return k.B(o0Var, aVar);
            }
        });
        Object obj2 = o0Var.f14422p;
        if (obj2 != null) {
            return obj2;
        }
        m9.t.r("result");
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 B(m9.o0 o0Var, l9.a aVar) {
        o0Var.f14422p = aVar.b();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 C(k kVar, Object obj) {
        ActionMode actionMode = kVar.f11743h;
        if (actionMode != null) {
            actionMode.invalidate();
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 D(k kVar, Object obj) {
        ActionMode actionMode = kVar.f11743h;
        if (actionMode != null) {
            j1.f11735a.a(actionMode);
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 E(k kVar, final l9.a aVar) {
        Handler handler = kVar.f11736a.getHandler();
        if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
            aVar.b();
        } else {
            Handler handler2 = kVar.f11736a.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: i0.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.F(aVar);
                    }
                });
            }
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(l9.a aVar) {
        aVar.b();
    }

    private final q1.g r(k0.i iVar) {
        h2.q qVar = (h2.q) this.f11738c.b();
        return iVar.J(qVar).r(h2.r.e(qVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l0 s(b bVar, final k0.i iVar) {
        l0 l0Var;
        a aVar = new a(bVar, new l9.a() { // from class: i0.d
            @Override // l9.a
            public final Object b() {
                return k.t(k.this, iVar);
            }
        }, new l9.a() { // from class: i0.e
            @Override // l9.a
            public final Object b() {
                return k.u(k.this, iVar);
            }
        }, this.f11736a);
        l9.l lVar = this.f11737b;
        return (lVar == null || (l0Var = (l0) lVar.m(aVar)) == null) ? aVar : l0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0.c t(k kVar, k0.i iVar) {
        return kVar.y(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.g u(k kVar, k0.i iVar) {
        return kVar.w(iVar);
    }

    private final q1.g w(final k0.i iVar) {
        return (q1.g) A("positioner", this.f11742g, new l9.a() { // from class: i0.h
            @Override // l9.a
            public final Object b() {
                return k.x(k.this, iVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.g x(k kVar, k0.i iVar) {
        return kVar.r(iVar);
    }

    private final g0.c y(final k0.i iVar) {
        return (g0.c) A("dataBuilder", this.f11741f, new l9.a() { // from class: i0.g
            @Override // l9.a
            public final Object b() {
                return k.z(iVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0.c z(k0.i iVar) {
        return iVar.B0();
    }

    public final void G() {
        this.f11740e.p();
    }

    @Override // k0.j
    public Object a(k0.i iVar, c9.e eVar) {
        Object objE = u.c1.e(this.f11739d, null, new c(this, iVar, null), eVar, 1, null);
        return objE == d9.b.f() ? objE : y8.n0.f23721a;
    }

    public final void v() {
        this.f11740e.q();
        this.f11740e.f();
        ActionMode actionMode = this.f11743h;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.f11743h = null;
    }
}
