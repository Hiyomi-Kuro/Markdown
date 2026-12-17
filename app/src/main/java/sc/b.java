package sc;

import java.util.Arrays;
import rc.e0;
import y8.n0;
import y8.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d[] f18323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f18325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private v f18326s;

    protected final d f() {
        d dVarG;
        v vVar;
        synchronized (this) {
            try {
                d[] dVarArrH = this.f18323p;
                if (dVarArrH == null) {
                    dVarArrH = h(2);
                    this.f18323p = dVarArrH;
                } else if (this.f18324q >= dVarArrH.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrH, dVarArrH.length * 2);
                    m9.t.d(objArrCopyOf, "copyOf(...)");
                    this.f18323p = (d[]) objArrCopyOf;
                    dVarArrH = (d[]) objArrCopyOf;
                }
                int i10 = this.f18325r;
                do {
                    dVarG = dVarArrH[i10];
                    if (dVarG == null) {
                        dVarG = g();
                        dVarArrH[i10] = dVarG;
                    }
                    i10++;
                    if (i10 >= dVarArrH.length) {
                        i10 = 0;
                    }
                    m9.t.c(dVarG, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!dVarG.a(this));
                this.f18325r = i10;
                this.f18324q++;
                vVar = this.f18326s;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vVar != null) {
            vVar.b0(1);
        }
        return dVarG;
    }

    protected abstract d g();

    protected abstract d[] h(int i10);

    protected final void j(d dVar) {
        v vVar;
        int i10;
        c9.e[] eVarArrB;
        synchronized (this) {
            try {
                int i11 = this.f18324q - 1;
                this.f18324q = i11;
                vVar = this.f18326s;
                if (i11 == 0) {
                    this.f18325r = 0;
                }
                m9.t.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                eVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (c9.e eVar : eVarArrB) {
            if (eVar != null) {
                x.a aVar = x.f23732q;
                eVar.o(x.b(n0.f23721a));
            }
        }
        if (vVar != null) {
            vVar.b0(-1);
        }
    }

    protected final int k() {
        return this.f18324q;
    }

    protected final d[] l() {
        return this.f18323p;
    }

    public final e0 r() {
        v vVar;
        synchronized (this) {
            vVar = this.f18326s;
            if (vVar == null) {
                vVar = new v(this.f18324q);
                this.f18326s = vVar;
            }
        }
        return vVar;
    }

    public static final int d(b bVar) {
        return bVar.f18324q;
    }

    public static final d[] e(b bVar) {
        return bVar.f18323p;
    }

}
