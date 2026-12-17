package qc;

import m9.p0;
import tc.o0;
import tc.x;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class o extends b {
    private final int B;
    private final a C;

    public o(int i10, a aVar, l9.l lVar) {
        super(i10, lVar);
        this.B = i10;
        this.C = aVar;
        if (aVar == a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + p0.b(b.class).c() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    static /* synthetic */ <T extends Throwable> Object Q0(o oVar, Object obj, c9.e eVar) throws T {
        o0 o0VarD;
        Object objS0 = oVar.S0(obj, true);
        if (!(objS0 instanceof h.a)) {
            return n0.f23721a;
        }
        h.e(objS0);
        l9.l lVar = oVar.f17059q;
        if (lVar == null || (o0VarD = x.d(lVar, obj, null, 2, null)) == null) {
            throw (T) oVar.R();
        }
        y8.g.a(o0VarD, oVar.R());
        throw (T) o0VarD;
    }

    private final Object R0(Object obj, boolean z10) {
        l9.l lVar;
        o0 o0VarD;
        Object objN = super.n(obj);
        if (h.i(objN) || h.h(objN)) {
            return objN;
        }
        if (!z10 || (lVar = this.f17059q) == null || (o0VarD = x.d(lVar, obj, null, 2, null)) == null) {
            return h.f17091b.c(n0.f23721a);
        }
        throw o0VarD;
    }

    private final Object S0(Object obj, boolean z10) {
        return this.C == a.DROP_LATEST ? R0(obj, z10) : G0(obj);
    }

    @Override // qc.b, qc.t
    public Object e(Object obj, c9.e eVar) {
        return Q0(this, obj, eVar);
    }

    @Override // qc.b
    protected boolean g0() {
        return this.C == a.DROP_OLDEST;
    }

    @Override // qc.b, qc.t
    public Object n(Object obj) {
        return S0(obj, false);
    }
}
