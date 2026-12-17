package ad;

import java.util.Iterator;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f1020p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f f1021q;

        a(f fVar) {
            this.f1021q = fVar;
            this.f1020p = fVar.q();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public f next() {
            f fVar = this.f1021q;
            int iQ = fVar.q();
            int i10 = this.f1020p;
            this.f1020p = i10 - 1;
            return fVar.t(iQ - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1020p > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements Iterable, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f f1022p;

        public b(f fVar) {
            this.f1022p = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.f1022p);
        }
    }

    public static final Iterable a(f fVar) {
        t.e(fVar, "<this>");
        return new b(fVar);
    }
}
