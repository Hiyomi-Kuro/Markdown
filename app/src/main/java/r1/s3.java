package r1;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s3 extends d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a4 f17210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f17212e;

    public s3() {
        super(null);
        this.f17211d = q1.k.f16627b.a();
    }

    private final a4 c() {
        a4 a4Var = this.f17210c;
        if (a4Var != null) {
            return a4Var;
        }
        a4 a4Var2 = new a4();
        this.f17210c = a4Var2;
        return a4Var2;
    }

    @Override // r1.d1
    public final void a(long j10, g3 g3Var, float f10) {
        a4 a4VarC = this.f17210c;
        if (a4VarC == null || !q1.k.f(this.f17211d, j10)) {
            if (q1.k.k(j10)) {
                this.f17210c = null;
                this.f17211d = q1.k.f16627b.a();
                a4VarC = null;
            } else {
                a4VarC = c();
                float[] fArr = this.f17212e;
                if (fArr != null) {
                    a4VarC.d(fArr);
                }
                a4VarC.c(b(j10));
                this.f17210c = a4VarC;
                this.f17211d = j10;
            }
        }
        long jA = g3Var.a();
        o1.a aVar = o1.f17182b;
        if (!o1.m(jA, aVar.a())) {
            g3Var.v(aVar.a());
        }
        if (!m9.t.a(g3Var.n(), a4VarC != null ? a4VarC.a() : null)) {
            g3Var.m(a4VarC != null ? a4VarC.a() : null);
        }
        if (g3Var.f() == f10) {
            return;
        }
        g3Var.e(f10);
    }

    public abstract Shader b(long j10);
}
