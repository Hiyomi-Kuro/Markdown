package ra;

import ca.g1;
import java.util.Collection;
import java.util.Map;
import m9.g0;
import m9.p0;
import m9.t;
import yb.c1;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class c implements sa.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f17302f = {p0.g(new g0(c.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb.c f17303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g1 f17304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.i f17305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xa.b f17306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f17307e;

    public c(ta.k kVar, xa.a aVar, gb.c cVar) {
        g1 g1VarA;
        Collection collectionD;
        t.e(kVar, "c");
        t.e(cVar, "fqName");
        this.f17303a = cVar;
        if (aVar == null || (g1VarA = kVar.a().t().a(aVar)) == null) {
            g1VarA = g1.f7161a;
            t.d(g1VarA, "NO_SOURCE");
        }
        this.f17304b = g1VarA;
        this.f17305c = kVar.e().f(new b(kVar, this));
        this.f17306d = (aVar == null || (collectionD = aVar.d()) == null) ? null : (xa.b) u.c0(collectionD);
        boolean z10 = false;
        if (aVar != null && aVar.j()) {
            z10 = true;
        }
        this.f17307e = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 f(ta.k kVar, c cVar) {
        c1 c1VarW = kVar.d().i().p(cVar.e()).w();
        t.d(c1VarW, "getDefaultType(...)");
        return c1VarW;
    }

    @Override // da.c
    public Map a() {
        return z8.p0.i();
    }

    protected final xa.b c() {
        return this.f17306d;
    }

    @Override // da.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c1 getType() {
        return (c1) xb.m.a(this.f17305c, this, f17302f[0]);
    }

    @Override // da.c
    public gb.c e() {
        return this.f17303a;
    }

    @Override // sa.g
    public boolean j() {
        return this.f17307e;
    }

    @Override // da.c
    public g1 n() {
        return this.f17304b;
    }
}
