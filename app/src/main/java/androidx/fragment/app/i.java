package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import androidx.lifecycle.t0;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.p, w0, androidx.lifecycle.j, z5.i {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    static final Object f4417r0 = new Object();
    boolean A;
    boolean B;
    boolean C;
    boolean D;
    boolean E;
    boolean F;
    boolean G;
    int H;
    androidx.fragment.app.q I;
    androidx.fragment.app.n J;
    i L;
    int M;
    int N;
    String O;
    boolean P;
    boolean Q;
    boolean R;
    boolean S;
    boolean T;
    private boolean V;
    ViewGroup W;
    View X;
    boolean Y;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    j f4418a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    Handler f4419b0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    boolean f4421d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    LayoutInflater f4422e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    boolean f4423f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f4424g0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    androidx.lifecycle.q f4426i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    b0 f4427j0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    t0.c f4429l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    z5.h f4430m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f4431n0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Bundle f4435q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    SparseArray f4437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Bundle f4438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Boolean f4439t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Bundle f4441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    i f4442w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f4444y;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f4433p = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f4440u = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f4443x = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Boolean f4445z = null;
    androidx.fragment.app.q K = new r();
    boolean U = true;
    boolean Z = true;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    Runnable f4420c0 = new b();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    androidx.lifecycle.l.b f4425h0 = androidx.lifecycle.l.b.RESUMED;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    androidx.lifecycle.x f4428k0 = new androidx.lifecycle.x();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final AtomicInteger f4432o0 = new AtomicInteger();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final ArrayList f4434p0 = new ArrayList();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final m f4436q0 = new c();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends migration.probe.alias.__NativeAliasRootActivityResult.FCBase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f4446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ migration.probe.alias.__NativeAliasRootActivityResult.GA f4447b;

        a(AtomicReference atomicReference, migration.probe.alias.__NativeAliasRootActivityResult.GA aVar) {
            this.f4446a = atomicReference;
            this.f4447b = aVar;
        }


        public void b(Object obj, q3.c cVar) {
            migration.probe.alias.__NativeAliasRootActivityResult.FC cVar2 = (migration.probe.alias.__NativeAliasRootActivityResult.FC) this.f4446a.get();
            if (cVar2 == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            cVar2.b(obj, cVar);
        }


        public void c() {
            migration.probe.alias.__NativeAliasRootActivityResult.FC cVar = (migration.probe.alias.__NativeAliasRootActivityResult.FC) this.f4446a.getAndSet(null);
            if (cVar != null) {
                cVar.c();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.B1();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends m {
        c() {
            super(null);
        }

        @Override // androidx.fragment.app.i.m
        void a() {
            i.this.f4430m0.c();
            i0.c(i.this);
            Bundle bundle = i.this.f4435q;
            i.this.f4430m0.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.c(false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0 f4452p;

        e(f0 f0Var) {
            this.f4452p = f0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4452p.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f extends w4.k {
        f() {
        }

        @Override // w4.k
        public View f(int i10) {
            View view = i.this.X;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + i.this + " does not have a view");
        }

        @Override // w4.k
        public boolean g() {
            return i.this.X != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class g implements androidx.lifecycle.n {
        g() {
        }

        @Override // androidx.lifecycle.n
        public void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
            View view;
            if (aVar != androidx.lifecycle.l.a.ON_STOP || (view = i.this.X) == null) {
                return;
            }
            k.a(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h implements migration.probe.alias.__NativeAliasRootActivityResult.NA<Void, migration.probe.alias.__NativeAliasRootActivityResult.FE> {
        h() {
        }


        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public migration.probe.alias.__NativeAliasRootActivityResult.FE apply(Void r10) {
            i iVar = i.this;
            Object obj = iVar.J;
            return obj instanceof migration.probe.alias.__NativeAliasRootActivityResult.FF ? ((migration.probe.alias.__NativeAliasRootActivityResult.FF) obj).l() : iVar.o1().l();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0067i extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ migration.probe.alias.__NativeAliasRootActivityResult.NA<Void, migration.probe.alias.__NativeAliasRootActivityResult.FE> f4457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicReference f4458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ migration.probe.alias.__NativeAliasRootActivityResult.GA f4459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ migration.probe.alias.__NativeAliasRootActivityResult.FB f4460d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0067i(migration.probe.alias.__NativeAliasRootActivityResult.NA<Void, migration.probe.alias.__NativeAliasRootActivityResult.FE> aVar, AtomicReference atomicReference, migration.probe.alias.__NativeAliasRootActivityResult.GA aVar2, migration.probe.alias.__NativeAliasRootActivityResult.FB bVar) {
            super(null);
            this.f4457a = aVar;
            this.f4458b = atomicReference;
            this.f4459c = aVar2;
            this.f4460d = bVar;
        }

        @Override // androidx.fragment.app.i.m
        void a() {
            String strH = i.this.h();
            this.f4458b.set(this.f4457a.apply(null).l(strH, i.this, this.f4459c, this.f4460d));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f4462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f4463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f4467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f4468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ArrayList f4469h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ArrayList f4470i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f4471j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f4472k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f4473l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f4474m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f4475n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f4476o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f4477p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f4478q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        float f4479r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        View f4480s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f4481t;

        j() {
            Object obj = i.f4417r0;
            this.f4472k = obj;
            this.f4473l = null;
            this.f4474m = obj;
            this.f4475n = null;
            this.f4476o = obj;
            this.f4479r = 1.0f;
            this.f4480s = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class k {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class l extends RuntimeException {
        public l(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class m {
        private m() {
        }

        abstract void a();

        /* synthetic */ m(b bVar) {
            this();
        }
    }

    public i() {
        W();
    }

    private int D() {
        androidx.lifecycle.l.b bVar = this.f4425h0;
        return (bVar == androidx.lifecycle.l.b.INITIALIZED || this.L == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.L.D());
    }

    private i T(boolean z10) {
        String str;
        if (z10) {
            x4.c.h(this);
        }
        i iVar = this.f4442w;
        if (iVar != null) {
            return iVar;
        }
        androidx.fragment.app.q qVar = this.I;
        if (qVar == null || (str = this.f4443x) == null) {
            return null;
        }
        return qVar.c0(str);
    }

    private void W() {
        this.f4426i0 = new androidx.lifecycle.q(this);
        this.f4430m0 = z5.h.a(this);
        this.f4429l0 = null;
        if (this.f4434p0.contains(this.f4436q0)) {
            return;
        }
        n1(this.f4436q0);
    }

    public static i Y(Context context, String str, Bundle bundle) {
        try {
            i iVar = (i) androidx.fragment.app.m.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return iVar;
            }
            bundle.setClassLoader(iVar.getClass().getClassLoader());
            iVar.v1(bundle);
            return iVar;
        } catch (IllegalAccessException e10) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new l("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new l("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }

    public static /* synthetic */ void a(i iVar) {
        iVar.f4427j0.e(iVar.f4438s);
        iVar.f4438s = null;
    }

    private j f() {
        if (this.f4418a0 == null) {
            this.f4418a0 = new j();
        }
        return this.f4418a0;
    }

    private migration.probe.alias.__NativeAliasRootActivityResult.FC l1(migration.probe.alias.__NativeAliasRootActivityResult.GA aVar, migration.probe.alias.__NativeAliasRootActivityResult.NA<Void, migration.probe.alias.__NativeAliasRootActivityResult.FE> aVar2, migration.probe.alias.__NativeAliasRootActivityResult.FB bVar) {
        if (this.f4433p <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            n1(new C0067i(aVar2, atomicReference, aVar, bVar));
            return new a(atomicReference, aVar);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    private void n1(m mVar) {
        if (this.f4433p >= 0) {
            mVar.a();
        } else {
            this.f4434p0.add(mVar);
        }
    }

    private void s1() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.X != null) {
            Bundle bundle = this.f4435q;
            t1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f4435q = null;
    }

    View A() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        return jVar.f4480s;
    }

    public boolean A0(MenuItem menuItem) {
        return false;
    }

    void A1(ArrayList arrayList, ArrayList arrayList2) {
        f();
        j jVar = this.f4418a0;
        jVar.f4469h = arrayList;
        jVar.f4470i = arrayList2;
    }

    public final Object B() {
        androidx.fragment.app.n nVar = this.J;
        if (nVar == null) {
            return null;
        }
        return nVar.r();
    }

    public void B0(Menu menu) {
    }

    public void B1() {
        if (this.f4418a0 == null || !f().f4481t) {
            return;
        }
        if (this.J == null) {
            f().f4481t = false;
        } else if (Looper.myLooper() != this.J.m().getLooper()) {
            this.J.m().postAtFrontOfQueue(new d());
        } else {
            c(true);
        }
    }

    public LayoutInflater C(Bundle bundle) {
        androidx.fragment.app.n nVar = this.J;
        if (nVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterY = nVar.y();
        f4.u.a(layoutInflaterY, this.K.t0());
        return layoutInflaterY;
    }

    public void C0() {
        this.V = true;
    }

    public void D0(boolean z10) {
    }

    int E() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return 0;
        }
        return jVar.f4468g;
    }

    public void E0(Menu menu) {
    }

    public final i F() {
        return this.L;
    }

    public void F0(boolean z10) {
    }

    public final androidx.fragment.app.q G() {
        androidx.fragment.app.q qVar = this.I;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void G0(int i10, String[] strArr, int[] iArr) {
    }

    boolean H() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return false;
        }
        return jVar.f4463b;
    }

    public void H0() {
        this.V = true;
    }

    int I() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return 0;
        }
        return jVar.f4466e;
    }

    public void I0(Bundle bundle) {
    }

    int J() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return 0;
        }
        return jVar.f4467f;
    }

    public void J0() {
        this.V = true;
    }

    float K() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return 1.0f;
        }
        return jVar.f4479r;
    }

    public void K0() {
        this.V = true;
    }

    public Object L() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f4474m;
        return obj == f4417r0 ? y() : obj;
    }

    public void L0(View view, Bundle bundle) {
    }

    public final Resources M() {
        return p1().getResources();
    }

    public void M0(Bundle bundle) {
        this.V = true;
    }

    public Object N() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f4472k;
        return obj == f4417r0 ? u() : obj;
    }

    void N0(Bundle bundle) {
        this.K.O0();
        this.f4433p = 3;
        this.V = false;
        g0(bundle);
        if (this.V) {
            s1();
            this.K.v();
        } else {
            throw new h0("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public Object O() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        return jVar.f4475n;
    }

    void O0() {
        Iterator it = this.f4434p0.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a();
        }
        this.f4434p0.clear();
        this.K.k(this.J, d(), this);
        this.f4433p = 0;
        this.V = false;
        j0(this.J.j());
        if (this.V) {
            this.I.F(this);
            this.K.w();
        } else {
            throw new h0("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public Object P() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f4476o;
        return obj == f4417r0 ? O() : obj;
    }

    void P0(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    ArrayList Q() {
        ArrayList arrayList;
        j jVar = this.f4418a0;
        return (jVar == null || (arrayList = jVar.f4469h) == null) ? new ArrayList() : arrayList;
    }

    boolean Q0(MenuItem menuItem) {
        if (this.P) {
            return false;
        }
        if (l0(menuItem)) {
            return true;
        }
        return this.K.y(menuItem);
    }

    ArrayList R() {
        ArrayList arrayList;
        j jVar = this.f4418a0;
        return (jVar == null || (arrayList = jVar.f4470i) == null) ? new ArrayList() : arrayList;
    }

    void R0(Bundle bundle) {
        this.K.O0();
        this.f4433p = 1;
        this.V = false;
        this.f4426i0.a(new g());
        m0(bundle);
        this.f4423f0 = true;
        if (this.V) {
            this.f4426i0.h(androidx.lifecycle.l.a.ON_CREATE);
            return;
        }
        throw new h0("Fragment " + this + " did not call through to super.onCreate()");
    }

    public final String S(int i10) {
        return M().getString(i10);
    }

    boolean S0(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.P) {
            return false;
        }
        if (this.T && this.U) {
            p0(menu, menuInflater);
            z10 = true;
        }
        return this.K.A(menu, menuInflater) | z10;
    }

    void T0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.K.O0();
        this.G = true;
        this.f4427j0 = new b0(this, n(), new w4.f(this));
        View viewQ0 = q0(layoutInflater, viewGroup, bundle);
        this.X = viewQ0;
        if (viewQ0 == null) {
            if (this.f4427j0.d()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f4427j0 = null;
            return;
        }
        this.f4427j0.c();
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.X + " for Fragment " + this);
        }
        x0.b(this.X, this.f4427j0);
        y0.b(this.X, this.f4427j0);
        z5.m.b(this.X, this.f4427j0);
        this.f4428k0.j(this.f4427j0);
    }

    public View U() {
        return this.X;
    }

    void U0() {
        this.K.B();
        this.f4426i0.h(androidx.lifecycle.l.a.ON_DESTROY);
        this.f4433p = 0;
        this.V = false;
        this.f4423f0 = false;
        r0();
        if (this.V) {
            return;
        }
        throw new h0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public androidx.lifecycle.v V() {
        return this.f4428k0;
    }

    void V0() {
        this.K.C();
        if (this.X != null && this.f4427j0.w().b().f(androidx.lifecycle.l.b.CREATED)) {
            this.f4427j0.a(androidx.lifecycle.l.a.ON_DESTROY);
        }
        this.f4433p = 1;
        this.V = false;
        t0();
        if (this.V) {
            androidx.loader.app.a.b(this).c();
            this.G = false;
        } else {
            throw new h0("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    void W0() {
        this.f4433p = -1;
        this.V = false;
        u0();
        this.f4422e0 = null;
        if (this.V) {
            if (this.K.E0()) {
                return;
            }
            this.K.B();
            this.K = new r();
            return;
        }
        throw new h0("Fragment " + this + " did not call through to super.onDetach()");
    }

    void X() {
        W();
        this.f4424g0 = this.f4440u;
        this.f4440u = UUID.randomUUID().toString();
        this.A = false;
        this.B = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.H = 0;
        this.I = null;
        this.K = new r();
        this.J = null;
        this.M = 0;
        this.N = 0;
        this.O = null;
        this.P = false;
        this.Q = false;
    }

    LayoutInflater X0(Bundle bundle) {
        LayoutInflater layoutInflaterV0 = v0(bundle);
        this.f4422e0 = layoutInflaterV0;
        return layoutInflaterV0;
    }

    void Y0() {
        onLowMemory();
    }

    public final boolean Z() {
        return this.J != null && this.A;
    }

    void Z0(boolean z10) {
        z0(z10);
    }

    public final boolean a0() {
        if (this.P) {
            return true;
        }
        androidx.fragment.app.q qVar = this.I;
        return qVar != null && qVar.I0(this.L);
    }

    boolean a1(MenuItem menuItem) {
        if (this.P) {
            return false;
        }
        if (this.T && this.U && A0(menuItem)) {
            return true;
        }
        return this.K.H(menuItem);
    }

    final boolean b0() {
        return this.H > 0;
    }

    void b1(Menu menu) {
        if (this.P) {
            return;
        }
        if (this.T && this.U) {
            B0(menu);
        }
        this.K.I(menu);
    }

    void c(boolean z10) {
        ViewGroup viewGroup;
        androidx.fragment.app.q qVar;
        j jVar = this.f4418a0;
        if (jVar != null) {
            jVar.f4481t = false;
        }
        if (this.X == null || (viewGroup = this.W) == null || (qVar = this.I) == null) {
            return;
        }
        f0 f0VarR = f0.r(viewGroup, qVar);
        f0VarR.t();
        if (z10) {
            this.J.m().post(new e(f0VarR));
        } else {
            f0VarR.k();
        }
        Handler handler = this.f4419b0;
        if (handler != null) {
            handler.removeCallbacks(this.f4420c0);
            this.f4419b0 = null;
        }
    }

    public final boolean c0() {
        if (!this.U) {
            return false;
        }
        androidx.fragment.app.q qVar = this.I;
        return qVar == null || qVar.J0(this.L);
    }

    void c1() {
        this.K.K();
        if (this.X != null) {
            this.f4427j0.a(androidx.lifecycle.l.a.ON_PAUSE);
        }
        this.f4426i0.h(androidx.lifecycle.l.a.ON_PAUSE);
        this.f4433p = 6;
        this.V = false;
        C0();
        if (this.V) {
            return;
        }
        throw new h0("Fragment " + this + " did not call through to super.onPause()");
    }

    w4.k d() {
        return new f();
    }

    boolean d0() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return false;
        }
        return jVar.f4481t;
    }

    void d1(boolean z10) {
        D0(z10);
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.M));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.N));
        printWriter.print(" mTag=");
        printWriter.println(this.O);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f4433p);
        printWriter.print(" mWho=");
        printWriter.print(this.f4440u);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.H);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.A);
        printWriter.print(" mRemoving=");
        printWriter.print(this.B);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.D);
        printWriter.print(" mInLayout=");
        printWriter.println(this.E);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.P);
        printWriter.print(" mDetached=");
        printWriter.print(this.Q);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.U);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.T);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.R);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Z);
        if (this.I != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.I);
        }
        if (this.J != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.J);
        }
        if (this.L != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.L);
        }
        if (this.f4441v != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f4441v);
        }
        if (this.f4435q != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f4435q);
        }
        if (this.f4437r != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f4437r);
        }
        if (this.f4438s != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f4438s);
        }
        i iVarT = T(false);
        if (iVarT != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(iVarT);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f4444y);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(H());
        if (t() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(t());
        }
        if (x() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(x());
        }
        if (I() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(I());
        }
        if (J() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(J());
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (this.X != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.X);
        }
        if (o() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(o());
        }
        if (s() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.K + ":");
        this.K.U(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean e0() {
        androidx.fragment.app.q qVar = this.I;
        if (qVar == null) {
            return false;
        }
        return qVar.M0();
    }

    boolean e1(Menu menu) {
        boolean z10 = false;
        if (this.P) {
            return false;
        }
        if (this.T && this.U) {
            E0(menu);
            z10 = true;
        }
        return this.K.M(menu) | z10;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    void f0() {
        this.K.O0();
    }

    void f1() {
        boolean zK0 = this.I.K0(this);
        Boolean bool = this.f4445z;
        if (bool == null || bool.booleanValue() != zK0) {
            this.f4445z = Boolean.valueOf(zK0);
            F0(zK0);
            this.K.N();
        }
    }

    i g(String str) {
        return str.equals(this.f4440u) ? this : this.K.g0(str);
    }

    public void g0(Bundle bundle) {
        this.V = true;
    }

    void g1() {
        this.K.O0();
        this.K.Y(true);
        this.f4433p = 7;
        this.V = false;
        H0();
        if (!this.V) {
            throw new h0("Fragment " + this + " did not call through to super.onResume()");
        }
        androidx.lifecycle.q qVar = this.f4426i0;
        androidx.lifecycle.l.a aVar = androidx.lifecycle.l.a.ON_RESUME;
        qVar.h(aVar);
        if (this.X != null) {
            this.f4427j0.a(aVar);
        }
        this.K.O();
    }

    String h() {
        return "fragment_" + this.f4440u + "_rq#" + this.f4432o0.getAndIncrement();
    }

    public void h0(int i10, int i11, Intent intent) {
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    void h1(Bundle bundle) {
        I0(bundle);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.lifecycle.j
    public t0.c i() {
        Application application;
        if (this.I == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f4429l0 == null) {
            Context applicationContext = p1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && androidx.fragment.app.q.F0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + p1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f4429l0 = new m0(application, this, p());
        }
        return this.f4429l0;
    }

    public void i0(Activity activity) {
        this.V = true;
    }

    void i1() {
        this.K.O0();
        this.K.Y(true);
        this.f4433p = 5;
        this.V = false;
        J0();
        if (!this.V) {
            throw new h0("Fragment " + this + " did not call through to super.onStart()");
        }
        androidx.lifecycle.q qVar = this.f4426i0;
        androidx.lifecycle.l.a aVar = androidx.lifecycle.l.a.ON_START;
        qVar.h(aVar);
        if (this.X != null) {
            this.f4427j0.a(aVar);
        }
        this.K.P();
    }

    @Override // androidx.lifecycle.j
    public s5.a j() {
        Application application;
        Context applicationContext = p1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + p1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        s5.b bVar = new s5.b();
        if (application != null) {
            bVar.c(t0.a.f5045g, application);
        }
        bVar.c(i0.f4983a, this);
        bVar.c(i0.f4984b, this);
        if (p() != null) {
            bVar.c(i0.f4985c, p());
        }
        return bVar;
    }

    public void j0(Context context) {
        this.V = true;
        androidx.fragment.app.n nVar = this.J;
        Activity activityI = nVar == null ? null : nVar.i();
        if (activityI != null) {
            this.V = false;
            i0(activityI);
        }
    }

    void j1() {
        this.K.R();
        if (this.X != null) {
            this.f4427j0.a(androidx.lifecycle.l.a.ON_STOP);
        }
        this.f4426i0.h(androidx.lifecycle.l.a.ON_STOP);
        this.f4433p = 4;
        this.V = false;
        K0();
        if (this.V) {
            return;
        }
        throw new h0("Fragment " + this + " did not call through to super.onStop()");
    }

    public final androidx.fragment.app.j k() {
        androidx.fragment.app.n nVar = this.J;
        if (nVar == null) {
            return null;
        }
        return (androidx.fragment.app.j) nVar.i();
    }

    public void k0(i iVar) {
    }

    void k1() {
        Bundle bundle = this.f4435q;
        L0(this.X, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.K.S();
    }

    public boolean l() {
        Boolean bool;
        j jVar = this.f4418a0;
        if (jVar == null || (bool = jVar.f4478q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean l0(MenuItem menuItem) {
        return false;
    }

    public boolean m() {
        Boolean bool;
        j jVar = this.f4418a0;
        if (jVar == null || (bool = jVar.f4477p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void m0(Bundle bundle) {
        this.V = true;
        r1();
        if (this.K.L0(1)) {
            return;
        }
        this.K.z();
    }

    public final migration.probe.alias.__NativeAliasRootActivityResult.FC m1(migration.probe.alias.__NativeAliasRootActivityResult.GA aVar, migration.probe.alias.__NativeAliasRootActivityResult.FB bVar) {
        return l1(aVar, new h(), bVar);
    }

    @Override // androidx.lifecycle.w0
    public v0 n() {
        if (this.I == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (D() != androidx.lifecycle.l.b.INITIALIZED.ordinal()) {
            return this.I.A0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public Animation n0(int i10, boolean z10, int i11) {
        return null;
    }

    View o() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        return jVar.f4462a;
    }

    public Animator o0(int i10, boolean z10, int i11) {
        return null;
    }

    public final androidx.fragment.app.j o1() {
        androidx.fragment.app.j jVarK = k();
        if (jVarK != null) {
            return jVarK;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        o1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.V = true;
    }

    public final Bundle p() {
        return this.f4441v;
    }

    public void p0(Menu menu, MenuInflater menuInflater) {
    }

    public final Context p1() {
        Context contextS = s();
        if (contextS != null) {
            return contextS;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Override // z5.i
    public final z5.f q() {
        return this.f4430m0.b();
    }

    public View q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.f4431n0;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public final View q1() {
        View viewU = U();
        if (viewU != null) {
            return viewU;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final androidx.fragment.app.q r() {
        if (this.J != null) {
            return this.K;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public void r0() {
        this.V = true;
    }

    void r1() {
        Bundle bundle;
        Bundle bundle2 = this.f4435q;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.K.Z0(bundle);
        this.K.z();
    }

    public Context s() {
        androidx.fragment.app.n nVar = this.J;
        if (nVar == null) {
            return null;
        }
        return nVar.j();
    }

    public void s0() {
    }

    int t() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return 0;
        }
        return jVar.f4464c;
    }

    public void t0() {
        this.V = true;
    }

    final void t1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f4437r;
        if (sparseArray != null) {
            this.X.restoreHierarchyState(sparseArray);
            this.f4437r = null;
        }
        this.V = false;
        M0(bundle);
        if (this.V) {
            if (this.X != null) {
                this.f4427j0.a(androidx.lifecycle.l.a.ON_CREATE);
            }
        } else {
            throw new h0("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(Uuid.SIZE_BITS);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("}");
        sb2.append(" (");
        sb2.append(this.f4440u);
        if (this.M != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.M));
        }
        if (this.O != null) {
            sb2.append(" tag=");
            sb2.append(this.O);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public Object u() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        return jVar.f4471j;
    }

    public void u0() {
        this.V = true;
    }

    void u1(int i10, int i11, int i12, int i13) {
        if (this.f4418a0 == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        f().f4464c = i10;
        f().f4465d = i11;
        f().f4466e = i12;
        f().f4467f = i13;
    }

    q3.o v() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public LayoutInflater v0(Bundle bundle) {
        return C(bundle);
    }

    public void v1(Bundle bundle) {
        if (this.I != null && e0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f4441v = bundle;
    }

    @Override // androidx.lifecycle.p
    public androidx.lifecycle.l w() {
        return this.f4426i0;
    }

    public void w0(boolean z10) {
    }

    void w1(View view) {
        f().f4480s = view;
    }

    int x() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return 0;
        }
        return jVar.f4465d;
    }

    public void x0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.V = true;
    }

    void x1(int i10) {
        if (this.f4418a0 == null && i10 == 0) {
            return;
        }
        f();
        this.f4418a0.f4468g = i10;
    }

    public Object y() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        return jVar.f4473l;
    }

    public void y0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.V = true;
        androidx.fragment.app.n nVar = this.J;
        Activity activityI = nVar == null ? null : nVar.i();
        if (activityI != null) {
            this.V = false;
            x0(activityI, attributeSet, bundle);
        }
    }

    void y1(boolean z10) {
        if (this.f4418a0 == null) {
            return;
        }
        f().f4463b = z10;
    }

    q3.o z() {
        j jVar = this.f4418a0;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public void z0(boolean z10) {
    }

    void z1(float f10) {
        f().f4479r = f10;
    }
}
