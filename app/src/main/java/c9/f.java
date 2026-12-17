package c9;

import c.j0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface f extends i.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f7118d = b.f7119p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static i.b a(f fVar, i.c cVar) {
            t.e(cVar, "key");
            if (!(cVar instanceof c9.b)) {
                if (f.f7118d != cVar) {
                    return null;
                }
                t.c(fVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return fVar;
            }
            c9.b bVar = (c9.b) cVar;
            if (bVar.a(fVar.getKey())) {
                i.b bVarB = bVar.b(fVar);
                if (j0.a(bVarB)) {
                    return bVarB;
                }
            }
            return null;
        }

        public static i b(f fVar, i.c cVar) {
            t.e(cVar, "key");
            if (!(cVar instanceof c9.b)) {
                return f.f7118d == cVar ? j.f7120p : fVar;
            }
            c9.b bVar = (c9.b) cVar;
            return (!bVar.a(fVar.getKey()) || bVar.b(fVar) == null) ? fVar : j.f7120p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements i.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final /* synthetic */ b f7119p = new b();

        private b() {
        }
    }

    e F(e eVar);

    void Z(e eVar);
}
