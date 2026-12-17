package x9;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f23169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f23170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f23171c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends k implements g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f23172d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Method method, Object obj) {
            super(method, u.l(), null);
            t.e(method, "unboxMethod");
            this.f23172d = obj;
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            f(objArr);
            return e(this.f23172d, objArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends k {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method method) {
            super(method, u.e(method.getDeclaringClass()), null);
            t.e(method, "unboxMethod");
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            f(objArr);
            Object obj = objArr[0];
            i.d dVar = i.f23154e;
            return e(obj, objArr.length <= 1 ? new Object[0] : z8.n.p(objArr, 1, objArr.length));
        }
    }

    public /* synthetic */ k(Method method, List list, m9.k kVar) {
        this(method, list);
    }

    @Override // x9.h
    public final List a() {
        return this.f23170b;
    }

    @Override // x9.h
    public /* bridge */ boolean d() {
        return i();
    }

    @SuppressWarnings("unchecked")
    protected final <T extends Throwable> Object e(Object obj, Object[] objArr) throws T {
        t.e(objArr, "args");
        try {
            return this.f23169a.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (ReflectiveOperationException failure) {
            throw (T) failure;
        }
    }

    public /* bridge */ void f(Object[] objArr) {
        h(objArr);
    }

    @Override // x9.h
    public final Type g() {
        return this.f23171c;
    }

    public void h(Object[] objArr) {
        t.e(objArr, "args");
        if (j.a(this) == objArr.length) {
            return;
        }
        throw new IllegalArgumentException("Callable expects " + j.a(this) + " arguments, but " + objArr.length + " were provided.");
    }

    public boolean i() {
        return false;
    }

    @Override // x9.h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final Method b() {
        return null;
    }

    private k(Method method, List list) {
        this.f23169a = method;
        this.f23170b = list;
        Class<?> returnType = method.getReturnType();
        t.d(returnType, "getReturnType(...)");
        this.f23171c = returnType;
    }
}
