package mb;

import ca.h0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import yb.c1;
import yb.c2;
import yb.e2;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.u0;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements u1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f14481f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f14483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f14484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c1 f14485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y8.o f14486e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: mb.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private enum EnumC0271a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;

            private static final EnumC0271a[] a() {
                return values();
            }


            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private static final /* synthetic */ f9.a f14490s = f9.b.a(a());
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14491a;

            static {
                int[] iArr = new int[EnumC0271a.values().length];
                try {
                    iArr[EnumC0271a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0271a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14491a = iArr;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private final c1 a(Collection collection, EnumC0271a enumC0271a) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                c1 c1Var = (c1) it.next();
                next = q.f14481f.e((c1) next, c1Var, enumC0271a);
            }
            return (c1) next;
        }

        private final c1 c(q qVar, q qVar2, EnumC0271a enumC0271a) {
            Set setG0;
            int i10 = b.f14491a[enumC0271a.ordinal()];
            if (i10 == 1) {
                setG0 = z8.u.g0(qVar.l(), qVar2.l());
            } else {
                if (i10 != 2) {
                    throw new y8.t();
                }
                setG0 = z8.u.O0(qVar.l(), qVar2.l());
            }
            return u0.f(q1.f23977q.k(), new q(qVar.f14482a, qVar.f14483b, setG0, null), false);
        }

        private final c1 d(q qVar, c1 c1Var) {
            if (qVar.l().contains(c1Var)) {
                return c1Var;
            }
            return null;
        }

        private final c1 e(c1 c1Var, c1 c1Var2, EnumC0271a enumC0271a) {
            if (c1Var != null && c1Var2 != null) {
                u1 u1VarT0 = c1Var.T0();
                u1 u1VarT1 = c1Var2.T0();
                boolean z10 = u1VarT0 instanceof q;
                if (z10 && (u1VarT1 instanceof q)) {
                    return c((q) u1VarT0, (q) u1VarT1, enumC0271a);
                }
                if (z10) {
                    return d((q) u1VarT0, c1Var2);
                }
                if (u1VarT1 instanceof q) {
                    return d((q) u1VarT1, c1Var);
                }
            }
            return null;
        }

        public final c1 b(Collection collection) {
            m9.t.e(collection, "types");
            return a(collection, EnumC0271a.INTERSECTION_TYPE);
        }

        private a() {
        }
    }

    public /* synthetic */ q(long j10, h0 h0Var, Set set, m9.k kVar) {
        this(j10, h0Var, set);
    }

    private final List m() {
        return (List) this.f14486e.getValue();
    }

    private final boolean n() {
        Collection collectionA = v.a(this.f14483b);
        if ((collectionA instanceof Collection) && collectionA.isEmpty()) {
            return true;
        }
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            if (this.f14484c.contains((r0) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(q qVar) {
        c1 c1VarW = qVar.i().y().w();
        m9.t.d(c1VarW, "getDefaultType(...)");
        List listR = z8.u.r(e2.f(c1VarW, z8.u.e(new c2(m2.IN_VARIANCE, qVar.f14485d)), null, 2, null));
        if (!qVar.n()) {
            listR.add(qVar.i().M());
        }
        return listR;
    }

    private final String p() {
        return '[' + z8.u.k0(this.f14484c, ",", null, null, 0, null, p.f14480p, 30, null) + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence q(r0 r0Var) {
        m9.t.e(r0Var, "it");
        return r0Var.toString();
    }

    @Override // yb.u1
    public List a() {
        return z8.u.l();
    }

    @Override // yb.u1
    public u1 b(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return this;
    }

    @Override // yb.u1
    public Collection c() {
        return m();
    }

    @Override // yb.u1
    public ca.h d() {
        return null;
    }

    @Override // yb.u1
    public boolean e() {
        return false;
    }

    @Override // yb.u1
    public z9.i i() {
        return this.f14483b.i();
    }

    public final Set l() {
        return this.f14484c;
    }

    public String toString() {
        return "IntegerLiteralType" + p();
    }

    private q(long j10, h0 h0Var, Set set) {
        this.f14485d = u0.f(q1.f23977q.k(), this, false);
        this.f14486e = y8.p.a(new o(this));
        this.f14482a = j10;
        this.f14483b = h0Var;
        this.f14484c = set;
    }
}
