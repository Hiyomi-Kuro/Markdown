package w9;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class j extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f22246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f22247b;

    public j(l9.l lVar) {
        m9.t.e(lVar, "compute");
        this.f22246a = lVar;
        this.f22247b = new ConcurrentHashMap();
    }

    @Override // w9.b
    public Object a(Class cls) {
        m9.t.e(cls, "key");
        ConcurrentHashMap concurrentHashMap = this.f22247b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object objM = this.f22246a.m(cls);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objM);
        return objPutIfAbsent == null ? objM : objPutIfAbsent;
    }
}
