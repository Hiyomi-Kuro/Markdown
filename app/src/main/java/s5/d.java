package s5;

import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import androidx.lifecycle.v0;
import m9.t;
import t5.f;
import t5.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0 f18184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0.c f18185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f18186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f18187d;

    public d(v0 v0Var, t0.c cVar, a aVar) {
        t.e(v0Var, "store");
        t.e(cVar, "factory");
        t.e(aVar, "defaultExtras");
        this.f18184a = v0Var;
        this.f18185b = cVar;
        this.f18186c = aVar;
        this.f18187d = new f();
    }

    public static /* synthetic */ q0 e(d dVar, t9.c cVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = h.f19371a.c(cVar);
        }
        return dVar.d(cVar, str);
    }

    public final q0 d(t9.c cVar, String str) {
        q0 q0VarB;
        t.e(cVar, "modelClass");
        t.e(str, "key");
        synchronized (this.f18187d) {
            try {
                q0VarB = this.f18184a.b(str);
                if (cVar.d(q0VarB)) {
                    if (this.f18185b instanceof t0.e) {
                        t0.e eVar = (t0.e) this.f18185b;
                        t.b(q0VarB);
                        eVar.d(q0VarB);
                    }
                    t.c(q0VarB, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    b bVar = new b(this.f18186c);
                    bVar.c(t0.f5041c, str);
                    q0VarB = e.a(this.f18185b, cVar, bVar);
                    this.f18184a.d(str, q0VarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return q0VarB;
    }
}
