package p0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Spliterator;
import kotlin.uuid.Uuid;
import x0.g4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n2 f15735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15736b;

        a(n2 n2Var, boolean z10) {
            this.f15735a = n2Var;
            this.f15736b = z10;
        }

        @Override // p0.q
        public final long a() {
            return this.f15735a.W(this.f15736b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0.e2 f15737a;

        b(d0.e2 e2Var) {
            this.f15737a = e2Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(d2.k0 k0Var, c9.e eVar) {
            Object objG = d0.u1.g(k0Var, this.f15737a, eVar);
            return objG == d9.b.f() ? objG : y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15738a;

        static {
            int[] iArr = new int[d0.y0.values().length];
            try {
                iArr[d0.y0.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.y0.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.y0.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15738a = iArr;
        }
    }

    public static final void b(final boolean z10, final e3.i iVar, final n2 n2Var, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-1344558920);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.c(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.i(iVar.ordinal()) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.l(n2Var) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i11 & 147) != 146, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-1344558920, i11, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1249)");
            }
            int i12 = i11 & 14;
            boolean zU = (i12 == 4) | oVarP.U(n2Var);
            Object objG = oVarP.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = n2Var.l0(z10);
                oVarP.L(objG);
            }
            d0.e2 e2Var = (d0.e2) objG;
            boolean zL = oVarP.l(n2Var) | (i12 == 4);
            Object objG2 = oVarP.g();
            if (zL || objG2 == x0.o.f22761a.a()) {
                objG2 = new a(n2Var, z10);
                oVarP.L(objG2);
            }
            q qVar = (q) objG2;
            boolean zM = t2.v2.m(n2Var.k0().k());
            float fV = n2Var.V(z10);
            k1.n.a aVar = k1.n.f13140a;
            boolean zL2 = oVarP.l(e2Var);
            Object objG3 = oVarP.g();
            if (zL2 || objG3 == x0.o.f22761a.a()) {
                objG3 = new b(e2Var);
                oVarP.L(objG3);
            }
            g.g(qVar, z10, iVar, zM, 0L, fV, d2.q0.c(aVar, e2Var, (PointerInputEventHandler) objG3), oVarP, (i11 << 3) & 1008, 16);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: p0.t2
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return u2.c(z10, iVar, n2Var, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 c(boolean z10, e3.i iVar, n2 n2Var, int i10, x0.o oVar, int i11) {
        b(z10, iVar, n2Var, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    public static final long d(n2 n2Var, long j10) {
        int iN;
        d0.r3 r3VarN;
        d0.c2 c2VarZ;
        t2.e eVarK;
        q1.e eVarP = n2Var.P();
        if (eVarP == null) {
            return q1.e.f16606b.b();
        }
        long jT = eVarP.t();
        t2.e eVarI0 = n2Var.i0();
        if (eVarI0 == null || eVarI0.length() == 0) {
            return q1.e.f16606b.b();
        }
        d0.y0 y0VarR = n2Var.R();
        int i10 = y0VarR == null ? -1 : c.f15738a[y0VarR.ordinal()];
        if (i10 == -1) {
            return q1.e.f16606b.b();
        }
        if (i10 == 1 || i10 == 2) {
            iN = t2.v2.n(n2Var.k0().k());
        } else {
            if (i10 != 3) {
                throw new y8.t();
            }
            iN = t2.v2.i(n2Var.k0().k());
        }
        d0.__NativeAlias_p1_98c4c2 p1VarE0 = n2Var.e0();
        if (p1VarE0 == null || (r3VarN = p1VarE0.n()) == null) {
            return q1.e.f16606b.b();
        }
        d0.__NativeAlias_p1_98c4c2 p1VarE1 = n2Var.e0();
        if (p1VarE1 == null || (c2VarZ = p1VarE1.z()) == null || (eVarK = c2VarZ.k()) == null) {
            return q1.e.f16606b.b();
        }
        int iL = s9.g.l(n2Var.b0().b(iN), 0, eVarK.length());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (r3VarN.j(jT) >> 32));
        t2.s2 s2VarF = r3VarN.f();
        int iQ = s2VarF.q(iL);
        float fS = s2VarF.s(iQ);
        float fT = s2VarF.t(iQ);
        float fK = s9.g.k(fIntBitsToFloat, Math.min(fS, fT), Math.max(fS, fT));
        if (!f3.t.e(j10, f3.t.f10015b.a()) && Math.abs(fIntBitsToFloat - fK) > ((int) (j10 >> 32)) / 2) {
            return q1.e.f16606b.b();
        }
        float fV = s2VarF.v(iQ);
        return q1.e.e((((long) Float.floatToRawIntBits(fK)) << 32) | (((long) Float.floatToRawIntBits(((s2VarF.m(iQ) - fV) / 2) + fV)) & 4294967295L));
    }

    public static final boolean e(n2 n2Var, boolean z10) {
        h2.q qVarM;
        q1.g gVarB;
        d0.__NativeAlias_p1_98c4c2 p1VarE0 = n2Var.e0();
        if (p1VarE0 == null || (qVarM = p1VarE0.m()) == null || (gVarB = __NativeAlias_r1_f187ce.b(qVarM)) == null) {
            return false;
        }
        return __NativeAlias_r1_f187ce.a(gVarB, n2Var.W(z10));
    }
}
