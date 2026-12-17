package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.w0;
import f4.u0;
import kotlin.UInt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.fragment.app.p f4571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f4572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.fragment.app.i f4573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4574d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4575e = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ View f4576p;

        a(View view) {
            this.f4576p = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f4576p.removeOnAttachStateChangeListener(this);
            u0.l0(this.f4576p);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4578a;

        static {
            int[] iArr = new int[androidx.lifecycle.l.b.values().length];
            f4578a = iArr;
            try {
                iArr[androidx.lifecycle.l.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4578a[androidx.lifecycle.l.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4578a[androidx.lifecycle.l.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4578a[androidx.lifecycle.l.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    v(androidx.fragment.app.p pVar, w wVar, androidx.fragment.app.i iVar) {
        this.f4571a = pVar;
        this.f4572b = wVar;
        this.f4573c = iVar;
    }

    private boolean l(View view) {
        if (view == this.f4573c.X) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f4573c.X) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f4573c);
        }
        Bundle bundle = this.f4573c.f4435q;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f4573c.N0(bundle2);
        this.f4571a.a(this.f4573c, bundle2, false);
    }

    void b() {
        androidx.fragment.app.i iVarI0 = androidx.fragment.app.q.i0(this.f4573c.W);
        androidx.fragment.app.i iVarF = this.f4573c.F();
        if (iVarI0 != null && !iVarI0.equals(iVarF)) {
            androidx.fragment.app.i iVar = this.f4573c;
            x4.c.j(iVar, iVarI0, iVar.N);
        }
        int iJ = this.f4572b.j(this.f4573c);
        androidx.fragment.app.i iVar2 = this.f4573c;
        iVar2.W.addView(iVar2.X, iJ);
    }

    void c() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f4573c);
        }
        androidx.fragment.app.i iVar = this.f4573c;
        androidx.fragment.app.i iVar2 = iVar.f4442w;
        v vVarN = null;
        if (iVar2 != null) {
            v vVarN2 = this.f4572b.n(iVar2.f4440u);
            if (vVarN2 == null) {
                throw new IllegalStateException("Fragment " + this.f4573c + " declared target fragment " + this.f4573c.f4442w + " that does not belong to this FragmentManager!");
            }
            androidx.fragment.app.i iVar3 = this.f4573c;
            iVar3.f4443x = iVar3.f4442w.f4440u;
            iVar3.f4442w = null;
            vVarN = vVarN2;
        } else {
            String str = iVar.f4443x;
            if (str != null && (vVarN = this.f4572b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f4573c + " declared target fragment " + this.f4573c.f4443x + " that does not belong to this FragmentManager!");
            }
        }
        if (vVarN != null) {
            vVarN.m();
        }
        androidx.fragment.app.i iVar4 = this.f4573c;
        iVar4.J = iVar4.I.s0();
        androidx.fragment.app.i iVar5 = this.f4573c;
        iVar5.L = iVar5.I.v0();
        this.f4571a.g(this.f4573c, false);
        this.f4573c.O0();
        this.f4571a.b(this.f4573c, false);
    }

    int d() {
        androidx.fragment.app.i iVar = this.f4573c;
        if (iVar.I == null) {
            return iVar.f4433p;
        }
        int iMin = this.f4575e;
        int i10 = b.f4578a[iVar.f4425h0.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        androidx.fragment.app.i iVar2 = this.f4573c;
        if (iVar2.D) {
            if (iVar2.E) {
                iMin = Math.max(this.f4575e, 2);
                View view = this.f4573c.X;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f4575e < 4 ? Math.min(iMin, iVar2.f4433p) : Math.min(iMin, 1);
            }
        }
        if (!this.f4573c.A) {
            iMin = Math.min(iMin, 1);
        }
        androidx.fragment.app.i iVar3 = this.f4573c;
        ViewGroup viewGroup = iVar3.W;
        f0.c.a aVarP = viewGroup != null ? f0.r(viewGroup, iVar3.G()).p(this) : null;
        if (aVarP == f0.c.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarP == f0.c.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            androidx.fragment.app.i iVar4 = this.f4573c;
            if (iVar4.B) {
                iMin = iVar4.b0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        androidx.fragment.app.i iVar5 = this.f4573c;
        if (iVar5.Y && iVar5.f4433p < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f4573c);
        }
        return iMin;
    }

    void e() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f4573c);
        }
        Bundle bundle = this.f4573c.f4435q;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        androidx.fragment.app.i iVar = this.f4573c;
        if (iVar.f4423f0) {
            iVar.f4433p = 1;
            iVar.r1();
        } else {
            this.f4571a.h(iVar, bundle2, false);
            this.f4573c.R0(bundle2);
            this.f4571a.c(this.f4573c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f4573c.D) {
            return;
        }
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4573c);
        }
        Bundle bundle = this.f4573c.f4435q;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterX0 = this.f4573c.X0(bundle2);
        androidx.fragment.app.i iVar = this.f4573c;
        ViewGroup viewGroup2 = iVar.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = iVar.N;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f4573c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) iVar.I.o0().f(this.f4573c.N);
                if (viewGroup == null) {
                    androidx.fragment.app.i iVar2 = this.f4573c;
                    if (!iVar2.F) {
                        try {
                            resourceName = iVar2.M().getResourceName(this.f4573c.N);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f4573c.N) + " (" + resourceName + ") for fragment " + this.f4573c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    x4.c.i(this.f4573c, viewGroup);
                }
            }
        }
        androidx.fragment.app.i iVar3 = this.f4573c;
        iVar3.W = viewGroup;
        iVar3.T0(layoutInflaterX0, viewGroup, bundle2);
        if (this.f4573c.X != null) {
            if (androidx.fragment.app.q.F0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f4573c);
            }
            this.f4573c.X.setSaveFromParentEnabled(false);
            androidx.fragment.app.i iVar4 = this.f4573c;
            iVar4.X.setTag(v4.b.f20826a, iVar4);
            if (viewGroup != null) {
                b();
            }
            androidx.fragment.app.i iVar5 = this.f4573c;
            if (iVar5.P) {
                iVar5.X.setVisibility(8);
            }
            if (u0.S(this.f4573c.X)) {
                u0.l0(this.f4573c.X);
            } else {
                View view = this.f4573c.X;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f4573c.k1();
            androidx.fragment.app.p pVar = this.f4571a;
            androidx.fragment.app.i iVar6 = this.f4573c;
            pVar.m(iVar6, iVar6.X, bundle2, false);
            int visibility = this.f4573c.X.getVisibility();
            this.f4573c.z1(this.f4573c.X.getAlpha());
            androidx.fragment.app.i iVar7 = this.f4573c;
            if (iVar7.W != null && visibility == 0) {
                View viewFindFocus = iVar7.X.findFocus();
                if (viewFindFocus != null) {
                    this.f4573c.w1(viewFindFocus);
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f4573c);
                    }
                }
                this.f4573c.X.setAlpha(0.0f);
            }
        }
        this.f4573c.f4433p = 2;
    }

    void g() {
        androidx.fragment.app.i iVarF;
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f4573c);
        }
        androidx.fragment.app.i iVar = this.f4573c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = iVar.B && !iVar.b0();
        if (z10) {
            androidx.fragment.app.i iVar2 = this.f4573c;
            if (!iVar2.C) {
                this.f4572b.B(iVar2.f4440u, null);
            }
        }
        if (!z10 && !this.f4572b.p().r(this.f4573c)) {
            String str = this.f4573c.f4443x;
            if (str != null && (iVarF = this.f4572b.f(str)) != null && iVarF.R) {
                this.f4573c.f4442w = iVarF;
            }
            this.f4573c.f4433p = 0;
            return;
        }
        androidx.fragment.app.n nVar = this.f4573c.J;
        if (nVar instanceof w0) {
            zIsChangingConfigurations = this.f4572b.p().o();
        } else if (nVar.j() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) nVar.j()).isChangingConfigurations();
        }
        if ((z10 && !this.f4573c.C) || zIsChangingConfigurations) {
            this.f4572b.p().g(this.f4573c);
        }
        this.f4573c.U0();
        this.f4571a.d(this.f4573c, false);
        for (v vVar : this.f4572b.k()) {
            if (vVar != null) {
                androidx.fragment.app.i iVarK = vVar.k();
                if (this.f4573c.f4440u.equals(iVarK.f4443x)) {
                    iVarK.f4442w = this.f4573c;
                    iVarK.f4443x = null;
                }
            }
        }
        androidx.fragment.app.i iVar3 = this.f4573c;
        String str2 = iVar3.f4443x;
        if (str2 != null) {
            iVar3.f4442w = this.f4572b.f(str2);
        }
        this.f4572b.s(this);
    }

    void h() {
        View view;
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f4573c);
        }
        androidx.fragment.app.i iVar = this.f4573c;
        ViewGroup viewGroup = iVar.W;
        if (viewGroup != null && (view = iVar.X) != null) {
            viewGroup.removeView(view);
        }
        this.f4573c.V0();
        this.f4571a.n(this.f4573c, false);
        androidx.fragment.app.i iVar2 = this.f4573c;
        iVar2.W = null;
        iVar2.X = null;
        iVar2.f4427j0 = null;
        iVar2.f4428k0.j(null);
        this.f4573c.E = false;
    }

    void i() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f4573c);
        }
        this.f4573c.W0();
        this.f4571a.e(this.f4573c, false);
        androidx.fragment.app.i iVar = this.f4573c;
        iVar.f4433p = -1;
        iVar.J = null;
        iVar.L = null;
        iVar.I = null;
        if ((!iVar.B || iVar.b0()) && !this.f4572b.p().r(this.f4573c)) {
            return;
        }
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f4573c);
        }
        this.f4573c.X();
    }

    void j() {
        androidx.fragment.app.i iVar = this.f4573c;
        if (iVar.D && iVar.E && !iVar.G) {
            if (androidx.fragment.app.q.F0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4573c);
            }
            Bundle bundle = this.f4573c.f4435q;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            androidx.fragment.app.i iVar2 = this.f4573c;
            iVar2.T0(iVar2.X0(bundle2), null, bundle2);
            View view = this.f4573c.X;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                androidx.fragment.app.i iVar3 = this.f4573c;
                iVar3.X.setTag(v4.b.f20826a, iVar3);
                androidx.fragment.app.i iVar4 = this.f4573c;
                if (iVar4.P) {
                    iVar4.X.setVisibility(8);
                }
                this.f4573c.k1();
                androidx.fragment.app.p pVar = this.f4571a;
                androidx.fragment.app.i iVar5 = this.f4573c;
                pVar.m(iVar5, iVar5.X, bundle2, false);
                this.f4573c.f4433p = 2;
            }
        }
    }

    androidx.fragment.app.i k() {
        return this.f4573c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f4574d) {
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f4574d = true;
            boolean z10 = false;
            while (true) {
                int iD = d();
                androidx.fragment.app.i iVar = this.f4573c;
                int i10 = iVar.f4433p;
                if (iD == i10) {
                    if (!z10 && i10 == -1 && iVar.B && !iVar.b0() && !this.f4573c.C) {
                        if (androidx.fragment.app.q.F0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f4573c);
                        }
                        this.f4572b.p().g(this.f4573c);
                        this.f4572b.s(this);
                        if (androidx.fragment.app.q.F0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f4573c);
                        }
                        this.f4573c.X();
                    }
                    androidx.fragment.app.i iVar2 = this.f4573c;
                    if (iVar2.f4421d0) {
                        if (iVar2.X != null && (viewGroup = iVar2.W) != null) {
                            f0 f0VarR = f0.r(viewGroup, iVar2.G());
                            if (this.f4573c.P) {
                                f0VarR.g(this);
                            } else {
                                f0VarR.i(this);
                            }
                        }
                        androidx.fragment.app.i iVar3 = this.f4573c;
                        androidx.fragment.app.q qVar = iVar3.I;
                        if (qVar != null) {
                            qVar.D0(iVar3);
                        }
                        androidx.fragment.app.i iVar4 = this.f4573c;
                        iVar4.f4421d0 = false;
                        iVar4.w0(iVar4.P);
                        this.f4573c.K.G();
                    }
                    return;
                }
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case UInt.MAX_VALUE /* -1 */:
                            i();
                            break;
                        case 0:
                            if (iVar.C && this.f4572b.q(iVar.f4440u) == null) {
                                this.f4572b.B(this.f4573c.f4440u, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f4573c.f4433p = 1;
                            break;
                        case 2:
                            iVar.E = false;
                            iVar.f4433p = 2;
                            break;
                        case 3:
                            if (androidx.fragment.app.q.F0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f4573c);
                            }
                            androidx.fragment.app.i iVar5 = this.f4573c;
                            if (iVar5.C) {
                                this.f4572b.B(iVar5.f4440u, q());
                            } else if (iVar5.X != null && iVar5.f4437r == null) {
                                r();
                            }
                            androidx.fragment.app.i iVar6 = this.f4573c;
                            if (iVar6.X != null && (viewGroup2 = iVar6.W) != null) {
                                f0.r(viewGroup2, iVar6.G()).h(this);
                            }
                            this.f4573c.f4433p = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case 5:
                            iVar.f4433p = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (iVar.X != null && (viewGroup3 = iVar.W) != null) {
                                f0.r(viewGroup3, iVar.G()).f(f0.c.b.g(this.f4573c.X.getVisibility()), this);
                            }
                            this.f4573c.f4433p = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case 6:
                            iVar.f4433p = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f4574d = false;
        }
    }

    void n() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f4573c);
        }
        this.f4573c.c1();
        this.f4571a.f(this.f4573c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f4573c.f4435q;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f4573c.f4435q.getBundle("savedInstanceState") == null) {
            this.f4573c.f4435q.putBundle("savedInstanceState", new Bundle());
        }
        androidx.fragment.app.i iVar = this.f4573c;
        iVar.f4437r = iVar.f4435q.getSparseParcelableArray("viewState");
        androidx.fragment.app.i iVar2 = this.f4573c;
        iVar2.f4438s = iVar2.f4435q.getBundle("viewRegistryState");
        u uVar = (u) this.f4573c.f4435q.getParcelable("state");
        if (uVar != null) {
            androidx.fragment.app.i iVar3 = this.f4573c;
            iVar3.f4443x = uVar.A;
            iVar3.f4444y = uVar.B;
            Boolean bool = iVar3.f4439t;
            if (bool != null) {
                iVar3.Z = bool.booleanValue();
                this.f4573c.f4439t = null;
            } else {
                iVar3.Z = uVar.C;
            }
        }
        androidx.fragment.app.i iVar4 = this.f4573c;
        if (iVar4.Z) {
            return;
        }
        iVar4.Y = true;
    }

    void p() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f4573c);
        }
        View viewA = this.f4573c.A();
        if (viewA != null && l(viewA)) {
            boolean zRequestFocus = viewA.requestFocus();
            if (androidx.fragment.app.q.F0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(viewA);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f4573c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f4573c.X.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f4573c.w1(null);
        this.f4573c.g1();
        this.f4571a.i(this.f4573c, false);
        androidx.fragment.app.i iVar = this.f4573c;
        iVar.f4435q = null;
        iVar.f4437r = null;
        iVar.f4438s = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        androidx.fragment.app.i iVar = this.f4573c;
        if (iVar.f4433p == -1 && (bundle = iVar.f4435q) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new u(this.f4573c));
        if (this.f4573c.f4433p > -1) {
            Bundle bundle3 = new Bundle();
            this.f4573c.h1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f4571a.j(this.f4573c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f4573c.f4430m0.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleB1 = this.f4573c.K.b1();
            if (!bundleB1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleB1);
            }
            if (this.f4573c.X != null) {
                r();
            }
            SparseArray<? extends Parcelable> sparseArray = this.f4573c.f4437r;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f4573c.f4438s;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f4573c.f4441v;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f4573c.X == null) {
            return;
        }
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f4573c + " with view " + this.f4573c.X);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f4573c.X.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f4573c.f4437r = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f4573c.f4427j0.f(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f4573c.f4438s = bundle;
    }

    void s(int i10) {
        this.f4575e = i10;
    }

    void t() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f4573c);
        }
        this.f4573c.i1();
        this.f4571a.k(this.f4573c, false);
    }

    void u() {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f4573c);
        }
        this.f4573c.j1();
        this.f4571a.l(this.f4573c, false);
    }

    v(androidx.fragment.app.p pVar, w wVar, ClassLoader classLoader, m mVar, Bundle bundle) {
        this.f4571a = pVar;
        this.f4572b = wVar;
        androidx.fragment.app.i iVarA = ((u) bundle.getParcelable("state")).a(mVar, classLoader);
        this.f4573c = iVarA;
        iVarA.f4435q = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        iVarA.v1(bundle2);
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + iVarA);
        }
    }

    v(androidx.fragment.app.p pVar, w wVar, androidx.fragment.app.i iVar, Bundle bundle) {
        this.f4571a = pVar;
        this.f4572b = wVar;
        this.f4573c = iVar;
        iVar.f4437r = null;
        iVar.f4438s = null;
        iVar.H = 0;
        iVar.E = false;
        iVar.A = false;
        androidx.fragment.app.i iVar2 = iVar.f4442w;
        iVar.f4443x = iVar2 != null ? iVar2.f4440u : null;
        iVar.f4442w = null;
        iVar.f4435q = bundle;
        iVar.f4441v = bundle.getBundle("arguments");
    }
}
