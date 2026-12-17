package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public static final float b(s.a aVar, boolean z10, y[] yVarArr, float f10) {
        float f11 = Float.NaN;
        for (y yVar : yVarArr) {
            float fU = aVar.u(yVar, Float.NaN);
            if (Float.isNaN(f11)) {
                f11 = fU;
            } else if (z10 == (fU > f11)) {
                f11 = fU;
            }
        }
        return Float.isNaN(f11) ? f10 : f11;
    }
}
