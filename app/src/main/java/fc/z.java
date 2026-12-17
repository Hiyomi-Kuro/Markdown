package fc;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f10607a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f10608b = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(z zVar, String str) {
        m9.t.e(str, "it");
        return zVar.f10608b.getAndIncrement();
    }

    public final Map b() {
        return this.f10607a;
    }

    public abstract int c(ConcurrentHashMap concurrentHashMap, String str, l9.l lVar);

    public final n d(t9.c cVar) {
        m9.t.e(cVar, "kClass");
        return new n(f(cVar));
    }

    public final int e(String str) {
        m9.t.e(str, "keyQualifiedName");
        return c(this.f10607a, str, new y(this));
    }

    public final int f(t9.c cVar) {
        m9.t.e(cVar, "kClass");
        String strB = cVar.b();
        m9.t.b(strB);
        return e(strB);
    }

    protected final Collection h() {
        Collection collectionValues = this.f10607a.values();
        m9.t.d(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
