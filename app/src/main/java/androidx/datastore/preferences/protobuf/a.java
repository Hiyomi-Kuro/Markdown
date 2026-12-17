package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements k0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class AbstractC0058a implements k0.a {
        protected static void f(Iterable iterable, List list) {
            u.a(iterable);
            if (!(iterable instanceof y)) {
                if (iterable instanceof t0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    g(iterable, list);
                    return;
                }
            }
            List listA = ((y) iterable).a();
            androidx.appcompat.app.g0.a(list);
            list.size();
            Iterator it = listA.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (next == null) {
                    new StringBuilder().append("Element at index ");
                    throw null;
                }
                if (next instanceof f) {
                    throw null;
                }
                if (next instanceof byte[]) {
                    f.m((byte[]) next);
                    throw null;
                }
                throw null;
            }
        }

        private static void g(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        protected static f1 i(k0 k0Var) {
            return new f1(k0Var);
        }
    }

    protected static void f(Iterable iterable, List list) {
        AbstractC0058a.f(iterable, list);
    }

    abstract int g(z0 z0Var);

    f1 h() {
        return new f1(this);
    }

    public void i(OutputStream outputStream) throws java.io.IOException {
        i iVarY = i.Y(outputStream, i.C(b()));
        d(iVarY);
        iVarY.V();
    }
}
