package x9;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class d implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f23148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f23149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y8.o f23150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y8.o f23151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f23152e;

    public d(Class cls, Map map, y8.o oVar, y8.o oVar2, List list) {
        this.f23148a = cls;
        this.f23149b = map;
        this.f23150c = oVar;
        this.f23151d = oVar2;
        this.f23152e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return f.e(this.f23148a, this.f23149b, this.f23150c, this.f23151d, this.f23152e, obj, method, objArr);
    }
}
