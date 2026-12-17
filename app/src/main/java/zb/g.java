package zb;

import ca.h0;
import java.util.Collection;
import yb.r0;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends yb.r {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24641a = new a();

        private a() {
        }

        @Override // zb.g
        public ca.e b(gb.b bVar) {
            m9.t.e(bVar, "classId");
            return null;
        }

        @Override // zb.g
        public rb.k c(ca.e eVar, l9.a aVar) {
            m9.t.e(eVar, "classDescriptor");
            m9.t.e(aVar, "compute");
            return (rb.k) aVar.b();
        }

        @Override // zb.g
        public boolean d(h0 h0Var) {
            m9.t.e(h0Var, "moduleDescriptor");
            return false;
        }

        @Override // zb.g
        public boolean e(u1 u1Var) {
            m9.t.e(u1Var, "typeConstructor");
            return false;
        }

        @Override // zb.g
        public Collection g(ca.e eVar) {
            m9.t.e(eVar, "classDescriptor");
            Collection collectionC = eVar.o().c();
            m9.t.d(collectionC, "getSupertypes(...)");
            return collectionC;
        }

        @Override // yb.r
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public r0 a(cc.i iVar) {
            m9.t.e(iVar, "type");
            return (r0) iVar;
        }

        @Override // zb.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public ca.e f(ca.m mVar) {
            m9.t.e(mVar, "descriptor");
            return null;
        }
    }

    public abstract ca.e b(gb.b bVar);

    public abstract rb.k c(ca.e eVar, l9.a aVar);

    public abstract boolean d(h0 h0Var);

    public abstract boolean e(u1 u1Var);

    public abstract ca.h f(ca.m mVar);

    public abstract Collection g(ca.e eVar);

    /* JADX INFO: renamed from: h */
    public abstract r0 a(cc.i iVar);
}
