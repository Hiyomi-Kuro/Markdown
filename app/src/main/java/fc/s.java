package fc;

import ca.b1;
import ca.k1;
import ca.s1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import yb.c1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f10562a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f10563b;

    static {
        gb.f fVar = t.f10581k;
        k.b bVar = k.b.f10551b;
        h hVar = new h(fVar, new f[]{bVar, new a0.a(1)}, (l9.l) null, 4, (m9.k) null);
        h hVar2 = new h(t.f10582l, new f[]{bVar, new a0.a(2)}, p.f10559p);
        gb.f fVar2 = t.f10566b;
        m mVar = m.f10553a;
        a0.a aVar = new a0.a(2);
        j jVar = j.f10547a;
        h hVar3 = new h(fVar2, new f[]{bVar, mVar, aVar, jVar}, (l9.l) null, 4, (m9.k) null);
        h hVar4 = new h(t.f10568c, new f[]{bVar, mVar, new a0.a(3), jVar}, (l9.l) null, 4, (m9.k) null);
        h hVar5 = new h(t.f10570d, new f[]{bVar, mVar, new a0.b(2), jVar}, (l9.l) null, 4, (m9.k) null);
        h hVar6 = new h(t.f10579i, new f[]{bVar}, (l9.l) null, 4, (m9.k) null);
        gb.f fVar3 = t.f10578h;
        a0.d dVar = a0.d.f10527b;
        v.a aVar2 = v.a.f10601d;
        h hVar7 = new h(fVar3, new f[]{bVar, dVar, mVar, aVar2}, (l9.l) null, 4, (m9.k) null);
        gb.f fVar4 = t.f10580j;
        a0.c cVar = a0.c.f10526b;
        f10563b = z8.u.o(hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, new h(fVar4, new f[]{bVar, cVar}, (l9.l) null, 4, (m9.k) null), new h(t.f10583m, new f[]{bVar, cVar}, (l9.l) null, 4, (m9.k) null), new h(t.f10584n, new f[]{bVar, cVar, aVar2}, (l9.l) null, 4, (m9.k) null), new h(t.H, new f[]{bVar, dVar, mVar}, (l9.l) null, 4, (m9.k) null), new h(t.I, new f[]{bVar, dVar, mVar}, (l9.l) null, 4, (m9.k) null), new h(t.f10572e, new f[]{k.a.f10550b}, q.f10560p), new h(t.f10576g, new f[]{bVar, v.b.f10602d, dVar, mVar}, (l9.l) null, 4, (m9.k) null), new h(t.X, new f[]{bVar, dVar, mVar}, (l9.l) null, 4, (m9.k) null), new h(t.W, new f[]{bVar, cVar}, (l9.l) null, 4, (m9.k) null), new h(z8.u.o(t.f10594x, t.f10595y), new f[]{bVar}, r.f10561p), new h(t.f10569c0, new f[]{bVar, v.c.f10603d, dVar, mVar}, (l9.l) null, 4, (m9.k) null), new h(t.f10586p, new f[]{bVar, cVar}, (l9.l) null, 4, (m9.k) null));
    }

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(ca.z zVar) {
        m9.t.e(zVar, "$this$Checks");
        List listL = zVar.l();
        m9.t.d(listL, "getValueParameters(...)");
        s1 s1Var = (s1) z8.u.o0(listL);
        boolean z10 = false;
        if (s1Var != null && !ob.e.f(s1Var) && s1Var.m0() == null) {
            z10 = true;
        }
        if (z10) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public static final String g(ca.z zVar) {
        boolean z10;
        m9.t.e(zVar, "$this$Checks");
        ca.m mVarB = zVar.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        if (h(mVarB)) {
            z10 = true;
        } else {
            Collection collectionF = zVar.f();
            m9.t.d(collectionF, "getOverriddenDescriptors(...)");
            Collection collection = collectionF;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ca.m mVarB2 = ((ca.z) it.next()).b();
                        m9.t.d(mVarB2, "getContainingDeclaration(...)");
                        if (h(mVarB2)) {
                        }
                    } else if (ca.s.c(zVar)) {
                        z10 = false;
                    }
                    z10 = true;
                }
            } else if (ca.s.c(zVar)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (z10) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("must override ''equals()'' in Any");
        ca.m mVarB3 = zVar.b();
        m9.t.d(mVarB3, "getContainingDeclaration(...)");
        if (kb.k.g(mVarB3)) {
            jb.n nVar = jb.n.f12996j;
            ca.m mVarB4 = zVar.b();
            m9.t.c(mVarB4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            c1 c1VarW = ((ca.e) mVarB4).w();
            m9.t.d(c1VarW, "getDefaultType(...)");
            sb2.append(" or define ''equals(other: " + nVar.S(dc.d.D(c1VarW)) + "): Boolean''");
        }
        return sb2.toString();
    }

    private static final boolean h(ca.m mVar) {
        return (mVar instanceof ca.e) && z9.i.b0((ca.e) mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(ca.z zVar) {
        boolean zW;
        m9.t.e(zVar, "$this$Checks");
        b1 b1VarI0 = zVar.i0();
        if (b1VarI0 == null) {
            b1VarI0 = zVar.n0();
        }
        s sVar = f10562a;
        boolean z10 = false;
        if (b1VarI0 != null) {
            r0 r0VarG = zVar.g();
            if (r0VarG != null) {
                r0 type = b1VarI0.getType();
                m9.t.d(type, "getType(...)");
                zW = dc.d.w(r0VarG, type);
            } else {
                zW = false;
            }
            if (zW || sVar.j(zVar, b1VarI0)) {
                z10 = true;
            }
        }
        if (z10) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }

    private final boolean j(ca.z zVar, b1 b1Var) {
        gb.b bVarN;
        r0 r0VarG;
        sb.g value = b1Var.getValue();
        m9.t.d(value, "getValue(...)");
        if (!(value instanceof sb.e)) {
            return false;
        }
        ca.e eVarV = ((sb.e) value).v();
        if (!eVarV.O() || (bVarN = ob.e.n(eVarV)) == null) {
            return false;
        }
        ca.h hVarC = ca.y.c(ob.e.s(eVarV), bVarN);
        k1 k1Var = hVarC instanceof k1 ? (k1) hVarC : null;
        if (k1Var == null || (r0VarG = zVar.g()) == null) {
            return false;
        }
        return dc.d.w(r0VarG, k1Var.Z());
    }

    @Override // fc.b
    public List b() {
        return f10563b;
    }
}
