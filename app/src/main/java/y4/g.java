package y4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f23573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f23574c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f23575q = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String a(String str, p.b bVar) {
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((String) obj, (p.b) obj2);
        }
    }

    public g(p pVar, p pVar2) {
        this.f23573b = pVar;
        this.f23574c = pVar2;
    }

    @Override // y4.p
    public boolean a(l9.l lVar) {
        return this.f23573b.a(lVar) && this.f23574c.a(lVar);
    }

    @Override // y4.p
    public Object b(Object obj, l9.p pVar) {
        return this.f23574c.b(this.f23573b.b(obj, pVar), pVar);
    }

    @Override // y4.p
    public boolean c(l9.l lVar) {
        return this.f23573b.c(lVar) || this.f23574c.c(lVar);
    }

    @Override // y4.p
    public /* synthetic */ p d(p pVar) {
        return o.a(this, pVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return m9.t.a(this.f23573b, gVar.f23573b) && m9.t.a(this.f23574c, gVar.f23574c);
    }

    public int hashCode() {
        return this.f23573b.hashCode() + (this.f23574c.hashCode() * 31);
    }

    public String toString() {
        return '[' + ((String) b("", a.f23575q)) + ']';
    }
}
