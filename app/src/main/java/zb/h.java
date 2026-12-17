package zb;

import ca.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g0 f24642a = new g0("KotlinTypeRefiner");

    public static final g0 a() {
        return f24642a;
    }

    public static final List b(g gVar, Iterable iterable) {
        m9.t.e(gVar, "<this>");
        m9.t.e(iterable, "types");
        ArrayList arrayList = new ArrayList(z8.u.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.a((r0) it.next()));
        }
        return arrayList;
    }
}
