package ia;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends e0 implements xa.c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WildcardType f11989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f11990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11991d;

    public h0(WildcardType wildcardType) {
        m9.t.e(wildcardType, "reflectType");
        this.f11989b = wildcardType;
        this.f11990c = z8.u.l();
        this.f11991d = false;
    }

    @Override // xa.c0
    public boolean M() {
        Type[] upperBounds = T().getUpperBounds();
        m9.t.d(upperBounds, "getUpperBounds(...)");
        return !m9.t.a(z8.n.R(upperBounds), Object.class);
    }

    @Override // xa.c0
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public e0 E() {
        Type[] upperBounds = T().getUpperBounds();
        Type[] lowerBounds = T().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + T());
        }
        if (lowerBounds.length == 1) {
            e0.a aVar = e0.f11976a;
            m9.t.b(lowerBounds);
            Object objP0 = z8.n.p0(lowerBounds);
            m9.t.d(objP0, "single(...)");
            return aVar.a((Type) objP0);
        }
        if (upperBounds.length == 1) {
            m9.t.b(upperBounds);
            Type type = (Type) z8.n.p0(upperBounds);
            if (!m9.t.a(type, Object.class)) {
                e0.a aVar2 = e0.f11976a;
                m9.t.b(type);
                return aVar2.a(type);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ia.e0
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public WildcardType T() {
        return this.f11989b;
    }

    @Override // xa.d
    public Collection getAnnotations() {
        return this.f11990c;
    }

    @Override // xa.d
    public boolean n() {
        return this.f11991d;
    }
}
