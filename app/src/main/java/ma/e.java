package ma;

import db.h;
import db.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m9.k;
import m9.t;
import na.n;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db.d f14453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f14454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f14455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f14456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f14457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f14458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f14459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f14460h;

    public e(db.d dVar, h hVar, j jVar, boolean z10, e eVar, List list) {
        t.e(dVar, "strings");
        t.e(hVar, "types");
        t.e(jVar, "versionRequirements");
        t.e(list, "contextExtensions");
        this.f14453a = dVar;
        this.f14454b = hVar;
        this.f14455c = jVar;
        this.f14456d = z10;
        this.f14457e = eVar;
        this.f14458f = list;
        this.f14459g = new LinkedHashMap();
        this.f14460h = n.f14746a.c();
    }

    public final String a(int i10) {
        return f.a(this.f14453a, i10);
    }

    public final String b(int i10) {
        return this.f14453a.getString(i10);
    }

    public final List c() {
        return this.f14460h;
    }

    public final boolean d() {
        return this.f14456d;
    }

    public final db.d e() {
        return this.f14453a;
    }

    public final Integer f(int i10) {
        Integer num = (Integer) this.f14459g.get(Integer.valueOf(i10));
        if (num != null) {
            return num;
        }
        e eVar = this.f14457e;
        if (eVar != null) {
            return eVar.f(i10);
        }
        return null;
    }

    public final h g() {
        return this.f14454b;
    }

    public final j h() {
        return this.f14455c;
    }

    public final e i(List list) {
        t.e(list, "typeParameters");
        e eVar = new e(this.f14453a, this.f14454b, this.f14455c, this.f14456d, this, this.f14458f);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bb.t tVar = (bb.t) it.next();
            eVar.f14459g.put(Integer.valueOf(tVar.N()), Integer.valueOf(tVar.M()));
        }
        return eVar;
    }

    public /* synthetic */ e(db.d dVar, h hVar, j jVar, boolean z10, e eVar, List list, int i10, k kVar) {
        this(dVar, hVar, jVar, z10, (i10 & 16) != 0 ? null : eVar, (i10 & 32) != 0 ? u.l() : list);
    }
}
