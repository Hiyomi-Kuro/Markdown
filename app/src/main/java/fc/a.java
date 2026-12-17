package fc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Iterable, n9.a {

    /* JADX INFO: renamed from: fc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class AbstractC0180a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10522a;

        public AbstractC0180a(int i10) {
            this.f10522a = i10;
        }

        protected final Object c(a aVar) {
            m9.t.e(aVar, "thisRef");
            return aVar.e().get(this.f10522a);
        }
    }

    protected abstract c e();

    protected abstract z h();

    public final boolean isEmpty() {
        return e().e() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return e().iterator();
    }

    protected abstract void j(String str, Object obj);

    protected final void m(t9.c cVar, Object obj) {
        m9.t.e(cVar, "tClass");
        m9.t.e(obj, "value");
        String strB = cVar.b();
        m9.t.b(strB);
        j(strB, obj);
    }
}
