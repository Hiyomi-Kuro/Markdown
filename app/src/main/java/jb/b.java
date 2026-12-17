package jb;

import ca.l1;
import ca.n0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f12923a = new a();

        private a() {
        }

        @Override // jb.b
        public String a(ca.h hVar, n nVar) {
            m9.t.e(hVar, "classifier");
            m9.t.e(nVar, "renderer");
            if (hVar instanceof l1) {
                gb.f name = ((l1) hVar).getName();
                m9.t.d(name, "getName(...)");
                return nVar.R(name, false);
            }
            gb.d dVarM = kb.i.m(hVar);
            m9.t.d(dVarM, "getFqName(...)");
            return nVar.Q(dVarM);
        }
    }

    /* JADX INFO: renamed from: jb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0240b implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0240b f12924a = new C0240b();

        private C0240b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [ca.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v1, types: [ca.j0, ca.m] */
        /* JADX WARN: Type inference failed for: r2v2, types: [ca.m] */
        @Override // jb.b
        public String a(ca.h hVar, n nVar) {
            m9.t.e(hVar, "classifier");
            m9.t.e(nVar, "renderer");
            if (hVar instanceof l1) {
                gb.f name = ((l1) hVar).getName();
                m9.t.d(name, "getName(...)");
                return nVar.R(name, false);
            }
            ArrayList arrayList = new ArrayList();
            Object current = hVar;
            do {
                arrayList.add(((ca.j0) current).getName());
                current = ((ca.m) current).b();
            } while (current instanceof ca.e);
            return j0.g(z8.u.O(arrayList));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f12925a = new c();

        private c() {
        }

        private final String b(ca.h hVar) {
            gb.f name = hVar.getName();
            m9.t.d(name, "getName(...)");
            String strC = j0.c(name);
            if (hVar instanceof l1) {
                return strC;
            }
            ca.m mVarB = hVar.b();
            m9.t.d(mVarB, "getContainingDeclaration(...)");
            String strC2 = c(mVarB);
            if (strC2 == null || m9.t.a(strC2, "")) {
                return strC;
            }
            return strC2 + '.' + strC;
        }

        private final String c(ca.m mVar) {
            if (mVar instanceof ca.e) {
                return b((ca.h) mVar);
            }
            if (mVar instanceof n0) {
                return j0.b(((n0) mVar).e().i());
            }
            return null;
        }

        @Override // jb.b
        public String a(ca.h hVar, n nVar) {
            m9.t.e(hVar, "classifier");
            m9.t.e(nVar, "renderer");
            return b(hVar);
        }
    }

    String a(ca.h hVar, n nVar);
}
