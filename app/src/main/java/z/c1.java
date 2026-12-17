package z;
import a0.a;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1 f24072a = new c1();

    private c1() {
    }

    @Override // z.b1
    public k1.n a(k1.n nVar, float f10, boolean z10) {
        if (!(((double) f10) > 0.0d)) {
            a.a("invalid weight; must be greater than zero");
        }
        return nVar.e(new LayoutWeightElement(s9.g.g(f10, Float.MAX_VALUE), z10));
    }
}
