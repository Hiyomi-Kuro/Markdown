package androidx.compose.ui.platform;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g5 f2879a = new g5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference f2880b = new AtomicReference(f5.f2868a.c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2881c = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ oc.q1 f2882p;

        a(oc.q1 q1Var) {
            this.f2882p = q1Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            oc.q1.a.a(this.f2882p, null, 1, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f2883t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x0.t3 f2884u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ View f2885v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x0.t3 t3Var, View view, c9.e eVar) {
            super(2, eVar);
            this.f2884u = t3Var;
            this.f2885v = view;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new b(this.f2884u, this.f2885v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f2883t;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    x0.t3 t3Var = this.f2884u;
                    this.f2883t = 1;
                    if (t3Var.t0(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                if (h5.f(this.f2885v) == this.f2884u) {
                    h5.i(this.f2885v, null);
                }
                return y8.n0.f23721a;
            } catch (Throwable th) {
                if (h5.f(this.f2885v) == this.f2884u) {
                    h5.i(this.f2885v, null);
                }
                throw th;
            }
        }
    }

    private g5() {
    }

    public final x0.t3 a(View view) {
        x0.t3 t3VarA = ((f5) f2880b.get()).a(view);
        h5.i(view, t3VarA);
        view.addOnAttachStateChangeListener(new a(oc.k.d(oc.j1.f14988p, pc.f.b(view.getHandler(), "windowRecomposer cleanup").g0(), null, new b(t3VarA, view, null), 2, null)));
        return t3VarA;
    }
}
