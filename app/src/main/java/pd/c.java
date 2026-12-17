package pd;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import e9.m;
import java.util.concurrent.CancellationException;
import kd.g;
import l9.p;
import m9.t;
import oc.j0;
import oc.k;
import oc.k0;
import oc.m2;
import oc.q1;
import oc.x0;
import oc.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final y f16581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j0 f16582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public nd.a f16583u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final kd.a.QsTile f16584v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16585t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ c f16586u;

        a(c cVar, c9.e eVar) {
            super(2, eVar);
            this.f16586u = cVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.f16586u, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            kd.b bVarC;
            Object objF = d9.b.f();
            int i10 = this.f16585t;
            if (i10 == 0) {
                y8.y.b(obj);
                c cVar = this.f16586u;
                this.f16585t = 1;
                obj = cVar.g(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            kd.f fVar = (kd.f) obj;
            if (fVar == null || (bVarC = fVar.getQuickAction()) == null) {
                bVarC = ld.b.c(this.f16586u.h(), null, null, null, 7, null);
            }
            Intent intentC = md.a.c(bVarC, this.f16586u);
            if (Build.VERSION.SDK_INT >= 34) {
                this.f16586u.startActivityAndCollapse(PendingIntent.getActivity(this.f16586u, 0, intentC, 67108864));
            } else {
                this.f16586u.startActivityAndCollapse(intentC);
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16587t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f16588u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ c f16589v;

        b(c cVar, c9.e eVar) {
            super(2, eVar);
            this.f16589v = cVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f16589v, eVar);
            bVar.f16588u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            j0 j0Var = (j0) this.f16588u;
            Object objF = d9.b.f();
            int i10 = this.f16587t;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    nd.a aVarF = this.f16589v.f();
                    kd.a.QsTile cVar = this.f16589v.f16584v;
                    this.f16588u = j0Var;
                    this.f16587t = 1;
                    if (aVarF.a(cVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
            } catch (CancellationException e10) {
                Log.d(j0Var.getClass().getName(), "Failed to delete config for " + this.f16589v.f16584v, e10);
            } catch (Throwable th) {
                Log.w(j0Var.getClass().getName(), "Failed to delete config for " + this.f16589v.f16584v, th);
            }
            return n0.f23721a;
        }
    }

    public c() {
        y yVarB = m2.b(null, 1, null);
        this.f16581s = yVarB;
        this.f16582t = k0.a(x0.c().y(yVarB));
        String name = getClass().getName();
        t.d(name, "getName(...)");
        this.f16584v = new kd.a.QsTile(name);
    }

    public final nd.a f() {
        nd.a aVar = this.f16583u;
        if (aVar != null) {
            return aVar;
        }
        t.r("entrypointConfigRepository");
        return null;
    }

    protected final Object g(c9.e eVar) {
        return f().b(this.f16584v, eVar);
    }

    protected final g h() {
        return md.b.a(new ComponentName(this, getClass()));
    }

    public void onClick() {
        super.onClick();
        k.d(this.f16582t, null, null, new a(this, null), 3, null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        q1.a.a(this.f16581s, null, 1, null);
    }

    public void onTileRemoved() {
        super.onTileRemoved();
        k.d(this.f16582t, null, null, new b(this, null), 3, null);
    }
}
