package ra;

import java.util.Map;
import m9.g0;
import m9.p0;
import m9.t;
import y8.c0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f17323h = {p0.g(new g0(l.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final xb.i f17324g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(xa.a aVar, ta.k kVar) {
        super(kVar, aVar, z9.o.a.L);
        t.e(aVar, "annotation");
        t.e(kVar, "c");
        this.f17324g = kVar.e().f(new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map h(l lVar) {
        mb.g gVarB = f.f17314a.b(lVar.c());
        Map mapF = gVarB != null ? z8.p0.f(c0.a(d.f17308a.c(), gVarB)) : null;
        return mapF == null ? z8.p0.i() : mapF;
    }

    @Override // ra.c, da.c
    public Map a() {
        return (Map) xb.m.a(this.f17324g, this, f17323h[0]);
    }
}
