package ta;

import m9.t;
import qa.f0;
import xa.z;
import y8.s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    private static final k c(k kVar, ca.m mVar, z zVar, int i10, y8.o oVar) {
        return new k(kVar.a(), zVar != null ? new m(kVar, mVar, zVar, i10) : kVar.f(), oVar);
    }

    public static final k d(k kVar, p pVar) {
        t.e(kVar, "<this>");
        t.e(pVar, "typeParameterResolver");
        return new k(kVar.a(), pVar, kVar.c());
    }

    public static final k e(k kVar, ca.g gVar, z zVar, int i10) {
        t.e(kVar, "<this>");
        t.e(gVar, "containingDeclaration");
        return c(kVar, gVar, zVar, i10, y8.p.b(s.NONE, new a(kVar, gVar)));
    }

    public static /* synthetic */ k f(k kVar, ca.g gVar, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            zVar = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return e(kVar, gVar, zVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 g(k kVar, ca.g gVar) {
        return j(kVar, gVar.getAnnotations());
    }

    public static final k h(k kVar, ca.m mVar, z zVar, int i10) {
        t.e(kVar, "<this>");
        t.e(mVar, "containingDeclaration");
        t.e(zVar, "typeParameterOwner");
        return c(kVar, mVar, zVar, i10, kVar.c());
    }

    public static /* synthetic */ k i(k kVar, ca.m mVar, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return h(kVar, mVar, zVar, i10);
    }

    public static final f0 j(k kVar, da.h hVar) {
        t.e(kVar, "<this>");
        t.e(hVar, "additionalAnnotations");
        return kVar.a().a().d(kVar.b(), hVar);
    }

    public static final k k(k kVar, da.h hVar) {
        t.e(kVar, "<this>");
        t.e(hVar, "additionalAnnotations");
        return hVar.isEmpty() ? kVar : new k(kVar.a(), kVar.f(), y8.p.b(s.NONE, new b(kVar, hVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 l(k kVar, da.h hVar) {
        return j(kVar, hVar);
    }

    public static final k m(k kVar, d dVar) {
        t.e(kVar, "<this>");
        t.e(dVar, "components");
        return new k(dVar, kVar.f(), kVar.c());
    }
}
