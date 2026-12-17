package ia;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends u implements xa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Annotation f11982a;

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
        throw (E) failure;
    }

    public g(Annotation annotation) {
        m9.t.e(annotation, "annotation");
        this.f11982a = annotation;
    }

    public final Annotation T() {
        return this.f11982a;
    }

    @Override // xa.a
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public q B() {
        return new q(k9.a.b(k9.a.a(this.f11982a)));
    }

    @Override // xa.a
    public Collection d() {
            try {
        Method[] declaredMethods = k9.a.b(k9.a.a(this.f11982a)).getDeclaredMethods();
        m9.t.d(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            h.a aVar = h.f11987b;
            Object objInvoke = method.invoke(this.f11982a, null);
            m9.t.d(objInvoke, "invoke(...)");
            arrayList.add(aVar.a(objInvoke, gb.f.l(method.getName())));
        }
        return arrayList;
    
            } catch (ReflectiveOperationException failure) {
                throw g.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

    public boolean equals(Object obj) {
        return (obj instanceof g) && this.f11982a == ((g) obj).f11982a;
    }

    public int hashCode() {
        return System.identityHashCode(this.f11982a);
    }

    @Override // xa.a
    public gb.b i() {
        return f.e(k9.a.b(k9.a.a(this.f11982a)));
    }

    @Override // xa.a
    public boolean j() {
        return false;
    }

    public String toString() {
        return g.class.getName() + ": " + this.f11982a;
    }

    @Override // xa.a
    public boolean x() {
        return false;
    }
}
