package da;

import ca.g1;
import java.util.Map;
import m9.t;
import y8.s;
import yb.c1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z9.i f9353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gb.c f9354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f9355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y8.o f9357e;

    public l(z9.i iVar, gb.c cVar, Map map, boolean z10) {
        t.e(iVar, "builtIns");
        t.e(cVar, "fqName");
        t.e(map, "allValueArguments");
        this.f9353a = iVar;
        this.f9354b = cVar;
        this.f9355c = map;
        this.f9356d = z10;
        this.f9357e = y8.p.b(s.PUBLICATION, new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 c(l lVar) {
        return lVar.f9353a.p(lVar.e()).w();
    }

    @Override // da.c
    public Map a() {
        return this.f9355c;
    }

    @Override // da.c
    public gb.c e() {
        return this.f9354b;
    }

    @Override // da.c
    public r0 getType() {
        Object value = this.f9357e.getValue();
        t.d(value, "getValue(...)");
        return (r0) value;
    }

    @Override // da.c
    public g1 n() {
        g1 g1Var = g1.f7161a;
        t.d(g1Var, "NO_SOURCE");
        return g1Var;
    }

    public /* synthetic */ l(z9.i iVar, gb.c cVar, Map map, boolean z10, int i10, m9.k kVar) {
        this(iVar, cVar, map, (i10 & 8) != 0 ? false : z10);
    }
}
