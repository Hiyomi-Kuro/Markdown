package q2;

import j2.n0;
import p.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f16715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f16716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p.m f16717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l0 f16718d = new l0(2);

    public u(n0 n0Var, c cVar, p.m mVar) {
        this.f16715a = n0Var;
        this.f16716b = cVar;
        this.f16717c = mVar;
    }

    public final m a(int i10) {
        return (m) this.f16717c.b(i10);
    }

    public final l0 b() {
        return this.f16718d;
    }

    public final m c() {
        return this.f16715a;
    }

    public final r d() {
        return new r(this.f16716b, false, this.f16715a, new k());
    }

    public final void e(m mVar, k kVar) {
        l0 l0Var = this.f16718d;
        Object[] objArr = l0Var.f15388a;
        int i10 = l0Var.f15389b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((o) objArr[i11]).a(mVar, kVar);
        }
    }
}
