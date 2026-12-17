package u1;

import android.graphics.Outline;
import r1.j3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f20101a = new m0();

    private m0() {
    }

    public final void a(Outline outline, j3 j3Var) {
        if (!(j3Var instanceof r1.r0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((r1.r0) j3Var).r());
    }
}
