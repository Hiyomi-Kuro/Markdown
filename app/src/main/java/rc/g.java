package rc;

import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class g {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object f17447p;

        public a(Object obj) {
            this.f17447p = obj;
        }

        @Override // rc.d
        public Object a(e eVar, c9.e eVar2) {
            Object objC = eVar.c(this.f17447p, eVar2);
            return objC == d9.b.f() ? objC : n0.f23721a;
        }
    }

    public static final d a(l9.p pVar) {
        return new b(pVar, null, 0, null, 14, null);
    }

    public static final d b(l9.p pVar) {
        return new t(pVar);
    }

    public static final d c(Object obj) {
        return new a(obj);
    }
}
