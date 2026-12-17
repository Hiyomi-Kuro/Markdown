package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.y2;
import f3.v;
import y8.n0;
import z.p0;
import z.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final p0 e(float f10) {
        return new r0(f10, f10, f10, f10, null);
    }

    public static final p0 f(float f10, float f11) {
        return new r0(f10, f11, f10, f11, null);
    }

    public static /* synthetic */ p0 g(float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = f3.i.m(0);
        }
        if ((i10 & 2) != 0) {
            f11 = f3.i.m(0);
        }
        return f(f10, f11);
    }

    public static final p0 h(float f10, float f11, float f12, float f13) {
        return new r0(f10, f11, f12, f13, null);
    }

    public static final float i(p0 p0Var, v vVar) {
        return vVar == v.Ltr ? p0Var.d(vVar) : p0Var.b(vVar);
    }

    public static final float j(p0 p0Var, v vVar) {
        return vVar == v.Ltr ? p0Var.b(vVar) : p0Var.d(vVar);
    }

    public static final k1.n k(k1.n nVar, final p0 p0Var) {
        return nVar.e(new PaddingValuesElement(p0Var, new l9.l() { // from class: z.l0
            @Override // l9.l
            public final Object m(Object obj) {
                p0 p0Var2 = p0Var;
                androidx.appcompat.app.g0.a(obj);
                return androidx.compose.foundation.layout.g.l(p0Var2, null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 l(p0 p0Var, y2 y2Var) {
        throw null;
    }

    public static final k1.n m(k1.n nVar, final float f10) {
        return nVar.e(new PaddingElement(f10, f10, f10, f10, true, new l9.l() { // from class: z.n0
            @Override // l9.l
            public final Object m(Object obj) {
                float f11 = f10;
                androidx.appcompat.app.g0.a(obj);
                return androidx.compose.foundation.layout.g.r(f11, null);
            }
        }, null));
    }

    public static final k1.n n(k1.n nVar, final float f10, final float f11) {
        return nVar.e(new PaddingElement(f10, f11, f10, f11, true, new l9.l() { // from class: z.m0
            @Override // l9.l
            public final Object m(Object obj) {
                float f12 = f10;
                float f13 = f11;
                androidx.appcompat.app.g0.a(obj);
                return androidx.compose.foundation.layout.g.s(f12, f13, null);
            }
        }, null));
    }

    public static /* synthetic */ k1.n o(k1.n nVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = f3.i.m(0);
        }
        if ((i10 & 2) != 0) {
            f11 = f3.i.m(0);
        }
        return n(nVar, f10, f11);
    }

    public static final k1.n p(k1.n nVar, final float f10, final float f11, final float f12, final float f13) {
        return nVar.e(new PaddingElement(f10, f11, f12, f13, true, new l9.l() { // from class: z.o0
            @Override // l9.l
            public final Object m(Object obj) {
                float f14 = f10;
                float f15 = f11;
                float f16 = f12;
                float f17 = f13;
                androidx.appcompat.app.g0.a(obj);
                return androidx.compose.foundation.layout.g.t(f14, f15, f16, f17, null);
            }
        }, null));
    }

    public static /* synthetic */ k1.n q(k1.n nVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = f3.i.m(0);
        }
        if ((i10 & 2) != 0) {
            f11 = f3.i.m(0);
        }
        if ((i10 & 4) != 0) {
            f12 = f3.i.m(0);
        }
        if ((i10 & 8) != 0) {
            f13 = f3.i.m(0);
        }
        return p(nVar, f10, f11, f12, f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 r(float f10, y2 y2Var) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 s(float f10, float f11, y2 y2Var) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 t(float f10, float f11, float f12, float f13, y2 y2Var) {
        throw null;
    }
}
