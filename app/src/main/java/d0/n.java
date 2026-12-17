package d0;

import l9.p;

/* Recovered from the exact constructor and invoke bridge in d0/n.smali. */
public final class n implements p {
    public final String p;
    public final k1.n q;
    public final t2.__NativeAlias_x2_2a5bd0 r;
    public final l9.l s;
    public final int t;
    public final boolean u;
    public final int v;
    public final int w;
    public final r1.__NativeAlias_q1_5573e3 x;
    public final int y;
    public final int z;

    public n(String p, k1.n q, t2.__NativeAlias_x2_2a5bd0 r, l9.l s,
            int t, boolean u, int v, int w, r1.__NativeAlias_q1_5573e3 x,
            a2 ignored, int y, int z) {
        this.p = p;
        this.q = q;
        this.r = r;
        this.s = s;
        this.t = t;
        this.u = u;
        this.v = v;
        this.w = w;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public final Object u(Object composer, Object changed) {
        return o.c(this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w,
                this.x, null, this.y, this.z, (x0.o) composer, ((Integer) changed).intValue());
    }
}
