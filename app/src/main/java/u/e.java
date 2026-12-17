package u;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f3.e f19766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z.p0 f19768d;

    public /* synthetic */ e(Context context, f3.e eVar, long j10, z.p0 p0Var, m9.k kVar) {
        this(context, eVar, j10, p0Var);
    }

    @Override // u.i1
    public __NativeAlias_h1_51e698 a() {
        return new d(this.f19765a, this.f19766b, this.f19767c, this.f19768d, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m9.t.a(e.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        m9.t.c(obj, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        e eVar = (e) obj;
        return m9.t.a(this.f19765a, eVar.f19765a) && m9.t.a(this.f19766b, eVar.f19766b) && r1.o1.m(this.f19767c, eVar.f19767c) && m9.t.a(this.f19768d, eVar.f19768d);
    }

    public int hashCode() {
        return (((((this.f19765a.hashCode() * 31) + this.f19766b.hashCode()) * 31) + r1.o1.s(this.f19767c)) * 31) + this.f19768d.hashCode();
    }

    private e(Context context, f3.e eVar, long j10, z.p0 p0Var) {
        this.f19765a = context;
        this.f19766b = eVar;
        this.f19767c = j10;
        this.f19768d = p0Var;
    }
}
