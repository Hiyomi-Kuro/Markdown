package z;

import android.os.Build;
import android.view.View;
import f4.u1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c0 extends f4.h1.b implements Runnable, f4.f0, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final __NativeAlias_k1_395df8 f24068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24069s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24070t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private u1 f24071u;

    public c0(__NativeAlias_k1_395df8 k1Var) {
        super(!k1Var.c() ? 1 : 0);
        this.f24068r = k1Var;
    }

    @Override // f4.f0
    public u1 a(View view, u1 u1Var) {
        this.f24071u = u1Var;
        this.f24068r.j(u1Var);
        if (this.f24069s) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f24070t) {
            this.f24068r.i(u1Var);
            __NativeAlias_k1_395df8.h(this.f24068r, u1Var, 0, 2, null);
        }
        return this.f24068r.c() ? u1.f10157b : u1Var;
    }

    @Override // f4.h1.b
    public void c(f4.h1 h1Var) {
        this.f24069s = false;
        this.f24070t = false;
        u1 u1Var = this.f24071u;
        if (h1Var.b() > 0 && u1Var != null) {
            this.f24068r.i(u1Var);
            this.f24068r.j(u1Var);
            __NativeAlias_k1_395df8.h(this.f24068r, u1Var, 0, 2, null);
        }
        this.f24071u = null;
        super.c(h1Var);
    }

    @Override // f4.h1.b
    public void d(f4.h1 h1Var) {
        this.f24069s = true;
        this.f24070t = true;
        super.d(h1Var);
    }

    @Override // f4.h1.b
    public u1 e(u1 u1Var, List list) {
        __NativeAlias_k1_395df8.h(this.f24068r, u1Var, 0, 2, null);
        return this.f24068r.c() ? u1.f10157b : u1Var;
    }

    @Override // f4.h1.b
    public f4.h1.a f(f4.h1 h1Var, f4.h1.a aVar) {
        this.f24069s = false;
        return super.f(h1Var, aVar);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f24069s) {
            this.f24069s = false;
            this.f24070t = false;
            u1 u1Var = this.f24071u;
            if (u1Var != null) {
                this.f24068r.i(u1Var);
                __NativeAlias_k1_395df8.h(this.f24068r, u1Var, 0, 2, null);
                this.f24071u = null;
            }
        }
    }
}
