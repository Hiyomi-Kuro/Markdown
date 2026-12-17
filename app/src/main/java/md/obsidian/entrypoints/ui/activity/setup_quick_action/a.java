package md.obsidian.entrypoints.ui.activity.setup_quick_action;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.t0;
import c.__NativeAlias_j_84a516;
import t8.f;
import v8.b;
import v8.d;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends __NativeAlias_j_84a516 implements b {
    private f L;
    private volatile t8.a M;
    private final Object N = new Object();
    private boolean O = false;

    /* JADX INFO: renamed from: md.obsidian.entrypoints.ui.activity.setup_quick_action.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0274a implements e.b {
        C0274a() {
        }

        @Override // e.b
        public void a(Context context) {
            md.obsidian.entrypoints.ui.activity.setup_quick_action.a.this.f0();
        }
    }

    a() {
        b0();
    }

    private void b0() {
        Q(new C0274a());
    }

    private void e0() {
        f fVarB = c0().b();
        this.L = fVarB;
        if (fVarB.b()) {
            this.L.c(j());
        }
    }

    public final t8.a c0() {
        if (this.M == null) {
            synchronized (this.N) {
                try {
                    if (this.M == null) {
                        this.M = d0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.M;
    }

    @Override // v8.b
    public final Object d() {
        return c0().d();
    }

    protected t8.a d0() {
        return new t8.a(this);
    }

    protected void f0() {
        if (this.O) {
            return;
        }
        this.O = true;
        ((qd.f) d()).a((SetupQuickActionActivity) v8.d.a(this));
    }


    public t0.c i() {
        return s8.a.a(this, super.i());
    }


    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e0();
    }


    protected void onDestroy() {
        super.onDestroy();
        f fVar = this.L;
        if (fVar != null) {
            fVar.a();
        }
    }
}
