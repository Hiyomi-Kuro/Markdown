package r1;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bitmap f17168b;

    public l0(Bitmap bitmap) {
        this.f17168b = bitmap;
    }

    @Override // r1.y2
    public int a() {
        return this.f17168b.getHeight();
    }

    @Override // r1.y2
    public void b() {
        this.f17168b.prepareToDraw();
    }

    @Override // r1.y2
    public int c() {
        return this.f17168b.getWidth();
    }

    @Override // r1.y2
    public int d() {
        Bitmap.Config config = this.f17168b.getConfig();
        m9.t.b(config);
        return o0.e(config);
    }

    public final Bitmap e() {
        return this.f17168b;
    }
}
