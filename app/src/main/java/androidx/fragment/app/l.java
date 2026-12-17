package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.fragment.app.n f4490a;

    private l(androidx.fragment.app.n nVar) {
        this.f4490a = nVar;
    }

    public static l b(androidx.fragment.app.n nVar) {
        return new l((androidx.fragment.app.n) e4.h.h(nVar, "callbacks == null"));
    }

    public void a(androidx.fragment.app.i iVar) {
        androidx.fragment.app.n nVar = this.f4490a;
        nVar.f4496t.k(nVar, nVar, iVar);
    }

    public void c() {
        this.f4490a.f4496t.v();
    }

    public boolean d(MenuItem menuItem) {
        return this.f4490a.f4496t.y(menuItem);
    }

    public void e() {
        this.f4490a.f4496t.z();
    }

    public void f() {
        this.f4490a.f4496t.B();
    }

    public void g() {
        this.f4490a.f4496t.K();
    }

    public void h() {
        this.f4490a.f4496t.O();
    }

    public void i() {
        this.f4490a.f4496t.P();
    }

    public void j() {
        this.f4490a.f4496t.R();
    }

    public boolean k() {
        return this.f4490a.f4496t.Y(true);
    }

    public androidx.fragment.app.q l() {
        return this.f4490a.f4496t;
    }

    public void m() {
        this.f4490a.f4496t.O0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f4490a.f4496t.t0().onCreateView(view, str, context, attributeSet);
    }
}
