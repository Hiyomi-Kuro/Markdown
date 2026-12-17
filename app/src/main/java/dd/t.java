package dd;

import u.__NativeAlias_w_51e698;

import ed.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends c0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f9511p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ad.f f9512q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f9513r;

    public /* synthetic */ t(Object obj, boolean z10, ad.f fVar, int i10, m9.k kVar) {
        this(obj, z10, (i10 & 4) != 0 ? null : fVar);
    }

    @Override // dd.c0
    public String e() {
        return this.f9513r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return j() == tVar.j() && m9.t.a(e(), tVar.e());
    }

    public final ad.f h() {
        return this.f9512q;
    }

    public int hashCode() {
        return (__NativeAlias_w_51e698.a(j()) * 31) + e().hashCode();
    }

    public boolean j() {
        return this.f9511p;
    }

    @Override // dd.c0
    public String toString() {
        if (!j()) {
            return e();
        }
        StringBuilder sb2 = new StringBuilder();
        r0.c(sb2, e());
        return sb2.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Object obj, boolean z10, ad.f fVar) {
        super(null);
        m9.t.e(obj, "body");
        this.f9511p = z10;
        this.f9512q = fVar;
        this.f9513r = obj.toString();
        if (fVar != null && !fVar.m()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
