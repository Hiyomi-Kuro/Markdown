package a5;

import android.content.BroadcastReceiver;
import android.util.Log;
import java.util.concurrent.CancellationException;
import oc.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f686t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f687u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f688v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ oc.j0 f689w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f690x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.p pVar, oc.j0 j0Var, BroadcastReceiver.PendingResult pendingResult, c9.e eVar) {
            super(2, eVar);
            this.f688v = pVar;
            this.f689w = j0Var;
            this.f690x = pendingResult;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f688v, this.f689w, this.f690x, eVar);
            aVar.f687u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f686t;
            try {
                try {
                    if (i10 != 0) {
                        try {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            y8.y.b(obj);
                        } catch (Throwable th) {
                            oc.k0.e(this.f689w, null, 1, null);
                            throw th;
                        }
                    } else {
                        y8.y.b(obj);
                        oc.j0 j0Var = (oc.j0) this.f687u;
                        l9.p pVar = this.f688v;
                        this.f686t = 1;
                        if (pVar.u(j0Var, this) == objF) {
                            return objF;
                        }
                    }
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Throwable th2) {
                    Log.e("GlanceAppWidget", "BroadcastReceiver execution failed", th2);
                }
                oc.k0.e(this.f689w, null, 1, null);
                try {
                    this.f690x.finish();
                } catch (IllegalStateException e11) {
                    Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", e11);
                }
                return y8.n0.f23721a;
            } catch (Throwable th3) {
                try {
                    this.f690x.finish();
                } catch (IllegalStateException e12) {
                    Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", e12);
                }
                throw th3;
            }
        }
    }

    public static final void a(BroadcastReceiver broadcastReceiver, c9.i iVar, l9.p pVar) {
        oc.j0 j0VarA = oc.k0.a(m2.b(null, 1, null).y(iVar));
        oc.k.d(j0VarA, null, null, new a(pVar, j0VarA, broadcastReceiver.goAsync(), null), 3, null);
    }

    public static /* synthetic */ void b(BroadcastReceiver broadcastReceiver, c9.i iVar, l9.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = oc.x0.a();
        }
        a(broadcastReceiver, iVar, pVar);
    }
}
