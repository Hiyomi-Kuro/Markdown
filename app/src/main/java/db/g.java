package db;

import bb.o;
import bb.r;
import bb.s;
import bb.v;
import java.util.ArrayList;
import java.util.List;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final r a(r rVar, h hVar) {
        t.e(rVar, "<this>");
        t.e(hVar, "typeTable");
        if (rVar.j0()) {
            return rVar.R();
        }
        if (rVar.k0()) {
            return hVar.a(rVar.S());
        }
        return null;
    }

    public static final List b(bb.c cVar, h hVar) {
        t.e(cVar, "<this>");
        t.e(hVar, "typeTable");
        List listA0 = cVar.A0();
        if (listA0.isEmpty()) {
            listA0 = null;
        }
        if (listA0 == null) {
            List<Integer> listZ0 = cVar.z0();
            t.d(listZ0, "getContextReceiverTypeIdList(...)");
            listA0 = new ArrayList(u.w(listZ0, 10));
            for (Integer num : listZ0) {
                t.b(num);
                listA0.add(hVar.a(num.intValue()));
            }
        }
        return listA0;
    }

    public static final List c(bb.j jVar, h hVar) {
        t.e(jVar, "<this>");
        t.e(hVar, "typeTable");
        List listO0 = jVar.o0();
        if (listO0.isEmpty()) {
            listO0 = null;
        }
        if (listO0 == null) {
            List<Integer> listN0 = jVar.n0();
            t.d(listN0, "getContextReceiverTypeIdList(...)");
            listO0 = new ArrayList(u.w(listN0, 10));
            for (Integer num : listN0) {
                t.b(num);
                listO0.add(hVar.a(num.intValue()));
            }
        }
        return listO0;
    }

    public static final List d(o oVar, h hVar) {
        t.e(oVar, "<this>");
        t.e(hVar, "typeTable");
        List listY0 = oVar.y0();
        if (listY0.isEmpty()) {
            listY0 = null;
        }
        if (listY0 == null) {
            List<Integer> listX0 = oVar.x0();
            t.d(listX0, "getContextReceiverTypeIdList(...)");
            listY0 = new ArrayList(u.w(listX0, 10));
            for (Integer num : listX0) {
                t.b(num);
                listY0.add(hVar.a(num.intValue()));
            }
        }
        return listY0;
    }

    public static final r e(s sVar, h hVar) {
        t.e(sVar, "<this>");
        t.e(hVar, "typeTable");
        if (sVar.h0()) {
            r rVarX = sVar.X();
            t.d(rVarX, "getExpandedType(...)");
            return rVarX;
        }
        if (sVar.i0()) {
            return hVar.a(sVar.Y());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    public static final r f(r rVar, h hVar) {
        t.e(rVar, "<this>");
        t.e(hVar, "typeTable");
        if (rVar.o0()) {
            return rVar.b0();
        }
        if (rVar.p0()) {
            return hVar.a(rVar.c0());
        }
        return null;
    }

    public static final boolean g(bb.j jVar) {
        t.e(jVar, "<this>");
        return jVar.O0() || jVar.P0();
    }

    public static final boolean h(o oVar) {
        t.e(oVar, "<this>");
        return oVar.f1() || oVar.g1();
    }

    public static final r i(bb.c cVar, h hVar) {
        t.e(cVar, "<this>");
        t.e(hVar, "typeTable");
        if (cVar.k1()) {
            return cVar.M0();
        }
        if (cVar.l1()) {
            return hVar.a(cVar.N0());
        }
        return null;
    }

    public static final r j(bb.i iVar, h hVar) {
        t.e(iVar, "<this>");
        t.e(hVar, "typeTable");
        if (iVar.Q()) {
            return iVar.I();
        }
        if (iVar.R()) {
            return hVar.a(iVar.J());
        }
        return null;
    }

    public static final r k(r rVar, h hVar) {
        t.e(rVar, "<this>");
        t.e(hVar, "typeTable");
        if (rVar.r0()) {
            return rVar.e0();
        }
        if (rVar.s0()) {
            return hVar.a(rVar.f0());
        }
        return null;
    }

    public static final r l(bb.j jVar, h hVar) {
        t.e(jVar, "<this>");
        t.e(hVar, "typeTable");
        if (jVar.O0()) {
            return jVar.y0();
        }
        if (jVar.P0()) {
            return hVar.a(jVar.z0());
        }
        return null;
    }

    public static final r m(o oVar, h hVar) {
        t.e(oVar, "<this>");
        t.e(hVar, "typeTable");
        if (oVar.f1()) {
            return oVar.O0();
        }
        if (oVar.g1()) {
            return hVar.a(oVar.P0());
        }
        return null;
    }

    public static final r n(bb.j jVar, h hVar) {
        t.e(jVar, "<this>");
        t.e(hVar, "typeTable");
        if (jVar.Q0()) {
            r rVarA0 = jVar.A0();
            t.d(rVarA0, "getReturnType(...)");
            return rVarA0;
        }
        if (jVar.R0()) {
            return hVar.a(jVar.B0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final r o(o oVar, h hVar) {
        t.e(oVar, "<this>");
        t.e(hVar, "typeTable");
        if (oVar.h1()) {
            r rVarQ0 = oVar.Q0();
            t.d(rVarQ0, "getReturnType(...)");
            return rVarQ0;
        }
        if (oVar.i1()) {
            return hVar.a(oVar.R0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    public static final List p(bb.c cVar, h hVar) {
        t.e(cVar, "<this>");
        t.e(hVar, "typeTable");
        List listW0 = cVar.W0();
        if (listW0.isEmpty()) {
            listW0 = null;
        }
        if (listW0 == null) {
            List<Integer> listV0 = cVar.V0();
            t.d(listV0, "getSupertypeIdList(...)");
            listW0 = new ArrayList(u.w(listV0, 10));
            for (Integer num : listV0) {
                t.b(num);
                listW0.add(hVar.a(num.intValue()));
            }
        }
        return listW0;
    }

    public static final r q(r.b bVar, h hVar) {
        t.e(bVar, "<this>");
        t.e(hVar, "typeTable");
        if (bVar.B()) {
            return bVar.y();
        }
        if (bVar.C()) {
            return hVar.a(bVar.z());
        }
        return null;
    }

    public static final r r(v vVar, h hVar) {
        t.e(vVar, "<this>");
        t.e(hVar, "typeTable");
        if (vVar.a0()) {
            r rVarT = vVar.T();
            t.d(rVarT, "getType(...)");
            return rVarT;
        }
        if (vVar.b0()) {
            return hVar.a(vVar.U());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    public static final r s(s sVar, h hVar) {
        t.e(sVar, "<this>");
        t.e(hVar, "typeTable");
        if (sVar.l0()) {
            r rVarE0 = sVar.e0();
            t.d(rVarE0, "getUnderlyingType(...)");
            return rVarE0;
        }
        if (sVar.m0()) {
            return hVar.a(sVar.f0());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    public static final List t(bb.t tVar, h hVar) {
        t.e(tVar, "<this>");
        t.e(hVar, "typeTable");
        List listS = tVar.S();
        if (listS.isEmpty()) {
            listS = null;
        }
        if (listS == null) {
            List<Integer> listR = tVar.R();
            t.d(listR, "getUpperBoundIdList(...)");
            listS = new ArrayList(u.w(listR, 10));
            for (Integer num : listR) {
                t.b(num);
                listS.add(hVar.a(num.intValue()));
            }
        }
        return listS;
    }

    public static final r u(v vVar, h hVar) {
        t.e(vVar, "<this>");
        t.e(hVar, "typeTable");
        if (vVar.c0()) {
            return vVar.V();
        }
        if (vVar.d0()) {
            return hVar.a(vVar.W());
        }
        return null;
    }
}
