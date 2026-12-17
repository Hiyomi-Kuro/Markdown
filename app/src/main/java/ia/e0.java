package ia;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 implements xa.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11976a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final e0 a(Type type) {
            m9.t.e(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new c0(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                return new m(type);
            }
            return type instanceof WildcardType ? new h0((WildcardType) type) : new s(type);
        }

        private a() {
        }
    }

    protected abstract Type T();

    @Override // xa.d
    public xa.a b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            xa.a annotation = (xa.a) it.next();
            gb.b annotationClassId = annotation.i();
            if (m9.t.a(annotationClassId != null ? annotationClassId.a() : null, cVar)) {
                return annotation;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e0) && m9.t.a(T(), ((e0) obj).T());
    }

    public int hashCode() {
        return T().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + T();
    }
}
