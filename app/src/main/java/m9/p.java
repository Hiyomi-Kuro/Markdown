package m9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends f implements o, t9.f {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f14423w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f14424x;

    public p(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.f14423w = i10;
        this.f14424x = i11 >> 1;
    }

    @Override // m9.o
    public int e() {
        return this.f14423w;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return getName().equals(pVar.getName()) && p().equals(pVar.p()) && this.f14424x == pVar.f14424x && this.f14423w == pVar.f14423w && t.a(i(), pVar.i()) && t.a(n(), pVar.n());
        }
        if (obj instanceof t9.f) {
            return obj.equals(f());
        }
        return false;
    }

    @Override // m9.f
    protected t9.b h() {
        return p0.a(this);
    }

    public int hashCode() {
        return (((n() == null ? 0 : n().hashCode() * 31) + getName().hashCode()) * 31) + p().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m9.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public t9.f o() {
        return (t9.f) super.o();
    }

    public String toString() {
        t9.b bVarF = f();
        if (bVarF != this) {
            return bVarF.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
