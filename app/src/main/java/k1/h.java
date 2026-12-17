package k1;

import m9.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f13116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f13117c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f13118q = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String a(String str, n.b bVar) {
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return a((String) obj, (n.b) obj2);
        }
    }

    public h(n nVar, n nVar2) {
        this.f13116b = nVar;
        this.f13117c = nVar2;
    }

    @Override // k1.n
    public boolean a(l9.l lVar) {
        return this.f13116b.a(lVar) && this.f13117c.a(lVar);
    }

    @Override // k1.n
    public Object b(Object obj, l9.p pVar) {
        return this.f13117c.b(this.f13116b.b(obj, pVar), pVar);
    }

    @Override // k1.n
    public /* synthetic */ n e(n nVar) {
        return m.a(this, nVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return m9.t.a(this.f13116b, hVar.f13116b) && m9.t.a(this.f13117c, hVar.f13117c);
    }

    public final n g() {
        return this.f13117c;
    }

    public int hashCode() {
        return this.f13116b.hashCode() + (this.f13117c.hashCode() * 31);
    }

    public final n i() {
        return this.f13116b;
    }

    public String toString() {
        return '[' + ((String) b("", a.f13118q)) + ']';
    }
}
