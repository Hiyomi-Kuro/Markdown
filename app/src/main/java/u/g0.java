package u;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19785a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f19786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f19787c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f19786b = dLog;
        f19787c = dLog - 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(f3.e eVar, float f10) {
        double density = eVar.getDensity() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f10) * 0.35f;
        float f11 = f19785a;
        return (float) (((double) f11) * density * Math.exp((f19786b / f19787c) * Math.log(dAbs / (((double) f11) * density))));
    }
}
