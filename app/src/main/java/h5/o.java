package h5;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements y4.p.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f11617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f11618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f11619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f11620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f11621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l f11622g;

    public o(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6) {
        this.f11617b = lVar;
        this.f11618c = lVar2;
        this.f11619d = lVar3;
        this.f11620e = lVar4;
        this.f11621f = lVar5;
        this.f11622g = lVar6;
    }

    @Override // y4.p
    public /* synthetic */ boolean a(l9.l lVar) {
        return y4.q.a(this, lVar);
    }

    @Override // y4.p
    public /* synthetic */ Object b(Object obj, l9.p pVar) {
        return y4.q.c(this, obj, pVar);
    }

    @Override // y4.p
    public /* synthetic */ boolean c(l9.l lVar) {
        return y4.q.b(this, lVar);
    }

    @Override // y4.p
    public /* synthetic */ y4.p d(y4.p pVar) {
        return y4.o.a(this, pVar);
    }

    public final o e(o oVar) {
        return new o(this.f11617b.c(oVar.f11617b), this.f11618c.c(oVar.f11618c), this.f11619d.c(oVar.f11619d), this.f11620e.c(oVar.f11620e), this.f11621f.c(oVar.f11621f), this.f11622g.c(oVar.f11622g));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return m9.t.a(this.f11617b, oVar.f11617b) && m9.t.a(this.f11618c, oVar.f11618c) && m9.t.a(this.f11619d, oVar.f11619d) && m9.t.a(this.f11620e, oVar.f11620e) && m9.t.a(this.f11621f, oVar.f11621f) && m9.t.a(this.f11622g, oVar.f11622g);
    }

    public final m f(Resources resources) {
        return new m(f3.i.m(this.f11617b.a() + n.e(this.f11617b.b(), resources)), f3.i.m(this.f11618c.a() + n.e(this.f11618c.b(), resources)), f3.i.m(this.f11619d.a() + n.e(this.f11619d.b(), resources)), f3.i.m(this.f11620e.a() + n.e(this.f11620e.b(), resources)), f3.i.m(this.f11621f.a() + n.e(this.f11621f.b(), resources)), f3.i.m(this.f11622g.a() + n.e(this.f11622g.b(), resources)), null);
    }

    public int hashCode() {
        return (((((((((this.f11617b.hashCode() * 31) + this.f11618c.hashCode()) * 31) + this.f11619d.hashCode()) * 31) + this.f11620e.hashCode()) * 31) + this.f11621f.hashCode()) * 31) + this.f11622g.hashCode();
    }

    public String toString() {
        return "PaddingModifier(left=" + this.f11617b + ", start=" + this.f11618c + ", top=" + this.f11619d + ", right=" + this.f11620e + ", end=" + this.f11621f + ", bottom=" + this.f11622g + ')';
    }

    public /* synthetic */ o(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? new l(0.0f, null, 3, null) : lVar, (i10 & 2) != 0 ? new l(0.0f, null, 3, null) : lVar2, (i10 & 4) != 0 ? new l(0.0f, null, 3, null) : lVar3, (i10 & 8) != 0 ? new l(0.0f, null, 3, null) : lVar4, (i10 & 16) != 0 ? new l(0.0f, null, 3, null) : lVar5, (i10 & 32) != 0 ? new l(0.0f, null, 3, null) : lVar6);
    }
}
