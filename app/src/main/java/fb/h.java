package fb;

import bb.j;
import bb.m;
import bb.o;
import bb.r;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m9.t;
import y8.v;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f10520a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ib.g f10521b;

    static {
        ib.g gVarD = ib.g.d();
        eb.a.a(gVarD);
        t.d(gVarD, "apply(...)");
        f10521b = gVarD;
    }

    private h() {
    }

    public static /* synthetic */ d.a d(h hVar, o oVar, db.d dVar, db.h hVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return hVar.c(oVar, dVar, hVar2, z10);
    }

    public static final boolean f(o oVar) {
        t.e(oVar, "proto");
        db.b.C0155b c0155bA = c.f10503a.a();
        Object objU = oVar.u(eb.a.f9711e);
        t.d(objU, "getExtension(...)");
        Boolean boolD = c0155bA.d(((Number) objU).intValue());
        t.d(boolD, "get(...)");
        return boolD.booleanValue();
    }

    private final String g(r rVar, db.d dVar) {
        if (rVar.l0()) {
            return b.b(dVar.a(rVar.W()));
        }
        return null;
    }

    public static final v h(byte[] bArr, String[] strArr) {
        t.e(bArr, "bytes");
        t.e(strArr, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        return new v(f10520a.k(byteArrayInputStream, strArr), bb.c.s1(byteArrayInputStream, f10521b));
    }

    public static final v i(String[] strArr, String[] strArr2) {
        t.e(strArr, "data");
        t.e(strArr2, "strings");
        byte[] bArrE = a.e(strArr);
        t.d(bArrE, "decodeBytes(...)");
        return h(bArrE, strArr2);
    }

    public static final v j(String[] strArr, String[] strArr2) {
        t.e(strArr, "data");
        t.e(strArr2, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.e(strArr));
        return new v(f10520a.k(byteArrayInputStream, strArr2), j.X0(byteArrayInputStream, f10521b));
    }

    private final e k(InputStream inputStream, String[] strArr) {
        eb.a.e eVarD = eb.a.e.D(inputStream, f10521b);
        t.d(eVarD, "parseDelimitedFrom(...)");
        return new e(eVarD, strArr);
    }

    public static final <T extends Throwable> v l(byte[] bArr, String[] strArr) throws T {
        t.e(bArr, "bytes");
        t.e(strArr, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        e eVar = f10520a.k(byteArrayInputStream, strArr);
        bb.m mVar;
        try {
            mVar = m.d0(byteArrayInputStream, f10521b);
        } catch (java.io.IOException failure) {
            throw (T) failure;
        }
        return new v(eVar, mVar);
    }

    public static final v m(String[] strArr, String[] strArr2) {
        t.e(strArr, "data");
        t.e(strArr2, "strings");
        byte[] bArrE = a.e(strArr);
        t.d(bArrE, "decodeBytes(...)");
        return l(bArrE, strArr2);
    }

    public final ib.g a() {
        return f10521b;
    }

    public final d.b b(bb.e eVar, db.d dVar, db.h hVar) {
        String strK0;
        t.e(eVar, "proto");
        t.e(dVar, "nameResolver");
        t.e(hVar, "typeTable");
        ib.i.f fVar = eb.a.f9707a;
        t.d(fVar, "constructorSignature");
        eb.a.c cVar = (eb.a.c) db.f.a(eVar, fVar);
        String string = (cVar == null || !cVar.z()) ? "<init>" : dVar.getString(cVar.x());
        if (cVar == null || !cVar.y()) {
            List<bb.v> listV = eVar.V();
            t.d(listV, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(u.w(listV, 10));
            for (bb.v vVar : listV) {
                h hVar2 = f10520a;
                t.b(vVar);
                String strG = hVar2.g(db.g.r(vVar, hVar), dVar);
                if (strG == null) {
                    return null;
                }
                arrayList.add(strG);
            }
            strK0 = u.k0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strK0 = dVar.getString(cVar.w());
        }
        return new d.b(string, strK0);
    }

    public final d.a c(o oVar, db.d dVar, db.h hVar, boolean z10) {
        String strG;
        t.e(oVar, "proto");
        t.e(dVar, "nameResolver");
        t.e(hVar, "typeTable");
        ib.i.f fVar = eb.a.f9710d;
        t.d(fVar, "propertySignature");
        eb.a.d dVar2 = (eb.a.d) db.f.a(oVar, fVar);
        if (dVar2 == null) {
            return null;
        }
        eb.a.b bVarA = dVar2.F() ? dVar2.A() : null;
        if (bVarA == null && z10) {
            return null;
        }
        int iM0 = (bVarA == null || !bVarA.z()) ? oVar.M0() : bVarA.x();
        if (bVarA == null || !bVarA.y()) {
            strG = g(db.g.o(oVar, hVar), dVar);
            if (strG == null) {
                return null;
            }
        } else {
            strG = dVar.getString(bVarA.w());
        }
        return new d.a(dVar.getString(iM0), strG);
    }

    public final d.b e(j jVar, db.d dVar, db.h hVar) {
        String string;
        t.e(jVar, "proto");
        t.e(dVar, "nameResolver");
        t.e(hVar, "typeTable");
        ib.i.f fVar = eb.a.f9708b;
        t.d(fVar, "methodSignature");
        eb.a.c cVar = (eb.a.c) db.f.a(jVar, fVar);
        int iW0 = (cVar == null || !cVar.z()) ? jVar.w0() : cVar.x();
        if (cVar == null || !cVar.y()) {
            List listP = u.p(db.g.l(jVar, hVar));
            List<bb.v> listI0 = jVar.I0();
            t.d(listI0, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(u.w(listI0, 10));
            for (bb.v vVar : listI0) {
                t.b(vVar);
                arrayList.add(db.g.r(vVar, hVar));
            }
            List listU0 = u.u0(listP, arrayList);
            ArrayList arrayList2 = new ArrayList(u.w(listU0, 10));
            Iterator it = listU0.iterator();
            while (it.hasNext()) {
                String strG = f10520a.g((r) it.next(), dVar);
                if (strG == null) {
                    return null;
                }
                arrayList2.add(strG);
            }
            String strG2 = g(db.g.n(jVar, hVar), dVar);
            if (strG2 == null) {
                return null;
            }
            string = u.k0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strG2;
        } else {
            string = dVar.getString(cVar.w());
        }
        return new d.b(dVar.getString(iW0), string);
    }
}
