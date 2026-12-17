package ub;

import ca.g1;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db.d f20509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final db.a f20510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.l f20511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f20512d;

    public n0(bb.n nVar, db.d dVar, db.a aVar, l9.l lVar) {
        m9.t.e(nVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(aVar, "metadataVersion");
        m9.t.e(lVar, "classSource");
        this.f20509a = dVar;
        this.f20510b = aVar;
        this.f20511c = lVar;
        List listJ = nVar.J();
        m9.t.d(listJ, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(listJ, 10)), 16));
        for (Object obj : listJ) {
            linkedHashMap.put(m0.a(this.f20509a, ((bb.c) obj).H0()), obj);
        }
        this.f20512d = linkedHashMap;
    }

    @Override // ub.j
    public i a(gb.b bVar) {
        m9.t.e(bVar, "classId");
        bb.c cVar = (bb.c) this.f20512d.get(bVar);
        if (cVar == null) {
            return null;
        }
        return new i(this.f20509a, cVar, this.f20510b, (g1) this.f20511c.m(bVar));
    }

    public final Collection b() {
        return this.f20512d.keySet();
    }
}
