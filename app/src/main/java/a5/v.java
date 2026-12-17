package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y4.p f700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y4.p f701b;

    public v(y4.p pVar, y4.p pVar2) {
        this.f700a = pVar;
        this.f701b = pVar2;
    }

    public static /* synthetic */ v d(v vVar, y4.p pVar, y4.p pVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pVar = vVar.f700a;
        }
        if ((i10 & 2) != 0) {
            pVar2 = vVar.f701b;
        }
        return vVar.c(pVar, pVar2);
    }

    public final y4.p a() {
        return this.f700a;
    }

    public final y4.p b() {
        return this.f701b;
    }

    public final v c(y4.p pVar, y4.p pVar2) {
        return new v(pVar, pVar2);
    }

    public final y4.p e() {
        return this.f701b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return m9.t.a(this.f700a, vVar.f700a) && m9.t.a(this.f701b, vVar.f701b);
    }

    public final y4.p f() {
        return this.f700a;
    }

    public int hashCode() {
        return (this.f700a.hashCode() * 31) + this.f701b.hashCode();
    }

    public String toString() {
        return "ExtractedSizeModifiers(sizeModifiers=" + this.f700a + ", nonSizeModifiers=" + this.f701b + ')';
    }

    public /* synthetic */ v(y4.p pVar, y4.p pVar2, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? y4.p.f23596a : pVar, (i10 & 2) != 0 ? y4.p.f23596a : pVar2);
    }
}
