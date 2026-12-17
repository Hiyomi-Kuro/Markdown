package vb;

import ca.h0;
import ca.m0;
import ca.o0;
import ca.r0;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import l9.l;
import m9.q;
import m9.t;
import ub.b0;
import ub.f;
import ub.m;
import ub.w;
import ub.x;
import xb.n;
import z8.u;
import z9.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements z9.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f20896b = new d();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class a extends q implements l {
        a(Object obj) {
            super(1, obj, d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final InputStream y(String str) {
            t.e(str, "p0");
            try { return ((d) this.f14404q).a(str); } catch (IOException failure) { throw y8.y.nativeRethrow(failure); }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((String) obj);
        }
    }

    @Override // z9.b
    public o0 a(n nVar, h0 h0Var, Iterable iterable, ea.c cVar, ea.a aVar, boolean z10) {
        t.e(nVar, "storageManager");
        t.e(h0Var, "builtInsModule");
        t.e(iterable, "classDescriptorFactories");
        t.e(cVar, "platformDependentDeclarationFilter");
        t.e(aVar, "additionalClassPartsProvider");
        try { return b(nVar, h0Var, o.K, iterable, cVar, aVar, z10, new a(this.f20896b)); } catch (IOException failure) { throw y8.y.nativeRethrow(failure); }
    }

    public final o0 b(n nVar, h0 h0Var, Set set, Iterable iterable, ea.c cVar, ea.a aVar, boolean z10, l lVar) throws IOException {
        c cVarA;
        n nVar2 = nVar;
        h0 h0Var2 = h0Var;
        t.e(nVar2, "storageManager");
        t.e(h0Var2, "module");
        t.e(set, "packageFqNames");
        t.e(iterable, "classDescriptorFactories");
        t.e(cVar, "platformDependentDeclarationFilter");
        t.e(aVar, "additionalClassPartsProvider");
        t.e(lVar, "loadResource");
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            gb.c cVar2 = (gb.c) it.next();
            InputStream inputStream = (InputStream) lVar.m(vb.a.f20895r.r(cVar2));
            if (inputStream != null) {
                h0 h0Var3 = h0Var2;
                cVarA = c.D.a(cVar2, nVar, h0Var3, inputStream, z10);
                nVar2 = nVar;
                h0Var2 = h0Var3;
            } else {
                cVarA = null;
            }
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        r0 r0Var = new r0(arrayList);
        m0 m0Var = new m0(nVar2, h0Var2);
        ub.o.a aVar2 = ub.o.a.f20513a;
        ub.q qVar = new ub.q(r0Var);
        vb.a aVar3 = vb.a.f20895r;
        f fVar = new f(h0Var2, m0Var, aVar3);
        b0.a aVar4 = b0.a.f20424a;
        w wVar = w.f20561a;
        t.d(wVar, "DO_NOTHING");
        ub.n nVar3 = new ub.n(nVar2, h0Var, aVar2, qVar, fVar, r0Var, aVar4, wVar, ka.c.a.f13373a, x.a.f20563a, iterable, m0Var, m.f20485a.a(), aVar, cVar, aVar3.e(), null, new qb.b(nVar2, u.l()), null, null, 851968, null);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((c) it2.next()).R0(nVar3);
        }
        return r0Var;
    }
}
