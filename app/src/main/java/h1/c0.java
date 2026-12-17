package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f11351a = new Object();

    public static final Object b() {
        return f11351a;
    }

    public static final b0 a(int i10, l9.l lVar) {
        if (i10 == 0) {
            return new b0();
        }
        a1.f.a aVarBuilder = a1.a.a().builder();
        for (int i11 = 0; i11 < i10; i11++) {
            aVarBuilder.add(lVar.m(Integer.valueOf(i11)));
        }
        return new b0(aVarBuilder.build());
    }

    public static final boolean f(k0 k0Var, int i10, a1.f fVar, boolean z10) {
        boolean z11;
        synchronized (f11351a) {
            try {
                if (k0Var.j() == i10) {
                    k0Var.l(fVar);
                    z11 = true;
                    if (z10) {
                        k0Var.n(k0Var.k() + 1);
                    }
                    k0Var.m(k0Var.j() + 1);
                } else {
                    z11 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z11;
    }

    public static final k0 g(b0 b0Var) {
        o0 o0VarE = b0Var.e();
        m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (k0) w.e0((k0) o0VarE, b0Var);
    }

    public static final int h(b0 b0Var) {
        o0 o0VarE = b0Var.e();
        m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((k0) w.K((k0) o0VarE)).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void j() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public static final boolean k(b0 b0Var, l9.l lVar) {
        int iJ;
        a1.f fVarI;
        Object objM;
        l lVarC;
        boolean zF;
        do {
            synchronized (f11351a) {
                o0 o0VarE = b0Var.e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f.a aVarBuilder = fVarI.builder();
            objM = lVar.m(aVarBuilder);
            a1.f fVarBuild = aVarBuilder.build();
            if (m9.t.a(fVarBuild, fVarI)) {
                break;
            }
            o0 o0VarE2 = b0Var.e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = f((k0) w.p0(k0Var2, b0Var, lVarC), iJ, fVarBuild, true);
            }
            w.X(lVarC, b0Var);
        } while (!zF);
        return ((Boolean) objM).booleanValue();
    }

    public static final o0 l(b0 b0Var, a1.f fVar) {
        l lVarM = w.M();
        k0 k0Var = new k0(lVarM.i(), fVar);
        if (!(lVarM instanceof b)) {
            k0Var.g(new k0(r.c(1), fVar));
        }
        return k0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
        }
    }
}
