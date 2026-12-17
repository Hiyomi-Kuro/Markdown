package ra;

import java.util.Map;
import m9.g0;
import m9.p0;
import m9.t;
import y8.c0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f17326h = {p0.g(new g0(n.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final xb.i f17327g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(xa.a aVar, ta.k kVar) {
        super(kVar, aVar, z9.o.a.H);
        t.e(aVar, "annotation");
        t.e(kVar, "c");
        this.f17327g = kVar.e().f(new m(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map h(n nVar) {
        mb.g gVarD;
        xa.b bVarC = nVar.c();
        if (bVarC instanceof xa.e) {
            gVarD = f.f17314a.d(((xa.e) nVar.c()).e());
        } else {
            gVarD = bVarC instanceof xa.m ? f.f17314a.d(u.e(nVar.c())) : null;
        }
        Map mapF = gVarD != null ? z8.p0.f(c0.a(d.f17308a.d(), gVarD)) : null;
        return mapF == null ? z8.p0.i() : mapF;
    }

    @Override // ra.c, da.c
    public Map a() {
        return (Map) xb.m.a(this.f17327g, this, f17326h[0]);
    }
}
