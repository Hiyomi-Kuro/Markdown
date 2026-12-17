package b1;

import java.util.NoSuchElementException;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6025r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object[] f6026s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6027t;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public m(Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f6025r = i12;
        Object[] objArr2 = new Object[i12];
        this.f6026s = objArr2;
        boolean z10 = i10 == i11;
        this.f6027t = z10;
        objArr2[0] = objArr;
        m(i10 - (z10 ? 1 : 0), 1);
    }

    private final Object k() {
        int iE = e() & 31;
        Object obj = this.f6026s[this.f6025r - 1];
        t.c(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[iE];
    }

    private final void m(int i10, int i11) {
        int i12 = (this.f6025r - i11) * 5;
        while (i11 < this.f6025r) {
            Object[] objArr = this.f6026s;
            Object obj = objArr[i11 - 1];
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[n.a(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    private final void n(int i10) {
        int i11 = 0;
        while (n.a(e(), i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            m(e(), ((this.f6025r - 1) - (i11 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objK = k();
        h(e() + 1);
        if (e() == f()) {
            this.f6027t = true;
            return objK;
        }
        n(0);
        return objK;
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void o(Object[] objArr, int i10, int i11, int i12) {
        h(i10);
        j(i11);
        this.f6025r = i12;
        if (this.f6026s.length < i12) {
            this.f6026s = new Object[i12];
        }
        this.f6026s[0] = objArr;
        boolean z10 = i10 == i11;
        this.f6027t = z10;
        m(i10 - (z10 ? 1 : 0), 1);
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        h(e() - 1);
        if (this.f6027t) {
            this.f6027t = false;
            return k();
        }
        n(31);
        return k();
    }
}
