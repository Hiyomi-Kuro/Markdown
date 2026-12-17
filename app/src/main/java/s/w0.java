package s;

import s.r0.a;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements x0.__NativeAlias_x0_2c7c1a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r0 f17889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r0.a f17890b;

        public a(r0 r0Var, r0.a aVar) {
            this.f17889a = r0Var;
            this.f17890b = aVar;
        }


        public void a() {
            this.f17889a.k(this.f17890b);
        }
    }

    public static final n5 c(r0 r0Var, float f10, float f11, p0 p0Var, String str, x0.o oVar, int i10, int i11) {
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (x0.y.L()) {
            x0.y.U(-644770905, i10, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)");
        }
        int i12 = i10 << 3;
        n5 n5VarD = d(r0Var, Float.valueOf(f10), Float.valueOf(f11), k3.P(m9.m.f14419a), p0Var, str2, oVar, (i10 & 1022) | (57344 & i12) | (i12 & 458752), 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return n5VarD;
    }

    public static final n5 d(r0 r0Var, Object obj, Object obj2, q2 q2Var, p0 p0Var, String str, x0.o oVar, int i10, int i11) {
        final r0 r0Var2;
        final Object obj3;
        final Object obj4;
        final p0 p0Var2;
        if ((i11 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (x0.y.L()) {
            x0.y.U(-1062847727, i10, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)");
        }
        Object objG = oVar.g();
        x0.o.a aVar = x0.o.f22761a;
        if (objG == aVar.a()) {
            r0Var2 = r0Var;
            obj3 = obj;
            obj4 = obj2;
            p0Var2 = p0Var;
            r0.a aVar2 = r0Var2.new a(obj3, obj4, q2Var, p0Var2, str2);
            oVar.L(aVar2);
            objG = aVar2;
        } else {
            r0Var2 = r0Var;
            obj3 = obj;
            obj4 = obj2;
            p0Var2 = p0Var;
        }
        final r0.a aVar3 = (r0.a) objG;
        boolean z10 = true;
        boolean z11 = ((((i10 & 112) ^ 48) > 32 && oVar.l(obj3)) || (i10 & 48) == 32) | ((((i10 & 896) ^ 384) > 256 && oVar.l(obj4)) || (i10 & 384) == 256);
        if ((((57344 & i10) ^ 24576) <= 16384 || !oVar.l(p0Var2)) && (i10 & 24576) != 16384) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objG2 = oVar.g();
        if (z12 || objG2 == aVar.a()) {
            objG2 = new l9.a() { // from class: s.u0
                @Override // l9.a
                public final Object b() {
                    return w0.e(obj3, aVar3, obj4, p0Var2);
                }
            };
            oVar.L(objG2);
        }
        x0.b1.e((l9.a) objG2, oVar, 0);
        boolean zL = oVar.l(r0Var2);
        Object objG3 = oVar.g();
        if (zL || objG3 == aVar.a()) {
            objG3 = new l9.l() { // from class: s.v0
                @Override // l9.l
                public final Object m(Object obj5) {
                    return w0.f(r0Var2, aVar3, (x0.__NativeAlias_y0_2c7c1a) obj5);
                }
            };
            oVar.L(objG3);
        }
        x0.b1.b(aVar3, (l9.l) objG3, oVar, 6);
        if (x0.y.L()) {
            x0.y.T();
        }
        return aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(Object obj, r0.a aVar, Object obj2, p0 p0Var) {
        if (!m9.t.a(obj, aVar.e()) || !m9.t.a(obj2, aVar.j())) {
            aVar.t(obj, obj2, p0Var);
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0.__NativeAlias_x0_2c7c1a f(r0 r0Var, r0.a aVar, x0.__NativeAlias_y0_2c7c1a y0Var) {
        r0Var.g(aVar);
        return new a(r0Var, aVar);
    }

    public static final r0 g(String str, x0.o oVar, int i10, int i11) {
        if ((i11 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (x0.y.L()) {
            x0.y.U(1013651573, i10, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objG = oVar.g();
        if (objG == x0.o.f22761a.a()) {
            objG = new r0(str);
            oVar.L(objG);
        }
        r0 r0Var = (r0) objG;
        r0Var.l(oVar, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return r0Var;
    }
}
