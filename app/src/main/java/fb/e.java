package fb;

import java.util.List;
import java.util.Set;
import m9.t;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final eb.a.e f10511h;

    private static Set checkedTypeSet(eb.a.e eVar, String[] strArr) {
        t.e(eVar, "types");
        t.e(strArr, "strings");
        List listX = eVar.x();
        if (listX.isEmpty()) {
            return x0.d();
        }
        t.b(listX);
        return u.N0(listX);
    }

    private static List checkedRecords(eb.a.e eVar) {
        List listY = eVar.y();
        t.d(listY, "getRecordList(...)");
        return g.a(listY);
    }

    public e(eb.a.e eVar, String[] strArr) {
        super(strArr, checkedTypeSet(eVar, strArr), checkedRecords(eVar));
        this.f10511h = eVar;
    }
}
