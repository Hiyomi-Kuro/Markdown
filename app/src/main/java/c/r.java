package c;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class r extends Dialog implements androidx.lifecycle.p, m0, z5.i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.lifecycle.q f6927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z5.h f6928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k0 f6929r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, int i10) {
        super(context, i10);
        m9.t.e(context, "context");
        this.f6928q = z5.h.f24313c.b(this);
        this.f6929r = new k0(new Runnable() { // from class: c.q
            @Override // java.lang.Runnable
            public final void run() {
                r.e(r.this);
            }
        });
    }

    private final androidx.lifecycle.q c() {
        androidx.lifecycle.q qVar = this.f6927p;
        if (qVar != null) {
            return qVar;
        }
        androidx.lifecycle.q qVar2 = new androidx.lifecycle.q(this);
        this.f6927p = qVar2;
        return qVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(r rVar) {
        rVar.invokeSuperOnBackPressed();
    }

    private final void invokeSuperOnBackPressed() {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m9.t.e(view, "view");
        d();
        super.addContentView(view, layoutParams);
    }

    @Override // c.m0
    public final k0 b() {
        return this.f6929r;
    }

    public void d() {
        Window window = getWindow();
        m9.t.b(window);
        View decorView = window.getDecorView();
        m9.t.d(decorView, "window!!.decorView");
        x0.b(decorView, this);
        Window window2 = getWindow();
        m9.t.b(window2);
        View decorView2 = window2.getDecorView();
        m9.t.d(decorView2, "window!!.decorView");
        q0.a(decorView2, this);
        Window window3 = getWindow();
        m9.t.b(window3);
        View decorView3 = window3.getDecorView();
        m9.t.d(decorView3, "window!!.decorView");
        z5.m.b(decorView3, this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f6929r.k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            k0 k0Var = this.f6929r;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            m9.t.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            k0Var.n(onBackInvokedDispatcher);
        }
        this.f6928q.d(bundle);
        c().h(androidx.lifecycle.l.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        m9.t.d(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f6928q.e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        c().h(androidx.lifecycle.l.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        c().h(androidx.lifecycle.l.a.ON_DESTROY);
        this.f6927p = null;
        super.onStop();
    }

    @Override // z5.i
    public z5.f q() {
        return this.f6928q.b();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        d();
        super.setContentView(i10);
    }

    @Override // androidx.lifecycle.p
    public androidx.lifecycle.l w() {
        return c();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m9.t.e(view, "view");
        d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m9.t.e(view, "view");
        d();
        super.setContentView(view, layoutParams);
    }
}
