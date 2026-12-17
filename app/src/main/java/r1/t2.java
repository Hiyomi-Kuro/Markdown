package r1;

import android.graphics.ColorSpace;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t2 f17213a = new t2();

    private t2() {
    }

    public static final ColorSpace a(s1.c cVar) {
        s1.k kVar = s1.k.f18063a;
        if (m9.t.a(cVar, kVar.q())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (m9.t.a(cVar, kVar.r())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }
}
