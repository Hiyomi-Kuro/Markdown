package ra;

import java.util.Map;
import m9.t;
import qa.j0;
import y8.c0;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f17308a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gb.f f17309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gb.f f17310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gb.f f17311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f17312e;

    static {
        gb.f fVarL = gb.f.l("message");
        t.d(fVarL, "identifier(...)");
        f17309b = fVarL;
        gb.f fVarL2 = gb.f.l("allowedTargets");
        t.d(fVarL2, "identifier(...)");
        f17310c = fVarL2;
        gb.f fVarL3 = gb.f.l("value");
        t.d(fVarL3, "identifier(...)");
        f17311d = fVarL3;
        f17312e = p0.l(c0.a(z9.o.a.H, j0.f16922d), c0.a(z9.o.a.L, j0.f16924f), c0.a(z9.o.a.P, j0.f16927i));
    }

    private d() {
    }

    public static /* synthetic */ da.c f(d dVar, xa.a aVar, ta.k kVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return dVar.e(aVar, kVar, z10);
    }

    public final da.c a(gb.c cVar, xa.d dVar, ta.k kVar) {
        xa.a aVarB;
        t.e(cVar, "kotlinName");
        t.e(dVar, "annotationOwner");
        t.e(kVar, "c");
        if (t.a(cVar, z9.o.a.f24482y)) {
            gb.c cVar2 = j0.f16926h;
            t.d(cVar2, "DEPRECATED_ANNOTATION");
            xa.a aVarB2 = dVar.b(cVar2);
            if (aVarB2 != null || dVar.n()) {
                return new h(aVarB2, kVar);
            }
        }
        gb.c cVar3 = (gb.c) f17312e.get(cVar);
        if (cVar3 == null || (aVarB = dVar.b(cVar3)) == null) {
            return null;
        }
        return f(f17308a, aVarB, kVar, false, 4, null);
    }

    public final gb.f b() {
        return f17309b;
    }

    public final gb.f c() {
        return f17311d;
    }

    public final gb.f d() {
        return f17310c;
    }

    public final da.c e(xa.a aVar, ta.k kVar, boolean z10) {
        t.e(aVar, "annotation");
        t.e(kVar, "c");
        gb.b bVarI = aVar.i();
        gb.b.a aVar2 = gb.b.f10911d;
        gb.c cVar = j0.f16922d;
        t.d(cVar, "TARGET_ANNOTATION");
        if (t.a(bVarI, aVar2.c(cVar))) {
            return new n(aVar, kVar);
        }
        gb.c cVar2 = j0.f16924f;
        t.d(cVar2, "RETENTION_ANNOTATION");
        if (t.a(bVarI, aVar2.c(cVar2))) {
            return new l(aVar, kVar);
        }
        gb.c cVar3 = j0.f16927i;
        t.d(cVar3, "DOCUMENTED_ANNOTATION");
        if (t.a(bVarI, aVar2.c(cVar3))) {
            return new c(kVar, aVar, z9.o.a.P);
        }
        gb.c cVar4 = j0.f16926h;
        t.d(cVar4, "DEPRECATED_ANNOTATION");
        if (t.a(bVarI, aVar2.c(cVar4))) {
            return null;
        }
        return new ua.j(kVar, aVar, z10);
    }
}
