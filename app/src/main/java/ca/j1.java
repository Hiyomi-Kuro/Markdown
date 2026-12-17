package ca;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface j1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7166a = new a();

        private a() {
        }

        @Override // ca.j1
        public Collection a(yb.u1 u1Var, Collection collection, l9.l lVar, l9.l lVar2) {
            m9.t.e(u1Var, "currentTypeConstructor");
            m9.t.e(collection, "superTypes");
            m9.t.e(lVar, "neighbors");
            m9.t.e(lVar2, "reportLoop");
            return collection;
        }
    }

    Collection a(yb.u1 u1Var, Collection collection, l9.l lVar, l9.l lVar2);
}
