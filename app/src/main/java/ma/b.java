package ma;

import ib.j;
import java.util.List;
import m9.t;
import t9.i;
import t9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f14438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final db.b.d f14439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f9.a f14440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f14441d;

    public b(i iVar, db.b.d dVar, f9.a aVar, List list) {
        t.e(iVar, "flags");
        t.e(dVar, "protoSet");
        t.e(aVar, "entries");
        t.e(list, "flagValues");
        this.f14438a = iVar;
        this.f14439b = dVar;
        this.f14440c = aVar;
        this.f14441d = list;
    }

    public final Enum a(Object obj, k kVar) {
        t.e(kVar, "property");
        return (Enum) this.f14440c.get(((j.a) this.f14439b.d(((Number) this.f14438a.get(obj)).intValue())).b());
    }
}
