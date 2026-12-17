package r;

import r1.o1;
import s.l;
import s.l1;
import s.m;
import s.q2;
import x0.n5;
import x0.o;
import x0.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l1 f17120a = m.h(0.0f, 0.0f, null, 7, null);

    public static final n5 a(long j10, l lVar, String str, l9.l lVar2, o oVar, int i10, int i11) {
        if ((i11 & 2) != 0) {
            lVar = f17120a;
        }
        l lVar3 = lVar;
        if ((i11 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            lVar2 = null;
        }
        l9.l lVar4 = lVar2;
        if (y.L()) {
            y.U(-451899108, i10, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
        }
        boolean zU = oVar.U(o1.p(j10));
        Object objG = oVar.g();
        if (zU || objG == o.f22761a.a()) {
            objG = (q2) b.a(o1.f17182b).m(o1.p(j10));
            oVar.L(objG);
        }
        int i12 = i10 << 6;
        n5 n5VarE = s.e.e(o1.g(j10), (q2) objG, lVar3, null, str2, lVar4, oVar, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & 458752), 8);
        if (y.L()) {
            y.T();
        }
        return n5VarE;
    }
}
