package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface f5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2868a = a.f2869a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f2869a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f5 f2870b = new f5() { // from class: androidx.compose.ui.platform.e5
            @Override // androidx.compose.ui.platform.f5
            public final x0.t3 a(View view) {
                return f5.a.b(view);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x0.t3 b(View view) {
            return h5.c(view, null, null, 3, null);
        }

        public final f5 c() {
            return f2870b;
        }
    }

    x0.t3 a(View view);
}
