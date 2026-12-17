package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_t2_2a5bd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2 f19277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i2 f19278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i2 f19279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i2 f19280d;

    public __NativeAlias_t2_2a5bd0(i2 i2Var, i2 i2Var2, i2 i2Var3, i2 i2Var4) {
        this.f19277a = i2Var;
        this.f19278b = i2Var2;
        this.f19279c = i2Var3;
        this.f19280d = i2Var4;
    }

    public final i2 a() {
        return this.f19278b;
    }

    public final i2 b() {
        return this.f19279c;
    }

    public final i2 c() {
        return this.f19280d;
    }

    public final i2 d() {
        return this.f19277a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof __NativeAlias_t2_2a5bd0)) {
            return false;
        }
        __NativeAlias_t2_2a5bd0 t2Var = (__NativeAlias_t2_2a5bd0) obj;
        return m9.t.a(this.f19277a, t2Var.f19277a) && m9.t.a(this.f19278b, t2Var.f19278b) && m9.t.a(this.f19279c, t2Var.f19279c) && m9.t.a(this.f19280d, t2Var.f19280d);
    }

    public int hashCode() {
        i2 i2Var = this.f19277a;
        int iHashCode = (i2Var != null ? i2Var.hashCode() : 0) * 31;
        i2 i2Var2 = this.f19278b;
        int iHashCode2 = (iHashCode + (i2Var2 != null ? i2Var2.hashCode() : 0)) * 31;
        i2 i2Var3 = this.f19279c;
        int iHashCode3 = (iHashCode2 + (i2Var3 != null ? i2Var3.hashCode() : 0)) * 31;
        i2 i2Var4 = this.f19280d;
        return iHashCode3 + (i2Var4 != null ? i2Var4.hashCode() : 0);
    }
}
