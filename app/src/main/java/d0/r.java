package d0;

import android.os.Build;
import android.os.Trace;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f8831a = x0.j0.j(new l9.a() { // from class: d0.p
        @Override // l9.a
        public final Object b() {
            return r.e();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f8832b;

    /* JADX WARN: Code duplicated, block: B:13:0x004f A[Catch: RejectedExecutionException -> 0x009c, TryCatch #0 {RejectedExecutionException -> 0x009c, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x0066, B:24:0x0071, B:26:0x0083, B:29:0x0097, B:28:0x008b, B:21:0x006c, B:13:0x004f), top: B:37:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b A[Catch: RejectedExecutionException -> 0x009c, TryCatch #0 {RejectedExecutionException -> 0x009c, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x0066, B:24:0x0071, B:26:0x0083, B:29:0x0097, B:28:0x008b, B:21:0x006c, B:13:0x004f), top: B:37:0x0049 }] */
    public static final void c(final String str, final t2.__NativeAlias_x2_2a5bd0 x2Var, final x2.h.b bVar, x0.o oVar, int i10) {
        boolean z10;
        boolean zI;
        Object objG;
        if (x0.y.L()) {
            x0.y.U(1589371739, i10, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:68)");
        }
        Executor executor = (Executor) oVar.A(f8831a);
        if (executor == null || !g(str.length())) {
            oVar.V(1255196839);
            oVar.K();
        } else {
            oVar.V(1254328095);
            final f3.v vVar = (f3.v) oVar.A(androidx.compose.ui.platform.c2.j());
            final f3.e eVar = (f3.e) oVar.A(androidx.compose.ui.platform.c2.e());
            if (((i10 & 112) ^ 48) > 32) {
                try {
                    if (oVar.U(x2Var)) {
                        z10 = true;
                    } else if ((i10 & 48) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zI = z10 | oVar.i(vVar.ordinal()) | ((((i10 & 14) ^ 6) <= 4 && oVar.U(str)) || (i10 & 6) == 4) | oVar.U(eVar) | oVar.l(bVar);
                    objG = oVar.g();
                    if (zI || objG == x0.o.f22761a.a()) {
                        Object obj = new Runnable() { // from class: d0.q
                            @Override // java.lang.Runnable
                            public final void run() {
                                r.d(x2Var, vVar, str, eVar, bVar);
                            }
                        };
                        oVar.L(obj);
                        objG = obj;
                    }
                    executor.execute((Runnable) objG);
                } catch (RejectedExecutionException unused) {
                }
                oVar.K();
            } else {
                if ((i10 & 48) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zI = z10 | oVar.i(vVar.ordinal()) | ((((i10 & 14) ^ 6) <= 4 && oVar.U(str)) || (i10 & 6) == 4) | oVar.U(eVar) | oVar.l(bVar);
                objG = oVar.g();
                if (zI) {
                    Object obj2 = new Runnable() { // from class: d0.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.d(x2Var, vVar, str, eVar, bVar);
                        }
                    };
                    oVar.L(obj2);
                    objG = obj2;
                } else {
                    Object obj3 = new Runnable() { // from class: d0.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.d(x2Var, vVar, str, eVar, bVar);
                        }
                    };
                    oVar.L(obj3);
                    objG = obj3;
                }
                executor.execute((Runnable) objG);
                oVar.K();
            }
        }
        if (x0.y.L()) {
            x0.y.T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(t2.__NativeAlias_x2_2a5bd0 x2Var, f3.v vVar, String str, f3.e eVar, x2.h.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            h1.d dVarO = h1.l.a.o(h1.l.f11412e, null, null, 3, null);
            try {
                h1.l lVarL = dVarO.l();
                try {
                    t2.a0.b(str, t2.y2.d(x2Var, vVar), z8.u.l(), eVar, bVar, null, 32, null).d();
                    y8.n0 n0Var = y8.n0.f23721a;
                    dVarO.s(lVarL);
                    dVarO.C().a();
                    dVarO.d();
                    Trace.endSection();
                } catch (Throwable th) {
                    dVarO.s(lVarL);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    dVarO.d();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw __r977Rethrow(th4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor e() {
        return null;
    }

    public static final boolean f() {
        if (f8832b == null) {
            f8832b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
        }
        Boolean bool = f8832b;
        m9.t.b(bool);
        return bool.booleanValue();
    }

    public static final boolean g(int i10) {
        return Build.VERSION.SDK_INT >= 28 && i10 >= 8 && i10 < 1000 && f();
    }
}
