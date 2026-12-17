package fd;

import java.util.List;
import m9.k;
import yc.j;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public /* synthetic */ b(k kVar) {
        this();
    }

    public static /* synthetic */ yc.b b(b bVar, t9.c cVar, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i10 & 2) != 0) {
            list = u.l();
        }
        return bVar.a(cVar, list);
    }

    public abstract yc.b a(t9.c cVar, List list);

    public abstract yc.a c(t9.c cVar, String str);

    public abstract j d(t9.c cVar, Object obj);

    private b() {
    }
}
