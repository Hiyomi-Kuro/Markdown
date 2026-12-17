package ia;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends e0 implements xa.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f11970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f11971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11972d;

    public c0(Class cls) {
        m9.t.e(cls, "reflectType");
        this.f11970b = cls;
        this.f11971c = z8.u.l();
        this.f11972d = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ia.e0
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public Class T() {
        return this.f11970b;
    }

    @Override // xa.d
    public Collection getAnnotations() {
        return this.f11971c;
    }

    @Override // xa.v
    public z9.l getType() {
        if (m9.t.a(T(), Void.TYPE)) {
            return null;
        }
        return pb.e.f(T().getName()).l();
    }

    @Override // xa.d
    public boolean n() {
        return this.f11972d;
    }
}
