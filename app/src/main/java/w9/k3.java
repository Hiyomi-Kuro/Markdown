package w9;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap f22255a = new ConcurrentHashMap();

    public static final ha.k a(Class cls) {
        m9.t.e(cls, "<this>");
        ClassLoader classLoaderJ = ia.f.j(cls);
        z3 z3Var = new z3(classLoaderJ);
        ConcurrentMap concurrentMap = f22255a;
        WeakReference weakReference = (WeakReference) concurrentMap.get(z3Var);
        if (weakReference != null) {
            ha.k kVar = (ha.k) weakReference.get();
            if (kVar != null) {
                return kVar;
            }
            concurrentMap.remove(z3Var, weakReference);
        }
        ha.k kVarA = ha.k.f11658c.a(classLoaderJ);
        while (true) {
            try {
                ConcurrentMap concurrentMap2 = f22255a;
                WeakReference weakReference2 = (WeakReference) concurrentMap2.putIfAbsent(z3Var, new WeakReference(kVarA));
                if (weakReference2 == null) {
                    z3Var.a(null);
                    return kVarA;
                }
                ha.k kVar2 = (ha.k) weakReference2.get();
                if (kVar2 != null) {
                    z3Var.a(null);
                    return kVar2;
                }
                concurrentMap2.remove(z3Var, weakReference2);
            } catch (Throwable th) {
                z3Var.a(null);
                throw th;
            }
        }
    }
}
