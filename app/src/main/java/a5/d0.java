package a5;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f160c;

    public d0(int i10, int i11, Map map) {
        this.f158a = i10;
        this.f159b = i11;
        this.f160c = map;
    }

    public static /* synthetic */ d0 b(d0 d0Var, int i10, int i11, Map map, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = d0Var.f158a;
        }
        if ((i12 & 2) != 0) {
            i11 = d0Var.f159b;
        }
        if ((i12 & 4) != 0) {
            map = d0Var.f160c;
        }
        return d0Var.a(i10, i11, map);
    }

    public final d0 a(int i10, int i11, Map map) {
        return new d0(i10, i11, map);
    }

    public final Map c() {
        return this.f160c;
    }

    public final int d() {
        return this.f159b;
    }

    public final int e() {
        return this.f158a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f158a == d0Var.f158a && this.f159b == d0Var.f159b && m9.t.a(this.f160c, d0Var.f160c);
    }

    public int hashCode() {
        return (((this.f158a * 31) + this.f159b) * 31) + this.f160c.hashCode();
    }

    public String toString() {
        return "InsertedViewInfo(mainViewId=" + this.f158a + ", complexViewId=" + this.f159b + ", children=" + this.f160c + ')';
    }

    public /* synthetic */ d0(int i10, int i11, Map map, int i12, m9.k kVar) {
        this((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? -1 : i11, (i12 & 4) != 0 ? z8.p0.i() : map);
    }
}
