package j2;

import g2.__NativeProbeChecks;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(w0 w0Var, h2.a aVar) {
        w0 w0VarM1 = w0Var.m1();
        if (!(w0VarM1 != null)) {
            __NativeProbeChecks.checkB("Child of " + w0Var + " cannot be null when calculating alignment line");
        }
        if (w0Var.r1().h().containsKey(aVar)) {
            Integer num = (Integer) w0Var.r1().h().get(aVar);
            return num != null ? num.intValue() : IntCompanionObject.MIN_VALUE;
        }
        int iL0 = w0VarM1.l0(aVar);
        if (iL0 == Integer.MIN_VALUE) {
            return IntCompanionObject.MIN_VALUE;
        }
        w0VarM1.K1(true);
        w0Var.J1(true);
        w0Var.H1();
        w0VarM1.K1(false);
        w0Var.J1(false);
        return iL0 + (aVar instanceof h2.k ? f3.p.h(w0VarM1.y1()) : f3.p.g(w0VarM1.y1()));
    }
}
