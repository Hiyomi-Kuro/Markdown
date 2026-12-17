package androidx.fragment.app;

import c.__NativeAlias_j_84a516;
import f.__NativeAlias_f_4a0a19;
import f.e;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import c.k0;
import c.m0;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends __NativeAlias_j_84a516 implements q3.b.e, q3.b.f {
    boolean N;
    boolean O;
    final l L = l.b(new a());
    final androidx.lifecycle.q M = new androidx.lifecycle.q(this);
    boolean P = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends androidx.fragment.app.n implements r3.c, r3.d, q3.k, q3.l, w0, m0, __NativeAlias_f_4a0a19, z5.i, w4.q, f4.w {
        public a() {
            super(j.this);
        }

        public void A() {
            j.this.W();
        }

        @Override // androidx.fragment.app.n
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public j r() {
            return j.this;
        }

        @Override // w4.q
        public void a(androidx.fragment.app.q qVar, androidx.fragment.app.i iVar) {
            j.this.k0(iVar);
        }

        @Override // c.m0
        public k0 b() {
            return j.this.b();
        }

        @Override // f4.w
        public void c(f4.z zVar) {
            j.this.c(zVar);
        }

        @Override // q3.k
        public void e(e4.a aVar) {
            j.this.e(aVar);
        }

        @Override // w4.k
        public View f(int i10) {
            return j.this.findViewById(i10);
        }

        @Override // w4.k
        public boolean g() {
            Window window = j.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // q3.k
        public void h(e4.a aVar) {
            j.this.h(aVar);
        }

        @Override // r3.c
        public void k(e4.a aVar) {
            j.this.k(aVar);
        }

        @Override // f.f
        public e l() {
            return j.this.l();
        }

        @Override // androidx.lifecycle.w0
        public v0 n() {
            return j.this.n();
        }

        @Override // q3.l
        public void o(e4.a aVar) {
            j.this.o(aVar);
        }

        @Override // androidx.fragment.app.n
        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            j.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // z5.i
        public z5.f q() {
            return j.this.q();
        }

        @Override // r3.c
        public void s(e4.a aVar) {
            j.this.s(aVar);
        }

        @Override // f4.w
        public void t(f4.z zVar) {
            j.this.t(zVar);
        }

        @Override // q3.l
        public void u(e4.a aVar) {
            j.this.u(aVar);
        }

        @Override // r3.d
        public void v(e4.a aVar) {
            j.this.v(aVar);
        }

        @Override // androidx.lifecycle.p
        public androidx.lifecycle.l w() {
            return j.this.M;
        }

        @Override // r3.d
        public void x(e4.a aVar) {
            j.this.x(aVar);
        }

        @Override // androidx.fragment.app.n
        public LayoutInflater y() {
            return j.this.getLayoutInflater().cloneInContext(j.this);
        }

        @Override // androidx.fragment.app.n
        public void z() {
            A();
        }
    }

    public j() {
        h0();
    }

    public static /* synthetic */ void b0(j jVar, Context context) {
        jVar.L.a(null);
    }

    public static /* synthetic */ void c0(j jVar, android.content.res.Configuration configuration) {
        jVar.L.m();
    }

    public static /* synthetic */ void e0(j jVar, Intent intent) {
        jVar.L.m();
    }

    public static /* synthetic */ Bundle d0(j jVar) {
        jVar.i0();
        jVar.M.h(androidx.lifecycle.l.a.ON_STOP);
        return new Bundle();
    }

    private void h0() {
        q().c("android:support:lifecycle", new w4.g(this));
        s(new w4.h(this));
        R(new w4.i(this));
        Q(new w4.j(this));
    }

    private static boolean j0(androidx.fragment.app.q qVar, androidx.lifecycle.l.b bVar) {
        boolean zJ0 = false;
        for (Object item : qVar.r0()) {
            androidx.fragment.app.i iVar = (androidx.fragment.app.i) item;
            if (iVar != null) {
                if (iVar.B() != null) {
                    zJ0 |= j0(iVar.r(), bVar);
                }
                b0 b0Var = iVar.f4427j0;
                if (b0Var != null && b0Var.w().b().f(androidx.lifecycle.l.b.STARTED)) {
                    iVar.f4427j0.g(bVar);
                    zJ0 = true;
                }
                if (iVar.f4426i0.b().f(androidx.lifecycle.l.b.STARTED)) {
                    iVar.f4426i0.m(bVar);
                    zJ0 = true;
                }
            }
        }
        return zJ0;
    }

    @Override // q3.b.f
    public final void a(int i10) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (y(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.N);
            printWriter.print(" mResumed=");
            printWriter.print(this.O);
            printWriter.print(" mStopped=");
            printWriter.print(this.P);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.L.l().U(str, fileDescriptor, printWriter, strArr);
        }
    }

    final View f0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.L.n(view, str, context, attributeSet);
    }

    public androidx.fragment.app.q g0() {
        return this.L.l();
    }

    void i0() {
        while (j0(g0(), androidx.lifecycle.l.b.CREATED)) {
        }
    }

    public void k0(androidx.fragment.app.i iVar) {
    }

    protected void l0() {
        this.M.h(androidx.lifecycle.l.a.ON_RESUME);
        this.L.h();
    }

    @Override // c.j, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        this.L.m();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // c.j, q3.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.M.h(androidx.lifecycle.l.a.ON_CREATE);
        this.L.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewF0 = f0(view, str, context, attributeSet);
        return viewF0 == null ? super.onCreateView(view, str, context, attributeSet) : viewF0;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.L.f();
        this.M.h(androidx.lifecycle.l.a.ON_DESTROY);
    }

    @Override // c.j, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.L.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.O = false;
        this.L.g();
        this.M.h(androidx.lifecycle.l.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        l0();
    }

    @Override // c.j, android.app.Activity, q3.b.e
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.L.m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.L.m();
        super.onResume();
        this.O = true;
        this.L.k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.L.m();
        super.onStart();
        this.P = false;
        if (!this.N) {
            this.N = true;
            this.L.c();
        }
        this.L.k();
        this.M.h(androidx.lifecycle.l.a.ON_START);
        this.L.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.L.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.P = true;
        i0();
        this.L.j();
        this.M.h(androidx.lifecycle.l.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewF0 = f0(null, str, context, attributeSet);
        return viewF0 == null ? super.onCreateView(str, context, attributeSet) : viewF0;
    }
}
