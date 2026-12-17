package q2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y8.i f16632b;

    public a(String str, y8.i iVar) {
        this.f16631a = str;
        this.f16632b = iVar;
    }

    public final y8.i a() {
        return this.f16632b;
    }

    public final String b() {
        return this.f16631a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return m9.t.a(this.f16631a, aVar.f16631a) && m9.t.a(this.f16632b, aVar.f16632b);
    }

    public int hashCode() {
        String str = this.f16631a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        y8.i iVar = this.f16632b;
        return iHashCode + (iVar != null ? iVar.hashCode() : 0);
    }

    public String toString() {
        return "AccessibilityAction(label=" + this.f16631a + ", action=" + this.f16632b + ')';
    }
}
