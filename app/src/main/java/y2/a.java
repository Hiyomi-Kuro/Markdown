package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.e f23412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23413b;

    public a(t2.e eVar, int i10) {
        this.f23412a = eVar;
        this.f23413b = i10;
    }

    @Override // y2.i
    public void a(m mVar) {
        if (mVar.l()) {
            mVar.m(mVar.f(), mVar.e(), c());
        } else {
            mVar.m(mVar.k(), mVar.j(), c());
        }
        int iG = mVar.g();
        int i10 = this.f23413b;
        mVar.o(s9.g.l(i10 > 0 ? (iG + i10) - 1 : (iG + i10) - c().length(), 0, mVar.h()));
    }

    public final int b() {
        return this.f23413b;
    }

    public final String c() {
        return this.f23412a.h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return m9.t.a(c(), aVar.c()) && this.f23413b == aVar.f23413b;
    }

    public int hashCode() {
        return (c().hashCode() * 31) + this.f23413b;
    }

    public String toString() {
        return "CommitTextCommand(text='" + c() + "', newCursorPosition=" + this.f23413b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(String str, int i10) {
        this(new t2.e(str, null, 2, null), i10);
    }
}
