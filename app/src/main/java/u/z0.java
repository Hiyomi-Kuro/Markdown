package u;

import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q2.a0 f19876a = new q2.a0("MagnifierPositionInRoot", (l9.p) null, 2, (m9.k) null);

    public static final boolean a(float f10, float f11) {
        return (Float.isNaN(f10) && Float.isNaN(f11)) || f10 == f11;
    }

    public static final q2.a0 b() {
        return f19876a;
    }

    public static final boolean c(int i10) {
        return i10 >= 28;
    }

    public static /* synthetic */ boolean d(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Build.VERSION.SDK_INT;
        }
        return c(i10);
    }

    public static final k1.n e(k1.n nVar, l9.l lVar, l9.l lVar2, l9.l lVar3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m1 m1Var) {
        if (d(0, 1, null)) {
            return nVar.e(new MagnifierElement(lVar, lVar2, lVar3, f10, z10, j10, f11, f12, z11, m1Var == null ? m1.f19831a.a() : m1Var, null));
        }
        return nVar;
    }

    public static /* synthetic */ k1.n f(k1.n nVar, l9.l lVar, l9.l lVar2, l9.l lVar3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m1 m1Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar2 = null;
        }
        if ((i10 & 4) != 0) {
            lVar3 = null;
        }
        if ((i10 & 8) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            j10 = f3.l.f10001b.a();
        }
        if ((i10 & 64) != 0) {
            f11 = f3.i.f9992q.c();
        }
        if ((i10 & Uuid.SIZE_BITS) != 0) {
            f12 = f3.i.f9992q.c();
        }
        if ((i10 & Spliterator.NONNULL) != 0) {
            z11 = true;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            m1Var = null;
        }
        return e(nVar, lVar, lVar2, lVar3, f10, z10, j10, f11, f12, z11, m1Var);
    }
}
