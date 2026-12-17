package p0;

import e0.e;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f15683a = x0.j0.j(new l9.a() { // from class: p0.m0
        @Override // l9.a
        public final Object b() {
            return o0.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.r f15684b = new l9.r() { // from class: p0.n0
        @Override // l9.r
        public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
            return o0.d((c9.i) obj, (Context) obj2, (q0) obj3, (a3.i) obj4);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final c9.i c() {
        return oc.x0.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0 d(c9.i iVar, Context context, q0 q0Var, a3.i iVar2) {
        return new a0(iVar, context, q0Var, iVar2);
    }

    public static final void f(f0.a aVar, Context context, boolean z10, CharSequence charSequence, t2.v2 v2Var, r rVar, l9.l lVar) {
        if (Build.VERSION.SDK_INT >= 28 && charSequence != null && v2Var != null && rVar != null && (rVar instanceof a0)) {
            ((a0) rVar).k(aVar, charSequence, v2Var.r(), lVar);
            e.b(aVar, context, z10, charSequence, v2Var.r());
            return;
        }
        lVar.m(aVar);
        if (charSequence == null || v2Var == null) {
            return;
        }
        e.b(aVar, context, z10, charSequence, v2Var.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(a2 a2Var, CharSequence charSequence, long j10) {
        return t2.v2.g(j10, a2Var.a()) && m9.t.a(charSequence, a2Var.b());
    }

    public static final r h(q0 q0Var, a3.i iVar, x0.o oVar, int i10) {
        oVar.V(430530635);
        if (x0.y.L()) {
            x0.y.U(430530635, i10, -1, "androidx.compose.foundation.text.selection.rememberPlatformSelectionBehaviors (PlatformSelectionBehaviors.android.kt:94)");
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return null;
        }
        Context context = (Context) oVar.A(androidx.compose.ui.platform.r0.g());
        c9.i iVar2 = (c9.i) oVar.A(f15683a);
        boolean zU = oVar.U(iVar2) | oVar.U(context) | ((((i10 & 14) ^ 6) > 4 && oVar.i(q0Var.ordinal())) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && oVar.U(iVar)) || (i10 & 48) == 32);
        Object objG = oVar.g();
        if (zU || objG == x0.o.f22761a.a()) {
            objG = (r) f15684b.q(iVar2, context, q0Var, iVar);
            oVar.L(objG);
        }
        r rVar = (r) objG;
        if (x0.y.L()) {
            x0.y.T();
        }
        oVar.K();
        return rVar;
    }
}
