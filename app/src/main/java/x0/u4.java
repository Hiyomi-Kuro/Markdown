package x0;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u4 extends h1.n0 implements b2, h1.x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f22915q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a extends h1.o0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f22916c;

        public a(long j10, float f10) {
            super(j10);
            this.f22916c = f10;
        }

        @Override // h1.o0
        public void c(h1.o0 o0Var) {
            m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.f22916c = ((a) o0Var).f22916c;
        }

        @Override // h1.o0
        public h1.o0 d(long j10) {
            return new a(j10, this.f22916c);
        }

        public final float i() {
            return this.f22916c;
        }

        public final void j(float f10) {
            this.f22916c = f10;
        }
    }

    public u4(float f10) {
        h1.l lVarM = h1.w.M();
        a aVar = new a(lVarM.i(), f10);
        if (!(lVarM instanceof h1.b)) {
            aVar.g(new a(h1.r.c(1), f10));
        }
        this.f22915q = aVar;
    }

    @Override // x0.b2, x0.c1
    public float b() {
        return ((a) h1.w.e0(this.f22915q, this)).i();
    }

    @Override // h1.x
    public z4 c() {
        return a5.n();
    }

    @Override // h1.m0
    public h1.o0 e() {
        return this.f22915q;
    }

    @Override // x0.b2
    public void g(float f10) {
        h1.l lVarC;
        a aVar = (a) h1.w.K(this.f22915q);
        float fI = aVar.i();
        if (Build.VERSION.SDK_INT >= 23) {
            if (fI == f10) {
                return;
            }
        } else if (!f1.i.a(fI) && !f1.i.a(f10) && fI == f10) {
            return;
        }
        a aVar2 = this.f22915q;
        synchronized (h1.w.O()) {
            lVarC = h1.l.f11412e.c();
            ((a) h1.w.Z(aVar2, this, lVarC, aVar)).j(f10);
            y8.n0 n0Var = y8.n0.f23721a;
        }
        h1.w.X(lVarC, this);
    }

    @Override // x0.b2, x0.n5
    public /* synthetic */ Float getValue() {
        return a2.a(this);
    }

    @Override // x0.b2
    public /* synthetic */ void o(float f10) {
        a2.c(this, f10);
    }

    @Override // h1.m0
    public void p(h1.o0 o0Var) {
        m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f22915q = (a) o0Var;
    }

    @Override // h1.n0, h1.m0
    public h1.o0 r(h1.o0 o0Var, h1.o0 o0Var2, h1.o0 o0Var3) {
        m9.t.c(o0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        m9.t.c(o0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        float fI = ((a) o0Var2).i();
        float fI2 = ((a) o0Var3).i();
        if (Build.VERSION.SDK_INT >= 23) {
            if (fI == fI2) {
                return o0Var2;
            }
            return null;
        }
        if (f1.i.a(fI) || f1.i.a(fI2) || fI != fI2) {
            return null;
        }
        return o0Var2;
    }

    @Override // x0.g2
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        o(((Number) obj).floatValue());
    }

    public String toString() {
        return "MutableFloatState(value=" + ((a) h1.w.K(this.f22915q)).i() + ")@" + hashCode();
    }

}
