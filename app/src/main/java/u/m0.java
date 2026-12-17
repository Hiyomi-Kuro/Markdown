package u;

import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f19830b;

    public m0(Context context) {
        super(context);
        this.f19829a = f3.a.a(context).R0(f3.i.m(1));
    }

    public final void a(float f10) {
        float f11 = this.f19830b + f10;
        this.f19830b = f11;
        if (Math.abs(f11) > this.f19829a) {
            onRelease();
        }
    }

    @Override // android.widget.EdgeEffect
    public void onAbsorb(int i10) {
        this.f19830b = 0.0f;
        super.onAbsorb(i10);
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f10, float f11) {
        this.f19830b = 0.0f;
        super.onPull(f10, f11);
    }

    @Override // android.widget.EdgeEffect
    public void onRelease() {
        this.f19830b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f10) {
        this.f19830b = 0.0f;
        super.onPull(f10);
    }
}
