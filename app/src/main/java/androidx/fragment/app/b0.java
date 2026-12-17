package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import androidx.lifecycle.t0;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b0 implements androidx.lifecycle.j, z5.i, w0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final androidx.fragment.app.i f4335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final v0 f4336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Runnable f4337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t0.c f4338s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private androidx.lifecycle.q f4339t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private z5.h f4340u = null;

    b0(androidx.fragment.app.i iVar, v0 v0Var, Runnable runnable) {
        this.f4335p = iVar;
        this.f4336q = v0Var;
        this.f4337r = runnable;
    }

    void a(androidx.lifecycle.l.a aVar) {
        this.f4339t.h(aVar);
    }

    void c() {
        if (this.f4339t == null) {
            this.f4339t = new androidx.lifecycle.q(this);
            z5.h hVarA = z5.h.a(this);
            this.f4340u = hVarA;
            hVarA.c();
            this.f4337r.run();
        }
    }

    boolean d() {
        return this.f4339t != null;
    }

    void e(Bundle bundle) {
        this.f4340u.d(bundle);
    }

    void f(Bundle bundle) {
        this.f4340u.e(bundle);
    }

    void g(androidx.lifecycle.l.b bVar) {
        this.f4339t.m(bVar);
    }

    @Override // androidx.lifecycle.j
    public t0.c i() {
        Application application;
        t0.c cVarI = this.f4335p.i();
        if (!cVarI.equals(this.f4335p.f4429l0)) {
            this.f4338s = cVarI;
            return cVarI;
        }
        if (this.f4338s == null) {
            Context applicationContext = this.f4335p.p1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            androidx.fragment.app.i iVar = this.f4335p;
            this.f4338s = new m0(application, iVar, iVar.p());
        }
        return this.f4338s;
    }

    @Override // androidx.lifecycle.j
    public s5.a j() {
        Application application;
        Context applicationContext = this.f4335p.p1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        s5.b bVar = new s5.b();
        if (application != null) {
            bVar.c(t0.a.f5045g, application);
        }
        bVar.c(i0.f4983a, this.f4335p);
        bVar.c(i0.f4984b, this);
        if (this.f4335p.p() != null) {
            bVar.c(i0.f4985c, this.f4335p.p());
        }
        return bVar;
    }

    @Override // androidx.lifecycle.w0
    public v0 n() {
        c();
        return this.f4336q;
    }

    @Override // z5.i
    public z5.f q() {
        c();
        return this.f4340u.b();
    }

    @Override // androidx.lifecycle.p
    public androidx.lifecycle.l w() {
        c();
        return this.f4339t;
    }
}
