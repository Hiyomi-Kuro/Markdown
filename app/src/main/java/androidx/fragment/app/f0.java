package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.f0;
import f4.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f4373f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f4374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f0.c> f4375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<f0.c> f4376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4378e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final f0 a(ViewGroup viewGroup, androidx.fragment.app.q qVar) {
            m9.t.e(viewGroup, "container");
            m9.t.e(qVar, "fragmentManager");
            g0 g0VarX0 = qVar.x0();
            m9.t.d(g0VarX0, "fragmentManager.specialEffectsControllerFactory");
            return b(viewGroup, g0VarX0);
        }

        public final f0 b(ViewGroup viewGroup, g0 g0Var) {
            m9.t.e(viewGroup, "container");
            m9.t.e(g0Var, "factory");
            Object tag = viewGroup.getTag(v4.b.f20827b);
            if (tag instanceof f0) {
                return (f0) tag;
            }
            f0 f0VarA = g0Var.a(viewGroup);
            m9.t.d(f0VarA, "factory.createController(container)");
            viewGroup.setTag(v4.b.f20827b, f0VarA);
            return f0VarA;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends f0.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final v f4379h;

        /* JADX WARN: Illegal instructions before constructor call */
        private static <T> T checkedParameter(T value, String name) {
            m9.t.e(value, name);
            return value;
        }

        private static androidx.fragment.app.i checkedFragment(v stateManager, z3.e cancellationSignal) {
            m9.t.e(stateManager, "fragmentStateManager");
            m9.t.e(cancellationSignal, "cancellationSignal");
            androidx.fragment.app.i fragment = stateManager.k();
            m9.t.d(fragment, "fragmentStateManager.fragment");
            return fragment;
        }

        public b(f0.c.b bVar, f0.c.a aVar, v vVar, z3.e eVar) {
            super(checkedParameter(bVar, "finalState"), checkedParameter(aVar, "lifecycleImpact"), checkedFragment(vVar, eVar), eVar);
            this.f4379h = vVar;
        }

        @Override // androidx.fragment.app.f0.c
        public void e() {
            super.e();
            this.f4379h.m();
        }

        @Override // androidx.fragment.app.f0.c
        public void n() {
            if (i() != f0.c.a.ADDING) {
                if (i() == f0.c.a.REMOVING) {
                    androidx.fragment.app.i iVarK = this.f4379h.k();
                    m9.t.d(iVarK, "fragmentStateManager.fragment");
                    View viewQ1 = iVarK.q1();
                    m9.t.d(viewQ1, "fragment.requireView()");
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewQ1.findFocus() + " on view " + viewQ1 + " for Fragment " + iVarK);
                    }
                    viewQ1.clearFocus();
                    return;
                }
                return;
            }
            androidx.fragment.app.i iVarK2 = this.f4379h.k();
            m9.t.d(iVarK2, "fragmentStateManager.fragment");
            View viewFindFocus = iVarK2.X.findFocus();
            if (viewFindFocus != null) {
                iVarK2.w1(viewFindFocus);
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + iVarK2);
                }
            }
            View viewQ2 = h().q1();
            m9.t.d(viewQ2, "this.fragment.requireView()");
            if (viewQ2.getParent() == null) {
                this.f4379h.b();
                viewQ2.setAlpha(0.0f);
            }
            if (viewQ2.getAlpha() == 0.0f && viewQ2.getVisibility() == 0) {
                viewQ2.setVisibility(4);
            }
            viewQ2.setAlpha(iVarK2.K());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f4380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a f4381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.fragment.app.i f4382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f4383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f4384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4386g;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public static final a f4391p = new a(null);

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class a {
                public /* synthetic */ a(m9.k kVar) {
                    this();
                }

                public final b a(View view) {
                    m9.t.e(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                public final b b(int i10) {
                    if (i10 == 0) {
                        return b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i10);
                }

                private a() {
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.f0$c$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public /* synthetic */ class C0065b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f4397a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f4397a = iArr;
                }
            }

            public static final b g(int i10) {
                return f4391p.b(i10);
            }

            public final void f(View view) {
                m9.t.e(view, "view");
                int i10 = C0065b.f4397a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (androidx.fragment.app.q.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.f0$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public /* synthetic */ class C0066c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f4398a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f4398a = iArr;
            }
        }

        public c(b bVar, a aVar, androidx.fragment.app.i iVar, z3.e eVar) {
            m9.t.e(bVar, "finalState");
            m9.t.e(aVar, "lifecycleImpact");
            m9.t.e(iVar, "fragment");
            m9.t.e(eVar, "cancellationSignal");
            this.f4380a = bVar;
            this.f4381b = aVar;
            this.f4382c = iVar;
            this.f4383d = new ArrayList();
            this.f4384e = new LinkedHashSet();
            eVar.b(new z3.e.a() { // from class: w4.r
                @Override // z3.e.a
                public final void onCancel() {
                    f0.c.b(f0.c.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(f0.c cVar) {
            m9.t.e(cVar, "this$0");
            cVar.d();
        }

        public final void c(Runnable runnable) {
            m9.t.e(runnable, "listener");
            this.f4383d.add(runnable);
        }

        public final void d() {
            if (this.f4385f) {
                return;
            }
            this.f4385f = true;
            if (this.f4384e.isEmpty()) {
                e();
                return;
            }
            Iterator it = z8.u.M0(this.f4384e).iterator();
            while (it.hasNext()) {
                ((z3.e) it.next()).a();
            }
        }

        public void e() {
            if (this.f4386g) {
                return;
            }
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f4386g = true;
            Iterator it = this.f4383d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void f(z3.e eVar) {
            m9.t.e(eVar, "signal");
            if (this.f4384e.remove(eVar) && this.f4384e.isEmpty()) {
                e();
            }
        }

        public final b g() {
            return this.f4380a;
        }

        public final androidx.fragment.app.i h() {
            return this.f4382c;
        }

        public final a i() {
            return this.f4381b;
        }

        public final boolean j() {
            return this.f4385f;
        }

        public final boolean k() {
            return this.f4386g;
        }

        public final void l(z3.e eVar) {
            m9.t.e(eVar, "signal");
            n();
            this.f4384e.add(eVar);
        }

        public final void m(b bVar, a aVar) {
            m9.t.e(bVar, "finalState");
            m9.t.e(aVar, "lifecycleImpact");
            int i10 = C0066c.f4398a[aVar.ordinal()];
            if (i10 == 1) {
                if (this.f4380a == b.REMOVED) {
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4382c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f4381b + " to ADDING.");
                    }
                    this.f4380a = b.VISIBLE;
                    this.f4381b = a.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4382c + " mFinalState = " + this.f4380a + " -> REMOVED. mLifecycleImpact  = " + this.f4381b + " to REMOVING.");
                }
                this.f4380a = b.REMOVED;
                this.f4381b = a.REMOVING;
                return;
            }
            if (i10 == 3 && this.f4380a != b.REMOVED) {
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4382c + " mFinalState = " + this.f4380a + " -> " + bVar + '.');
                }
                this.f4380a = bVar;
            }
        }

        public abstract void n();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f4380a + " lifecycleImpact = " + this.f4381b + " fragment = " + this.f4382c + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4399a;

        static {
            int[] iArr = new int[f0.c.a.values().length];
            try {
                iArr[f0.c.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4399a = iArr;
        }
    }

    public f0(ViewGroup viewGroup) {
        m9.t.e(viewGroup, "container");
        this.f4374a = viewGroup;
        this.f4375b = new ArrayList<>();
        this.f4376c = new ArrayList<>();
    }

    private final void c(f0.c.b bVar, f0.c.a aVar, v vVar) {
        synchronized (this.f4375b) {
            z3.e eVar = new z3.e();
            androidx.fragment.app.i iVarK = vVar.k();
            m9.t.d(iVarK, "fragmentStateManager.fragment");
            f0.c cVarL = l(iVarK);
            if (cVarL != null) {
                cVarL.m(bVar, aVar);
                return;
            }
            final b bVar2 = new b(bVar, aVar, vVar, eVar);
            this.f4375b.add(bVar2);
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.d0
                @Override // java.lang.Runnable
                public final void run() {
                    f0.d(f0.this, bVar2);
                }
            });
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.e0
                @Override // java.lang.Runnable
                public final void run() {
                    f0.e(f0.this, bVar2);
                }
            });
            n0 n0Var = n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(f0 f0Var, b bVar) {
        m9.t.e(f0Var, "this$0");
        m9.t.e(bVar, "$operation");
        if (f0Var.f4375b.contains(bVar)) {
            f0.c.b bVarG = bVar.g();
            View view = bVar.h().X;
            m9.t.d(view, "operation.fragment.mView");
            bVarG.f(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f0 f0Var, b bVar) {
        m9.t.e(f0Var, "this$0");
        m9.t.e(bVar, "$operation");
        f0Var.f4375b.remove(bVar);
        f0Var.f4376c.remove(bVar);
    }

    private final f0.c l(androidx.fragment.app.i iVar) {
        Object next;
        Iterator it = this.f4375b.iterator();
        while (it.hasNext()) {
            next = it.next();
            f0.c cVar = (f0.c) next;
            if (m9.t.a(cVar.h(), iVar) && !cVar.j()) {
                return (f0.c) next;
            }
        }
        next = null;
        return (f0.c) next;
    }

    private final f0.c m(androidx.fragment.app.i iVar) {
        Object next;
        Iterator it = this.f4376c.iterator();
        while (it.hasNext()) {
            next = it.next();
            f0.c cVar = (f0.c) next;
            if (m9.t.a(cVar.h(), iVar) && !cVar.j()) {
                return (f0.c) next;
            }
        }
        next = null;
        return (f0.c) next;
    }

    public static final f0 r(ViewGroup viewGroup, androidx.fragment.app.q qVar) {
        return f4373f.a(viewGroup, qVar);
    }

    public static final f0 s(ViewGroup viewGroup, g0 g0Var) {
        return f4373f.b(viewGroup, g0Var);
    }

    private final void u() {
        for (f0.c cVar : this.f4375b) {
            if (cVar.i() == f0.c.a.ADDING) {
                View viewQ1 = cVar.h().q1();
                m9.t.d(viewQ1, "fragment.requireView()");
                cVar.m(f0.c.b.f4391p.b(viewQ1.getVisibility()), f0.c.a.NONE);
            }
        }
    }

    public final void f(f0.c.b bVar, v vVar) {
        m9.t.e(bVar, "finalState");
        m9.t.e(vVar, "fragmentStateManager");
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + vVar.k());
        }
        c(bVar, f0.c.a.ADDING, vVar);
    }

    public final void g(v vVar) {
        m9.t.e(vVar, "fragmentStateManager");
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + vVar.k());
        }
        c(f0.c.b.GONE, f0.c.a.NONE, vVar);
    }

    public final void h(v vVar) {
        m9.t.e(vVar, "fragmentStateManager");
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + vVar.k());
        }
        c(f0.c.b.REMOVED, f0.c.a.REMOVING, vVar);
    }

    public final void i(v vVar) {
        m9.t.e(vVar, "fragmentStateManager");
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + vVar.k());
        }
        c(f0.c.b.VISIBLE, f0.c.a.NONE, vVar);
    }

    public abstract void j(List list, boolean z10);

    public final void k() {
        if (this.f4378e) {
            return;
        }
        if (!u0.S(this.f4374a)) {
            n();
            this.f4377d = false;
            return;
        }
        synchronized (this.f4375b) {
            try {
                if (!this.f4375b.isEmpty()) {
                    List<c> listL0 = z8.u.L0(this.f4376c);
                    this.f4376c.clear();
                    for (f0.c cVar : listL0) {
                        if (androidx.fragment.app.q.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + cVar);
                        }
                        cVar.d();
                        if (!cVar.k()) {
                            this.f4376c.add(cVar);
                        }
                    }
                    u();
                    List listL1 = z8.u.L0(this.f4375b);
                    this.f4375b.clear();
                    this.f4376c.addAll(listL1);
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = listL1.iterator();
                    while (it.hasNext()) {
                        ((f0.c) it.next()).n();
                    }
                    j(listL1, this.f4377d);
                    this.f4377d = false;
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                n0 n0Var = n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zS = u0.S(this.f4374a);
        synchronized (this.f4375b) {
            try {
                u();
                Iterator it = this.f4375b.iterator();
                while (it.hasNext()) {
                    ((f0.c) it.next()).n();
                }
                for (f0.c cVar : z8.u.L0(this.f4376c)) {
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zS ? "" : "Container " + this.f4374a + " is not attached to window. ") + "Cancelling running operation " + cVar);
                    }
                    cVar.d();
                }
                for (f0.c cVar2 : z8.u.L0(this.f4375b)) {
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zS ? "" : "Container " + this.f4374a + " is not attached to window. ") + "Cancelling pending operation " + cVar2);
                    }
                    cVar2.d();
                }
                n0 n0Var = n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.f4378e) {
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f4378e = false;
            k();
        }
    }

    public final f0.c.a p(v vVar) {
        m9.t.e(vVar, "fragmentStateManager");
        androidx.fragment.app.i iVarK = vVar.k();
        m9.t.d(iVarK, "fragmentStateManager.fragment");
        f0.c cVarL = l(iVarK);
        f0.c.a aVarI = cVarL != null ? cVarL.i() : null;
        f0.c cVarM = m(iVarK);
        f0.c.a aVarI2 = cVarM != null ? cVarM.i() : null;
        int i10 = aVarI == null ? -1 : d.f4399a[aVarI.ordinal()];
        return (i10 == -1 || i10 == 1) ? aVarI2 : aVarI;
    }

    public final ViewGroup q() {
        return this.f4374a;
    }

    public final void t() {
        Object objPrevious;
        synchronized (this.f4375b) {
            try {
                u();
                List list = this.f4375b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    f0.c cVar = (f0.c) objPrevious;
                    f0.c.b.a aVar = f0.c.b.f4391p;
                    View view = cVar.h().X;
                    m9.t.d(view, "operation.fragment.mView");
                    f0.c.b bVarA = aVar.a(view);
                    f0.c.b bVarG = cVar.g();
                    f0.c.b bVar = f0.c.b.VISIBLE;
                    if (bVarG == bVar && bVarA != bVar) {
                        break;
                    }
                }
                f0.c cVar2 = (f0.c) objPrevious;
                androidx.fragment.app.i iVarH = cVar2 != null ? cVar2.h() : null;
                this.f4378e = iVarH != null ? iVarH.d0() : false;
                n0 n0Var = n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean z10) {
        this.f4377d = z10;
    }
}
