package vb;

import ca.h0;
import java.io.IOException;
import java.io.InputStream;
import m9.k;
import m9.t;
import ob.e;
import ub.u;
import xb.n;
import y8.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends u implements z9.c {
    public static final a D = new a(null);
    private final boolean C;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final c a(gb.c cVar, n nVar, h0 h0Var, InputStream inputStream, boolean z10) throws IOException {
            t.e(cVar, "fqName");
            t.e(nVar, "storageManager");
            t.e(h0Var, "module");
            t.e(inputStream, "inputStream");
            v vVarA = cb.c.a(inputStream);
            bb.n nVar2 = (bb.n) vVarA.a();
            cb.a aVar = (cb.a) vVarA.b();
            if (nVar2 != null) {
                return new c(cVar, nVar, h0Var, nVar2, aVar, z10, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + cb.a.f7223h + ", actual " + aVar + ". Please update Kotlin");
        }

        private a() {
        }
    }

    public /* synthetic */ c(gb.c cVar, n nVar, h0 h0Var, bb.n nVar2, cb.a aVar, boolean z10, k kVar) {
        this(cVar, nVar, h0Var, nVar2, aVar, z10);
    }

    @Override // fa.h0, fa.m
    public String toString() {
        return "builtins package fragment for " + e() + " from " + e.s(this);
    }

    private c(gb.c cVar, n nVar, h0 h0Var, bb.n nVar2, cb.a aVar, boolean z10) {
        super(cVar, nVar, h0Var, nVar2, aVar, null);
        this.C = z10;
    }
}
