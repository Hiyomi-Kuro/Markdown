package androidx.compose.ui.platform;

import android.content.ClipboardManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f2937a = new i1();

    private i1() {
    }

    public static final void a(ClipboardManager clipboardManager) {
        clipboardManager.clearPrimaryClip();
    }
}
