package ra;

import ca.h0;
import ca.s1;
import da.q;
import da.r;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m9.t;
import y8.c0;
import yb.r0;
import z8.p0;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f17314a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f17315b = p0.l(c0.a("PACKAGE", EnumSet.noneOf(r.class)), c0.a("TYPE", EnumSet.of(r.CLASS, r.FILE)), c0.a("ANNOTATION_TYPE", EnumSet.of(r.ANNOTATION_CLASS)), c0.a("TYPE_PARAMETER", EnumSet.of(r.TYPE_PARAMETER)), c0.a("FIELD", EnumSet.of(r.FIELD)), c0.a("LOCAL_VARIABLE", EnumSet.of(r.LOCAL_VARIABLE)), c0.a("PARAMETER", EnumSet.of(r.VALUE_PARAMETER)), c0.a("CONSTRUCTOR", EnumSet.of(r.CONSTRUCTOR)), c0.a("METHOD", EnumSet.of(r.FUNCTION, r.PROPERTY_GETTER, r.PROPERTY_SETTER)), c0.a("TYPE_USE", EnumSet.of(r.TYPE)));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f17316c = p0.l(c0.a("RUNTIME", q.RUNTIME), c0.a("CLASS", q.BINARY), c0.a("SOURCE", q.SOURCE));

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 e(h0 h0Var) {
        r0 type;
        t.e(h0Var, "module");
        s1 s1VarB = a.b(d.f17308a.d(), h0Var.i().p(z9.o.a.H));
        return (s1VarB == null || (type = s1VarB.getType()) == null) ? ac.l.d(ac.k.R0, new String[0]) : type;
    }

    public final mb.g b(xa.b bVar) {
        xa.m mVar = bVar instanceof xa.m ? (xa.m) bVar : null;
        if (mVar != null) {
            Map map = f17316c;
            gb.f fVarD = mVar.d();
            q qVar = (q) map.get(fVarD != null ? fVarD.f() : null);
            if (qVar != null) {
                gb.b bVarC = gb.b.f10911d.c(z9.o.a.K);
                gb.f fVarL = gb.f.l(qVar.name());
                t.d(fVarL, "identifier(...)");
                return new mb.k(bVarC, fVarL);
            }
        }
        return null;
    }

    public final Set c(String str) {
        EnumSet enumSet = (EnumSet) f17315b.get(str);
        return enumSet != null ? enumSet : x0.d();
    }

    public final mb.g d(List list) {
        t.e(list, "arguments");
        ArrayList<xa.m> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof xa.m) {
                arrayList.add((xa.m) obj);
            }
        }
        ArrayList<r> arrayList2 = new ArrayList();
        for (xa.m mVar : arrayList) {
            f fVar = f17314a;
            gb.f fVarD = mVar.d();
            u.B(arrayList2, fVar.c(fVarD != null ? fVarD.f() : null));
        }
        ArrayList arrayList3 = new ArrayList(u.w(arrayList2, 10));
        for (r rVar : arrayList2) {
            gb.b bVarC = gb.b.f10911d.c(z9.o.a.J);
            gb.f fVarL = gb.f.l(rVar.name());
            t.d(fVarL, "identifier(...)");
            arrayList3.add(new mb.k(bVarC, fVarL));
        }
        return new mb.b(arrayList3, e.f17313p);
    }
}
