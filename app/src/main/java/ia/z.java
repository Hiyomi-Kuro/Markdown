package ia;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends y implements xa.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f12014a;

    public z(Method method) {
        m9.t.e(method, "member");
        this.f12014a = method;
    }

    @Override // xa.r
    public boolean O() {
        return t() != null;
    }

    @Override // ia.y
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Method U() {
        return this.f12014a;
    }

    @Override // xa.r
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public e0 g() {
        e0.a aVar = e0.f11976a;
        Type genericReturnType = U().getGenericReturnType();
        m9.t.d(genericReturnType, "getGenericReturnType(...)");
        return aVar.a(genericReturnType);
    }

    @Override // xa.z
    public List getTypeParameters() {
        TypeVariable<Method>[] typeParameters = U().getTypeParameters();
        m9.t.d(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new f0(typeVariable));
        }
        return arrayList;
    }

    @Override // xa.r
    public List l() {
        Type[] genericParameterTypes = U().getGenericParameterTypes();
        m9.t.d(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = U().getParameterAnnotations();
        m9.t.d(parameterAnnotations, "getParameterAnnotations(...)");
        return V(genericParameterTypes, parameterAnnotations, U().isVarArgs());
    }

    @Override // xa.r
    public xa.b t() {
        Object defaultValue = U().getDefaultValue();
        if (defaultValue != null) {
            return h.f11987b.a(defaultValue, null);
        }
        return null;
    }
}
