package t0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class p3 implements h2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0.g f18841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z.d.m f18842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k1.e.b f18843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f18845e;

    public /* synthetic */ p3(u0.g gVar, z.d.m mVar, k1.e.b bVar, int i10, float f10, m9.k kVar) {
        this(gVar, mVar, bVar, i10, f10);
    }

    private final h2.e0 e(final androidx.compose.ui.layout.l lVar, final long j10, final int i10, final int i11, final androidx.compose.ui.layout.s sVar, final androidx.compose.ui.layout.s sVar2, final androidx.compose.ui.layout.s sVar3, final int i12) {
        return h2.f0.b(lVar, f3.b.l(j10), i10, null, new l9.l() { // from class: t0.o3
            @Override // l9.l
            public final Object m(Object obj) {
                return p3.f(sVar, i10, sVar2, sVar3, j10, lVar, p3.this, i12, i11, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0068  */
    /* JADX WARN: Code duplicated, block: B:14:0x0072  */
    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    public static final y8.n0 f(androidx.compose.ui.layout.s sVar, int i10, androidx.compose.ui.layout.s sVar2, androidx.compose.ui.layout.s sVar3, long j10, androidx.compose.ui.layout.l lVar, p3 p3Var, int i11, int i12, androidx.compose.ui.layout.s.a aVar) {
        int iL;
        z.d.m mVar;
        z.d dVar;
        boolean zA;
        int i13;
        int i14;
        int iW0;
        int iW1;
        int iW2;
        androidx.compose.ui.layout.s.a.P(aVar, sVar, 0, (i10 - sVar.w0()) / 2, 0.0f, 4, null);
        int iMax = Math.max(lVar.b1(j.x()), sVar.E0());
        int iE0 = sVar3.E0();
        int iA = p3Var.f18843c.a(sVar2.E0(), f3.b.l(j10), f3.v.Ltr);
        if (iA >= iMax) {
            if (sVar2.E0() + iA > f3.b.l(j10) - iE0) {
                iL = (f3.b.l(j10) - iE0) - (sVar2.E0() + iA);
            }
            int i15 = iA;
            mVar = p3Var.f18842b;
            dVar = z.d.f24073a;
            if (m9.t.a(mVar, dVar.c())) {
                zA = m9.t.a(mVar, dVar.b());
                i13 = 0;
                if (zA) {
                    i14 = p3Var.f18844d;
                    if (i14 == 0) {
                        iW2 = i10 - sVar2.w0();
                    } else {
                        iW0 = i14 - (sVar2.w0() - i11);
                        iW1 = sVar2.w0() + iW0;
                        if (iW1 > i12) {
                            iW0 -= iW1 - i12;
                        }
                        iW2 = (i10 - sVar2.w0()) - Math.max(0, iW0);
                    }
                }
                androidx.compose.ui.layout.s.a.P(aVar, sVar2, i15, i13, 0.0f, 4, null);
                androidx.compose.ui.layout.s.a.P(aVar, sVar3, f3.b.l(j10) - sVar3.E0(), (i10 - sVar3.w0()) / 2, 0.0f, 4, null);
                return y8.n0.f23721a;
            }
            iW2 = (i10 - sVar2.w0()) / 2;
            i13 = iW2;
            androidx.compose.ui.layout.s.a.P(aVar, sVar2, i15, i13, 0.0f, 4, null);
            androidx.compose.ui.layout.s.a.P(aVar, sVar3, f3.b.l(j10) - sVar3.E0(), (i10 - sVar3.w0()) / 2, 0.0f, 4, null);
            return y8.n0.f23721a;
        }
        iL = iMax - iA;
        iA += iL;
        int i16 = iA;
        mVar = p3Var.f18842b;
        dVar = z.d.f24073a;
        if (m9.t.a(mVar, dVar.c())) {
            zA = m9.t.a(mVar, dVar.b());
            i13 = 0;
            if (zA) {
                i14 = p3Var.f18844d;
                if (i14 == 0) {
                    iW2 = i10 - sVar2.w0();
                } else {
                    iW0 = i14 - (sVar2.w0() - i11);
                    iW1 = sVar2.w0() + iW0;
                    if (iW1 > i12) {
                        iW0 -= iW1 - i12;
                    }
                    iW2 = (i10 - sVar2.w0()) - Math.max(0, iW0);
                }
            }
            androidx.compose.ui.layout.s.a.P(aVar, sVar2, i16, i13, 0.0f, 4, null);
            androidx.compose.ui.layout.s.a.P(aVar, sVar3, f3.b.l(j10) - sVar3.E0(), (i10 - sVar3.w0()) / 2, 0.0f, 4, null);
            return y8.n0.f23721a;
        }
        iW2 = (i10 - sVar2.w0()) / 2;
        i13 = iW2;
        androidx.compose.ui.layout.s.a.P(aVar, sVar2, i16, i13, 0.0f, 4, null);
        androidx.compose.ui.layout.s.a.P(aVar, sVar3, f3.b.l(j10) - sVar3.E0(), (i10 - sVar3.w0()) / 2, 0.0f, 4, null);
        return y8.n0.f23721a;
    }

    @Override // h2.d0
    public int b(h2.m mVar, List list, int i10) {
        int size = list.size();
        int iR = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iR += ((h2.l) list.get(i11)).R(i10);
        }
        return iR;
    }

    @Override // h2.d0
    public h2.e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
        int iE;
        int i10;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            h2.b0 b0Var = (h2.b0) list.get(i11);
            if (m9.t.a(androidx.compose.ui.layout.h.a(b0Var), "navigationIcon")) {
                androidx.compose.ui.layout.s sVarT = b0Var.T(f3.b.d(j10, 0, 0, 0, 0, 14, null));
                int size2 = list.size();
                int i12 = 0;
                while (i12 < size2) {
                    h2.b0 b0Var2 = (h2.b0) list.get(i12);
                    if (m9.t.a(androidx.compose.ui.layout.h.a(b0Var2), "actionIcons")) {
                        androidx.compose.ui.layout.s sVarT2 = b0Var2.T(f3.b.d(j10, 0, 0, 0, 0, 14, null));
                        int iL = f3.b.l(j10) == Integer.MAX_VALUE ? f3.b.l(j10) : s9.g.e((f3.b.l(j10) - sVarT.E0()) - sVarT2.E0(), 0);
                        int size3 = list.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            h2.b0 b0Var3 = (h2.b0) list.get(i13);
                            if (m9.t.a(androidx.compose.ui.layout.h.a(b0Var3), "title")) {
                                androidx.compose.ui.layout.s sVarT3 = b0Var3.T(f3.b.d(j10, 0, iL, 0, 0, 12, null));
                                int iL0 = sVarT3.l0(h2.b.b()) != Integer.MIN_VALUE ? sVarT3.l0(h2.b.b()) : 0;
                                float fB = this.f18841a.b();
                                int iB = Float.isNaN(fB) ? 0 : o9.a.b(fB);
                                int iMax = Math.max(lVar.b1(this.f18845e), sVarT3.w0());
                                if (f3.b.k(j10) == Integer.MAX_VALUE) {
                                    iE = iMax;
                                    i10 = iE;
                                } else {
                                    iE = s9.g.e(iB + iMax, 0);
                                    i10 = iMax;
                                }
                                return this.e(lVar, j10, iE, i10, sVarT, sVarT3, sVarT2, iL0);
                            }
                            i13++;
                        }
                        h3.a.e("Collection contains no element matching the predicate.");
                        throw new y8.k();
                    }
                    i12++;
                }
                h3.a.e("Collection contains no element matching the predicate.");
                throw new y8.k();
            }
        }
        h3.a.e("Collection contains no element matching the predicate.");
        throw new y8.k();
    }

    @Override // h2.d0
    public int d(h2.m mVar, List list, int i10) {
        Integer num;
        int iB1 = mVar.b1(this.f18845e);
        if (list.isEmpty()) {
            num = null;
        } else {
            Integer numValueOf = Integer.valueOf(((h2.l) list.get(0)).m0(i10));
            int iN = z8.u.n(list);
            int i11 = 1;
            if (1 <= iN) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((h2.l) list.get(i11)).m0(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iN) {
                        break;
                    }
                    i11++;
                }
            }
            num = numValueOf;
        }
        return Math.max(iB1, num != null ? num.intValue() : 0);
    }

    @Override // h2.d0
    public int h(h2.m mVar, List list, int i10) {
        Integer num;
        int iB1 = mVar.b1(this.f18845e);
        if (list.isEmpty()) {
            num = null;
        } else {
            Integer numValueOf = Integer.valueOf(((h2.l) list.get(0)).B(i10));
            int iN = z8.u.n(list);
            int i11 = 1;
            if (1 <= iN) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((h2.l) list.get(i11)).B(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iN) {
                        break;
                    }
                    i11++;
                }
            }
            num = numValueOf;
        }
        return Math.max(iB1, num != null ? num.intValue() : 0);
    }

    @Override // h2.d0
    public int i(h2.m mVar, List list, int i10) {
        int size = list.size();
        int iS = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iS += ((h2.l) list.get(i11)).S(i10);
        }
        return iS;
    }

    private p3(u0.g gVar, z.d.m mVar, k1.e.b bVar, int i10, float f10) {
        this.f18841a = gVar;
        this.f18842b = mVar;
        this.f18843c = bVar;
        this.f18844d = i10;
        this.f18845e = f10;
    }
}
