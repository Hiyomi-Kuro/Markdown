package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements __NativeAlias_z1_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClipboardManager f2968a;

    public l(ClipboardManager clipboardManager) {
        this.f2968a = clipboardManager;
    }

    public x1 a() {
        ClipData primaryClip = this.f2968a.getPrimaryClip();
        if (primaryClip != null) {
            return new x1(primaryClip);
        }
        return null;
    }

    public boolean b() {
        ClipDescription primaryClipDescription = this.f2968a.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    public void c(x1 x1Var) {
        if (x1Var != null) {
            this.f2968a.setPrimaryClip(x1Var.a());
        } else if (Build.VERSION.SDK_INT >= 28) {
            i1.a(this.f2968a);
        } else {
            this.f2968a.setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }

    private static ClipboardManager checkedClipboardManager(Context context) {
        Object systemService = context.getSystemService("clipboard");
        m9.t.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        return (ClipboardManager) systemService;
    }

    public l(Context context) {
        this(checkedClipboardManager(context));
    }
}
