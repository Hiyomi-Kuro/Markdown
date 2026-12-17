package ia;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends y implements xa.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Constructor f12010a;

    public t(Constructor constructor) {
        m9.t.e(constructor, "member");
        this.f12010a = constructor;
    }

    @Override // ia.y
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Constructor U() {
        return this.f12010a;
    }

    @Override // xa.z
    public List getTypeParameters() {
        TypeVariable[] typeParameters = U().getTypeParameters();
        m9.t.d(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new f0(typeVariable));
        }
        return arrayList;
    }

    @Override // xa.k
    public List l() {
        Type[] genericParameterTypes = U().getGenericParameterTypes();
        m9.t.b(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return z8.u.l();
        }
        Class declaringClass = U().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) z8.n.p(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = U().getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + U());
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            m9.t.b(parameterAnnotations);
            parameterAnnotations = (Annotation[][]) z8.n.p(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
        }
        m9.t.b(genericParameterTypes);
        m9.t.b(parameterAnnotations);
        return V(genericParameterTypes, parameterAnnotations, U().isVarArgs());
    }
}
