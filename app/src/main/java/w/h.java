package w;

import android.content.Context;
import x0.g3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f21022a = x0.j0.i(new l9.l() { // from class: w.g
        @Override // l9.l
        public final Object m(Object obj) {
            return h.b((x0.g0) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f21023b = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f21024b = 0.3f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21025c;

        a() {
            this.f21025c = 0.0f;
        }

        @Override // w.f
        public float a(float f10, float f11, float f12) {
            float fAbs = Math.abs((f11 + f10) - f10);
            boolean z10 = fAbs <= f12;
            float f13 = (this.f21024b * f12) - (this.f21025c * fAbs);
            float f14 = f12 - f13;
            if (z10 && f14 < fAbs) {
                f13 = f12 - fAbs;
            }
            return f10 - f13;
        }

        @Override // w.f
        public /* synthetic */ s.l b() {
            return e.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f b(x0.g0 g0Var) {
        return !((Context) g0Var.a(androidx.compose.ui.platform.r0.g())).getPackageManager().hasSystemFeature("android.software.leanback") ? f.f21015a.b() : f21023b;
    }

    public static final g3 c() {
        return f21022a;
    }
}
