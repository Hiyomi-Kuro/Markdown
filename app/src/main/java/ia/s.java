package ia;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends e0 implements xa.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f12008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xa.i f12009c;

    public s(Type type) {
        xa.i qVar;
        m9.t.e(type, "reflectType");
        this.f12008b = type;
        Type typeT = T();
        if (typeT instanceof Class) {
            qVar = new q((Class) typeT);
        } else if (typeT instanceof TypeVariable) {
            qVar = new f0((TypeVariable) typeT);
        } else {
            if (!(typeT instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeT.getClass() + "): " + typeT);
            }
            Type rawType = ((ParameterizedType) typeT).getRawType();
            m9.t.c(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            qVar = new q((Class) rawType);
        }
        this.f12009c = qVar;
    }

    @Override // xa.j
    public String A() {
        throw new UnsupportedOperationException("Type not found: " + T());
    }

    @Override // xa.j
    public List H() {
        List listH = f.h(T());
        e0.a aVar = e0.f11976a;
        ArrayList arrayList = new ArrayList(z8.u.w(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // ia.e0
    public Type T() {
        return this.f12008b;
    }

    @Override // ia.e0, xa.d
    public xa.a b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return null;
    }

    @Override // xa.j
    public xa.i f() {
        return this.f12009c;
    }

    @Override // xa.d
    public Collection getAnnotations() {
        return z8.u.l();
    }

    @Override // xa.d
    public boolean n() {
        return false;
    }

    @Override // xa.j
    public String q() {
        return T().toString();
    }

    @Override // xa.j
    public boolean z() {
        Type typeT = T();
        if (typeT instanceof Class) {
            TypeVariable[] typeParameters = ((Class) typeT).getTypeParameters();
            m9.t.d(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }
}
