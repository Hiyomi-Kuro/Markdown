package gb;

import lc.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0187a f10903f = new C0187a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f10904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f10905h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f10908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f10909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f10910e;

    /* JADX INFO: renamed from: gb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0187a {
        public /* synthetic */ C0187a(m9.k kVar) {
            this();
        }

        private C0187a() {
        }
    }

    static {
        f fVar = h.f10945n;
        f10904g = fVar;
        f10905h = c.f10915c.a(fVar);
    }

    private a(c cVar, c cVar2, f fVar, b bVar, c cVar3) {
        this.f10906a = cVar;
        this.f10907b = cVar2;
        this.f10908c = fVar;
        this.f10909d = bVar;
        this.f10910e = cVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.a(this.f10906a, aVar.f10906a) && t.a(this.f10907b, aVar.f10907b) && t.a(this.f10908c, aVar.f10908c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f10906a.hashCode()) * 31;
        c cVar = this.f10907b;
        return ((iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.f10908c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(p.H(this.f10906a.a(), '.', '/', false, 4, null));
        sb2.append("/");
        c cVar = this.f10907b;
        if (cVar != null) {
            sb2.append(cVar);
            sb2.append(".");
        }
        sb2.append(this.f10908c);
        return sb2.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(c cVar, f fVar) {
        this(cVar, null, fVar, null, null);
        t.e(cVar, "packageName");
        t.e(fVar, "callableName");
    }
}
