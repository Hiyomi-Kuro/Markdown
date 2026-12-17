package z;

import java.util.Spliterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements h2.d0, v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.m f24213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k1.e.b f24214b;

    public r(d.m mVar, k1.e.b bVar) {
        this.f24213a = mVar;
        this.f24214b = bVar;
    }

    private final int l(androidx.compose.ui.layout.s sVar, __NativeAlias_x0_395df8 x0Var, int i10, int i11, f3.v vVar) {
        if (x0Var != null) {
            x0Var.a();
        }
        return this.f24214b.a(0, i10 - sVar.E0(), vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 m(androidx.compose.ui.layout.s[] sVarArr, r rVar, int i10, int i11, androidx.compose.ui.layout.l lVar, int[] iArr, androidx.compose.ui.layout.s.a aVar) {
        int length = sVarArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            androidx.compose.ui.layout.s sVar = sVarArr[i12];
            m9.t.b(sVar);
            androidx.compose.ui.layout.s.a.K(aVar, sVar, rVar.l(sVar, t0.c(sVar), i10, i11, lVar.getLayoutDirection()), iArr[i13], 0.0f, 4, null);
            i12++;
            i13++;
        }
        return y8.n0.f23721a;
    }

    @Override // z.v0
    public void a(int i10, int[] iArr, int[] iArr2, androidx.compose.ui.layout.l lVar) {
        this.f24213a.c(lVar, i10, iArr, iArr2);
    }

    @Override // h2.d0
    public int b(h2.m mVar, List list, int i10) {
        return h0.f24114a.h(list, i10, mVar.b1(this.f24213a.a()));
    }

    @Override // h2.d0
    public h2.e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
        return w0.a(this, f3.b.m(j10), f3.b.n(j10), f3.b.k(j10), f3.b.l(j10), lVar.b1(this.f24213a.a()), lVar, list, new androidx.compose.ui.layout.s[list.size()], 0, list.size(), (3072 & Spliterator.IMMUTABLE) != 0 ? null : null, (3072 & 2048) != 0 ? 0 : 0);
    }

    @Override // h2.d0
    public int d(h2.m mVar, List list, int i10) {
        return h0.f24114a.g(list, i10, mVar.b1(this.f24213a.a()));
    }

    @Override // z.v0
    public h2.e0 e(final androidx.compose.ui.layout.s[] sVarArr, final androidx.compose.ui.layout.l lVar, final int i10, final int[] iArr, int i11, final int i12, int[] iArr2, int i13, int i14, int i15) {
        return h2.f0.b(lVar, i12, i11, null, new l9.l() { // from class: z.q
            @Override // l9.l
            public final Object m(Object obj) {
                return r.m(sVarArr, r.this, i12, i10, lVar, iArr, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return m9.t.a(this.f24213a, rVar.f24213a) && m9.t.a(this.f24214b, rVar.f24214b);
    }

    @Override // z.v0
    public long f(int i10, int i11, int i12, int i13, boolean z10) {
        return __NativeAlias_p_395df8.b(z10, i10, i11, i12, i13);
    }

    @Override // z.v0
    public int g(androidx.compose.ui.layout.s sVar) {
        return sVar.w0();
    }

    @Override // h2.d0
    public int h(h2.m mVar, List list, int i10) {
        return h0.f24114a.e(list, i10, mVar.b1(this.f24213a.a()));
    }

    public int hashCode() {
        return (this.f24213a.hashCode() * 31) + this.f24214b.hashCode();
    }

    @Override // h2.d0
    public int i(h2.m mVar, List list, int i10) {
        return h0.f24114a.f(list, i10, mVar.b1(this.f24213a.a()));
    }

    @Override // z.v0
    public int j(androidx.compose.ui.layout.s sVar) {
        return sVar.E0();
    }

    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f24213a + ", horizontalAlignment=" + this.f24214b + ')';
    }
}
