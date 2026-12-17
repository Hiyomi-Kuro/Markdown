package ha;

import java.io.InputStream;
import m9.t;
import z9.o;
import za.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f11654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final vb.d f11655b;

    public g(ClassLoader classLoader) {
        t.e(classLoader, "classLoader");
        this.f11654a = classLoader;
        this.f11655b = new vb.d();
    }

    private final v.a d(String str) {
        f fVarA;
        Class clsA = e.a(this.f11654a, str);
        if (clsA == null || (fVarA = f.f11651c.a(clsA)) == null) {
            return null;
        }
        return new v.a.C0423a(fVarA, null, 2, null);
    }

    @Override // za.v
    public v.a a(gb.b bVar, db.c cVar) {
        t.e(bVar, "classId");
        t.e(cVar, "metadataVersion");
        return d(h.b(bVar));
    }

    @Override // ub.a0
    public InputStream b(gb.c cVar) {
        t.e(cVar, "packageFqName");
        if (cVar.h(o.A)) {
            try {
                return this.f11655b.a(vb.a.f20895r.r(cVar));
            } catch (java.io.IOException failure) {
                throw g.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }
        return null;
    }

    @Override // za.v
    public v.a c(xa.g gVar, db.c cVar) {
        String strA;
        t.e(gVar, "javaClass");
        t.e(cVar, "metadataVersion");
        gb.c cVarE = gVar.e();
        if (cVarE == null || (strA = cVarE.a()) == null) {
            return null;
        }
        return d(strA);
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
        throw (E) failure;
    }
}
