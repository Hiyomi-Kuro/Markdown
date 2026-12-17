package e3;

import r1.d1;
import r1.o1;
import r1.p1;
import t2.k2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final q b(q qVar, q qVar2, float f10) {
        boolean z10 = qVar instanceof c;
        if (!z10 && !(qVar2 instanceof c)) {
            return q.f9640a.b(p1.h(qVar.a(), qVar2.a(), f10));
        }
        if (!z10 || !(qVar2 instanceof c)) {
            return (q) k2.d(qVar, qVar2, f10);
        }
        c cVar = (c) qVar;
        c cVar2 = (c) qVar2;
        return q.f9640a.a((d1) k2.d(cVar.d(), cVar2.d(), f10), h3.b.b(cVar.f(), cVar2.f(), f10));
    }

    public static final long c(long j10, float f10) {
        return (Float.isNaN(f10) || f10 >= 1.0f) ? j10 : o1.k(j10, o1.n(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(float f10, l9.a aVar) {
        return Float.isNaN(f10) ? ((Number) aVar.b()).floatValue() : f10;
    }
}
