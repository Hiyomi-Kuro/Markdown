package w1;

import java.util.Iterator;
import java.util.List;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p implements Iterable, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f22003p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f22004q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f22005r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f22006s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f22007t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f22008u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float f22009v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float f22010w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List f22011x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f22012y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Iterator f22013p;

        a(n nVar) {
            this.f22013p = nVar.f22012y.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p next() {
            return (p) this.f22013p.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f22013p.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public n(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2) {
        super(null);
        this.f22003p = str;
        this.f22004q = f10;
        this.f22005r = f11;
        this.f22006s = f12;
        this.f22007t = f13;
        this.f22008u = f14;
        this.f22009v = f15;
        this.f22010w = f16;
        this.f22011x = list;
        this.f22012y = list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof n)) {
            n nVar = (n) obj;
            return t.a(this.f22003p, nVar.f22003p) && this.f22004q == nVar.f22004q && this.f22005r == nVar.f22005r && this.f22006s == nVar.f22006s && this.f22007t == nVar.f22007t && this.f22008u == nVar.f22008u && this.f22009v == nVar.f22009v && this.f22010w == nVar.f22010w && t.a(this.f22011x, nVar.f22011x) && t.a(this.f22012y, nVar.f22012y);
        }
        return false;
    }

    public final p h(int i10) {
        return (p) this.f22012y.get(i10);
    }

    public int hashCode() {
        return (((((((((((((((((this.f22003p.hashCode() * 31) + Float.floatToIntBits(this.f22004q)) * 31) + Float.floatToIntBits(this.f22005r)) * 31) + Float.floatToIntBits(this.f22006s)) * 31) + Float.floatToIntBits(this.f22007t)) * 31) + Float.floatToIntBits(this.f22008u)) * 31) + Float.floatToIntBits(this.f22009v)) * 31) + Float.floatToIntBits(this.f22010w)) * 31) + this.f22011x.hashCode()) * 31) + this.f22012y.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new a(this);
    }

    public final List j() {
        return this.f22011x;
    }

    public final String m() {
        return this.f22003p;
    }

    public final float p() {
        return this.f22005r;
    }

    public final float r() {
        return this.f22006s;
    }

    public final float s() {
        return this.f22004q;
    }

    public final float t() {
        return this.f22007t;
    }

    public final float u() {
        return this.f22008u;
    }

    public final int v() {
        return this.f22012y.size();
    }

    public final float w() {
        return this.f22009v;
    }

    public final float x() {
        return this.f22010w;
    }
}
