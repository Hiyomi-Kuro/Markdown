package fa;

import ca.b1;
import ca.g1;
import ca.l1;
import ca.q1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import yb.c1;
import yb.d2;
import yb.f2;
import yb.i2;
import yb.m2;
import yb.u1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import yb.c1;
import yb.d2;
import yb.f2;
import yb.i2;
import yb.m2;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class y extends z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z f10490q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f2 f10491r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private f2 f10492s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f10493t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f10494u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private u1 f10495v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements l9.l {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean m(l1 l1Var) {
            return Boolean.valueOf(!l1Var.q0());
        }

        @Override
        public Object m(Object codexArg1) {
            return m((l1) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements l9.l {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c1 m(c1 c1Var) {
            return y.this.S0(c1Var);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((c1) codexArg1);
        }
    }

    public y(z zVar, f2 f2Var) {
        this.f10490q = zVar;
        this.f10491r = f2Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    private static /* synthetic */ void G0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30 /* 30 */:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    private f2 Q0() {
        if (this.f10492s == null) {
            if (this.f10491r.l()) {
                this.f10492s = this.f10491r;
            } else {
                List listA = this.f10490q.o().a();
                this.f10493t = new ArrayList(listA.size());
                this.f10492s = yb.c0.b(listA, this.f10491r.k(), this, this.f10493t);
                this.f10494u = z8.u.Z(this.f10493t, new a());
            }
        }
        return this.f10492s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c1 S0(c1 c1Var) {
        return (c1Var == null || this.f10491r.l()) ? c1Var : (c1) Q0().q(c1Var, m2.INVARIANT);
    }

    @Override // ca.e
    public rb.k C(d2 d2Var) {
        if (d2Var == null) {
            G0(10);
        }
        rb.k kVarM = M(d2Var, ob.e.r(kb.i.g(this)));
        if (kVarM == null) {
            G0(11);
        }
        return kVarM;
    }

    @Override // ca.d0
    public boolean D() {
        return this.f10490q.D();
    }

    @Override // ca.e
    public boolean E() {
        return this.f10490q.E();
    }

    @Override // ca.e
    public rb.k E0() {
        rb.k kVarE0 = this.f10490q.E0();
        if (kVarE0 == null) {
            G0(28);
        }
        return kVarE0;
    }

    @Override // ca.e
    public q1 F0() {
        q1 q1VarF0 = this.f10490q.F0();
        if (q1VarF0 == null) {
            return null;
        }
        return q1VarF0.b(new b());
    }

    @Override // ca.e
    public boolean I() {
        return this.f10490q.I();
    }

    @Override // ca.e
    public rb.k J0() {
        rb.k kVarH0 = h0(ob.e.r(kb.i.g(this.f10490q)));
        if (kVarH0 == null) {
            G0(12);
        }
        return kVarH0;
    }

    @Override // ca.d0
    public boolean K0() {
        return this.f10490q.K0();
    }

    @Override // fa.z
    public rb.k M(d2 d2Var, zb.g gVar) {
        if (d2Var == null) {
            G0(5);
        }
        if (gVar == null) {
            G0(6);
        }
        rb.k kVarM = this.f10490q.M(d2Var, gVar);
        if (!this.f10491r.l()) {
            return new rb.t(kVarM, Q0());
        }
        if (kVarM == null) {
            G0(7);
        }
        return kVarM;
    }

    @Override // ca.e
    public List M0() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            G0(17);
        }
        return list;
    }

    @Override // ca.d0
    public boolean O() {
        return this.f10490q.O();
    }

    @Override // ca.e
    public boolean O0() {
        return this.f10490q.O0();
    }

    @Override // ca.i
    public boolean P() {
        return this.f10490q.P();
    }

    @Override // ca.e
    public b1 P0() {
        throw new UnsupportedOperationException();
    }

    @Override // ca.i1
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public ca.e c(f2 f2Var) {
        if (f2Var == null) {
            G0(23);
        }
        return f2Var.l() ? this : new y(this, f2.i(f2Var.k(), Q0().k()));
    }

    @Override // ca.e
    public ca.d U() {
        return this.f10490q.U();
    }

    @Override // ca.e
    public rb.k V() {
        rb.k kVarV = this.f10490q.V();
        if (kVarV == null) {
            G0(15);
        }
        return kVarV;
    }

    @Override // ca.e
    public ca.e X() {
        return this.f10490q.X();
    }

    @Override // ca.e, ca.n, ca.m
    public ca.m b() {
        ca.m mVarB = this.f10490q.b();
        if (mVarB == null) {
            G0(22);
        }
        return mVarB;
    }

    @Override // da.a
    public da.h getAnnotations() {
        da.h annotations = this.f10490q.getAnnotations();
        if (annotations == null) {
            G0(19);
        }
        return annotations;
    }

    @Override // ca.j0
    public gb.f getName() {
        gb.f name = this.f10490q.getName();
        if (name == null) {
            G0(20);
        }
        return name;
    }

    @Override // ca.e, ca.d0, ca.q
    public ca.u h() {
        ca.u uVarH = this.f10490q.h();
        if (uVarH == null) {
            G0(27);
        }
        return uVarH;
    }

    @Override // fa.z
    public rb.k h0(zb.g gVar) {
        if (gVar == null) {
            G0(13);
        }
        rb.k kVarH0 = this.f10490q.h0(gVar);
        if (!this.f10491r.l()) {
            return new rb.t(kVarH0, Q0());
        }
        if (kVarH0 == null) {
            G0(14);
        }
        return kVarH0;
    }

    @Override // ca.e
    public ca.f k() {
        ca.f fVarK = this.f10490q.k();
        if (fVarK == null) {
            G0(25);
        }
        return fVarK;
    }

    @Override // ca.e
    public boolean m() {
        return this.f10490q.m();
    }

    @Override // ca.p
    public g1 n() {
        g1 g1Var = g1.f7161a;
        if (g1Var == null) {
            G0(29);
        }
        return g1Var;
    }

    @Override // ca.h
    public u1 o() {
        u1 u1VarO = this.f10490q.o();
        if (this.f10491r.l()) {
            if (u1VarO == null) {
                G0(0);
            }
            return u1VarO;
        }
        if (this.f10495v == null) {
            f2 f2VarQ0 = Q0();
            Collection collectionC = u1VarO.c();
            ArrayList arrayList = new ArrayList(collectionC.size());
            Iterator it = collectionC.iterator();
            while (it.hasNext()) {
                arrayList.add(f2VarQ0.q((yb.r0) it.next(), m2.INVARIANT));
            }
            this.f10495v = new yb.u(this, this.f10493t, arrayList, xb.f.f23198e);
        }
        u1 u1Var = this.f10495v;
        if (u1Var == null) {
            G0(1);
        }
        return u1Var;
    }

    @Override // ca.e, ca.d0
    public ca.e0 q() {
        ca.e0 e0VarQ = this.f10490q.q();
        if (e0VarQ == null) {
            G0(26);
        }
        return e0VarQ;
    }

    @Override // ca.e
    public Collection r() {
        Collection<ca.d> collectionR = this.f10490q.r();
        ArrayList arrayList = new ArrayList(collectionR.size());
        for (ca.d dVar : collectionR) {
            arrayList.add(((ca.d) dVar.y().c(dVar.a()).m(dVar.q()).i(dVar.h()).l(dVar.k()).k(false).build()).c(Q0()));
        }
        return arrayList;
    }

    @Override // ca.e
    public boolean s() {
        return this.f10490q.s();
    }

    private static <T extends Throwable> RuntimeException rethrowDescriptorIOException(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        try {
            return oVar.g(this, obj);
        } catch (java.io.IOException exception) {
            throw rethrowDescriptorIOException(exception);
        }
    }

    @Override // ca.e, ca.h
    public c1 w() {
        c1 c1VarM = yb.u0.m(yb.x.f24028a.a(getAnnotations(), null, null), o(), i2.g(o().a()), false, J0());
        if (c1VarM == null) {
            G0(16);
        }
        return c1VarM;
    }

    @Override // ca.e, ca.i
    public List z() {
        Q0();
        List list = this.f10494u;
        if (list == null) {
            G0(30);
        }
        return list;
    }

    @Override // ca.m
    public ca.e a() {
        ca.e eVarA = this.f10490q.a();
        if (eVarA == null) {
            G0(21);
        }
        return eVarA;
    }
}
