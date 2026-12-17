package x9;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m9.t;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f23130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f23131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC0394a f23132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f23133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f23134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f23135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f23136g;

    /* JADX INFO: renamed from: x9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum EnumC0394a {
        CALL_BY_NAME,
        POSITIONAL_CALL;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f23140s = f9.b.a(EnumC0394a.values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        JAVA,
        KOTLIN;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f23144s = f9.b.a(b.values());
    }

    public a(Class cls, List list, EnumC0394a enumC0394a, b bVar, List list2) {
        t.e(cls, "jClass");
        t.e(list, "parameterNames");
        t.e(enumC0394a, "callMode");
        t.e(bVar, "origin");
        t.e(list2, "methods");
        this.f23130a = cls;
        this.f23131b = list;
        this.f23132c = enumC0394a;
        this.f23133d = list2;
        ArrayList arrayList = new ArrayList(u.w(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.f23134e = arrayList;
        List list3 = this.f23133d;
        ArrayList arrayList2 = new ArrayList(u.w(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            t.b(returnType);
            Class<?> clsK = ia.f.k(returnType);
            if (clsK != null) {
                returnType = clsK;
            }
            arrayList2.add(returnType);
        }
        this.f23135f = arrayList2;
        List list4 = this.f23133d;
        ArrayList arrayList3 = new ArrayList(u.w(list4, 10));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Method) it3.next()).getDefaultValue());
        }
        this.f23136g = arrayList3;
        if (this.f23132c == EnumC0394a.POSITIONAL_CALL && bVar == b.JAVA && !u.r0(this.f23131b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // x9.h
    public List a() {
        return this.f23134e;
    }

    @Override // x9.h
    public /* bridge */ /* synthetic */ Member b() {
        return (Member) (Object) i();
    }

    @Override // x9.h
    public Object c(Object[] objArr) {
        t.e(objArr, "args");
        e(objArr);
        ArrayList arrayList = new ArrayList(objArr.length);
        int length = objArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            int i12 = i11 + 1;
            Object objQ = (obj == null && this.f23132c == EnumC0394a.CALL_BY_NAME) ? this.f23136g.get(i11) : f.q(obj, (Class) this.f23135f.get(i11));
            if (objQ == null) {
                f.p(i11, (String) this.f23131b.get(i11), (Class) this.f23135f.get(i11));
                throw new y8.k();
            }
            arrayList.add(objQ);
            i10++;
            i11 = i12;
        }
        return f.g(this.f23130a, p0.r(u.R0(this.f23131b, arrayList)), this.f23133d);
    }

    @Override // x9.h
    public /* bridge */ boolean d() {
        return h();
    }

    public /* bridge */ void e(Object[] objArr) {
        f(objArr);
    }

    public void f(Object[] objArr) {
        t.e(objArr, "args");
        if (j.a(this) == objArr.length) {
            return;
        }
        throw new IllegalArgumentException("Callable expects " + j.a(this) + " arguments, but " + objArr.length + " were provided.");
    }

    @Override // x9.h
    public Type g() {
        return this.f23130a;
    }

    public boolean h() {
        return false;
    }

    public Void i() {
        return null;
    }

    private static List __r808DeclaredMethods(Class cls, List names) {
        ArrayList methods = new ArrayList(u.w(names, 10));
        Iterator iterator = names.iterator();
        while (iterator.hasNext()) {
            try {
                methods.add(cls.getDeclaredMethod((String) iterator.next(), (Class[]) null));
            } catch (NoSuchMethodException exception) {
                return x9.a.<RuntimeException, List>__r808SneakyThrow(exception);
            }
        }
        return methods;
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable, T> T __r808SneakyThrow(Throwable exception) throws E {
        throw (E) exception;
    }

    public /* synthetic */ a(Class cls, List list, EnumC0394a enumC0394a, b bVar, List list2, int i10, m9.k kVar) {
        this(cls, list, enumC0394a, bVar,
                (i10 & 16) != 0 ? __r808DeclaredMethods(cls, list) : list2);
    }
}
