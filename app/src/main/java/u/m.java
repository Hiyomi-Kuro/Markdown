package u;
import static u.q.k2;

/** Recovered from Lu/m.smali. */
public final class m implements l9.l {
    public final boolean p;
    public final r1.d1 q;
    public final long r;
    public final float s;
    public final float t;
    public final long u;
    public final long v;
    public final t1.m w;

    public m(boolean z10, r1.d1 d1Var, long j10, float f10, float f11, long j11, long j12, t1.m mVar) {
        this.p = z10;
        this.q = d1Var;
        this.r = j10;
        this.s = f10;
        this.t = f11;
        this.u = j11;
        this.v = j12;
        this.w = mVar;
    }

    @Override
    public Object m(Object obj) {
        return k2(this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, (t1.c) obj);
    }
}
