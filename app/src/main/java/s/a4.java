package s;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q1.g f17605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f17606b;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        f17605a = new q1.g(0.5f, 0.5f, 0.5f, 0.5f);
        q2 q2VarQ = k3.Q(m9.s.f14427a);
        Float fValueOf2 = Float.valueOf(1.0f);
        y8.v vVarA = y8.c0.a(q2VarQ, fValueOf2);
        y8.v vVarA2 = y8.c0.a(k3.O(f3.t.f10015b), fValueOf2);
        y8.v vVarA3 = y8.c0.a(k3.N(f3.p.f10005b), fValueOf2);
        y8.v vVarA4 = y8.c0.a(k3.P(m9.m.f14419a), Float.valueOf(0.01f));
        y8.v vVarA5 = y8.c0.a(k3.S(q1.g.f16611e), fValueOf);
        y8.v vVarA6 = y8.c0.a(k3.T(q1.k.f16627b), fValueOf);
        y8.v vVarA7 = y8.c0.a(k3.R(q1.e.f16606b), fValueOf);
        q2 q2VarL = k3.L(f3.i.f9992q);
        Float fValueOf3 = Float.valueOf(0.1f);
        f17606b = z8.p0.l(vVarA, vVarA2, vVarA3, vVarA4, vVarA5, vVarA6, vVarA7, y8.c0.a(q2VarL, fValueOf3), y8.c0.a(k3.M(f3.k.f9997b), fValueOf3));
    }

    public static final float a(f3.i.a aVar) {
        return f3.i.m(0.1f);
    }

    public static final int b(m9.s sVar) {
        return 1;
    }

    public static final long c(f3.p.a aVar) {
        long j10 = 1;
        return f3.p.d((j10 & 4294967295L) | (j10 << 32));
    }

    public static final long d(f3.t.a aVar) {
        long j10 = 1;
        return f3.t.c((j10 & 4294967295L) | (j10 << 32));
    }

    public static final long e(q1.e.a aVar) {
        return q1.e.e((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
    }

    public static final long f(q1.k.a aVar) {
        return q1.k.d((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
    }

    public static final q1.g g(q1.g.a aVar) {
        return f17605a;
    }

    public static final Map h() {
        return f17606b;
    }
}
