package s9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a implements b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f18293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f18294q;

    public a(float f10, float f11) {
        this.f18293p = f10;
        this.f18294q = f11;
    }

    @Override // s9.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float e() {
        return Float.valueOf(this.f18294q);
    }

    @Override // s9.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float p() {
        return Float.valueOf(this.f18293p);
    }

    public boolean c() {
        return this.f18293p > this.f18294q;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (c() && ((a) obj).c()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f18293p == aVar.f18293p && this.f18294q == aVar.f18294q;
    }

    public int hashCode() {
        if (c()) {
            return -1;
        }
        return (Float.floatToIntBits(this.f18293p) * 31) + Float.floatToIntBits(this.f18294q);
    }

    public String toString() {
        return this.f18293p + ".." + this.f18294q;
    }
}
