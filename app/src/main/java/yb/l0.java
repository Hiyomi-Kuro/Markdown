package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l0 {
    public static final i0 a(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        l2 l2VarW0 = r0Var.W0();
        m9.t.c(l2VarW0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (i0) l2VarW0;
    }

    public static final boolean b(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        return r0Var.W0() instanceof i0;
    }

    public static final c1 c(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        l2 l2VarW0 = r0Var.W0();
        if (l2VarW0 instanceof i0) {
            return ((i0) l2VarW0).b1();
        }
        if (l2VarW0 instanceof c1) {
            return (c1) l2VarW0;
        }
        throw new y8.t();
    }

    public static final c1 d(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        l2 l2VarW0 = r0Var.W0();
        if (l2VarW0 instanceof i0) {
            return ((i0) l2VarW0).c1();
        }
        if (l2VarW0 instanceof c1) {
            return (c1) l2VarW0;
        }
        throw new y8.t();
    }
}
