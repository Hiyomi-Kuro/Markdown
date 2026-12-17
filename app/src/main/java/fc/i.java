package fc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i f10546p = new i();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {
        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private i() {
        super(null);
    }

    @Override // fc.c
    public int e() {
        return 0;
    }

    @Override // fc.c, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // fc.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Void get(int i10) {
        return null;
    }


    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void h(int i10, Void r10) {
        m9.t.e(r10, "value");
        throw new IllegalStateException();
    }

    public void h(int i10, Object value) {
        h(i10, (Void) value);
    }
}
