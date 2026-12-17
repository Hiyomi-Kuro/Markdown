package ia;

import ca.v1;
import ca.w1;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y extends u implements j, a0, xa.q {
    @Override // xa.s
    public boolean K() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // xa.s
    public boolean S() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // xa.q
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public q R() {
        Class<?> declaringClass = U().getDeclaringClass();
        m9.t.d(declaringClass, "getDeclaringClass(...)");
        return new q(declaringClass);
    }

    public abstract Member U();

    protected final <T extends Throwable> List V(Type[] typeArr, Annotation[][] annotationArr, boolean z10) throws T {
        String str;
        m9.t.e(typeArr, "parameterTypes");
        m9.t.e(annotationArr, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(typeArr.length);
        List listB;
        try {
            listB = c.f11966a.b(U());
        } catch (IllegalAccessException | InvocationTargetException failure) {
            throw (T) failure;
        }
        int size = listB != null ? listB.size() - typeArr.length : 0;
        int length = typeArr.length;
        int i10 = 0;
        while (i10 < length) {
            e0 e0VarA = e0.f11976a.a(typeArr[i10]);
            if (listB != null) {
                str = (String) z8.u.e0(listB, i10 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + e0VarA + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new g0(e0VarA, annotationArr[i10], str, z10 && i10 == z8.n.V(typeArr)));
            i10++;
        }
        return arrayList;
    }


    public boolean equals(Object obj) {
        return (obj instanceof y) && m9.t.a(U(), ((y) obj).U());
    }


    @Override // ia.a0
    public int getModifiers() {
        return U().getModifiers();
    }

    @Override // xa.t
    public gb.f getName() {
        gb.f fVarL;
        String name = U().getName();
        return (name == null || (fVarL = gb.f.l(name)) == null) ? gb.h.f10933b : fVarL;
    }

    @Override // xa.s
    public w1 h() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return v1.h.f7213c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return v1.e.f7210c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? ga.c.f10902c : ga.b.f10901c;
        }
        return ga.a.f10900c;
    }

    public int hashCode() {
        return U().hashCode();
    }

    @Override // xa.d
    public boolean n() {
        return false;
    }

    @Override // xa.s
    public boolean p() {
        return Modifier.isFinal(getModifiers());
    }

    public String toString() {
        return getClass().getName() + ": " + U();
    }

    @Override // ia.j
    public AnnotatedElement y() {
        Member memberU = U();
        m9.t.c(memberU, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberU;
    }

    @Override // ia.j, xa.d
    public g b(gb.c cVar) {
        Annotation[] declaredAnnotations;
        m9.t.e(cVar, "fqName");
        AnnotatedElement annotatedElementY = y();
        if (annotatedElementY == null || (declaredAnnotations = annotatedElementY.getDeclaredAnnotations()) == null) {
            return null;
        }
        return k.a(declaredAnnotations, cVar);
    }

    @Override // ia.j, xa.d
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listB;
        AnnotatedElement annotatedElementY = y();
        return (annotatedElementY == null || (declaredAnnotations = annotatedElementY.getDeclaredAnnotations()) == null || (listB = k.b(declaredAnnotations)) == null) ? z8.u.l() : listB;
    }
}
