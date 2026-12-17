package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n4 f3014a = new n4();

    private n4() {
    }

    public final ActionMode a(View view, ActionMode.Callback callback, int i10) {
        return view.startActionMode(callback, i10);
    }
}
