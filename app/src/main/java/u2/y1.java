package u2;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f20194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextPaint f20197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextDirectionHeuristic f20199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Layout.Alignment f20200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f20201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextUtils.TruncateAt f20202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f20203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f20204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f20205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f20206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f20207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f20208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f20209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f20210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f20211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f20212s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f20213t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f20214u;

    public y1(CharSequence charSequence, int i10, int i11, TextPaint textPaint, int i12, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, float f10, float f11, int i15, boolean z10, boolean z11, int i16, int i17, int i18, int i19, int[] iArr, int[] iArr2) {
        this.f20194a = charSequence;
        this.f20195b = i10;
        this.f20196c = i11;
        this.f20197d = textPaint;
        this.f20198e = i12;
        this.f20199f = textDirectionHeuristic;
        this.f20200g = alignment;
        this.f20201h = i13;
        this.f20202i = truncateAt;
        this.f20203j = i14;
        this.f20204k = f10;
        this.f20205l = f11;
        this.f20206m = i15;
        this.f20207n = z10;
        this.f20208o = z11;
        this.f20209p = i16;
        this.f20210q = i17;
        this.f20211r = i18;
        this.f20212s = i19;
        this.f20213t = iArr;
        this.f20214u = iArr2;
        if (!(i10 >= 0 && i10 <= i11)) {
            z2.a.a("invalid start value");
        }
        if (!(i11 >= 0 && i11 <= charSequence.length())) {
            z2.a.a("invalid end value");
        }
        if (!(i13 >= 0)) {
            z2.a.a("invalid maxLines value");
        }
        if (!(i12 >= 0)) {
            z2.a.a("invalid width value");
        }
        if (!(i14 >= 0)) {
            z2.a.a("invalid ellipsizedWidth value");
        }
        if (f10 >= 0.0f) {
            return;
        }
        z2.a.a("invalid lineSpacingMultiplier value");
    }

    public final Layout.Alignment a() {
        return this.f20200g;
    }

    public final int b() {
        return this.f20209p;
    }

    public final TextUtils.TruncateAt c() {
        return this.f20202i;
    }

    public final int d() {
        return this.f20203j;
    }

    public final int e() {
        return this.f20196c;
    }

    public final int f() {
        return this.f20212s;
    }

    public final boolean g() {
        return this.f20207n;
    }

    public final int h() {
        return this.f20206m;
    }

    public final int[] i() {
        return this.f20213t;
    }

    public final int j() {
        return this.f20210q;
    }

    public final int k() {
        return this.f20211r;
    }

    public final float l() {
        return this.f20205l;
    }

    public final float m() {
        return this.f20204k;
    }

    public final int n() {
        return this.f20201h;
    }

    public final TextPaint o() {
        return this.f20197d;
    }

    public final int[] p() {
        return this.f20214u;
    }

    public final int q() {
        return this.f20195b;
    }

    public final CharSequence r() {
        return this.f20194a;
    }

    public final TextDirectionHeuristic s() {
        return this.f20199f;
    }

    public final boolean t() {
        return this.f20208o;
    }

    public final int u() {
        return this.f20198e;
    }
}
