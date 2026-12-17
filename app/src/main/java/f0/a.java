package f0;

import g0.f;
import l9.l;
import m9.k;
import p.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f9930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0 f9931b;

    public a() {
        int i10 = 0;
        int i11 = 1;
        k kVar = null;
        this.f9930a = new l0(i10, i11, kVar);
        this.f9931b = new l0(i10, i11, kVar);
    }

    public final void a(g0.b bVar) {
        this.f9930a.n(bVar);
    }

    public final void b(l lVar) {
        this.f9931b.n(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g0.c c() {
        l0 l0Var = new l0(0, 1, null);
        l0 l0Var2 = this.f9930a;
        Object[] objArr = l0Var2.f15388a;
        int i10 = l0Var2.f15389b;
        g0.b bVar = null;
        boolean z10 = true;
        for (int i11 = 0; i11 < i10; i11++) {
            g0.b bVar2 = (g0.b) objArr[i11];
            if (!z10 || bVar2 != f.f10635b) {
                if (!b.a(bVar2) || !b.a(bVar)) {
                    if (b.a(bVar2)) {
                        l0Var.n(bVar2);
                        bVar = bVar2;
                        break;
                    }
                    l0 l0Var3 = this.f9931b;
                    Object[] objArr2 = l0Var3.f15388a;
                    int i12 = l0Var3.f15389b;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            l0Var.n(bVar2);
                            bVar = bVar2;
                            break;
                        }
                        if (!((Boolean) ((l) objArr2[i13]).m(bVar2)).booleanValue()) {
                            break;
                        }
                        i13++;
                    }
                }
                z10 = false;
            }
        }
        if (b.a((g0.b) (l0Var.g() ? null : l0Var.f15388a[l0Var.f15389b - 1]))) {
            l0Var.B(l0Var.f15389b - 1);
        }
        return new g0.c(l0Var.s());
    }

    public final void d() {
        this.f9930a.n(f.f10635b);
    }
}
