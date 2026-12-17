package cd;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements yc.b {
    public /* synthetic */ a(m9.k kVar) {
        this();
    }

    public static /* synthetic */ void n(a aVar, bd.d dVar, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        aVar.m(dVar, i10, obj, z10);
    }

    private final int o(bd.d dVar, Object obj) {
        int iV = dVar.v(a());
        h(obj, iV);
        return iV;
    }

    @Override // yc.a
    public Object e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return k(hVar, null);
    }

    protected abstract Object f();

    protected abstract int g(Object obj);

    protected abstract void h(Object obj, int i10);

    protected abstract Iterator i(Object obj);

    protected abstract int j(Object obj);

    public final Object k(bd.h hVar, Object obj) {
        Object objF;
        m9.t.e(hVar, "decoder");
        if (obj == null || (objF = p(obj)) == null) {
            objF = f();
        }
        Object obj2 = objF;
        int iG = g(obj2);
        bd.d dVarC = hVar.c(a());
        if (!dVarC.w()) {
            while (true) {
                int iR = dVarC.r(a());
                if (iR == -1) {
                    break;
                }
                n(this, dVarC, iG + iR, obj2, false, 8, null);
            }
        } else {
            l(dVarC, obj2, iG, o(dVarC, obj2));
        }
        dVarC.a(a());
        return q(obj2);
    }

    protected abstract void l(bd.d dVar, Object obj, int i10, int i11);

    protected abstract void m(bd.d dVar, int i10, Object obj, boolean z10);

    protected abstract Object p(Object obj);

    protected abstract Object q(Object obj);

    private a() {
    }
}
