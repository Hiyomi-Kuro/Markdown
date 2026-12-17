package t9;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p f19478p;

    public t(p pVar) {
        m9.t.e(pVar, "typeParameter");
        this.f19478p = pVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) obj;
        return m9.t.a(getName(), typeVariable.getName()) && m9.t.a(getGenericDeclaration(), typeVariable.getGenericDeclaration());
    }

    public Type[] getBounds() {
        List upperBounds = this.f19478p.getUpperBounds();
        ArrayList arrayList = new ArrayList(z8.u.w(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(u.c((o) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    public GenericDeclaration getGenericDeclaration() {
        throw new y8.u("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f19478p));
    }

    public String getName() {
        return this.f19478p.getName();
    }

    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
