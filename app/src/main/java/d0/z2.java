package d0;

import android.view.KeyEvent;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_p1_98c4c2 f9024p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p0.n2 f9025q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ y2.w0 f9026r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f9027s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ boolean f9028t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ y2.m0 f9029u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ u3 f9030v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.l f9031w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f9032x;

        /* JADX INFO: renamed from: d0.z2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        /* synthetic */ class C0145a extends m9.q implements l9.l {
            C0145a(Object obj) {
                super(1, obj, __NativeAlias_y2_98c4c2.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                return y(((b2.b) obj).f());
            }

            public final Boolean y(KeyEvent keyEvent) {
                return Boolean.valueOf(((__NativeAlias_y2_98c4c2) this.f14404q).o(keyEvent));
            }
        }

        a(__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, y2.w0 w0Var, boolean z10, boolean z11, y2.m0 m0Var, u3 u3Var, l9.l lVar, int i10) {
            this.f9024p = p1Var;
            this.f9025q = n2Var;
            this.f9026r = w0Var;
            this.f9027s = z10;
            this.f9028t = z11;
            this.f9029u = m0Var;
            this.f9030v = u3Var;
            this.f9031w = lVar;
            this.f9032x = i10;
        }

        public final k1.n a(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(851809892);
            if (x0.y.L()) {
                x0.y.U(851809892, i10, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:255)");
            }
            Object objG = oVar.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG == aVar.a()) {
                objG = new p0.n3();
                oVar.L(objG);
            }
            p0.n3 n3Var = (p0.n3) objG;
            Object objG2 = oVar.g();
            if (objG2 == aVar.a()) {
                objG2 = new v0();
                oVar.L(objG2);
            }
            __NativeAlias_y2_98c4c2 y2Var = new __NativeAlias_y2_98c4c2(this.f9024p, this.f9025q, this.f9026r, this.f9027s, this.f9028t, n3Var, this.f9029u, this.f9030v, (v0) objG2, null, this.f9031w, this.f9032x, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
            k1.n.a aVar2 = k1.n.f13140a;
            boolean zL = oVar.l(y2Var);
            Object objG3 = oVar.g();
            if (zL || objG3 == aVar.a()) {
                objG3 = new C0145a(y2Var);
                oVar.L(objG3);
            }
            k1.n nVarA = androidx.compose.ui.input.key.a.a(aVar2, (l9.l) ((t9.f) objG3));
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarA;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return a((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    public static final k1.n a(k1.n nVar, __NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, y2.w0 w0Var, l9.l lVar, boolean z10, boolean z11, y2.m0 m0Var, u3 u3Var, int i10) {
        return k1.k.c(nVar, null, new a(p1Var, n2Var, w0Var, z10, z11, m0Var, u3Var, lVar, i10), 1, null);
    }
}
