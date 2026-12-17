package d2;

import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.StylusHoverIconModifierElement;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static final k1.n a(k1.n nVar, y yVar, boolean z10) {
        return nVar.e(new PointerHoverIconModifierElement(yVar, z10));
    }

    public static /* synthetic */ k1.n b(k1.n nVar, y yVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return a(nVar, yVar, z10);
    }

    public static final k1.n c(k1.n nVar, y yVar, boolean z10, j2.t tVar) {
        return nVar.e(new StylusHoverIconModifierElement(yVar, z10, tVar));
    }
}
