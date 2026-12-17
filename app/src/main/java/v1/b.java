package v1;

import androidx.compose.ui.graphics.d;
import f3.v;
import l9.l;
import m9.t;
import q1.e;
import q1.h;
import q1.k;
import r1.g1;
import r1.g3;
import r1.q0;
import t1.g;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g3 f20783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f20785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f20786d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v f20787e = v.Ltr;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f20788f = new a(this);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l {
        final b owner;

        a(b owner) {
            super(1);
            this.owner = owner;
        }

        public final void a(g gVar) {
            this.owner.j(gVar);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((g) obj);
            return n0.f23721a;
        }
    }

    private final void d(float f10) {
        if (this.f20786d == f10) {
            return;
        }
        if (!a(f10)) {
            if (f10 == 1.0f) {
                g3 g3Var = this.f20783a;
                if (g3Var != null) {
                    g3Var.e(f10);
                }
                this.f20784b = false;
            } else {
                i().e(f10);
                this.f20784b = true;
            }
        }
        this.f20786d = f10;
    }

    private final void e(d dVar) {
        if (t.a(this.f20785c, dVar)) {
            return;
        }
        if (!b(dVar)) {
            if (dVar == null) {
                g3 g3Var = this.f20783a;
                if (g3Var != null) {
                    g3Var.d(null);
                }
                this.f20784b = false;
            } else {
                i().d(dVar);
                this.f20784b = true;
            }
        }
        this.f20785c = dVar;
    }

    private final void f(v vVar) {
        if (this.f20787e != vVar) {
            c(vVar);
            this.f20787e = vVar;
        }
    }

    private final g3 i() {
        g3 g3Var = this.f20783a;
        if (g3Var != null) {
            return g3Var;
        }
        g3 g3VarA = q0.a();
        this.f20783a = g3VarA;
        return g3VarA;
    }

    protected abstract boolean a(float f10);

    protected abstract boolean b(d dVar);

    protected boolean c(v vVar) {
        return false;
    }

    public final void g(g gVar, long j10, float f10, d dVar) {
        d(f10);
        e(dVar);
        f(gVar.getLayoutDirection());
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (gVar.c() >> 32)) - Float.intBitsToFloat(i10);
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gVar.c() & 4294967295L)) - Float.intBitsToFloat(i11);
        gVar.U0().f().f(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f10 > 0.0f) {
            try {
                if (Float.intBitsToFloat(i10) > 0.0f && Float.intBitsToFloat(i11) > 0.0f) {
                    if (this.f20784b) {
                        long jC = e.f16606b.c();
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
                        q1.g gVarB = h.b(jC, k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32)));
                        g1 g1VarI = gVar.U0().i();
                        try {
                            g1VarI.k(gVarB, i());
                            j(gVar);
                            g1VarI.q();
                        } catch (Throwable th) {
                            g1VarI.q();
                            throw th;
                        }
                    } else {
                        j(gVar);
                    }
                }
            } catch (Throwable th2) {
                gVar.U0().f().f(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        gVar.U0().f().f(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long h();

    protected abstract void j(g gVar);
}
