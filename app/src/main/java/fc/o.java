package fc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f10555p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f10556q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o f10558q;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f10557p = true;

        a(o oVar) {
            this.f10558q = oVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10557p;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f10557p) {
                throw new NoSuchElementException();
            }
            this.f10557p = false;
            return this.f10558q.m();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Object obj, int i10) {
        super(null);
        m9.t.e(obj, "value");
        this.f10555p = obj;
        this.f10556q = i10;
    }

    @Override // fc.c
    public int e() {
        return 1;
    }

    @Override // fc.c
    public Object get(int i10) {
        if (i10 == this.f10556q) {
            return this.f10555p;
        }
        return null;
    }

    @Override // fc.c
    public void h(int i10, Object obj) {
        m9.t.e(obj, "value");
        throw new IllegalStateException();
    }

    @Override // fc.c, java.lang.Iterable
    public Iterator iterator() {
        return new a(this);
    }

    public final int j() {
        return this.f10556q;
    }

    public final Object m() {
        return this.f10555p;
    }
}
