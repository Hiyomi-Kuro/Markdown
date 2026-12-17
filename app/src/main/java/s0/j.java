package s0;

import r1.__NativeAlias_q1_5573e3;
import s.h0;
import s.p2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p2 f17990a = new p2(15, 0, h0.e(), 2, null);

    public static final j2.k c(x.j jVar, boolean z10, float f10, __NativeAlias_q1_5573e3 q1Var, l9.a aVar) {
        return l.d(jVar, z10, f10, q1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s.l d(x.i iVar) {
        if (iVar instanceof x.g) {
            return f17990a;
        }
        if (iVar instanceof x.d) {
            return new p2(45, 0, h0.e(), 2, null);
        }
        return iVar instanceof x.b ? new p2(45, 0, h0.e(), 2, null) : f17990a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s.l e(x.i iVar) {
        if (iVar instanceof x.g) {
            return f17990a;
        }
        if (iVar instanceof x.d) {
            return f17990a;
        }
        return iVar instanceof x.b ? new p2(150, 0, h0.e(), 2, null) : f17990a;
    }
}
