package lc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class h implements Iterator, n9.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f14191u = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final CharSequence f14192p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14193q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14194r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f14195s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f14196t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public h(CharSequence charSequence) {
        m9.t.e(charSequence, "string");
        this.f14192p = charSequence;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f14193q = 0;
        int i10 = this.f14195s;
        int i11 = this.f14194r;
        this.f14194r = this.f14196t + i10;
        return this.f14192p.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f14193q;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f14196t < 0) {
            this.f14193q = 2;
            return false;
        }
        int length = this.f14192p.length();
        int length2 = this.f14192p.length();
        for (int i13 = this.f14194r; i13 < length2; i13++) {
            char cCharAt = this.f14192p.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f14192p.length() && this.f14192p.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f14193q = 1;
                this.f14196t = i10;
                this.f14195s = length;
                return true;
            }
        }
        i10 = -1;
        this.f14193q = 1;
        this.f14196t = i10;
        this.f14195s = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
