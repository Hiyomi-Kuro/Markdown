package zb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import yb.a2;
import yb.c1;
import yb.i0;
import yb.k2;
import yb.l2;
import yb.m2;
import yb.q0;
import yb.r0;
import yb.u0;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends yb.q {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24640a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class b extends m9.q implements l9.l {
        b(Object obj) {
            super(1, obj, f.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final l2 m(cc.i iVar) {
            m9.t.e(iVar, "p0");
            return ((f) this.f14404q).a(iVar);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((cc.i) codexArg1);
        }
    }

    private final c1 c(c1 c1Var) {
        r0 type;
        u1 u1VarT0 = c1Var.T0();
        q0 q0VarT = null;
        l2 l2VarW0 = null;
        if (!(u1VarT0 instanceof lb.c)) {
            if (!(u1VarT0 instanceof q0) || !c1Var.U0()) {
                return c1Var;
            }
            q0 q0Var = (q0) u1VarT0;
            Collection collectionC = q0Var.c();
            ArrayList arrayList = new ArrayList(z8.u.w(collectionC, 10));
            Iterator it = collectionC.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                arrayList.add(dc.d.B((r0) it.next()));
                z10 = true;
            }
            if (z10) {
                r0 r0VarN = q0Var.n();
                q0VarT = new q0(arrayList).t(r0VarN != null ? dc.d.B(r0VarN) : null);
            }
            if (q0VarT != null) {
                q0Var = q0VarT;
            }
            return q0Var.l();
        }
        lb.c cVar = (lb.c) u1VarT0;
        a2 a2VarF = cVar.f();
        if (a2VarF.a() != m2.IN_VARIANCE) {
            a2VarF = null;
        }
        if (a2VarF != null && (type = a2VarF.getType()) != null) {
            l2VarW0 = type.W0();
        }
        l2 l2Var = l2VarW0;
        if (cVar.h() == null) {
            a2 a2VarF2 = cVar.f();
            Collection collectionC2 = cVar.c();
            ArrayList arrayList2 = new ArrayList(z8.u.w(collectionC2, 10));
            Iterator it2 = collectionC2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((r0) it2.next()).W0());
            }
            cVar.k(new n(a2VarF2, arrayList2, null, 4, null));
        }
        cc.b bVar = cc.b.FOR_SUBTYPING;
        n nVarH = cVar.h();
        m9.t.b(nVarH);
        return new i(bVar, nVarH, l2Var, c1Var.S0(), c1Var.U0(), false, 32, null);
    }

    @Override // yb.q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l2 a(cc.i iVar) {
        l2 l2VarE;
        m9.t.e(iVar, "type");
        if (!(iVar instanceof r0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        l2 l2VarW0 = ((r0) iVar).W0();
        if (l2VarW0 instanceof c1) {
            l2VarE = c((c1) l2VarW0);
        } else {
            if (!(l2VarW0 instanceof i0)) {
                throw new y8.t();
            }
            i0 i0Var = (i0) l2VarW0;
            c1 c1VarC = c(i0Var.b1());
            c1 c1VarC2 = c(i0Var.c1());
            l2VarE = (c1VarC == i0Var.b1() && c1VarC2 == i0Var.c1()) ? l2VarW0 : u0.e(c1VarC, c1VarC2);
        }
        return k2.c(l2VarE, l2VarW0, new b(this));
    }
}
