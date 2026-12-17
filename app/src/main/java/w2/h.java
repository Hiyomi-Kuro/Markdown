package w2;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {
    private int A;
    private int B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f22046p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22047q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f22048r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f22049s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f22050t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f22051u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f22052v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22053w = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f22054x = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22055y = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f22056z = IntCompanionObject.MIN_VALUE;

    public h(float f10, int i10, int i11, boolean z10, boolean z11, float f11, boolean z12) {
        this.f22046p = f10;
        this.f22047q = i10;
        this.f22048r = i11;
        this.f22049s = z10;
        this.f22050t = z11;
        this.f22051u = f11;
        this.f22052v = z12;
        if ((0.0f <= f11 && f11 <= 1.0f) || f11 == -1.0f) {
            return;
        }
        z2.a.c("topRatio should be in [0..1] range or -1");
    }

    private final void a(Paint.FontMetricsInt fontMetricsInt) {
        int iA = i.a(fontMetricsInt);
        int iCeil = (int) Math.ceil(this.f22046p);
        int i10 = iCeil - iA;
        if (this.f22052v && i10 <= 0) {
            int i11 = fontMetricsInt.ascent;
            this.f22054x = i11;
            int i12 = fontMetricsInt.descent;
            this.f22055y = i12;
            this.f22053w = i11;
            this.f22056z = i12;
            this.A = 0;
            this.B = 0;
            return;
        }
        float fAbs = this.f22051u;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / i.a(fontMetricsInt);
        }
        int iCeil2 = (int) (i10 <= 0 ? Math.ceil(i10 * fAbs) : Math.ceil(i10 * (1.0f - fAbs)));
        int i13 = fontMetricsInt.descent;
        int i14 = iCeil2 + i13;
        this.f22055y = i14;
        int i15 = i14 - iCeil;
        this.f22054x = i15;
        if (this.f22049s) {
            i15 = fontMetricsInt.ascent;
        }
        this.f22053w = i15;
        if (this.f22050t) {
            i14 = i13;
        }
        this.f22056z = i14;
        this.A = fontMetricsInt.ascent - i15;
        this.B = i14 - i13;
    }

    public final h b(int i10, int i11, boolean z10) {
        return new h(this.f22046p, i10, i11, z10, this.f22050t, this.f22051u, this.f22052v);
    }

    public final int c() {
        return this.A;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        if (i.a(fontMetricsInt) <= 0) {
            return;
        }
        boolean z10 = i10 == this.f22047q;
        boolean z11 = i11 == this.f22048r;
        if (z10 && z11 && this.f22049s && this.f22050t) {
            return;
        }
        if (this.f22053w == Integer.MIN_VALUE) {
            a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z10 ? this.f22053w : this.f22054x;
        fontMetricsInt.descent = z11 ? this.f22056z : this.f22055y;
    }

    public final int d() {
        return this.B;
    }

    public final boolean e() {
        return this.f22050t;
    }
}
