package m9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 extends f implements t9.k {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f14415w;

    public j0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f14415w = (i10 & 2) == 2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            return n().equals(j0Var.n()) && getName().equals(j0Var.getName()) && p().equals(j0Var.p()) && t.a(i(), j0Var.i());
        }
        if (obj instanceof t9.k) {
            return obj.equals(f());
        }
        return false;
    }

    @Override // m9.f
    public t9.b f() {
        return this.f14415w ? this : super.f();
    }

    public int hashCode() {
        return (((n().hashCode() * 31) + getName().hashCode()) * 31) + p().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m9.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public t9.k o() {
        if (this.f14415w) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (t9.k) super.o();
    }

    public String toString() {
        t9.b bVarF = f();
        if (bVarF != this) {
            return bVarF.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
