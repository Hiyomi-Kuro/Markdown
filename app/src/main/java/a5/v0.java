package a5;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f704c;

    public v0(k0 k0Var, boolean z10, boolean z11) {
        this.f702a = k0Var;
        this.f703b = z10;
        this.f704c = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f702a == v0Var.f702a && this.f703b == v0Var.f703b && this.f704c == v0Var.f704c;
    }

    public int hashCode() {
        return (((this.f702a.hashCode() * 31) + __NativeAlias_w_51e698.a(this.f703b)) * 31) + __NativeAlias_w_51e698.a(this.f704c);
    }

    public String toString() {
        return "RowColumnChildSelector(type=" + this.f702a + ", expandWidth=" + this.f703b + ", expandHeight=" + this.f704c + ')';
    }
}
