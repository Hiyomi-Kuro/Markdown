package t9;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class s implements ParameterizedType, Type {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class f19474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Type f19475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Type[] f19476r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class a extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f19477y = new a();

        a() {
            super(1, u.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final String y(Type type) {
            m9.t.e(type, "p0");
            return u.h(type);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((Type) obj);
        }
    }

    public s(Class cls, Type type, List list) {
        m9.t.e(cls, "rawType");
        m9.t.e(list, "typeArguments");
        this.f19474p = cls;
        this.f19475q = type;
        this.f19476r = (Type[]) list.toArray(new Type[0]);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return m9.t.a(this.f19474p, parameterizedType.getRawType()) && m9.t.a(this.f19475q, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f19476r;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f19475q;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f19474p;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        StringBuilder sb2 = new StringBuilder();
        Type type = this.f19475q;
        if (type != null) {
            sb2.append(u.h(type));
            sb2.append("$");
            sb2.append(this.f19474p.getSimpleName());
        } else {
            sb2.append(u.h(this.f19474p));
        }
        Type[] typeArr = this.f19476r;
        if (!(typeArr.length == 0)) {
            sb2.append(z8.s.h0(typeArr, (50 & 2) != 0 ? ", " : null, (50 & 4) != 0 ? "" : "<", (50 & 8) == 0 ? ">" : "", (50 & 16) != 0 ? -1 : 0, (50 & 32) != 0 ? "..." : null, (50 & 64) != 0 ? null : a.f19477y));
        }
        return sb2.toString();
    }

    public int hashCode() {
        int iHashCode = this.f19474p.hashCode();
        Type type = this.f19475q;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    public String toString() {
        return getTypeName();
    }
}
