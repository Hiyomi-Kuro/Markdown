package bd;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class c {
    static {
        d.a aVar = d.f6825a;
    }

    public static int a(d dVar, ad.f fVar) {
        t.e(fVar, "descriptor");
        return -1;
    }

    public static boolean b(d dVar) {
        return false;
    }

    public static /* synthetic */ Object c(d dVar, ad.f fVar, int i10, yc.a aVar, Object obj, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
        }
        if ((i11 & 8) != 0) {
            obj = null;
        }
        return dVar.k(fVar, i10, aVar, obj);
    }
}
