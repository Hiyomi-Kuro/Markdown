package androidx.compose.ui.platform;

import android.graphics.Outline;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i3 f2943a = new i3();

    private i3() {
    }

    public final void a(Outline outline, r1.j3 j3Var) {
        if (!(j3Var instanceof r1.r0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((r1.r0) j3Var).r());
    }
}
