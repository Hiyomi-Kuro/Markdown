package tc;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import oc.b2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f19612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b2 f19613b;

    static {
        u uVar = new u();
        f19612a = uVar;
        g0.f("kotlinx.coroutines.fast.service.loader", true);
        f19613b = uVar.a();
    }

    private u() {
    }

    private final b2 a() {
        Object next;
        b2 b2VarE;
        try {
            List listO = kc.k.O(kc.k.g(ServiceLoader.load(t.class, t.class.getClassLoader()).iterator()));
            Iterator it = listO.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((t) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((t) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            t tVar = (t) next;
            if (tVar != null && (b2VarE = v.e(tVar, listO)) != null) {
                return b2VarE;
            }
            v.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            v.b(th, null, 2, null);
            return null;
        }
    }
}
