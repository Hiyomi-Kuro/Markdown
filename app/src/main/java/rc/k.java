package rc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l9.l f17458a = b.f17461q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l9.p f17459b = a.f17460q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f17460q = new a();

        a() {
            super(2);
        }

        @Override // l9.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean u(Object obj, Object obj2) {
            return Boolean.valueOf(m9.t.a(obj, obj2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f17461q = new b();

        b() {
            super(1);
        }

        @Override // l9.l
        public final Object m(Object obj) {
            return obj;
        }
    }

    public static final d a(d dVar) {
        return dVar instanceof e0 ? dVar : b(dVar, f17458a, f17459b);
    }

    private static final d b(d dVar, l9.l lVar, l9.p pVar) {
        if (dVar instanceof c) {
            c cVar = (c) dVar;
            if (cVar.f17413q == lVar && cVar.f17414r == pVar) {
                return dVar;
            }
        }
        return new c(dVar, lVar, pVar);
    }
}
