package n0;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.ui.platform.t4;
import d0.r3;
import r1.p3;
import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y1 f14676a = new y1();

    private y1() {
    }

    private final int c(HandwritingGesture handwritingGesture, l9.l lVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        lVar.m(new y2.a(fallbackText, 1));
        return 5;
    }

    private final int d(d0.__NativeAlias_p1_98c4c2 p1Var, DeleteGesture deleteGesture, t2.e eVar, l9.l lVar) {
        int iV = v(deleteGesture.getGranularity());
        long jR = z1.r(p1Var, p3.f(deleteGesture.getDeletionArea()), iV, t2.q2.f19254a.h());
        if (v2.h(jR)) {
            return f14676a.c(h1.a(deleteGesture), lVar);
        }
        f(jR, eVar, t2.m2.d(iV, t2.m2.f19236a.b()), lVar);
        return 1;
    }

    private final int e(d0.__NativeAlias_p1_98c4c2 p1Var, DeleteRangeGesture deleteRangeGesture, t2.e eVar, l9.l lVar) {
        int iV = v(deleteRangeGesture.getGranularity());
        long jS = z1.s(p1Var, p3.f(deleteRangeGesture.getDeletionStartArea()), p3.f(deleteRangeGesture.getDeletionEndArea()), iV, t2.q2.f19254a.h());
        if (v2.h(jS)) {
            return f14676a.c(h1.a(deleteRangeGesture), lVar);
        }
        f(jS, eVar, t2.m2.d(iV, t2.m2.f19236a.b()), lVar);
        return 1;
    }

    private final void f(long j10, t2.e eVar, boolean z10, l9.l lVar) {
        if (z10) {
            j10 = z1.j(j10, eVar);
        }
        lVar.m(z1.k(new y2.t0(v2.i(j10), v2.i(j10)), new y2.g(v2.j(j10), 0)));
    }

    private final int h(d0.__NativeAlias_p1_98c4c2 p1Var, InsertGesture insertGesture, t4 t4Var, l9.l lVar) {
        r3 r3VarN;
        t2.s2 s2VarF;
        if (t4Var == null) {
            return c(h1.a(insertGesture), lVar);
        }
        int iN = z1.n(p1Var, z1.z(insertGesture.getInsertionPoint()), t4Var);
        if (iN == -1 || !((r3VarN = p1Var.n()) == null || (s2VarF = r3VarN.f()) == null || !z1.t(s2VarF, iN))) {
            return c(h1.a(insertGesture), lVar);
        }
        i(iN, insertGesture.getTextToInsert(), lVar);
        return 1;
    }

    private final void i(int i10, String str, l9.l lVar) {
        lVar.m(z1.k(new y2.t0(i10, i10), new y2.a(str, 1)));
    }

    private final int j(d0.__NativeAlias_p1_98c4c2 p1Var, JoinOrSplitGesture joinOrSplitGesture, t2.e eVar, t4 t4Var, l9.l lVar) {
        r3 r3VarN;
        t2.s2 s2VarF;
        if (t4Var == null) {
            return c(h1.a(joinOrSplitGesture), lVar);
        }
        int iN = z1.n(p1Var, z1.z(joinOrSplitGesture.getJoinOrSplitPoint()), t4Var);
        if (iN == -1 || !((r3VarN = p1Var.n()) == null || (s2VarF = r3VarN.f()) == null || !z1.t(s2VarF, iN))) {
            return c(h1.a(joinOrSplitGesture), lVar);
        }
        long jY = z1.y(eVar, iN);
        if (v2.h(jY)) {
            i(v2.n(jY), " ", lVar);
        } else {
            f(jY, eVar, false, lVar);
        }
        return 1;
    }

    private final int k(d0.__NativeAlias_p1_98c4c2 p1Var, RemoveSpaceGesture removeSpaceGesture, t2.e eVar, t4 t4Var, l9.l lVar) {
        r3 r3VarN = p1Var.n();
        long jP = z1.p(r3VarN != null ? r3VarN.f() : null, z1.z(removeSpaceGesture.getStartPoint()), z1.z(removeSpaceGesture.getEndPoint()), p1Var.m(), t4Var);
        if (v2.h(jP)) {
            return f14676a.c(h1.a(removeSpaceGesture), lVar);
        }
        final m9.m0 m0Var = new m9.m0();
        m0Var.f14420p = -1;
        final m9.m0 m0Var2 = new m9.m0();
        m0Var2.f14420p = -1;
        String strF = new lc.n("\\s+").f(w2.e(eVar, jP), new l9.l() { // from class: n0.x1
            @Override // l9.l
            public final Object m(Object obj) {
                return y1.l(m0Var, m0Var2, (lc.k) obj);
            }
        });
        if (m0Var.f14420p == -1 || m0Var2.f14420p == -1) {
            return c(h1.a(removeSpaceGesture), lVar);
        }
        int iN = v2.n(jP) + m0Var.f14420p;
        int iN2 = v2.n(jP) + m0Var2.f14420p;
        String strSubstring = strF.substring(m0Var.f14420p, strF.length() - (v2.j(jP) - m0Var2.f14420p));
        m9.t.d(strSubstring, "substring(...)");
        lVar.m(z1.k(new y2.t0(iN, iN2), new y2.a(strSubstring, 1)));
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(m9.m0 m0Var, m9.m0 m0Var2, lc.k kVar) {
        if (m0Var.f14420p == -1) {
            m0Var.f14420p = kVar.c().h();
        }
        m0Var2.f14420p = kVar.c().j() + 1;
        return "";
    }

    private final int m(d0.__NativeAlias_p1_98c4c2 p1Var, SelectGesture selectGesture, p0.n2 n2Var, l9.l lVar) {
        long jR = z1.r(p1Var, p3.f(selectGesture.getSelectionArea()), v(selectGesture.getGranularity()), t2.q2.f19254a.h());
        if (v2.h(jR)) {
            return f14676a.c(h1.a(selectGesture), lVar);
        }
        o(jR, n2Var, lVar);
        return 1;
    }

    private final int n(d0.__NativeAlias_p1_98c4c2 p1Var, SelectRangeGesture selectRangeGesture, p0.n2 n2Var, l9.l lVar) {
        long jS = z1.s(p1Var, p3.f(selectRangeGesture.getSelectionStartArea()), p3.f(selectRangeGesture.getSelectionEndArea()), v(selectRangeGesture.getGranularity()), t2.q2.f19254a.h());
        if (v2.h(jS)) {
            return f14676a.c(h1.a(selectRangeGesture), lVar);
        }
        o(jS, n2Var, lVar);
        return 1;
    }

    private final void o(long j10, p0.n2 n2Var, l9.l lVar) {
        lVar.m(new y2.t0(v2.n(j10), v2.i(j10)));
        if (n2Var != null) {
            n2Var.H(true);
        }
    }

    private final void p(d0.__NativeAlias_p1_98c4c2 p1Var, DeleteGesture deleteGesture, p0.n2 n2Var) {
        if (n2Var != null) {
            n2Var.y0(z1.r(p1Var, p3.f(deleteGesture.getDeletionArea()), v(deleteGesture.getGranularity()), t2.q2.f19254a.h()));
        }
    }

    private final void q(d0.__NativeAlias_p1_98c4c2 p1Var, DeleteRangeGesture deleteRangeGesture, p0.n2 n2Var) {
        if (n2Var != null) {
            n2Var.y0(z1.s(p1Var, p3.f(deleteRangeGesture.getDeletionStartArea()), p3.f(deleteRangeGesture.getDeletionEndArea()), v(deleteRangeGesture.getGranularity()), t2.q2.f19254a.h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(p0.n2 n2Var) {
        if (n2Var != null) {
            n2Var.z();
        }
    }

    private final void t(d0.__NativeAlias_p1_98c4c2 p1Var, SelectGesture selectGesture, p0.n2 n2Var) {
        if (n2Var != null) {
            n2Var.K0(z1.r(p1Var, p3.f(selectGesture.getSelectionArea()), v(selectGesture.getGranularity()), t2.q2.f19254a.h()));
        }
    }

    private final void u(d0.__NativeAlias_p1_98c4c2 p1Var, SelectRangeGesture selectRangeGesture, p0.n2 n2Var) {
        if (n2Var != null) {
            n2Var.K0(z1.s(p1Var, p3.f(selectRangeGesture.getSelectionStartArea()), p3.f(selectRangeGesture.getSelectionEndArea()), v(selectRangeGesture.getGranularity()), t2.q2.f19254a.h()));
        }
    }

    private final int v(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? t2.m2.f19236a.a() : t2.m2.f19236a.a();
        }
        return t2.m2.f19236a.b();
    }

    public final int g(d0.__NativeAlias_p1_98c4c2 p1Var, HandwritingGesture handwritingGesture, p0.n2 n2Var, t4 t4Var, l9.l lVar) {
        t2.s2 s2VarF;
        t2.r2 r2VarL;
        t2.e eVarA = p1Var.A();
        if (eVarA == null) {
            return 3;
        }
        r3 r3VarN = p1Var.n();
        if (!m9.t.a(eVarA, (r3VarN == null || (s2VarF = r3VarN.f()) == null || (r2VarL = s2VarF.l()) == null) ? null : r2VarL.j())) {
            return 3;
        }
        if (r0.a(handwritingGesture)) {
            return m(p1Var, c1.a(handwritingGesture), n2Var, lVar);
        }
        if (n1.a(handwritingGesture)) {
            return d(p1Var, p1.a(handwritingGesture), eVarA, lVar);
        }
        if (__NativeAlias_q1_d8273e.a(handwritingGesture)) {
            return n(p1Var, r1.a(handwritingGesture), n2Var, lVar);
        }
        if (s1.a(handwritingGesture)) {
            return e(p1Var, t1.a(handwritingGesture), eVarA, lVar);
        }
        if (f1.a(handwritingGesture)) {
            return j(p1Var, g1.a(handwritingGesture), eVarA, t4Var, lVar);
        }
        if (a1.a(handwritingGesture)) {
            return h(p1Var, b1.a(handwritingGesture), t4Var, lVar);
        }
        if (d1.a(handwritingGesture)) {
            return k(p1Var, e1.a(handwritingGesture), eVarA, t4Var, lVar);
        }
        return 2;
    }

    public final boolean r(d0.__NativeAlias_p1_98c4c2 p1Var, PreviewableHandwritingGesture previewableHandwritingGesture, final p0.n2 n2Var, CancellationSignal cancellationSignal) {
        t2.s2 s2VarF;
        t2.r2 r2VarL;
        t2.e eVarA = p1Var.A();
        if (eVarA == null) {
            return false;
        }
        r3 r3VarN = p1Var.n();
        if (!m9.t.a(eVarA, (r3VarN == null || (s2VarF = r3VarN.f()) == null || (r2VarL = s2VarF.l()) == null) ? null : r2VarL.j())) {
            return false;
        }
        if (r0.a(previewableHandwritingGesture)) {
            t(p1Var, c1.a(previewableHandwritingGesture), n2Var);
        } else if (n1.a(previewableHandwritingGesture)) {
            p(p1Var, p1.a(previewableHandwritingGesture), n2Var);
        } else if (__NativeAlias_q1_d8273e.a(previewableHandwritingGesture)) {
            u(p1Var, r1.a(previewableHandwritingGesture), n2Var);
        } else {
            if (!s1.a(previewableHandwritingGesture)) {
                return false;
            }
            q(p1Var, t1.a(previewableHandwritingGesture), n2Var);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: n0.w1
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                y1.s(n2Var);
            }
        });
        return true;
    }
}
