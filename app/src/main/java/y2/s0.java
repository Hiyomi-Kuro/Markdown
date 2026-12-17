package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.e f23523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23524b;

    public s0(t2.e eVar, int i10) {
        this.f23523a = eVar;
        this.f23524b = i10;
    }

    @Override // y2.i
    public void a(m mVar) {
        if (mVar.l()) {
            int iF = mVar.f();
            mVar.m(mVar.f(), mVar.e(), c());
            if (c().length() > 0) {
                mVar.n(iF, c().length() + iF);
            }
        } else {
            int iK = mVar.k();
            mVar.m(mVar.k(), mVar.j(), c());
            if (c().length() > 0) {
                mVar.n(iK, c().length() + iK);
            }
        }
        int iG = mVar.g();
        int i10 = this.f23524b;
        mVar.o(s9.g.l(i10 > 0 ? (iG + i10) - 1 : (iG + i10) - c().length(), 0, mVar.h()));
    }

    public final int b() {
        return this.f23524b;
    }

    public final String c() {
        return this.f23523a.h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return m9.t.a(c(), s0Var.c()) && this.f23524b == s0Var.f23524b;
    }

    public int hashCode() {
        return (c().hashCode() * 31) + this.f23524b;
    }

    public String toString() {
        return "SetComposingTextCommand(text='" + c() + "', newCursorPosition=" + this.f23524b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s0(String str, int i10) {
        this(new t2.e(str, null, 2, null), i10);
    }
}
