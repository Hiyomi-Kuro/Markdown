package s4;

import java.util.Arrays;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final f a(f.b... bVarArr) {
        t.e(bVarArr, "pairs");
        return c((f.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    public static final f b() {
        return new c(null, true, 1, null);
    }

    public static final c c(f.b... bVarArr) {
        t.e(bVarArr, "pairs");
        c cVar = new c(null, false, 1, null);
        cVar.g((f.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        return cVar;
    }
}
