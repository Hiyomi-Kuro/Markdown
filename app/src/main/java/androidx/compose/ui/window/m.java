package androidx.compose.ui.window;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3294f;

    public m(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f3289a = i10;
        this.f3290b = z10;
        this.f3291c = z11;
        this.f3292d = z12;
        this.f3293e = z13;
        this.f3294f = z14;
    }

    public final boolean a() {
        return this.f3291c;
    }

    public final boolean b() {
        return this.f3292d;
    }

    public final boolean c() {
        return this.f3293e;
    }

    public final int d() {
        return this.f3289a;
    }

    public final boolean e() {
        return this.f3290b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f3289a == mVar.f3289a && this.f3290b == mVar.f3290b && this.f3291c == mVar.f3291c && this.f3292d == mVar.f3292d && this.f3293e == mVar.f3293e && this.f3294f == mVar.f3294f;
    }

    public final boolean f() {
        return this.f3294f;
    }

    public int hashCode() {
        return (((((((((this.f3289a * 31) + __NativeAlias_w_51e698.a(this.f3290b)) * 31) + __NativeAlias_w_51e698.a(this.f3291c)) * 31) + __NativeAlias_w_51e698.a(this.f3292d)) * 31) + __NativeAlias_w_51e698.a(this.f3293e)) * 31) + __NativeAlias_w_51e698.a(this.f3294f);
    }

    public /* synthetic */ m(boolean z10, boolean z11, boolean z12, boolean z13, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? true : z13);
    }

    public m(boolean z10, boolean z11, boolean z12, boolean z13) {
        this(z10, z11, z12, n.Inherit, true, z13);
    }

    public /* synthetic */ m(boolean z10, boolean z11, boolean z12, n nVar, boolean z13, boolean z14, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? n.Inherit : nVar, (i10 & 16) != 0 ? true : z13, (i10 & 32) != 0 ? true : z14);
    }

    public m(boolean z10, boolean z11, boolean z12, n nVar, boolean z13, boolean z14) {
        this(z10, z11, z12, nVar, z13, z14, false);
    }

    public m(boolean z10, boolean z11, boolean z12, n nVar, boolean z13, boolean z14, boolean z15) {
        this(a.g(z10, nVar, z14), nVar == n.Inherit, z11, z12, z13, z15);
    }
}
