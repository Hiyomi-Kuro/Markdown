package da;

import java.util.Iterator;
import java.util.List;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface h extends Iterable, n9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f9348e = a.f9349a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f9349a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final h f9350b = new C0153a();

        /* JADX INFO: renamed from: da.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0153a implements h {
            C0153a() {
            }

            @Override // da.h
            public /* bridge */ /* synthetic */ c b(gb.c cVar) {
                return (c) (Object) e(cVar);
            }

            public Void e(gb.c cVar) {
                t.e(cVar, "fqName");
                return null;
            }

            @Override // da.h
            public /* bridge */ boolean i(gb.c cVar) {
                return b.b(this, cVar);
            }

            @Override // da.h
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return u.l().iterator();
            }

            public String toString() {
                return "EMPTY";
            }
        }

        private a() {
        }

        public final h a(List list) {
            t.e(list, "annotations");
            return list.isEmpty() ? f9350b : new i(list);
        }

        public final h b() {
            return f9350b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public static c a(h hVar, gb.c cVar) {
            Object next;
            t.e(cVar, "fqName");
            Iterator it = hVar.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (t.a(((c) next).e(), cVar)) {
                    return (c) next;
                }
            }
            next = null;
            return (c) next;
        }

        public static boolean b(h hVar, gb.c cVar) {
            t.e(cVar, "fqName");
            return hVar.b(cVar) != null;
        }
    }

    c b(gb.c cVar);

    boolean i(gb.c cVar);

    boolean isEmpty();
}
