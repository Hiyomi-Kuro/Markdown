package q2;

import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f16703a = new AtomicInteger(0);

    public static final k1.n a(k1.n nVar, l9.l lVar) {
        return nVar.e(new ClearAndSetSemanticsElement(lVar));
    }

    public static final int b() {
        return f16703a.addAndGet(1);
    }

    public static final k1.n c(k1.n nVar, boolean z10, l9.l lVar) {
        return nVar.e(new AppendedSemanticsElement(z10, lVar));
    }

    public static /* synthetic */ k1.n d(k1.n nVar, boolean z10, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c(nVar, z10, lVar);
    }
}
