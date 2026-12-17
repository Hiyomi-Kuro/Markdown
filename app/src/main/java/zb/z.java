package zb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import yb.c1;
import yb.g1;
import yb.l0;
import yb.l2;
import yb.q0;
import yb.q1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f24671a = new z();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum a {
        START {
            @Override
            public a f(l2 l2Var) {
                m9.t.e(l2Var, "nextType");
                return g(l2Var);
            }
        },
        ACCEPT_NULL {
            @Override
            public a f(l2 l2Var) {
                m9.t.e(l2Var, "nextType");
                return g(l2Var);
            }
        },
        UNKNOWN {
            @Override
            public a f(l2 l2Var) {
                m9.t.e(l2Var, "nextType");
                a aVarG = g(l2Var);
                return aVarG == a.f24673q ? this : aVarG;
            }
        },
        NOT_NULL {
            @Override
            public a f(l2 l2Var) {
                m9.t.e(l2Var, "nextType");
                return this;
            }
        };

        /* JADX INFO: renamed from: p, reason: collision with package name */
        public static final a f24672p = START;

        /* JADX INFO: renamed from: q, reason: collision with package name */
        public static final a f24673q = ACCEPT_NULL;

        /* JADX INFO: renamed from: r, reason: collision with package name */
        public static final a f24674r = UNKNOWN;

        /* JADX INFO: renamed from: s, reason: collision with package name */
        public static final a f24675s = NOT_NULL;

        /* JADX INFO: renamed from: t, reason: collision with package name */
        private static final a[] f24676t = values();

        /* JADX INFO: renamed from: u, reason: collision with package name */
        private static final f9.a f24677u = f9.b.a(f24676t);

        public abstract a f(l2 l2Var);

        protected final a g(l2 l2Var) {
            m9.t.e(l2Var, "<this>");
            if (l2Var.U0()) {
                return f24673q;
            }
            if (l2Var instanceof yb.y) {
                ((yb.y) l2Var).f1();
            }
            return r.f24665a.a(l2Var) ? f24675s : f24674r;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class b extends m9.q implements l9.p {
        b(Object obj) {
            super(2, obj, z.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Boolean y(r0 r0Var, r0 r0Var2) {
            m9.t.e(r0Var, "p0");
            m9.t.e(r0Var2, "p1");
            return Boolean.valueOf(((z) this.f14404q).g(r0Var, r0Var2));
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y((r0) obj, (r0) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class c extends m9.q implements l9.p {
        c(Object obj) {
            super(2, obj, q.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Boolean y(r0 r0Var, r0 r0Var2) {
            m9.t.e(r0Var, "p0");
            m9.t.e(r0Var2, "p1");
            return Boolean.valueOf(((q) this.f14404q).b(r0Var, r0Var2));
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y((r0) obj, (r0) obj2);
        }
    }

    private z() {
    }

    private final Collection c(Collection collection, l9.p pVar) {
        ArrayList<c1> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        m9.t.d(it, "iterator(...)");
        while (it.hasNext()) {
            c1 c1Var = (c1) it.next();
            if (!arrayList.isEmpty()) {
                for (c1 c1Var2 : arrayList) {
                    if (c1Var2 != c1Var) {
                        m9.t.b(c1Var2);
                        m9.t.b(c1Var);
                        if (((Boolean) pVar.u(c1Var2, c1Var)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final c1 e(Set set) {
        if (set.size() == 1) {
            return (c1) z8.u.w0(set);
        }
        new y(set);
        Set set2 = set;
        Collection collectionC = c(set2, new b(this));
        collectionC.isEmpty();
        c1 c1VarB = mb.q.f14481f.b(collectionC);
        if (c1VarB != null) {
            return c1VarB;
        }
        Collection collectionC2 = c(collectionC, new c(p.f24659b.a()));
        collectionC2.isEmpty();
        return collectionC2.size() < 2 ? (c1) z8.u.w0(collectionC2) : new q0(set2).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(Set set) {
        return "This collections cannot be empty! input types: " + z8.u.k0(set, null, null, null, 0, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(r0 r0Var, r0 r0Var2) {
        q qVarA = p.f24659b.a();
        return qVarA.c(r0Var, r0Var2) && !qVarA.c(r0Var2, r0Var);
    }

    public final c1 d(List list) {
        m9.t.e(list, "types");
        list.size();
        ArrayList<c1> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1 c1Var = (c1) it.next();
            if (c1Var.T0() instanceof q0) {
                Collection collectionC = c1Var.T0().c();
                m9.t.d(collectionC, "getSupertypes(...)");
                Collection<r0> collection = collectionC;
                ArrayList arrayList2 = new ArrayList(z8.u.w(collection, 10));
                for (r0 r0Var : collection) {
                    m9.t.b(r0Var);
                    c1 c1VarD = l0.d(r0Var);
                    if (c1Var.U0()) {
                        c1VarD = c1VarD.a1(true);
                    }
                    arrayList2.add(c1VarD);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(c1Var);
            }
        }
        a aVarF = a.f24672p;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            aVarF = aVarF.f((l2) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c1 c1VarI : arrayList) {
            if (aVarF == a.f24675s) {
                if (c1VarI instanceof i) {
                    c1VarI = g1.k((i) c1VarI);
                }
                c1VarI = g1.i(c1VarI, false, 1, null);
            }
            linkedHashSet.add(c1VarI);
        }
        ArrayList arrayList3 = new ArrayList(z8.u.w(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((c1) it3.next()).S0());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it4.next();
        while (it4.hasNext()) {
            next = ((q1) next).u((q1) it4.next());
        }
        return e(linkedHashSet).b1((q1) next);
    }
}
