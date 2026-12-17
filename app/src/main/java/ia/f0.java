package ia;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends u implements j, xa.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeVariable f11981a;

    public f0(TypeVariable typeVariable) {
        m9.t.e(typeVariable, "typeVariable");
        this.f11981a = typeVariable;
    }

    @Override // xa.y
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public List getUpperBounds() {
        Type[] bounds = this.f11981a.getBounds();
        m9.t.d(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new s(type));
        }
        s sVar = (s) z8.u.z0(arrayList);
        return m9.t.a(sVar != null ? sVar.T() : null, Object.class) ? z8.u.l() : arrayList;
    }


    public boolean equals(Object obj) {
        return (obj instanceof f0) && m9.t.a(this.f11981a, ((f0) obj).f11981a);
    }


    @Override // xa.t
    public gb.f getName() {
        gb.f fVarL = gb.f.l(this.f11981a.getName());
        m9.t.d(fVarL, "identifier(...)");
        return fVarL;
    }

    public int hashCode() {
        return this.f11981a.hashCode();
    }

    @Override // xa.d
    public boolean n() {
        return false;
    }

    public String toString() {
        return f0.class.getName() + ": " + this.f11981a;
    }

    @Override // ia.j
    public AnnotatedElement y() {
        TypeVariable typeVariable = this.f11981a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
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
