package ia;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends e0 implements xa.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f11994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f11995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Collection f11996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11997e;

    public m(Type type) {
        e0 e0VarA;
        m9.t.e(type, "reflectType");
        this.f11994b = type;
        Type typeT = T();
        if (!(typeT instanceof GenericArrayType)) {
            if (typeT instanceof Class) {
                Class cls = (Class) typeT;
                if (cls.isArray()) {
                    e0.a aVar = e0.f11976a;
                    Class<?> componentType = cls.getComponentType();
                    m9.t.d(componentType, "getComponentType(...)");
                    e0VarA = aVar.a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + T().getClass() + "): " + T());
        }
        e0.a aVar2 = e0.f11976a;
        Type genericComponentType = ((GenericArrayType) typeT).getGenericComponentType();
        m9.t.d(genericComponentType, "getGenericComponentType(...)");
        e0VarA = aVar2.a(genericComponentType);
        this.f11995c = e0VarA;
        this.f11996d = z8.u.l();
        this.f11997e = false;
    }

    @Override // ia.e0
    protected Type T() {
        return this.f11994b;
    }

    @Override // xa.f
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public e0 o() {
        return this.f11995c;
    }

    @Override // xa.d
    public Collection getAnnotations() {
        return this.f11996d;
    }

    @Override // xa.d
    public boolean n() {
        return this.f11997e;
    }
}
