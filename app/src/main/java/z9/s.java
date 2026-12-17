package z9;

import ca.n0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import m9.t;
import y8.c0;
import yb.i2;
import yb.r0;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f24504a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f24505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f24506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap f24507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f24508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f24509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f24510g;

    static {
        r[] rVarArrValues = r.values();
        ArrayList arrayList = new ArrayList(rVarArrValues.length);
        for (r rVar : rVarArrValues) {
            arrayList.add(rVar.i());
        }
        f24505b = u.N0(arrayList);
        q[] qVarArrValues = q.values();
        ArrayList arrayList2 = new ArrayList(qVarArrValues.length);
        for (q qVar : qVarArrValues) {
            arrayList2.add(qVar.f());
        }
        f24506c = u.N0(arrayList2);
        f24507d = new HashMap();
        f24508e = new HashMap();
        f24509f = p0.k(c0.a(q.f24487r, gb.f.l("ubyteArrayOf")), c0.a(q.f24488s, gb.f.l("ushortArrayOf")), c0.a(q.f24489t, gb.f.l("uintArrayOf")), c0.a(q.f24490u, gb.f.l("ulongArrayOf")));
        r[] rVarArrValues2 = r.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (r rVar2 : rVarArrValues2) {
            linkedHashSet.add(rVar2.f().h());
        }
        f24510g = linkedHashSet;
        for (r rVar3 : r.values()) {
            f24507d.put(rVar3.f(), rVar3.g());
            f24508e.put(rVar3.g(), rVar3.f());
        }
    }

    private s() {
    }

    public static final boolean d(r0 r0Var) {
        ca.h hVarD;
        t.e(r0Var, "type");
        if (i2.w(r0Var) || (hVarD = r0Var.T0().d()) == null) {
            return false;
        }
        return f24504a.c(hVarD);
    }

    public final gb.b a(gb.b bVar) {
        t.e(bVar, "arrayClassId");
        return (gb.b) f24507d.get(bVar);
    }

    public final boolean b(gb.f fVar) {
        t.e(fVar, "name");
        return f24510g.contains(fVar);
    }

    public final boolean c(ca.m mVar) {
        t.e(mVar, "descriptor");
        ca.m mVarB = mVar.b();
        return (mVarB instanceof n0) && t.a(((n0) mVarB).e(), o.B) && f24505b.contains(mVar.getName());
    }
}
