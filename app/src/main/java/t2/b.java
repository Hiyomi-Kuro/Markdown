package t2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.Spliterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r1.j3;
import r1.p3;
import r1.t3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b3.e f19137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f19140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u2.b2 f19141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CharSequence f19142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f19143g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19144a;

        static {
            int[] iArr = new int[e3.i.values().length];
            try {
                iArr[e3.i.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e3.i.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19144a = iArr;
        }
    }

    public /* synthetic */ b(b3.e eVar, int i10, int i11, long j10, m9.k kVar) {
        this(eVar, i10, i11, j10);
    }

    private final u2.b2 F(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence) {
        return new u2.b2(charSequence, c(), K(), i10, truncateAt, this.f19137a.i(), 1.0f, 0.0f, b3.c.b(this.f19137a.h()), true, i12, i14, i15, i16, i13, i11, null, null, this.f19137a.g(), 196736, null);
    }

    static /* synthetic */ u2.b2 G(b bVar, int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence, int i17, Object obj) {
        return bVar.F(i10, i11, truncateAt, i12, i13, i14, i15, i16, (i17 & Spliterator.NONNULL) != 0 ? bVar.f19142f : charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(q2 q2Var, RectF rectF, RectF rectF2) {
        return q2Var.a(p3.f(rectF), p3.f(rectF2));
    }

    private final d3.d[] J(u2.b2 b2Var) {
        if (!(b2Var.G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceG = b2Var.G();
        m9.t.c(charSequenceG, "null cannot be cast to non-null type android.text.Spanned");
        if (!L((Spanned) charSequenceG, d3.d.class)) {
            return null;
        }
        CharSequence charSequenceG2 = b2Var.G();
        m9.t.c(charSequenceG2, "null cannot be cast to non-null type android.text.Spanned");
        return (d3.d[]) ((Spanned) charSequenceG2).getSpans(0, b2Var.G().length(), d3.d.class);
    }

    private final boolean L(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void M(r1.g1 g1Var) {
        Canvas canvasD = r1.e0.d(g1Var);
        if (z()) {
            canvasD.save();
            canvasD.clipRect(0.0f, 0.0f, c(), a());
        }
        this.f19141e.L(canvasD);
        if (z()) {
            canvasD.restore();
        }
    }

    @Override // t2.w
    public int A(float f10) {
        return this.f19141e.r((int) f10);
    }

    @Override // t2.w
    public j3 B(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f19142f.length())) {
            __nativeprobe.T2ErrorBridge.illegalArgument("start(" + i10 + ") or end(" + i11 + ") is out of range [0.." + this.f19142f.length() + "], or start > end!");
        }
        Path path = new Path();
        this.f19141e.F(i10, i11, path);
        return r1.u0.c(path);
    }

    @Override // t2.w
    public float C(int i10, boolean z10) {
        return z10 ? u2.b2.B(this.f19141e, i10, false, 2, null) : u2.b2.E(this.f19141e, i10, false, 2, null);
    }

    @Override // t2.w
    public float D(int i10) {
        return this.f19141e.t(i10);
    }

    public float H(int i10) {
        return this.f19141e.k(i10);
    }

    public final b3.i K() {
        return this.f19137a.j();
    }

    @Override // t2.w
    public float a() {
        return this.f19141e.f();
    }

    @Override // t2.w
    public float b() {
        return this.f19137a.b();
    }

    @Override // t2.w
    public float c() {
        return f3.b.l(this.f19140d);
    }

    @Override // t2.w
    public float d() {
        return this.f19137a.d();
    }

    @Override // t2.w
    public void e(long j10, float[] fArr, int i10) {
        this.f19141e.a(t2.v2.l(j10), t2.v2.k(j10), fArr, i10);
    }

    @Override // t2.w
    public e3.i f(int i10) {
        return this.f19141e.z(this.f19141e.q(i10)) == 1 ? e3.i.Ltr : e3.i.Rtl;
    }

    @Override // t2.w
    public float g(int i10) {
        return this.f19141e.w(i10);
    }

    @Override // t2.w
    public float h() {
        return H(u() - 1);
    }

    @Override // t2.w
    public q1.g i(int i10) {
        if (!(i10 >= 0 && i10 <= this.f19142f.length())) {
            __nativeprobe.T2ErrorBridge.illegalArgument("offset(" + i10 + ") is out of bounds [0," + this.f19142f.length() + ']');
        }
        float fB = u2.b2.B(this.f19141e, i10, false, 2, null);
        int iQ = this.f19141e.q(i10);
        return new q1.g(fB, this.f19141e.w(iQ), fB, this.f19141e.l(iQ));
    }

    @Override // t2.w
    public long j(int i10) {
        return migration.probe.alias.__NativeAliasT2RootV2.lineRange(this.f19141e.I(), i10);
    }

    @Override // t2.w
    public int k(int i10) {
        return this.f19141e.q(i10);
    }

    @Override // t2.w
    public float l() {
        return H(0);
    }

    @Override // t2.w
    public void m(r1.g1 g1Var, long j10, t3 t3Var, e3.k kVar, t1.h hVar, int i10) {
        int iC = K().c();
        b3.i iVarK = K();
        iVarK.h(j10);
        iVarK.j(t3Var);
        iVarK.k(kVar);
        iVarK.i(hVar);
        iVarK.e(i10);
        M(g1Var);
        K().e(iC);
    }

    @Override // t2.w
    public e3.i n(int i10) {
        return this.f19141e.K(i10) ? e3.i.Rtl : e3.i.Ltr;
    }

    @Override // t2.w
    public float o(int i10) {
        return this.f19141e.l(i10);
    }

    @Override // t2.w
    public int p(long j10) {
        return this.f19141e.y(this.f19141e.r((int) Float.intBitsToFloat((int) (4294967295L & j10))), Float.intBitsToFloat((int) (j10 >> 32)));
    }

    @Override // t2.w
    public q1.g q(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f19142f.length()) {
            z10 = true;
        }
        if (!z10) {
            __nativeprobe.T2ErrorBridge.illegalArgument("offset(" + i10 + ") is out of bounds [0," + this.f19142f.length() + ')');
        }
        RectF rectFC = this.f19141e.c(i10);
        return new q1.g(rectFC.left, rectFC.top, rectFC.right, rectFC.bottom);
    }

    @Override // t2.w
    public List r() {
        return this.f19143g;
    }

    @Override // t2.w
    public int s(int i10) {
        return this.f19141e.v(i10);
    }

    @Override // t2.w
    public int t(int i10, boolean z10) {
        return z10 ? this.f19141e.x(i10) : this.f19141e.p(i10);
    }

    @Override // t2.w
    public int u() {
        return this.f19141e.m();
    }

    @Override // t2.w
    public float v(int i10) {
        return this.f19141e.u(i10);
    }

    @Override // t2.w
    public float w(int i10) {
        return this.f19141e.s(i10);
    }

    @Override // t2.w
    public long x(q1.g gVar, int i10, final q2 q2Var) {
        int[] iArrC = this.f19141e.C(p3.c(gVar), c.r(i10), new l9.p() { // from class: t2.a
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Boolean.valueOf(b.I(q2Var, (RectF) obj, (RectF) obj2));
            }
        });
        return iArrC == null ? v2.f19282b.a() : t2.w2.b(iArrC[0], iArrC[1]);
    }

    @Override // t2.w
    public void y(r1.g1 g1Var, r1.d1 d1Var, float f10, t3 t3Var, e3.k kVar, t1.h hVar, int i10) {
        int iC = K().c();
        b3.i iVarK = K();
        float fC = c();
        iVarK.f(d1Var, q1.k.d((((long) Float.floatToRawIntBits(a())) & 4294967295L) | (Float.floatToRawIntBits(fC) << 32)), f10);
        iVarK.j(t3Var);
        iVarK.k(kVar);
        iVarK.i(hVar);
        iVarK.e(i10);
        M(g1Var);
        K().e(iC);
    }

    @Override // t2.w
    public boolean z() {
        return this.f19141e.d();
    }

    private b(b3.e eVar, int i10, int i11, long j10) {
        TextUtils.TruncateAt truncateAt;
        u2.b2 b2VarG;
        int i12;
        int i13;
        int i14;
        boolean z10;
        b bVar;
        d3.d[] dVarArrJ;
        CharSequence charSequence;
        Spanned spanned;
        ArrayList arrayList;
        int i15;
        List listL;
        int spanEnd;
        int iQ;
        boolean z11;
        boolean z12;
        boolean z13;
        q1.g gVar;
        float fC;
        float fK;
        int iB;
        float fW;
        float fB;
        float fK2;
        Iterator itA;
        this.f19137a = eVar;
        this.f19138b = i10;
        this.f19139c = i11;
        this.f19140d = j10;
        if (!(f3.b.m(j10) == 0 && f3.b.n(j10) == 0)) {
            __nativeprobe.T2ErrorBridge.illegalArgument("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (!(i10 >= 1)) {
            __nativeprobe.T2ErrorBridge.illegalArgument("maxLines should be greater than 0");
        }
        __NativeAlias_x2_2a5bd0 x2VarH = eVar.h();
        e3.w.a aVar = e3.w.f9661a;
        CharSequence charSequenceJ = c.l(x2VarH, e3.w.g(i11, aVar.b())) ? c.a(eVar.f()) : eVar.f();
        this.f19142f = charSequenceJ;
        int iM = c.m(x2VarH.z());
        int iLayoutMode = e3.j.k(x2VarH.z(), e3.j.f9616b.c()) ? 1 : 0;
        int iO = c.o(x2VarH.v().c());
        int iN = c.n(e3.f.g(x2VarH.r()));
        int iP = c.p(e3.f.h(x2VarH.r()));
        int iQ2 = c.q(e3.f.i(x2VarH.r()));
        if (e3.w.g(i11, aVar.b())) {
            truncateAt = TextUtils.TruncateAt.END;
        } else if (e3.w.g(i11, aVar.c())) {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        } else if (e3.w.g(i11, aVar.d())) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            truncateAt = null;
        }
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        CharSequence charSequence2 = charSequenceJ;
        b2VarG = G(this, iM, iLayoutMode, truncateAt2, i10, iO, iN, iP, iQ2, null, Spliterator.NONNULL, null);
        if (Build.VERSION.SDK_INT < 35 || K().getLetterSpacing() == 0.0f || (!(e3.w.g(i11, aVar.d()) || e3.w.g(i11, aVar.c())) || b2VarG.n(0) <= 0)) {
            i12 = i10;
            i13 = 1;
        } else {
            int iO2 = b2VarG.o(0);
            i13 = 1;
            i12 = i10;
            b2VarG = F(iM, iLayoutMode, truncateAt2, i12, iO, iN, iP, iQ2, TextUtils.concat(charSequence2.subSequence(0, iO2), "…", charSequence2.subSequence(b2VarG.n(0) + iO2, charSequence2.length())));
        }
        if (e3.w.g(i11, aVar.b()) || b2VarG.f() <= f3.b.k(j10) || i12 <= i13) {
            i14 = 2;
            z10 = true;
            bVar = this;
            this.f19141e = b2VarG;
        } else {
            int iK = c.k(b2VarG, f3.b.k(j10));
            if (iK < 0 || iK == i12) {
                i14 = 2;
                z10 = true;
                bVar = this;
            } else {
                int iE = s9.g.e(iK, i13);
                i14 = 2;
                z10 = true;
                bVar = this;
                b2VarG = G(bVar, iM, iLayoutMode, truncateAt2, iE, iO, iN, iP, iQ2, null, Spliterator.NONNULL, null);
            }
            this.f19141e = b2VarG;
        }
        bVar.K().f(x2VarH.g(), q1.k.d((((long) Float.floatToRawIntBits(bVar.a())) & 4294967295L) | (((long) Float.floatToRawIntBits(bVar.c())) << 32)), x2VarH.d());
        dVarArrJ = bVar.J(bVar.f19141e);
        if (dVarArrJ != null) {
            itA = m9.c.a(dVarArrJ);
            while (itA.hasNext()) {
                ((d3.d) itA.next()).c(q1.k.d((((long) Float.floatToRawIntBits(bVar.a())) & 4294967295L) | (((long) Float.floatToRawIntBits(bVar.c())) << 32)));
            }
        }
        charSequence = bVar.f19142f;
        if (charSequence instanceof Spanned) {
            spanned = (Spanned) charSequence;
            Object[] spans = spanned.getSpans(0, charSequence.length(), migration.probe.alias.__NativeAliasT2RootW2.placeholderSpanClass());
            arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                Object jVar = obj;
                int spanStart = spanned.getSpanStart(jVar);
                spanEnd = spanned.getSpanEnd(jVar);
                iQ = bVar.f19141e.q(spanStart);
                if (iQ >= bVar.f19138b) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (bVar.f19141e.n(iQ) > 0 || spanEnd <= bVar.f19141e.v(iQ) + bVar.f19141e.o(iQ)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (spanEnd > bVar.f19141e.p(iQ)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z12 || z13 || z11) {
                    gVar = null;
                } else {
                    int i16 = a.f19144a[bVar.n(spanStart).ordinal()];
                    if (i16 == 1) {
                        fC = bVar.C(spanStart, z10);
                    } else {
                        if (i16 != i14) {
                            throw new y8.t();
                        }
                        fC = bVar.C(spanStart, z10) - migration.probe.alias.__NativeAliasT2RootW2.spanWidth(jVar);
                    }
                    float fD = migration.probe.alias.__NativeAliasT2RootW2.spanWidth(jVar) + fC;
                    u2.b2 b2Var = bVar.f19141e;
                    switch (migration.probe.alias.__NativeAliasT2RootW2.verticalAlignment(jVar)) {
                        case 0:
                            fK = b2Var.k(iQ);
                            iB = migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar);
                            fW = fK - iB;
                            gVar = new q1.g(fC, fW, fD, migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar) + fW);
                            break;
                        case 1:
                            fW = b2Var.w(iQ);
                            gVar = new q1.g(fC, fW, fD, migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar) + fW);
                            break;
                        case 2:
                            fK = b2Var.l(iQ);
                            iB = migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar);
                            fW = fK - iB;
                            gVar = new q1.g(fC, fW, fD, migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar) + fW);
                            break;
                        case 3:
                            fW = ((b2Var.w(iQ) + b2Var.l(iQ)) - migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar)) / i14;
                            gVar = new q1.g(fC, fW, fD, migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar) + fW);
                            break;
                        case 4:
                            fB = migration.probe.alias.__NativeAliasT2RootW2.fontMetrics(jVar).ascent;
                            fK2 = b2Var.k(iQ);
                            fW = fB + fK2;
                            gVar = new q1.g(fC, fW, fD, migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar) + fW);
                            break;
                        case 5:
                            fW = (migration.probe.alias.__NativeAliasT2RootW2.fontMetrics(jVar).descent + b2Var.k(iQ)) - migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar);
                            gVar = new q1.g(fC, fW, fD, migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar) + fW);
                            break;
                        case 6:
                            Paint.FontMetricsInt fontMetricsIntA = migration.probe.alias.__NativeAliasT2RootW2.fontMetrics(jVar);
                            fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar)) / i14;
                            fK2 = b2Var.k(iQ);
                            fW = fB + fK2;
                            gVar = new q1.g(fC, fW, fD, migration.probe.alias.__NativeAliasT2RootW2.spanHeight(jVar) + fW);
                            break;
                        default:
                            throw new IllegalStateException("unexpected verticalAlignment");
                    }
                }
                arrayList.add(gVar);
            }
            listL = arrayList;
        } else {
            listL = z8.u.l();
        }
        this.f19143g = listL;

    }
}
