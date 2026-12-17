package ba;

import ca.h0;
import ca.m0;
import java.io.InputStream;
import ub.b0;
import ub.z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends ub.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f6370f = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(xb.n nVar, za.v vVar, h0 h0Var, m0 m0Var, ea.a aVar, ea.c cVar, ub.o oVar, zb.p pVar, qb.a aVar2) {
        super(nVar, vVar, h0Var);
        m9.t.e(nVar, "storageManager");
        m9.t.e(vVar, "finder");
        m9.t.e(h0Var, "moduleDescriptor");
        m9.t.e(m0Var, "notFoundClasses");
        m9.t.e(aVar, "additionalClassPartsProvider");
        m9.t.e(cVar, "platformDependentDeclarationFilter");
        m9.t.e(oVar, "deserializationConfiguration");
        m9.t.e(pVar, "kotlinTypeChecker");
        m9.t.e(aVar2, "samConversionResolver");
        ub.q qVar = new ub.q(this);
        vb.a aVar3 = vb.a.f20895r;
        ub.f fVar = new ub.f(h0Var, m0Var, aVar3);
        b0.a aVar4 = b0.a.f20424a;
        ub.w wVar = ub.w.f20561a;
        m9.t.d(wVar, "DO_NOTHING");
        k(new ub.n(nVar, h0Var, oVar, qVar, fVar, this, aVar4, wVar, ka.c.a.f13373a, ub.x.a.f20563a, z8.u.o(new aa.a(nVar, h0Var), new g(nVar, h0Var, null, 4, null)), m0Var, ub.m.f20485a.a(), aVar, cVar, aVar3.e(), pVar, aVar2, null, z.f20578a, 262144, null));
    }

    private static <T extends Throwable> RuntimeException rethrowParserIOException(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // ub.c
    protected ub.r e(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        InputStream inputStreamB = h().b(cVar);
        if (inputStreamB != null) {
            try {
                return vb.c.D.a(cVar, j(), i(), inputStreamB, false);
            } catch (java.io.IOException exception) {
                throw rethrowParserIOException(exception);
            }
        }
        return null;
    }
}
