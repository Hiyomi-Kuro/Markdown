package g6;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class u implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f10868a;

    u(ViewGroup viewGroup) {
        this.f10868a = viewGroup.getOverlay();
    }

    @Override // g6.z
    public void a(Drawable drawable) {
        this.f10868a.add(drawable);
    }

    @Override // g6.z
    public void b(Drawable drawable) {
        this.f10868a.remove(drawable);
    }

    @Override // g6.v
    public void c(View view) {
        this.f10868a.add(view);
    }

    @Override // g6.v
    public void d(View view) {
        this.f10868a.remove(view);
    }
}
