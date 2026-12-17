package n0;

import android.graphics.PointF;
import androidx.compose.ui.platform.t4;
import d0.r3;
import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements y2.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y2.i[] f14677a;

        a(y2.i[] iVarArr) {
            this.f14677a = iVarArr;
        }

        @Override // y2.i
        public void a(y2.m mVar) {
            for (y2.i iVar : this.f14677a) {
                iVar.a(mVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j10, CharSequence charSequence) {
        int iN = v2.n(j10);
        int i10 = v2.i(j10);
        int iCodePointBefore = iN > 0 ? Character.codePointBefore(charSequence, iN) : 10;
        int iCodePointAt = i10 < charSequence.length() ? Character.codePointAt(charSequence, i10) : 10;
        if (x(iCodePointBefore) && (w(iCodePointAt) || v(iCodePointAt))) {
            do {
                iN -= Character.charCount(iCodePointBefore);
                if (iN == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iN);
            } while (x(iCodePointBefore));
            return w2.b(iN, i10);
        }
        if (!x(iCodePointAt)) {
            return j10;
        }
        if (!w(iCodePointBefore) && !v(iCodePointBefore)) {
            return j10;
        }
        do {
            i10 += Character.charCount(iCodePointAt);
            if (i10 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, i10);
        } while (x(iCodePointAt));
        return w2.b(iN, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.i k(y2.i... iVarArr) {
        return new a(iVarArr);
    }

    private static final long l(long j10, long j11) {
        return w2.b(Math.min(v2.n(j10), v2.n(j10)), Math.max(v2.i(j11), v2.i(j11)));
    }

    private static final int m(t2.n nVar, long j10, t4 t4Var) {
        float fH = t4Var != null ? t4Var.h() : 0.0f;
        int i10 = (int) (4294967295L & j10);
        int iT = nVar.t(Float.intBitsToFloat(i10));
        if (Float.intBitsToFloat(i10) >= nVar.y(iT) - fH && Float.intBitsToFloat(i10) <= nVar.o(iT) + fH) {
            int i11 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i11) >= (-fH) && Float.intBitsToFloat(i11) <= nVar.H() + fH) {
                return iT;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(d0.__NativeAlias_p1_98c4c2 p1Var, long j10, t4 t4Var) {
        t2.s2 s2VarF;
        t2.n nVarW;
        r3 r3VarN = p1Var.n();
        if (r3VarN == null || (s2VarF = r3VarN.f()) == null || (nVarW = s2VarF.w()) == null) {
            return -1;
        }
        return o(nVarW, j10, p1Var.m(), t4Var);
    }

    private static final int o(t2.n nVar, long j10, h2.q qVar, t4 t4Var) {
        long jY;
        int iM;
        if (qVar == null || (iM = m(nVar, (jY = qVar.y(j10)), t4Var)) == -1) {
            return -1;
        }
        return nVar.A(q1.e.g(jY, 0.0f, (nVar.y(iM) + nVar.o(iM)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(t2.s2 s2Var, long j10, long j11, h2.q qVar, t4 t4Var) {
        if (s2Var == null || qVar == null) {
            return v2.f19282b.a();
        }
        long jY = qVar.y(j10);
        long jY2 = qVar.y(j11);
        int iM = m(s2Var.w(), jY, t4Var);
        int iM2 = m(s2Var.w(), jY2, t4Var);
        if (iM != -1) {
            if (iM2 != -1) {
                iM = Math.min(iM, iM2);
            }
            iM2 = iM;
        } else if (iM2 == -1) {
            return v2.f19282b.a();
        }
        float fV = (s2Var.v(iM2) + s2Var.m(iM2)) / 2;
        int i10 = (int) (jY >> 32);
        int i11 = (int) (jY2 >> 32);
        return s2Var.w().G(new q1.g(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fV - 0.1f, Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fV + 0.1f), t2.m2.f19236a.a(), t2.q2.f19254a.g());
    }

    private static final long q(t2.n nVar, q1.g gVar, h2.q qVar, int i10, t2.q2 q2Var) {
        return (nVar == null || qVar == null) ? v2.f19282b.a() : nVar.G(gVar.r(qVar.y(q1.e.f16606b.c())), i10, q2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(d0.__NativeAlias_p1_98c4c2 p1Var, q1.g gVar, int i10, t2.q2 q2Var) {
        t2.s2 s2VarF;
        r3 r3VarN = p1Var.n();
        return q((r3VarN == null || (s2VarF = r3VarN.f()) == null) ? null : s2VarF.w(), gVar, p1Var.m(), i10, q2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long s(d0.__NativeAlias_p1_98c4c2 p1Var, q1.g gVar, q1.g gVar2, int i10, t2.q2 q2Var) {
        long jR = r(p1Var, gVar, i10, q2Var);
        if (v2.h(jR)) {
            return v2.f19282b.a();
        }
        long jR2 = r(p1Var, gVar2, i10, q2Var);
        return v2.h(jR2) ? v2.f19282b.a() : l(jR, jR2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(t2.s2 s2Var, int i10) {
        int iQ = s2Var.q(i10);
        if (i10 == s2Var.u(iQ) || i10 == t2.s2.p(s2Var, iQ, false, 2, null)) {
            return s2Var.y(i10) != s2Var.c(i10);
        }
        return s2Var.c(i10) != s2Var.c(i10 - 1);
    }

    private static final boolean u(int i10) {
        int type = Character.getType(i10);
        return type == 14 || type == 13 || i10 == 10;
    }

    private static final boolean v(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    private static final boolean w(int i10) {
        return Character.isWhitespace(i10) || i10 == 160;
    }

    private static final boolean x(int i10) {
        return w(i10) && !u(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long y(CharSequence charSequence, int i10) {
        int iCharCount = i10;
        while (iCharCount > 0) {
            int iC = i.c(charSequence, iCharCount);
            if (!w(iC)) {
                break;
            }
            iCharCount -= Character.charCount(iC);
        }
        while (i10 < charSequence.length()) {
            int iB = i.b(charSequence, i10);
            if (!w(iB)) {
                break;
            }
            i10 += i.a(iB);
        }
        return w2.b(iCharCount, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long z(PointF pointF) {
        float f10 = pointF.x;
        float f11 = pointF.y;
        return q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
    }
}
