package r1;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PathMeasure f17209a;

    public s0(PathMeasure pathMeasure) {
        this.f17209a = pathMeasure;
    }

    @Override // r1.m3
    public boolean a(float f10, float f11, j3 j3Var, boolean z10) {
        PathMeasure pathMeasure = this.f17209a;
        if (j3Var instanceof r0) {
            return pathMeasure.getSegment(f10, f11, ((r0) j3Var).r(), z10);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // r1.m3
    public void b(j3 j3Var, boolean z10) {
        Path pathR;
        PathMeasure pathMeasure = this.f17209a;
        if (j3Var == null) {
            pathR = null;
        } else {
            if (!(j3Var instanceof r0)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            pathR = ((r0) j3Var).r();
        }
        pathMeasure.setPath(pathR, z10);
    }

    @Override // r1.m3
    public float c() {
        return this.f17209a.getLength();
    }
}
