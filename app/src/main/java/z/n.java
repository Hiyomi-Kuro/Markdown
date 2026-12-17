package z;

import java.util.List;
import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n implements h2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k1.e f24176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24177b;

    public n(k1.e eVar, boolean z10) {
        this.f24176a = eVar;
        this.f24177b = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 g(androidx.compose.ui.layout.s.a aVar) {
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 j(androidx.compose.ui.layout.s sVar, h2.b0 b0Var, androidx.compose.ui.layout.l lVar, int i10, int i11, n nVar, androidx.compose.ui.layout.s.a aVar) {
        j.j(aVar, sVar, b0Var, lVar.getLayoutDirection(), i10, i11, nVar.f24176a);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(androidx.compose.ui.layout.s[] sVarArr, List list, androidx.compose.ui.layout.l lVar, m9.m0 m0Var, m9.m0 m0Var2, n nVar, androidx.compose.ui.layout.s.a aVar) {
        int length = sVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            androidx.compose.ui.layout.s sVar = sVarArr[i10];
            m9.t.c(sVar, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            j.j(aVar, sVar, (h2.b0) list.get(i11), lVar.getLayoutDirection(), m0Var.f14420p, m0Var2.f14420p, nVar.f24176a);
            i10++;
            i11++;
        }
        return y8.n0.f23721a;
    }

    @Override // h2.d0
    public /* synthetic */ int b(h2.m mVar, List list, int i10) {
        return h2.c0.d(this, mVar, list, i10);
    }

    @Override // h2.d0
    public h2.e0 c(final androidx.compose.ui.layout.l lVar, final List list, long j10) {
        int iM;
        final int i10;
        final androidx.compose.ui.layout.s sVarT;
        if (list.isEmpty()) {
            return h2.f0.b(lVar, f3.b.n(j10), f3.b.m(j10), null, new l9.l() { // from class: z.k
                @Override // l9.l
                public final Object m(Object obj) {
                    return n.g((androidx.compose.ui.layout.s.a) obj);
                }
            }, 4, null);
        }
        long jB = this.f24177b ? j10 : f3.b.b((-8589934589L) & j10);
        if (list.size() == 1) {
            final h2.b0 b0Var = (h2.b0) list.get(0);
            if (j.h(b0Var)) {
                int iN = f3.b.n(j10);
                iM = f3.b.m(j10);
                i10 = iN;
                sVarT = b0Var.T(f3.b.f9985b.c(f3.b.n(j10), f3.b.m(j10)));
            } else {
                androidx.compose.ui.layout.s sVarT2 = b0Var.T(jB);
                int iMax = Math.max(f3.b.n(j10), sVarT2.E0());
                iM = Math.max(f3.b.m(j10), sVarT2.w0());
                i10 = iMax;
                sVarT = sVarT2;
            }
            final int i11 = iM;
            return h2.f0.b(lVar, i10, i11, null, new l9.l() { // from class: z.l
                @Override // l9.l
                public final Object m(Object obj) {
                    return n.j(sVarT, b0Var, lVar, i10, i11, n.this, (androidx.compose.ui.layout.s.a) obj);
                }
            }, 4, null);
        }
        final androidx.compose.ui.layout.s[] sVarArr = new androidx.compose.ui.layout.s[list.size()];
        final m9.m0 m0Var = new m9.m0();
        m0Var.f14420p = f3.b.n(j10);
        final m9.m0 m0Var2 = new m9.m0();
        m0Var2.f14420p = f3.b.m(j10);
        int size = list.size();
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            h2.b0 b0Var2 = (h2.b0) list.get(i12);
            if (j.h(b0Var2)) {
                z10 = true;
            } else {
                androidx.compose.ui.layout.s sVarT3 = b0Var2.T(jB);
                sVarArr[i12] = sVarT3;
                m0Var.f14420p = Math.max(m0Var.f14420p, sVarT3.E0());
                m0Var2.f14420p = Math.max(m0Var2.f14420p, sVarT3.w0());
            }
        }
        if (z10) {
            int i13 = m0Var.f14420p;
            int i14 = i13 != Integer.MAX_VALUE ? i13 : 0;
            int i15 = m0Var2.f14420p;
            long jA = f3.c.a(i14, i13, i15 != Integer.MAX_VALUE ? i15 : 0, i15);
            int size2 = list.size();
            for (int i16 = 0; i16 < size2; i16++) {
                h2.b0 b0Var3 = (h2.b0) list.get(i16);
                if (j.h(b0Var3)) {
                    sVarArr[i16] = b0Var3.T(jA);
                }
            }
        }
        return h2.f0.b(lVar, m0Var.f14420p, m0Var2.f14420p, null, new l9.l() { // from class: z.m
            @Override // l9.l
            public final Object m(Object obj) {
                return n.k(sVarArr, list, lVar, m0Var, m0Var2, n.this, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    @Override // h2.d0
    public /* synthetic */ int d(h2.m mVar, List list, int i10) {
        return h2.c0.c(this, mVar, list, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return m9.t.a(this.f24176a, nVar.f24176a) && this.f24177b == nVar.f24177b;
    }

    @Override // h2.d0
    public /* synthetic */ int h(h2.m mVar, List list, int i10) {
        return h2.c0.a(this, mVar, list, i10);
    }

    public int hashCode() {
        return (this.f24176a.hashCode() * 31) + __NativeAlias_w_51e698.a(this.f24177b);
    }

    @Override // h2.d0
    public /* synthetic */ int i(h2.m mVar, List list, int i10) {
        return h2.c0.b(this, mVar, list, i10);
    }

    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f24176a + ", propagateMinConstraints=" + this.f24177b + ')';
    }
}
