package z4;

import java.util.ArrayList;
import java.util.Arrays;
import y8.v;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final d a(d.b... bVarArr) {
        return b((d.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    public static final g b(d.b... bVarArr) {
        ArrayList arrayList = new ArrayList(bVarArr.length);
        if (bVarArr.length <= 0) {
            v[] vVarArr = (v[]) arrayList.toArray(new v[0]);
            return new g(p0.m((v[]) Arrays.copyOf(vVarArr, vVarArr.length)));
        }
        d.b bVar = bVarArr[0];
        throw null;
    }
}
