package ha;

import lc.p;
import m9.t;
import za.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f11651c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f11652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab.a f11653b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final f a(Class cls) {
            t.e(cls, "klass");
            ab.b bVar = new ab.b();
            ha.c.f11649a.b(cls, bVar);
            ab.a aVarN = bVar.n();
            m9.k kVar = null;
            if (aVarN == null) {
                return null;
            }
            return new f(cls, aVarN, kVar);
        }

        private a() {
        }
    }

    public /* synthetic */ f(Class cls, ab.a aVar, m9.k kVar) {
        this(cls, aVar);
    }

    @Override // za.x
    public String a() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f11652a.getName();
        t.d(name, "getName(...)");
        sb2.append(p.H(name, '.', '/', false, 4, null));
        sb2.append(".class");
        return sb2.toString();
    }

    @Override // za.x
    public ab.a b() {
        return this.f11653b;
    }

    @Override // za.x
    public void c(x.c cVar, byte[] bArr) {
        t.e(cVar, "visitor");
        ha.c.f11649a.b(this.f11652a, cVar);
    }

    @Override // za.x
    public void d(x.d dVar, byte[] bArr) {
        t.e(dVar, "visitor");
        ha.c.f11649a.i(this.f11652a, dVar);
    }

    public final Class e() {
        return this.f11652a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && t.a(this.f11652a, ((f) obj).f11652a);
    }

    public int hashCode() {
        return this.f11652a.hashCode();
    }

    @Override // za.x
    public gb.b i() {
        return ia.f.e(this.f11652a);
    }

    public String toString() {
        return f.class.getName() + ": " + this.f11652a;
    }

    private f(Class cls, ab.a aVar) {
        this.f11652a = cls;
        this.f11653b = aVar;
    }
}
