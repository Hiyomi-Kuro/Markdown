package g6;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class n0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowId f10852a;

    n0(View view) {
        this.f10852a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof n0) && ((n0) obj).f10852a.equals(this.f10852a);
    }

    public int hashCode() {
        return this.f10852a.hashCode();
    }
}
