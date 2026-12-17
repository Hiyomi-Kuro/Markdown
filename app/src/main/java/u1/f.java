package u1;

import r1.e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final void a(t1.g gVar, c cVar) {
        cVar.h(gVar.U0().i(), gVar.U0().h());
    }

    public static final void b(c cVar, e3 e3Var) {
        if (e3Var instanceof e3.b) {
            e3.b bVar = (e3.b) e3Var;
            long jE = q1.e.e((((long) Float.floatToRawIntBits(bVar.b().h())) << 32) | (((long) Float.floatToRawIntBits(bVar.b().k())) & 4294967295L));
            q1.g gVarB = bVar.b();
            float fI = gVarB.i() - gVarB.h();
            q1.g gVarB2 = bVar.b();
            cVar.T(jE, q1.k.d((4294967295L & ((long) Float.floatToRawIntBits(gVarB2.e() - gVarB2.k()))) | (Float.floatToRawIntBits(fI) << 32)));
            return;
        }
        if (e3Var instanceof e3.a) {
            cVar.Q(((e3.a) e3Var).b());
            return;
        }
        if (!(e3Var instanceof e3.c)) {
            throw new y8.t();
        }
        e3.c cVar2 = (e3.c) e3Var;
        if (cVar2.c() != null) {
            cVar.Q(cVar2.c());
            return;
        }
        q1.i iVarB = cVar2.b();
        long jE2 = q1.e.e((((long) Float.floatToRawIntBits(iVarB.e())) << 32) | (((long) Float.floatToRawIntBits(iVarB.g())) & 4294967295L));
        float fJ = iVarB.j();
        cVar.Y(jE2, q1.k.d((4294967295L & ((long) Float.floatToRawIntBits(iVarB.d()))) | (Float.floatToRawIntBits(fJ) << 32)), Float.intBitsToFloat((int) (iVarB.b() >> 32)));
    }
}
