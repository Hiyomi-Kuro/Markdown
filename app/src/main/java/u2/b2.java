package u2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f20124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextUtils.TruncateAt f20125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q0 f20128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private v2.i f20130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Layout f20131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f20132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f20133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f20134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f20135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f20136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f20137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint.FontMetricsInt f20138o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f20139p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final w2.h[] f20140q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f20141r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private o0 f20142s;

    public b2(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, q0 q0Var) {
        int i18;
        TextDirectionHeuristic textDirectionHeuristic;
        TextPaint textPaint2;
        Layout layoutA;
        this.f20124a = textPaint;
        this.f20125b = truncateAt;
        this.f20126c = z10;
        this.f20127d = z11;
        this.f20128e = q0Var;
        this.f20141r = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicK = d2.k(i11);
        Layout.Alignment alignmentA = z1.f20215a.a(i10);
        boolean z12 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, w2.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsE = q0Var.e();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            if (metricsE == null || q0Var.i() > f10 || z12) {
                this.f20137n = false;
                i18 = i12;
                textDirectionHeuristic = textDirectionHeuristicK;
                textPaint2 = textPaint;
                layoutA = v1.f20188a.a(charSequence, textPaint2, iCeil, 0, charSequence.length(), textDirectionHeuristic, alignmentA, i18, truncateAt, (int) Math.ceil(d10), f11, f12, i17, z10, z11, i13, i14, i15, i16, iArr, iArr2);
            } else {
                this.f20137n = true;
                layoutA = k.f20151a.a(charSequence, textPaint, iCeil, metricsE, alignmentA, z10, z11, truncateAt, iCeil);
                textPaint2 = textPaint;
                i18 = i12;
                textDirectionHeuristic = textDirectionHeuristicK;
            }
            this.f20131h = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i18);
            this.f20132i = iMin;
            int i19 = iMin - 1;
            this.f20129f = iMin >= i18 && (layoutA.getEllipsisCount(i19) > 0 || layoutA.getLineEnd(i19) != charSequence.length());
            long jL = d2.l(this);
            w2.h[] hVarArrJ = d2.j(this);
            this.f20140q = hVarArrJ;
            long jI = hVarArrJ != null ? d2.i(hVarArrJ) : d2.g();
            this.f20133j = Math.max(e2.c(jL), e2.c(jI));
            this.f20134k = Math.max(e2.b(jL), e2.b(jI));
            Paint.FontMetricsInt fontMetricsIntH = d2.h(this, textPaint2, textDirectionHeuristic, hVarArrJ);
            this.f20139p = fontMetricsIntH != null ? fontMetricsIntH.bottom - ((int) s(i19)) : 0;
            this.f20138o = fontMetricsIntH;
            this.f20135l = w2.d.b(layoutA, i19, null, 2, null);
            this.f20136m = w2.d.d(layoutA, i19, null, 2, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static /* synthetic */ float B(b2 b2Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return b2Var.A(i10, z10);
    }

    public static /* synthetic */ float E(b2 b2Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return b2Var.D(i10, z10);
    }

    private final float g(int i10) {
        if (i10 == this.f20132i - 1) {
            return this.f20135l + this.f20136m;
        }
        return 0.0f;
    }

    private final o0 j() {
        o0 o0Var = this.f20142s;
        if (o0Var != null) {
            m9.t.b(o0Var);
            return o0Var;
        }
        o0 o0Var2 = new o0(this.f20131h);
        this.f20142s = o0Var2;
        return o0Var2;
    }

    public final float A(int i10, boolean z10) {
        return j().c(i10, true, z10) + g(q(i10));
    }

    public final int[] C(RectF rectF, int i10, l9.p pVar) {
        return Build.VERSION.SDK_INT >= 34 ? f.f20146a.c(this, rectF, i10, pVar) : c2.d(this, this.f20131h, j(), rectF, i10, pVar);
    }

    public final float D(int i10, boolean z10) {
        return j().c(i10, false, z10) + g(q(i10));
    }

    public final void F(int i10, int i11, Path path) {
        this.f20131h.getSelectionPath(i10, i11, path);
        if (this.f20133j == 0 || path.isEmpty()) {
            return;
        }
        path.offset(0.0f, this.f20133j);
    }

    public final CharSequence G() {
        return this.f20131h.getText();
    }

    public final TextPaint H() {
        return this.f20124a;
    }

    public final v2.i I() {
        v2.i iVar = this.f20130g;
        if (iVar != null) {
            return iVar;
        }
        v2.i iVar2 = new v2.i(this.f20131h.getText(), 0, this.f20131h.getText().length(), this.f20124a.getTextLocale());
        this.f20130g = iVar2;
        return iVar2;
    }

    public final boolean J() {
        if (this.f20137n) {
            k kVar = k.f20151a;
            Layout layout = this.f20131h;
            m9.t.c(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return kVar.b((BoringLayout) layout);
        }
        v1 v1Var = v1.f20188a;
        Layout layout2 = this.f20131h;
        m9.t.c(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return v1Var.c((StaticLayout) layout2, this.f20127d);
    }

    public final boolean K(int i10) {
        return this.f20131h.isRtlCharAt(i10);
    }

    public final void L(Canvas canvas) {
        if (canvas.getClipBounds(this.f20141r)) {
            int i10 = this.f20133j;
            if (i10 != 0) {
                canvas.translate(0.0f, i10);
            }
            a2 a2Var = d2.e();
            a2Var.a(canvas);
            this.f20131h.draw(a2Var);
            int i11 = this.f20133j;
            if (i11 != 0) {
                canvas.translate(0.0f, (-1) * i11);
            }
        }
    }

    public final void a(int i10, int i11, float[] fArr, int i12) {
        float fD;
        float fE;
        int length = G().length();
        if (!(i10 >= 0)) {
            z2.a.a("startOffset must be > 0");
        }
        if (!(i10 < length)) {
            z2.a.a("startOffset must be less than text length");
        }
        if (!(i11 > i10)) {
            z2.a.a("endOffset must be greater than startOffset");
        }
        if (!(i11 <= length)) {
            z2.a.a("endOffset must be smaller or equal to text length");
        }
        if (!(fArr.length - i12 >= (i11 - i10) * 4)) {
            z2.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int iQ = q(i10);
        int iQ2 = q(i11 - 1);
        l0 l0Var = new l0(this);
        if (iQ > iQ2) {
            return;
        }
        int i13 = iQ;
        int i14 = i12;
        while (true) {
            int iV = v(i13);
            int iP = p(i13);
            int iMin = Math.min(i11, iP);
            float fW = w(i13);
            float fL = l(i13);
            boolean z10 = z(i13) == 1;
            for (int iMax = Math.max(i10, iV); iMax < iMin; iMax++) {
                boolean zK = K(iMax);
                if (z10 && !zK) {
                    fD = l0Var.b(iMax);
                    fE = l0Var.c(iMax + 1);
                } else if (z10 && zK) {
                    fE = l0Var.d(iMax);
                    fD = l0Var.e(iMax + 1);
                } else if (z10 || !zK) {
                    fD = l0Var.d(iMax);
                    fE = l0Var.e(iMax + 1);
                } else {
                    fE = l0Var.b(iMax);
                    fD = l0Var.c(iMax + 1);
                }
                fArr[i14] = fD;
                fArr[i14 + 1] = fW;
                fArr[i14 + 2] = fE;
                fArr[i14 + 3] = fL;
                i14 += 4;
            }
            if (i13 == iQ2) {
                return;
            } else {
                i13++;
            }
        }
    }

    public final void b(int i10, float[] fArr) {
        float fD;
        float fE;
        int iV = v(i10);
        int iP = p(i10);
        int i11 = 0;
        if (!(fArr.length >= (iP - iV) * 2)) {
            z2.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        l0 l0Var = new l0(this);
        boolean z10 = z(i10) == 1;
        while (iV < iP) {
            boolean zK = K(iV);
            if (z10 && !zK) {
                fD = l0Var.b(iV);
                fE = l0Var.c(iV + 1);
            } else if (z10 && zK) {
                fE = l0Var.d(iV);
                fD = l0Var.e(iV + 1);
            } else if (zK) {
                fE = l0Var.b(iV);
                fD = l0Var.c(iV + 1);
            } else {
                fD = l0Var.d(iV);
                fE = l0Var.e(iV + 1);
            }
            fArr[i11] = fD;
            fArr[i11 + 1] = fE;
            i11 += 2;
            iV++;
        }
    }

    public final RectF c(int i10) {
        int iQ = q(i10);
        float fW = w(iQ);
        float fL = l(iQ);
        boolean z10 = z(iQ) == 1;
        boolean zIsRtlCharAt = this.f20131h.isRtlCharAt(i10);
        float fD;
        float fD2;
        if (z10) {
            if (zIsRtlCharAt) {
                fD = D(i10, false);
                fD2 = D(i10 + 1, true);
            } else {
                fD = A(i10, false);
                fD2 = A(i10 + 1, true);
            }
        } else if (zIsRtlCharAt) {
            fD = A(i10, false);
            fD2 = A(i10 + 1, true);
        } else {
            fD = D(i10, false);
            fD2 = D(i10 + 1, true);
        }
        if (zIsRtlCharAt) {
            float f10 = fD;
            fD = fD2;
            fD2 = f10;
        }
        return new RectF(fD, fW, fD2, fL);
    }

    public final boolean d() {
        return this.f20129f;
    }

    public final boolean e() {
        return this.f20127d;
    }

    public final int f() {
        return (this.f20129f ? this.f20131h.getLineBottom(this.f20132i - 1) : this.f20131h.getHeight()) + this.f20133j + this.f20134k + this.f20139p;
    }

    public final boolean h() {
        return this.f20126c;
    }

    public final Layout i() {
        return this.f20131h;
    }

    public final float k(int i10) {
        return this.f20133j + ((i10 != this.f20132i + (-1) || this.f20138o == null) ? this.f20131h.getLineBaseline(i10) : w(i10) - this.f20138o.ascent);
    }

    public final float l(int i10) {
        if (i10 != this.f20132i - 1 || this.f20138o == null) {
            return this.f20133j + this.f20131h.getLineBottom(i10) + (i10 == this.f20132i + (-1) ? this.f20134k : 0);
        }
        return this.f20131h.getLineBottom(i10 - 1) + this.f20138o.bottom;
    }

    public final int m() {
        return this.f20132i;
    }

    public final int n(int i10) {
        return this.f20131h.getEllipsisCount(i10);
    }

    public final int o(int i10) {
        return this.f20131h.getEllipsisStart(i10);
    }

    public final int p(int i10) {
        return (d2.m(this.f20131h, i10) && this.f20125b == TextUtils.TruncateAt.END) ? this.f20131h.getText().length() : this.f20131h.getLineEnd(i10);
    }

    public final int q(int i10) {
        return this.f20131h.getLineForOffset(i10);
    }

    public final int r(int i10) {
        return this.f20131h.getLineForVertical(i10 - this.f20133j);
    }

    public final float s(int i10) {
        return l(i10) - w(i10);
    }

    public final float t(int i10) {
        return this.f20131h.getLineLeft(i10) + (i10 == this.f20132i + (-1) ? this.f20135l : 0.0f);
    }

    public final float u(int i10) {
        return this.f20131h.getLineRight(i10) + (i10 == this.f20132i + (-1) ? this.f20136m : 0.0f);
    }

    public final int v(int i10) {
        return this.f20131h.getLineStart(i10);
    }

    public final float w(int i10) {
        return this.f20131h.getLineTop(i10) + (i10 == 0 ? 0 : this.f20133j);
    }

    public final int x(int i10) {
        return (d2.m(this.f20131h, i10) && this.f20125b == TextUtils.TruncateAt.END) ? this.f20131h.getLineStart(i10) + this.f20131h.getEllipsisStart(i10) : j().e(i10);
    }

    public final int y(int i10, float f10) {
        return this.f20131h.getOffsetForHorizontal(i10, f10 + ((-1) * g(i10)));
    }

    public final int z(int i10) {
        return this.f20131h.getParagraphDirection(i10);
    }

    public /* synthetic */ b2(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, q0 q0Var, int i18, m9.k kVar) {
        this(charSequence, f10, textPaint,
                (i18 & 8) != 0 ? 0 : i10,
                (i18 & 16) != 0 ? null : truncateAt,
                (i18 & 32) != 0 ? 2 : i11,
                (i18 & 64) != 0 ? 1.0f : f11,
                (i18 & Uuid.SIZE_BITS) != 0 ? 0.0f : f12,
                (i18 & Spliterator.NONNULL) != 0 ? false : z10,
                (i18 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z11,
                (i18 & Spliterator.IMMUTABLE) != 0 ? IntCompanionObject.MAX_VALUE : i12,
                (i18 & 2048) != 0 ? 0 : i13,
                (i18 & 4096) != 0 ? 0 : i14,
                (i18 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? 0 : i15,
                (i18 & Spliterator.SUBSIZED) != 0 ? 0 : i16,
                (32768 & i18) != 0 ? 0 : i17,
                (65536 & i18) != 0 ? null : iArr,
                (131072 & i18) != 0 ? null : iArr2,
                (i18 & 262144) != 0
                        ? new q0(charSequence, textPaint, (i18 & 32) != 0 ? 2 : i11)
                        : q0Var);
    }
}
