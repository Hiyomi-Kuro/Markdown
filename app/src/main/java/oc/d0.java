package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d0 {
    public static final Object a(Object obj, c9.e eVar) {
        if (!(obj instanceof a0)) {
            return y8.x.b(obj);
        }
        y8.x.a aVar = y8.x.f23732q;
        return y8.x.b(y8.y.a(((a0) obj).f14941a));
    }

    public static final Object b(Object obj, l9.l lVar) {
        Throwable thE = y8.x.e(obj);
        if (thE == null) {
            return lVar != null ? new b0(obj, lVar) : obj;
        }
        return new a0(thE, false, 2, null);
    }

    public static final Object c(Object obj, m mVar) {
        Throwable thE = y8.x.e(obj);
        return thE == null ? obj : new a0(thE, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, l9.l lVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        return b(obj, lVar);
    }
}
