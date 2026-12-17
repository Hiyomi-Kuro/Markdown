package g6;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewOverlay f10870a;

    y(View view) {
        this.f10870a = view.getOverlay();
    }

    @Override // g6.z
    public void a(Drawable drawable) {
        this.f10870a.add(drawable);
    }

    @Override // g6.z
    public void b(Drawable drawable) {
        this.f10870a.remove(drawable);
    }
}
