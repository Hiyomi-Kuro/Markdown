package q2;

import p.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final k a(m mVar) {
        k kVarC = mVar.c();
        if (kVarC != null && kVarC.x() && !kVarC.w()) {
            kVarC = kVarC.p();
            l0 l0Var = new l0(mVar.k().size());
            l0Var.q(mVar.k());
            while (l0Var.h()) {
                m mVar2 = (m) l0Var.B(l0Var.f15389b - 1);
                k kVarC2 = mVar2.c();
                if (kVarC2 != null && !kVarC2.x()) {
                    kVarC.y(kVarC2);
                    if (!kVarC2.w()) {
                        l0Var.q(mVar2.k());
                    }
                }
            }
        }
        return kVarC;
    }
}
