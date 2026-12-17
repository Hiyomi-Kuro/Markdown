package u0;

import androidx.compose.material3.internal.ChildSemanticsNodeElement;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final k1.n b(k1.n nVar, l9.l lVar) {
        return nVar.e(new ChildSemanticsNodeElement(lVar));
    }

    public static /* synthetic */ k1.n c(k1.n nVar, l9.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = new l9.l() { // from class: u0.a
                @Override // l9.l
                public final Object m(Object obj2) {
                    return b.d((q2.b0) obj2);
                }
            };
        }
        return b(nVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 d(q2.b0 b0Var) {
        return n0.f23721a;
    }
}
