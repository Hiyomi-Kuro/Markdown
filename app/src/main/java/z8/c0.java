package z8;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends b0 {
    public static final int K(List list, int index) { return P(list, index); }

    public static final int L(List list, int index) { return Q(list, index); }

    public static final int M(List list, int index) { return R(list, index); }

    public static List N(List list) {
        m9.t.e(list, "<this>");
        return new w0(list);
    }

    public static List O(List list) {
        m9.t.e(list, "<this>");
        return new v0(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int P(List list, int i10) {
        if (i10 >= 0 && i10 <= w.n(list)) {
            return w.n(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new s9.f(0, w.n(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(List list, int i10) {
        return w.n(list) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int R(List list, int i10) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new s9.f(0, list.size()) + "].");
    }
}
