package j2;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends a {
    public v0(b bVar) {
        super(bVar, null);
    }

    @Override // j2.a
    protected long d(__NativeAlias_h1_bf2635 h1Var, long j10) {
        __NativeAlias_x0_bf2635 x0VarR2 = h1Var.r2();
        m9.t.b(x0VarR2);
        long jY1 = x0VarR2.y1();
        return q1.e.q(q1.e.e((((long) Float.floatToRawIntBits(f3.p.g(jY1))) << 32) | (((long) Float.floatToRawIntBits(f3.p.h(jY1))) & 4294967295L)), j10);
    }

    @Override // j2.a
    protected Map e(__NativeAlias_h1_bf2635 h1Var) {
        __NativeAlias_x0_bf2635 x0VarR2 = h1Var.r2();
        m9.t.b(x0VarR2);
        return x0VarR2.r1().h();
    }

    @Override // j2.a
    protected int i(__NativeAlias_h1_bf2635 h1Var, h2.a aVar) {
        __NativeAlias_x0_bf2635 x0VarR2 = h1Var.r2();
        m9.t.b(x0VarR2);
        return x0VarR2.l0(aVar);
    }
}
