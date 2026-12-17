package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3044a = a.f3045a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f3045a = new a();

        private a() {
        }

        public final q4 a() {
            return b.f3046b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements q4 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f3046b = new b();

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f3047q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ ViewOnAttachStateChangeListenerC0041b f3048r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ l4.b f3049s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.platform.a aVar, ViewOnAttachStateChangeListenerC0041b viewOnAttachStateChangeListenerC0041b, l4.b bVar) {
                super(0);
                this.f3047q = aVar;
                this.f3048r = viewOnAttachStateChangeListenerC0041b;
                this.f3049s = bVar;
            }

            public final void a() {
                this.f3047q.removeOnAttachStateChangeListener(this.f3048r);
                l4.a.e(this.f3047q, this.f3049s);
            }

            @Override // l9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.q4$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class ViewOnAttachStateChangeListenerC0041b implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.a f3050p;

            ViewOnAttachStateChangeListenerC0041b(androidx.compose.ui.platform.a aVar) {
                this.f3050p = aVar;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (l4.a.d(this.f3050p)) {
                    return;
                }
                this.f3050p.e();
            }
        }

        private b() {
        }

        @Override // androidx.compose.ui.platform.q4
        public l9.a a(final androidx.compose.ui.platform.a aVar) {
            ViewOnAttachStateChangeListenerC0041b viewOnAttachStateChangeListenerC0041b = new ViewOnAttachStateChangeListenerC0041b(aVar);
            aVar.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0041b);
            l4.b bVar = new l4.b() { // from class: androidx.compose.ui.platform.r4
            };
            l4.a.a(aVar, bVar);
            return new a(aVar, viewOnAttachStateChangeListenerC0041b, bVar);
        }
    }

    l9.a a(androidx.compose.ui.platform.a aVar);
}
