package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e extends b implements androidx.appcompat.view.menu.g.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Context f1279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ActionBarContextView f1280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b.a f1281t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private WeakReference f1282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1283v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1284w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f1285x;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f1279r = context;
        this.f1280s = actionBarContextView;
        this.f1281t = aVar;
        androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).S(1);
        this.f1285x = gVarS;
        gVarS.R(this);
        this.f1284w = z10;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f1281t.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        k();
        this.f1280s.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f1283v) {
            return;
        }
        this.f1283v = true;
        this.f1281t.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f1282u;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f1285x;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f1280s.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f1280s.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f1280s.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f1281t.c(this, this.f1285x);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f1280s.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f1280s.setCustomView(view);
        this.f1282u = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f1279r.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f1280s.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f1279r.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f1280s.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f1280s.setTitleOptional(z10);
    }
}
