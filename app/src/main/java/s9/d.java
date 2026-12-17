package s9;

import m9.k;
import z8.o0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d implements Iterable, n9.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f18295s = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f18296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f18297q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f18298r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final d a(int i10, int i11, int i12) {
            return new d(i10, i11, i12);
        }

        private a() {
        }
    }

    public d(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f18296p = i10;
        this.f18297q = g9.c.b(i10, i11, i12);
        this.f18298r = i12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f18296p == dVar.f18296p && this.f18297q == dVar.f18297q && this.f18298r == dVar.f18298r;
    }

    public final int h() {
        return this.f18296p;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f18296p * 31) + this.f18297q) * 31) + this.f18298r;
    }

    public boolean isEmpty() {
        if (this.f18298r > 0) {
            return this.f18296p > this.f18297q;
        }
        return this.f18296p < this.f18297q;
    }

    public final int j() {
        return this.f18297q;
    }

    public final int m() {
        return this.f18298r;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public o0 iterator() {
        return new e(this.f18296p, this.f18297q, this.f18298r);
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f18298r > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f18296p);
            sb2.append("..");
            sb2.append(this.f18297q);
            sb2.append(" step ");
            i10 = this.f18298r;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f18296p);
            sb2.append(" downTo ");
            sb2.append(this.f18297q);
            sb2.append(" step ");
            i10 = -this.f18298r;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
