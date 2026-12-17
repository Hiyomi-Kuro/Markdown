package androidx.appcompat.app;

import c.r;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w extends r implements d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private f f1254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final f4.t.a f1255t;

    public w(Context context, int i10) {
        super(context, i(context, i10));
        this.f1255t = new f4.t.a() { // from class: androidx.appcompat.app.v
            @Override // f4.t.a
            public final boolean r(KeyEvent keyEvent) {
                return w.this.j(keyEvent);
            }
        };
        f fVarH = h();
        fVarH.K(i(context, i10));
        fVarH.w(null);
    }

    private static int i(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(h.a.f11094w, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // c.r, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        h().x();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return f4.t.e(this.f1255t, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // androidx.appcompat.app.d
    public void f(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Dialog
    public View findViewById(int i10) {
        return h().j(i10);
    }

    @Override // androidx.appcompat.app.d
    public void g(androidx.appcompat.view.b bVar) {
    }

    public f h() {
        if (this.f1254s == null) {
            this.f1254s = f.i(this, this);
        }
        return this.f1254s;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        h().t();
    }

    boolean j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean k(int i10) {
        return h().F(i10);
    }

    @Override // c.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        h().s();
        super.onCreate(bundle);
        h().w(bundle);
    }

    @Override // c.r, android.app.Dialog
    protected void onStop() {
        super.onStop();
        h().C();
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b p(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // c.r, android.app.Dialog
    public void setContentView(int i10) {
        h().G(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h().L(charSequence);
    }

    @Override // c.r, android.app.Dialog
    public void setContentView(View view) {
        h().H(view);
    }

    @Override // c.r, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h().I(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        h().L(getContext().getString(i10));
    }
}
