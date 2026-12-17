package d0;

import java.util.Spliterator;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8742a = lc.p.E("H", 10);

    public static final long a(t2.__NativeAlias_x2_2a5bd0 x2Var, f3.e eVar, x2.h.b bVar, String str, int i10) {
        t2.w wVarA = t2.b0.a(str, x2Var, f3.c.b(0, 0, 0, 0, 15, null), eVar, bVar, (64 & 32) != 0 ? z8.u.l() : z8.u.l(), (64 & 64) != 0 ? z8.u.l() : null, (64 & Uuid.SIZE_BITS) != 0 ? IntCompanionObject.MAX_VALUE : i10, (64 & Spliterator.NONNULL) != 0 ? e3.w.f9661a.a() : e3.w.f9661a.a());
        return f3.t.c((((long) __NativeAlias_d2_98c4c2.a(wVarA.b())) << 32) | (((long) __NativeAlias_d2_98c4c2.a(wVarA.a())) & 4294967295L));
    }

    public static /* synthetic */ long b(t2.__NativeAlias_x2_2a5bd0 x2Var, f3.e eVar, x2.h.b bVar, String str, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str = f8742a;
        }
        if ((i11 & 16) != 0) {
            i10 = 1;
        }
        return a(x2Var, eVar, bVar, str, i10);
    }

    public static final q1.g c(t2.s2 s2Var, h2.q qVar, int i10, l9.a aVar) {
        q1.g gVarD;
        if (i10 < s2Var.l().j().length()) {
            gVarD = s2Var.d(i10);
        } else {
            gVarD = i10 != 0 ? s2Var.d(i10 - 1) : new q1.g(0.0f, 0.0f, 1.0f, (int) (((f3.t) aVar.b()).h() & 4294967295L));
        }
        long jH0 = qVar.h0(q1.e.e((((long) Float.floatToRawIntBits(gVarD.k())) & 4294967295L) | (((long) Float.floatToRawIntBits(gVarD.h())) << 32)));
        return q1.h.b(q1.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jH0 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jH0 & 4294967295L)))) & 4294967295L)), q1.k.d((4294967295L & ((long) Float.floatToRawIntBits(gVarD.e() - gVarD.k()))) | (((long) Float.floatToRawIntBits(gVarD.i() - gVarD.h())) << 32)));
    }

    public static final String d() {
        return f8742a;
    }
}
