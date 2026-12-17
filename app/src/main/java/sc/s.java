package sc;

import kotlin.jvm.internal.IntCompanionObject;
import oc.q1;
import tc.b0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f18377q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q qVar) {
            super(2);
            this.f18377q = qVar;
        }

        public final Integer a(int i10, c9.i.b bVar) {
            c9.i.c key = bVar.getKey();
            c9.i.b bVarC = this.f18377q.f18370t.c(key);
            if (key != q1.f15017k) {
                return Integer.valueOf(bVar != bVarC ? IntCompanionObject.MIN_VALUE : i10 + 1);
            }
            q1 q1Var = (q1) bVarC;
            m9.t.c(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            q1 q1VarB = s.b((q1) bVar, q1Var);
            if (q1VarB == q1Var) {
                if (q1Var != null) {
                    i10++;
                }
                return Integer.valueOf(i10);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + q1VarB + ", expected child of " + q1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (c9.i.b) obj2);
        }
    }

    public static final void a(q qVar, c9.i iVar) {
        if (((Number) iVar.U(0, new a(qVar))).intValue() == qVar.f18371u) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + qVar.f18370t + ",\n\t\tbut emission happened in " + iVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final q1 b(q1 q1Var, q1 q1Var2) {
        while (q1Var != null) {
            if (q1Var == q1Var2 || !(q1Var instanceof b0)) {
                return q1Var;
            }
            q1Var = q1Var.getParent();
        }
        return null;
    }
}
