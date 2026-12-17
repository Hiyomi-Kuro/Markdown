package x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23026b;

    public b(int i10) {
        this.f23026b = i10;
    }

    @Override // x2.a0
    public s a(s sVar) {
        int i10 = this.f23026b;
        return (i10 == 0 || i10 == Integer.MAX_VALUE) ? sVar : new s(s9.g.l(sVar.l() + this.f23026b, 1, 1000));
    }

    @Override // x2.a0
    public /* synthetic */ int b(int i10) {
        return z.b(this, i10);
    }

    @Override // x2.a0
    public /* synthetic */ h c(h hVar) {
        return z.a(this, hVar);
    }

    @Override // x2.a0
    public /* synthetic */ int d(int i10) {
        return z.c(this, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f23026b == ((b) obj).f23026b;
    }

    public int hashCode() {
        return this.f23026b;
    }

    public String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f23026b + ')';
    }
}
