package t2;

import u.__NativeAlias_w_51e698;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f19259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_x2_2a5bd0 f19260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f19261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f19263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f19264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f3.e f19265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f3.v f19266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x2.h.b f19267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f19268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private x2.g f19269k;

    public /* synthetic */ r2(e eVar, __NativeAlias_x2_2a5bd0 x2Var, List list, int i10, boolean z10, int i11, f3.e eVar2, f3.v vVar, x2.h.b bVar, long j10, m9.k kVar) {
        this(eVar, x2Var, list, i10, z10, i11, eVar2, vVar, bVar, j10);
    }

    public final long a() {
        return this.f19268j;
    }

    public final f3.e b() {
        return this.f19265g;
    }

    public final x2.h.b c() {
        return this.f19267i;
    }

    public final f3.v d() {
        return this.f19266h;
    }

    public final int e() {
        return this.f19262d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return m9.t.a(this.f19259a, r2Var.f19259a) && m9.t.a(this.f19260b, r2Var.f19260b) && m9.t.a(this.f19261c, r2Var.f19261c) && this.f19262d == r2Var.f19262d && this.f19263e == r2Var.f19263e && e3.w.g(this.f19264f, r2Var.f19264f) && m9.t.a(this.f19265g, r2Var.f19265g) && this.f19266h == r2Var.f19266h && m9.t.a(this.f19267i, r2Var.f19267i) && f3.b.f(this.f19268j, r2Var.f19268j);
    }

    public final int f() {
        return this.f19264f;
    }

    public final List g() {
        return this.f19261c;
    }

    public final boolean h() {
        return this.f19263e;
    }

    public int hashCode() {
        return (((((((((((((((((this.f19259a.hashCode() * 31) + this.f19260b.hashCode()) * 31) + this.f19261c.hashCode()) * 31) + this.f19262d) * 31) + __NativeAlias_w_51e698.a(this.f19263e)) * 31) + e3.w.h(this.f19264f)) * 31) + this.f19265g.hashCode()) * 31) + this.f19266h.hashCode()) * 31) + this.f19267i.hashCode()) * 31) + f3.b.o(this.f19268j);
    }

    public final __NativeAlias_x2_2a5bd0 i() {
        return this.f19260b;
    }

    public final e j() {
        return this.f19259a;
    }

    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f19259a) + ", style=" + this.f19260b + ", placeholders=" + this.f19261c + ", maxLines=" + this.f19262d + ", softWrap=" + this.f19263e + ", overflow=" + ((Object) e3.w.i(this.f19264f)) + ", density=" + this.f19265g + ", layoutDirection=" + this.f19266h + ", fontFamilyResolver=" + this.f19267i + ", constraints=" + ((Object) f3.b.p(this.f19268j)) + ')';
    }

    private r2(e eVar, __NativeAlias_x2_2a5bd0 x2Var, List list, int i10, boolean z10, int i11, f3.e eVar2, f3.v vVar, x2.g gVar, x2.h.b bVar, long j10) {
        this.f19259a = eVar;
        this.f19260b = x2Var;
        this.f19261c = list;
        this.f19262d = i10;
        this.f19263e = z10;
        this.f19264f = i11;
        this.f19265g = eVar2;
        this.f19266h = vVar;
        this.f19267i = bVar;
        this.f19268j = j10;
        this.f19269k = gVar;
    }

    private r2(e eVar, __NativeAlias_x2_2a5bd0 x2Var, List list, int i10, boolean z10, int i11, f3.e eVar2, f3.v vVar, x2.h.b bVar, long j10) {
        this(eVar, x2Var, list, i10, z10, i11, eVar2, vVar, (x2.g) null, bVar, j10);
    }
}
