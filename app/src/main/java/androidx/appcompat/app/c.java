package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.o1;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import c.q0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends androidx.fragment.app.j implements d, q3.p.a {
    private f Q;
    private Resources R;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements z5.f.b {
        a() {
        }

        @Override // z5.f.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            c.this.m0().A(bundle);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements e.b {
        b() {
        }

        @Override // e.b
        public void a(Context context) {
            f fVarM0 = c.this.m0();
            fVarM0.s();
            fVarM0.w(c.this.q().a("androidx:appcompat"));
        }
    }

    public c() {
        o0();
    }

    private void o0() {
        q().c("androidx:appcompat", new a());
        Q(new b());
    }

    private void p0() {
        x0.b(getWindow().getDecorView(), this);
        y0.b(getWindow().getDecorView(), this);
        z5.m.b(getWindow().getDecorView(), this);
        q0.a(getWindow().getDecorView(), this);
    }

    private boolean w0(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // c.j, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        p0();
        m0().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(m0().g(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        androidx.appcompat.app.a aVarN0 = n0();
        if (getWindow().hasFeature(0)) {
            if (aVarN0 == null || !aVarN0.f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // q3.g, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        androidx.appcompat.app.a aVarN0 = n0();
        if (keyCode == 82 && aVarN0 != null && aVarN0.o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.appcompat.app.d
    public void f(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Activity
    public View findViewById(int i10) {
        return m0().j(i10);
    }

    @Override // androidx.appcompat.app.d
    public void g(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m0().p();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.R == null && o1.c()) {
            this.R = new o1(this, super.getResources());
        }
        Resources resources = this.R;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m0().t();
    }

    @Override // q3.p.a
    public Intent m() {
        return q3.i.a(this);
    }

    public f m0() {
        if (this.Q == null) {
            this.Q = f.h(this, this);
        }
        return this.Q;
    }

    public androidx.appcompat.app.a n0() {
        return m0().r();
    }

    @Override // c.j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m0().v(configuration);
        if (this.R != null) {
            this.R.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        u0();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m0().x();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (w0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.j, c.j, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        androidx.appcompat.app.a aVarN0 = n0();
        if (menuItem.getItemId() != 16908332 || aVarN0 == null || (aVarN0.i() & 4) == 0) {
            return false;
        }
        return v0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // c.j, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m0().y(bundle);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m0().z();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onStart() {
        super.onStart();
        m0().B();
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onStop() {
        super.onStop();
        m0().C();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        m0().L(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        androidx.appcompat.app.a aVarN0 = n0();
        if (getWindow().hasFeature(0)) {
            if (aVarN0 == null || !aVarN0.p()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b p(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    public void q0(q3.p pVar) {
        pVar.h(this);
    }

    protected void r0(z3.g gVar) {
    }

    protected void s0(int i10) {
    }

    @Override // c.j, android.app.Activity
    public void setContentView(int i10) {
        p0();
        m0().G(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        m0().K(i10);
    }

    public void t0(q3.p pVar) {
    }

    public void u0() {
    }

    public boolean v0() {
        Intent intentM = m();
        if (intentM == null) {
            return false;
        }
        if (!y0(intentM)) {
            x0(intentM);
            return true;
        }
        q3.p pVarL = q3.p.l(this);
        q0(pVarL);
        t0(pVarL);
        pVarL.m();
        try {
            q3.b.k(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public void x0(Intent intent) {
        q3.i.e(this, intent);
    }

    public boolean y0(Intent intent) {
        return q3.i.f(this, intent);
    }

    @Override // c.j, android.app.Activity
    public void setContentView(View view) {
        p0();
        m0().H(view);
    }

    @Override // c.j, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        p0();
        m0().I(view, layoutParams);
    }
}
