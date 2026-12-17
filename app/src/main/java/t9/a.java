package t9;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Type f19457p;

    public a(Type type) {
        m9.t.e(type, "elementType");
        this.f19457p = type;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && m9.t.a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.f19457p;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return u.h(this.f19457p) + "[]";
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
