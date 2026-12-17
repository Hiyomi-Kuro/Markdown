package rb;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface n {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static /* synthetic */ Collection a(n nVar, d dVar, l9.l lVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i10 & 1) != 0) {
                dVar = d.f17353o;
            }
            if ((i10 & 2) != 0) {
                lVar = k.f17379a.c();
            }
            return nVar.f(dVar, lVar);
        }
    }

    ca.h e(gb.f fVar, ka.b bVar);

    Collection f(d dVar, l9.l lVar);
}
