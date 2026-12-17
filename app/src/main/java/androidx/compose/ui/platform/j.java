package androidx.compose.ui.platform;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f2959b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2960c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityManager f2961a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public j(Context context) {
        Object systemService = context.getSystemService("accessibility");
        m9.t.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f2961a = (AccessibilityManager) systemService;
    }
}
