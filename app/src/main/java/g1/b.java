package g1;

import java.util.ArrayList;
import java.util.List;
import l9.p;
import m9.t;
import m9.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final k b(final p pVar, l9.l lVar) {
        p pVar2 = new p() { // from class: g1.a
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return b.c(pVar, (o) obj, obj2);
            }
        };
        t.c(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        return n.e(pVar2, (l9.l) v0.d(lVar, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(p pVar, o oVar, Object obj) {
        List list = (List) pVar.u(oVar, obj);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            if (obj2 != null && !oVar.a(obj2)) {
                throw new IllegalArgumentException(("item at index " + i10 + " can't be saved: " + obj2).toString());
            }
        }
        if (list.isEmpty()) {
            return null;
        }
        return new ArrayList(list);
    }
}
