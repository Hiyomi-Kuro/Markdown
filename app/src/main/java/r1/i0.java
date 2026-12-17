package r1;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i0 implements w2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f17148f = new c(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f17149g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f17150a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.compose.ui.graphics.layer.view.a f17152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17153d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f17151b = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ComponentCallbacks2 f17154e = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            if (i10 >= 40) {
                i0.this.f();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            i0.this.i(view.getContext());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            i0.this.j(view.getContext());
            i0.this.f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {
        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f17157a = new d();

        private d() {
        }

        public static final long a(View view) {
            return view.getUniqueDrawingId();
        }
    }

    public i0(ViewGroup viewGroup) {
        this.f17150a = viewGroup;
        if (viewGroup.isAttachedToWindow()) {
            i(viewGroup.getContext());
        }
        viewGroup.addOnAttachStateChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
    }

    private final long g(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.a(view);
        }
        return -1L;
    }

    private final androidx.compose.ui.graphics.layer.view.a h(ViewGroup viewGroup) {
        androidx.compose.ui.graphics.layer.view.a aVar = this.f17152c;
        if (aVar != null) {
            return aVar;
        }
        androidx.compose.ui.graphics.layer.view.c cVar = new androidx.compose.ui.graphics.layer.view.c(viewGroup.getContext());
        viewGroup.addView(cVar);
        this.f17152c = cVar;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(Context context) {
        if (this.f17153d) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(this.f17154e);
        this.f17153d = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(Context context) {
        if (this.f17153d) {
            context.getApplicationContext().unregisterComponentCallbacks(this.f17154e);
            this.f17153d = false;
        }
    }

    @Override // r1.w2
    public void a(u1.c cVar) {
        synchronized (this.f17151b) {
            cVar.H();
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    @Override // r1.w2
    public u1.c b() {
        u1.e f0Var;
        u1.c cVar;
        synchronized (this.f17151b) {
            try {
                long jG = g(this.f17150a);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 29) {
                    f0Var = new u1.e0(jG, null, null, 6, null);
                } else if (!f17149g || i10 < 23) {
                    f0Var = new u1.f0(h(this.f17150a), jG, null, null, 12, null);
                } else {
                    try {
                        f0Var = new u1.g(this.f17150a, jG, null, null, 12, null);
                    } catch (Throwable unused) {
                        f17149g = false;
                        f0Var = new u1.f0(h(this.f17150a), jG, null, null, 12, null);
                    }
                }
                cVar = new u1.c(f0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}
