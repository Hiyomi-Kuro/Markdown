package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_h3_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2891a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Outline f2892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r1.e3 f2893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r1.j3 f2894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r1.j3 f2895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r1.j3 f2898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q1.i f2899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f2900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f2902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r1.j3 f2904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r1.j3 f2905o;

    public __NativeAlias_h3_7ca6ee() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f2892b = outline;
        this.f2901k = q1.e.f16606b.c();
        this.f2902l = q1.k.f16627b.b();
    }

    private final boolean g(q1.i iVar, long j10, long j11, float f10) {
        if (iVar != null && q1.j.e(iVar)) {
            int i10 = (int) (j10 >> 32);
            if (iVar.e() == Float.intBitsToFloat(i10)) {
                int i11 = (int) (j10 & 4294967295L);
                if (iVar.g() == Float.intBitsToFloat(i11) && iVar.f() == Float.intBitsToFloat(i10) + Float.intBitsToFloat((int) (j11 >> 32)) && iVar.a() == Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j11 & 4294967295L)) && Float.intBitsToFloat((int) (iVar.h() >> 32)) == f10) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void i() {
        if (this.f2896f) {
            this.f2901k = q1.e.f16606b.c();
            this.f2900j = 0.0f;
            this.f2895e = null;
            this.f2896f = false;
            this.f2897g = false;
            r1.e3 e3Var = this.f2893c;
            if (e3Var == null || !this.f2903m || Float.intBitsToFloat((int) (this.f2902l >> 32)) <= 0.0f || Float.intBitsToFloat((int) (this.f2902l & 4294967295L)) <= 0.0f) {
                this.f2892b.setEmpty();
                return;
            }
            this.f2891a = true;
            if (e3Var instanceof r1.e3.b) {
                k(((r1.e3.b) e3Var).b());
            } else if (e3Var instanceof r1.e3.c) {
                l(((r1.e3.c) e3Var).b());
            } else {
                if (!(e3Var instanceof r1.e3.a)) {
                    throw new y8.t();
                }
                j(((r1.e3.a) e3Var).b());
            }
        }
    }

    private final void j(r1.j3 j3Var) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28 || j3Var.c()) {
            if (i10 >= 30) {
                i3.f2943a.a(this.f2892b, j3Var);
            } else {
                Outline outline = this.f2892b;
                if (!(j3Var instanceof r1.r0)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outline.setConvexPath(((r1.r0) j3Var).r());
            }
            this.f2897g = !this.f2892b.canClip();
        } else {
            this.f2891a = false;
            this.f2892b.setEmpty();
            this.f2897g = true;
        }
        this.f2895e = j3Var;
    }

    private final void k(q1.g gVar) {
        float fH = gVar.h();
        this.f2901k = q1.e.e((((long) Float.floatToRawIntBits(gVar.k())) & 4294967295L) | (Float.floatToRawIntBits(fH) << 32));
        float fI = gVar.i() - gVar.h();
        this.f2902l = q1.k.d((((long) Float.floatToRawIntBits(gVar.e() - gVar.k())) & 4294967295L) | (Float.floatToRawIntBits(fI) << 32));
        this.f2892b.setRect(Math.round(gVar.h()), Math.round(gVar.k()), Math.round(gVar.i()), Math.round(gVar.e()));
    }

    private final void l(q1.i iVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iVar.h() >> 32));
        float fE = iVar.e();
        this.f2901k = q1.e.e((((long) Float.floatToRawIntBits(iVar.g())) & 4294967295L) | (Float.floatToRawIntBits(fE) << 32));
        float fJ = iVar.j();
        this.f2902l = q1.k.d((((long) Float.floatToRawIntBits(iVar.d())) & 4294967295L) | (Float.floatToRawIntBits(fJ) << 32));
        if (q1.j.e(iVar)) {
            this.f2892b.setRoundRect(Math.round(iVar.e()), Math.round(iVar.g()), Math.round(iVar.f()), Math.round(iVar.a()), fIntBitsToFloat);
            this.f2900j = fIntBitsToFloat;
            return;
        }
        r1.j3 j3VarA = this.f2894d;
        if (j3VarA == null) {
            j3VarA = r1.u0.a();
            this.f2894d = j3VarA;
        }
        j3VarA.reset();
        r1.i3.c(j3VarA, iVar, null, 2, null);
        j(j3VarA);
    }

    public final void a(r1.g1 g1Var) {
        r1.j3 j3VarD = d();
        if (j3VarD != null) {
            r1.f1.b(g1Var, j3VarD, 0, 2, null);
            return;
        }
        float f10 = this.f2900j;
        if (f10 <= 0.0f) {
            r1.f1.c(g1Var, Float.intBitsToFloat((int) (this.f2901k >> 32)), Float.intBitsToFloat((int) (this.f2901k & 4294967295L)), Float.intBitsToFloat((int) (this.f2902l >> 32)) + Float.intBitsToFloat((int) (this.f2901k >> 32)), Float.intBitsToFloat((int) (this.f2902l & 4294967295L)) + Float.intBitsToFloat((int) (this.f2901k & 4294967295L)), 0, 16, null);
            return;
        }
        r1.j3 j3VarA = this.f2898h;
        q1.i iVar = this.f2899i;
        if (j3VarA == null || !g(iVar, this.f2901k, this.f2902l, f10)) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f2901k >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f2901k & 4294967295L));
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.f2901k >> 32)) + Float.intBitsToFloat((int) (this.f2902l >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (this.f2901k & 4294967295L)) + Float.intBitsToFloat((int) (this.f2902l & 4294967295L));
            float f11 = this.f2900j;
            q1.i iVarC = q1.j.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, q1.a.b((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L)));
            if (j3VarA == null) {
                j3VarA = r1.u0.a();
            } else {
                j3VarA.reset();
            }
            r1.i3.c(j3VarA, iVarC, null, 2, null);
            this.f2899i = iVarC;
            this.f2898h = j3VarA;
        }
        r1.f1.b(g1Var, j3VarA, 0, 2, null);
    }

    public final Outline b() {
        i();
        if (this.f2903m && this.f2891a) {
            return this.f2892b;
        }
        return null;
    }

    public final boolean c() {
        return this.f2896f;
    }

    public final r1.j3 d() {
        i();
        return this.f2895e;
    }

    public final boolean e() {
        return !this.f2897g;
    }

    public final boolean f(long j10) {
        r1.e3 e3Var;
        if (this.f2903m && (e3Var = this.f2893c) != null) {
            return j4.b(e3Var, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), this.f2904n, this.f2905o);
        }
        return true;
    }

    public final boolean h(r1.e3 e3Var, float f10, boolean z10, float f11, long j10) {
        this.f2892b.setAlpha(f10);
        boolean zA = m9.t.a(this.f2893c, e3Var);
        boolean z11 = !zA;
        if (!zA) {
            this.f2893c = e3Var;
            this.f2896f = true;
        }
        this.f2902l = j10;
        boolean z12 = e3Var != null && (z10 || f11 > 0.0f);
        if (this.f2903m != z12) {
            this.f2903m = z12;
            this.f2896f = true;
        }
        return z11;
    }
}
