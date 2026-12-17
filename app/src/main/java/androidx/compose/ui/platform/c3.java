package androidx.compose.ui.platform;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.p f2814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Matrix f2815b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2819f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f2816c = r1.c3.c(null, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f2817d = r1.c3.c(null, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2820g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2821h = true;

    public c3(l9.p pVar) {
        this.f2814a = pVar;
    }

    public final float[] a(Object obj) {
        float[] fArr = this.f2817d;
        if (this.f2819f) {
            this.f2820g = a3.a(b(obj), fArr);
            this.f2819f = false;
        }
        if (this.f2820g) {
            return fArr;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArr = this.f2816c;
        if (!this.f2818e) {
            return fArr;
        }
        Matrix matrix = this.f2815b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f2815b = matrix;
        }
        this.f2814a.u(obj, matrix);
        r1.p0.b(fArr, matrix);
        this.f2818e = false;
        this.f2821h = r1.d3.a(fArr);
        return fArr;
    }

    public final void c() {
        this.f2818e = true;
        this.f2819f = true;
    }

    public final void d(Object obj, q1.c cVar) {
        float[] fArrB = b(obj);
        if (this.f2821h) {
            return;
        }
        r1.c3.g(fArrB, cVar);
    }

    public final long e(Object obj, long j10) {
        return !this.f2821h ? r1.c3.f(b(obj), j10) : j10;
    }

    public final void f(Object obj, q1.c cVar) {
        float[] fArrA = a(obj);
        if (fArrA == null) {
            cVar.g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            if (this.f2821h) {
                return;
            }
            r1.c3.g(fArrA, cVar);
        }
    }

    public final long g(Object obj, long j10) {
        float[] fArrA = a(obj);
        if (fArrA == null) {
            return q1.e.f16606b.a();
        }
        return !this.f2821h ? r1.c3.f(fArrA, j10) : j10;
    }

    public final void h() {
        this.f2818e = false;
        this.f2819f = false;
        this.f2821h = true;
        this.f2820g = true;
        r1.c3.h(this.f2816c);
        r1.c3.h(this.f2817d);
    }
}
