package androidx.glance.appwidget.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class AbstractC0071a implements j0.a {
        protected static void f(Iterable iterable, List list) {
            u.a(iterable);
            if (!(iterable instanceof x)) {
                if (iterable instanceof s0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    g(iterable, list);
                    return;
                }
            }
            List listA = ((x) iterable).a();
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

        protected static d1 i(j0 j0Var) {
            return new d1(j0Var);
        }
    }

    protected static void f(Iterable iterable, List list) {
        AbstractC0071a.f(iterable, list);
    }

    abstract int g(y0 y0Var);

    d1 h() {
        return new d1(this);
    }

    public void i(OutputStream outputStream) {
        i iVarV = i.V(outputStream, i.z(b()));
        d(iVarV);
        iVarV.S();
    }
}
