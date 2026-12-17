package c9;

import l9.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface i {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static i b(i iVar, i iVar2) {
            t.e(iVar2, "context");
            return iVar2 == j.f7120p ? iVar : (i) iVar2.U(iVar, new p() { // from class: c9.h
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return i.a.c((i) obj, (i.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static i c(i iVar, b bVar) {
            t.e(iVar, "acc");
            t.e(bVar, "element");
            i iVarR = iVar.R(bVar.getKey());
            j jVar = j.f7120p;
            if (iVarR == jVar) {
                return bVar;
            }
            f.b bVar2 = f.f7118d;
            f fVar = (f) iVarR.c(bVar2);
            if (fVar == null) {
                return new d(iVarR, bVar);
            }
            i iVarR2 = iVarR.R(bVar2);
            return iVarR2 == jVar ? new d(bVar, fVar) : new d(new d(iVarR2, bVar), fVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b extends i {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public static Object a(b bVar, Object obj, p pVar) {
                t.e(pVar, "operation");
                return pVar.u(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                t.e(cVar, "key");
                if (!t.a(bVar.getKey(), cVar)) {
                    return null;
                }
                t.c(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static i c(b bVar, c cVar) {
                t.e(cVar, "key");
                return t.a(bVar.getKey(), cVar) ? j.f7120p : bVar;
            }

            public static i d(b bVar, i iVar) {
                t.e(iVar, "context");
                return i.a.b(bVar, iVar);
            }
        }

        @Override // c9.i
        b c(c cVar);

        c getKey();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface c {
    }

    i R(c cVar);

    Object U(Object obj, p pVar);

    b c(c cVar);

    i y(i iVar);
}
