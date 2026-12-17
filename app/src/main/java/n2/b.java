package n2;

import c9.e;
import f3.u;
import h2.q;
import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.k;
import k1.n;
import m9.v;
import q1.g;
import q1.l;
import y8.n0;
import z0.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.a f14690q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q f14691r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.a aVar, q qVar) {
            super(0);
            this.f14690q = aVar;
            this.f14691r = qVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g b() {
            g gVar;
            l9.a aVar = this.f14690q;
            if (aVar != null && (gVar = (g) aVar.b()) != null) {
                return gVar;
            }
            q qVar = this.f14691r;
            if (!qVar.f()) {
                qVar = null;
            }
            if (qVar != null) {
                return l.b(u.c(qVar.a()));
            }
            return null;
        }
    }

    public static final Object a(k kVar, l9.a aVar, e eVar) {
        Object obj;
        f1 f1VarS0;
        if (!kVar.B().I1()) {
            return n0.f23721a;
        }
        int iA = __NativeAlias_j1_bf2635.a(524288);
        if (!kVar.B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        n.c cVarF1 = kVar.B().F1();
        j2.n0 n0VarP = j2.l.p(kVar);
        loop0: while (true) {
            obj = null;
            if (n0VarP == null) {
                break;
            }
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        n.c cVarI = cVarF1;
                        c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof n2.a) {
                                obj = cVarI;
                                break loop0;
                            }
                            if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i10 = 0;
                                for (n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new c(new n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                e9.b.a(cVar.b(cVarI));
                                                cVarI = null;
                                            }
                                            e9.b.a(cVar.b(cVarF2));
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        n2.a aVar2 = (n2.a) obj;
        if (aVar2 == null) {
            return n0.f23721a;
        }
        q qVarN = j2.l.n(kVar);
        Object objR = aVar2.R(qVarN, new a(aVar, qVarN), eVar);
        return objR == d9.b.f() ? objR : n0.f23721a;
    }

    public static /* synthetic */ Object b(k kVar, l9.a aVar, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        return a(kVar, aVar, eVar);
    }
}
