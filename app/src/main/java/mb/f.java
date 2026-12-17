package mb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb.b f14470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14471b;

    public f(gb.b bVar, int i10) {
        m9.t.e(bVar, "classId");
        this.f14470a = bVar;
        this.f14471b = i10;
    }

    public final gb.b a() {
        return this.f14470a;
    }

    public final int b() {
        return this.f14471b;
    }

    public final int c() {
        return this.f14471b;
    }

    public final gb.b d() {
        return this.f14470a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return m9.t.a(this.f14470a, fVar.f14470a) && this.f14471b == fVar.f14471b;
    }

    public int hashCode() {
        return (this.f14470a.hashCode() * 31) + this.f14471b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f14471b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f14470a);
        int i12 = this.f14471b;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
