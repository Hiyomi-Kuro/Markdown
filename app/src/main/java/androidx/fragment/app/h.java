package androidx.fragment.app;

import c.r;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class h extends androidx.fragment.app.i implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private boolean B0;
    private Dialog D0;
    private boolean E0;
    private boolean F0;
    private boolean G0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Handler f4403s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Runnable f4404t0 = new a();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f4405u0 = new b();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private DialogInterface.OnDismissListener f4406v0 = new c();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f4407w0 = 0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f4408x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f4409y0 = true;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f4410z0 = true;
    private int A0 = -1;
    private androidx.lifecycle.y C0 = new d();
    private boolean H0 = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.fragment.app.h.this.f4406v0.onDismiss(androidx.fragment.app.h.this.D0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (androidx.fragment.app.h.this.D0 != null) {
                androidx.fragment.app.h hVar = androidx.fragment.app.h.this;
                hVar.onCancel(hVar.D0);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (androidx.fragment.app.h.this.D0 != null) {
                androidx.fragment.app.h hVar = androidx.fragment.app.h.this;
                hVar.onDismiss(hVar.D0);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements androidx.lifecycle.y {
        d() {
        }

        @Override // androidx.lifecycle.y
        public void a(Object obj) {
            b((androidx.lifecycle.p) obj);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(androidx.lifecycle.p pVar) {
            if (pVar == null || !androidx.fragment.app.h.this.f4410z0) {
                return;
            }
            View viewQ1 = androidx.fragment.app.h.this.q1();
            if (viewQ1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (androidx.fragment.app.h.this.D0 != null) {
                if (androidx.fragment.app.q.F0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + androidx.fragment.app.h.this.D0);
                }
                androidx.fragment.app.h.this.D0.setContentView(viewQ1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e extends w4.k {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ w4.k f4415p;

        e(w4.k kVar) {
            this.f4415p = kVar;
        }

        @Override // w4.k
        public View f(int i10) {
            return this.f4415p.g() ? this.f4415p.f(i10) : androidx.fragment.app.h.this.J1(i10);
        }

        @Override // w4.k
        public boolean g() {
            return this.f4415p.g() || androidx.fragment.app.h.this.K1();
        }
    }

    private void F1(boolean z10, boolean z11, boolean z12) {
        if (this.F0) {
            return;
        }
        this.F0 = true;
        this.G0 = false;
        Dialog dialog = this.D0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.D0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f4403s0.getLooper()) {
                    onDismiss(this.D0);
                } else {
                    this.f4403s0.post(this.f4404t0);
                }
            }
        }
        this.E0 = true;
        if (this.A0 >= 0) {
            if (z12) {
                G().T0(this.A0, 1);
            } else {
                G().R0(this.A0, 1, z10);
            }
            this.A0 = -1;
            return;
        }
        x xVarM = G().m();
        xVarM.n(true);
        xVarM.k(this);
        if (z12) {
            xVarM.g();
        } else if (z10) {
            xVarM.f();
        } else {
            xVarM.e();
        }
    }

    private void L1(Bundle bundle) {
        if (this.f4410z0 && !this.H0) {
            try {
                this.B0 = true;
                Dialog dialogI1 = I1(bundle);
                this.D0 = dialogI1;
                if (this.f4410z0) {
                    N1(dialogI1, this.f4407w0);
                    Context contextS = s();
                    if (contextS instanceof Activity) {
                        this.D0.setOwnerActivity((Activity) contextS);
                    }
                    this.D0.setCancelable(this.f4409y0);
                    this.D0.setOnCancelListener(this.f4405u0);
                    this.D0.setOnDismissListener(this.f4406v0);
                    this.H0 = true;
                } else {
                    this.D0 = null;
                }
            } finally {
                this.B0 = false;
            }
        }
    }

    public Dialog G1() {
        return this.D0;
    }

    public int H1() {
        return this.f4408x0;
    }

    @Override // androidx.fragment.app.i
    public void I0(Bundle bundle) {
        super.I0(bundle);
        Dialog dialog = this.D0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i10 = this.f4407w0;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f4408x0;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f4409y0;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f4410z0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.A0;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    public Dialog I1(Bundle bundle) {
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new r(p1(), H1());
    }

    @Override // androidx.fragment.app.i
    public void J0() {
        super.J0();
        Dialog dialog = this.D0;
        if (dialog != null) {
            this.E0 = false;
            dialog.show();
            View decorView = this.D0.getWindow().getDecorView();
            x0.b(decorView, this);
            y0.b(decorView, this);
            z5.m.b(decorView, this);
        }
    }

    View J1(int i10) {
        Dialog dialog = this.D0;
        if (dialog != null) {
            return dialog.findViewById(i10);
        }
        return null;
    }

    @Override // androidx.fragment.app.i
    public void K0() {
        super.K0();
        Dialog dialog = this.D0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    boolean K1() {
        return this.H0;
    }

    @Override // androidx.fragment.app.i
    public void M0(Bundle bundle) {
        Bundle bundle2;
        super.M0(bundle);
        if (this.D0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.D0.onRestoreInstanceState(bundle2);
    }

    public final Dialog M1() {
        Dialog dialogG1 = G1();
        if (dialogG1 != null) {
            return dialogG1;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void N1(Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    @Override // androidx.fragment.app.i
    void T0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.T0(layoutInflater, viewGroup, bundle);
        if (this.X != null || this.D0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.D0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.i
    w4.k d() {
        return new e(super.d());
    }

    @Override // androidx.fragment.app.i
    public void g0(Bundle bundle) {
        super.g0(bundle);
    }

    @Override // androidx.fragment.app.i
    public void j0(Context context) {
        super.j0(context);
        V().e(this.C0);
        if (this.G0) {
            return;
        }
        this.F0 = false;
    }

    @Override // androidx.fragment.app.i
    public void m0(Bundle bundle) {
        super.m0(bundle);
        this.f4403s0 = new Handler();
        this.f4410z0 = this.N == 0;
        if (bundle != null) {
            this.f4407w0 = bundle.getInt("android:style", 0);
            this.f4408x0 = bundle.getInt("android:theme", 0);
            this.f4409y0 = bundle.getBoolean("android:cancelable", true);
            this.f4410z0 = bundle.getBoolean("android:showsDialog", this.f4410z0);
            this.A0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.E0) {
            return;
        }
        if (androidx.fragment.app.q.F0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        F1(true, true, false);
    }

    @Override // androidx.fragment.app.i
    public void t0() {
        super.t0();
        Dialog dialog = this.D0;
        if (dialog != null) {
            this.E0 = true;
            dialog.setOnDismissListener(null);
            this.D0.dismiss();
            if (!this.F0) {
                onDismiss(this.D0);
            }
            this.D0 = null;
            this.H0 = false;
        }
    }

    @Override // androidx.fragment.app.i
    public void u0() {
        super.u0();
        if (!this.G0 && !this.F0) {
            this.F0 = true;
        }
        V().i(this.C0);
    }

    @Override // androidx.fragment.app.i
    public LayoutInflater v0(Bundle bundle) {
        LayoutInflater layoutInflaterV0 = super.v0(bundle);
        if (this.f4410z0 && !this.B0) {
            L1(bundle);
            if (androidx.fragment.app.q.F0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.D0;
            if (dialog != null) {
                return layoutInflaterV0.cloneInContext(dialog.getContext());
            }
        } else if (androidx.fragment.app.q.F0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f4410z0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return layoutInflaterV0;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return layoutInflaterV0;
    }
}
