package z1;

import l9.l;
import m9.k;
import x0.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f24272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g2 f24273b;

    public /* synthetic */ c(int i10, l lVar, k kVar) {
        this(i10, lVar);
    }

    @Override // z1.b
    public int a() {
        return ((a) this.f24273b.getValue()).i();
    }

    public void b(int i10) {
        this.f24273b.setValue(a.c(i10));
    }

    private c(int i10, l lVar) {
        this.f24272a = lVar;
        this.f24273b = x0.a5.f(a.c(i10), x0.a5.n());
    }
}
