package z9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f24361a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f24362b;

    static {
        Set set = l.f24384u;
        ArrayList arrayList = new ArrayList(u.w(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(o.c((l) it.next()));
        }
        List listV0 = u.v0(u.v0(u.v0(arrayList, o.a.f24448h.m()), o.a.f24452j.m()), o.a.f24470s.m());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        gb.b.a aVar = gb.b.f10911d;
        Iterator it2 = listV0.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(aVar.c((gb.c) it2.next()));
        }
        f24362b = linkedHashSet;
    }

    private d() {
    }

    public final Set a() {
        return f24362b;
    }

    public final Set b() {
        return f24362b;
    }
}
