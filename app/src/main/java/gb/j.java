package gb;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import m9.t;
import y8.c0;
import y8.v;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    /* JADX INFO: Access modifiers changed from: private */
    public static final b l(String str) {
        c cVarB = i.f10951a.b();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarB, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b m(String str) {
        c cVarD = i.f10951a.d();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarD, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b n(String str) {
        c cVarG = i.f10951a.g();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarG, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b o(String str) {
        c cVarC = i.f10951a.c();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarC, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b p(String str) {
        c cVarE = i.f10951a.e();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarE, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b q(String str) {
        c cVarF = i.f10951a.f();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarF, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map r(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(p0.e(u.w(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            v vVarA = c0.a(entry.getValue(), entry.getKey());
            linkedHashMap.put(vVarA.c(), vVarA.d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b s(f fVar) {
        i iVar = i.f10951a;
        c cVarF = iVar.a().f();
        f fVarL = f.l(fVar.i() + iVar.a().h().i());
        t.d(fVarL, "identifier(...)");
        return new b(cVarF, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b t(String str) {
        c cVarH = i.f10951a.h();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarH, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b u(String str) {
        c cVarI = i.f10951a.i();
        f fVarL = f.l(str);
        t.d(fVarL, "identifier(...)");
        return new b(cVarI, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b v(b bVar) {
        c cVarG = i.f10951a.g();
        f fVarL = f.l('U' + bVar.h().i());
        t.d(fVarL, "identifier(...)");
        return new b(cVarG, fVarL);
    }
}
