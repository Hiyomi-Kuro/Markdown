package t9;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v implements WildcardType, Type {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f19481r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final v f19482s = new v(null, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Type f19483p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Type f19484q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final v a() {
            return v.f19482s;
        }

        private a() {
        }
    }

    public v(Type type, Type type2) {
        this.f19483p = type;
        this.f19484q = type2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.f19484q;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        if (this.f19484q != null) {
            return "? super " + u.h(this.f19484q);
        }
        Type type = this.f19483p;
        if (type == null || m9.t.a(type, Object.class)) {
            return "?";
        }
        return "? extends " + u.h(this.f19483p);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        Type type = this.f19483p;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    public String toString() {
        return getTypeName();
    }
}
