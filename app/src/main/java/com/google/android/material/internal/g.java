package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f8204n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f8205o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Constructor f8206p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Object f8207q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f8208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f8209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8210c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8212e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8219l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8211d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f8213f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8214g = IntCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f8215h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f8216i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8217j = f8204n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8218k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f8220m = null;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends Exception {
        a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f8204n = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private g(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f8208a = charSequence;
        this.f8209b = textPaint;
        this.f8210c = i10;
        this.f8212e = charSequence.length();
    }

    private void b() throws a {
        if (f8205o) {
            return;
        }
        try {
            f8207q = this.f8219l && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f8206p = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f8205o = true;
        } catch (Exception e10) {
            throw new a(e10);
        }
    }

    public static g c(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new g(charSequence, textPaint, i10);
    }

    public StaticLayout a() throws a {
        if (this.f8208a == null) {
            this.f8208a = "";
        }
        int iMax = Math.max(0, this.f8210c);
        CharSequence charSequenceEllipsize = this.f8208a;
        if (this.f8214g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f8209b, iMax, this.f8220m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f8212e);
        this.f8212e = iMin;
        if (Build.VERSION.SDK_INT < 23) {
            b();
            try {
                return (StaticLayout) ((Constructor) e4.h.g(f8206p)).newInstance(charSequenceEllipsize, Integer.valueOf(this.f8211d), Integer.valueOf(this.f8212e), this.f8209b, Integer.valueOf(iMax), this.f8213f, e4.h.g(f8207q), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f8218k), null, Integer.valueOf(iMax), Integer.valueOf(this.f8214g));
            } catch (Exception e10) {
                throw new a(e10);
            }
        }
        if (this.f8219l && this.f8214g == 1) {
            this.f8213f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f8211d, iMin, this.f8209b, iMax);
        builderObtain.setAlignment(this.f8213f);
        builderObtain.setIncludePad(this.f8218k);
        builderObtain.setTextDirection(this.f8219l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f8220m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f8214g);
        float f10 = this.f8215h;
        if (f10 != 0.0f || this.f8216i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f8216i);
        }
        if (this.f8214g > 1) {
            builderObtain.setHyphenationFrequency(this.f8217j);
        }
        return builderObtain.build();
    }

    public g d(Layout.Alignment alignment) {
        this.f8213f = alignment;
        return this;
    }

    public g e(TextUtils.TruncateAt truncateAt) {
        this.f8220m = truncateAt;
        return this;
    }

    public g f(int i10) {
        this.f8217j = i10;
        return this;
    }

    public g g(boolean z10) {
        this.f8218k = z10;
        return this;
    }

    public g h(boolean z10) {
        this.f8219l = z10;
        return this;
    }

    public g i(float f10, float f11) {
        this.f8215h = f10;
        this.f8216i = f11;
        return this;
    }

    public g j(int i10) {
        this.f8214g = i10;
        return this;
    }

    public g k(h hVar) {
        return this;
    }
}
