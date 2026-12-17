package p;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(b bVar, int i10) {
        m9.t.e(bVar, "<this>");
        bVar.t(new int[i10]);
        bVar.s(new Object[i10]);
    }

    public static final int b(b bVar, int i10) {
        m9.t.e(bVar, "<this>");
        try {
            return __nativeprobe.QArrayBridge.indexOfHash(bVar.j(), bVar.p(), i10);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(b bVar, Object obj, int i10) {
        m9.t.e(bVar, "<this>");
        int iP = bVar.p();
        if (iP == 0) {
            return -1;
        }
        int iB = b(bVar, i10);
        if (iB < 0 || m9.t.a(obj, bVar.h()[iB])) {
            return iB;
        }
        int i11 = iB + 1;
        while (i11 < iP && bVar.j()[i11] == i10) {
            if (m9.t.a(obj, bVar.h()[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iB - 1; i12 >= 0 && bVar.j()[i12] == i10; i12--) {
            if (m9.t.a(obj, bVar.h()[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    public static final int d(b bVar) {
        m9.t.e(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
