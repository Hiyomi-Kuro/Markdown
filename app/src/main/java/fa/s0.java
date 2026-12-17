package fa;

import ca.b1;
import ca.g1;
import ca.k1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yb.c1;
import yb.f2;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 extends s implements q0 {
    private final xb.n T;
    private final k1 U;
    private final xb.j V;
    private ca.d W;
    static final /* synthetic */ t9.k[] Y = {m9.p0.g(new m9.g0(s0.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};
    public static final a X = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final f2 c(k1 k1Var) {
            if (k1Var.v() == null) {
                return null;
            }
            return f2.g(k1Var.Z());
        }

        public final q0 b(xb.n nVar, k1 k1Var, ca.d dVar) {
            ca.d dVarC;
            List listL;
            m9.t.e(nVar, "storageManager");
            m9.t.e(k1Var, "typeAliasDescriptor");
            m9.t.e(dVar, "constructor");
            f2 f2VarC = c(k1Var);
            if (f2VarC == null || (dVarC = dVar.c(f2VarC)) == null) {
                return null;
            }
            da.h annotations = dVar.getAnnotations();
            ca.b.a aVarK = dVar.k();
            m9.t.d(aVarK, "getKind(...)");
            g1 g1VarN = k1Var.n();
            m9.t.d(g1VarN, "getSource(...)");
            s0 s0Var = new s0(nVar, k1Var, dVarC, null, annotations, aVarK, g1VarN, null);
            List listU0 = s.U0(s0Var, dVar.l(), f2VarC);
            if (listU0 == null) {
                return null;
            }
            c1 c1VarC = yb.l0.c(dVarC.g().W0());
            c1 c1VarW = k1Var.w();
            m9.t.d(c1VarW, "getDefaultType(...)");
            c1 c1VarJ = yb.g1.j(c1VarC, c1VarW);
            b1 b1VarI0 = dVar.i0();
            b1 b1VarI = b1VarI0 != null ? kb.h.i(s0Var, f2VarC.o(b1VarI0.getType(), m2.INVARIANT), da.h.f9348e.b()) : null;
            ca.e eVarV = k1Var.v();
            if (eVarV != null) {
                List listV0 = dVar.v0();
                m9.t.d(listV0, "getContextReceiverParameters(...)");
                listL = new ArrayList(z8.u.w(listV0, 10));
                int i10 = 0;
                for (Object obj : listV0) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        z8.u.v();
                    }
                    b1 b1Var = (b1) obj;
                    yb.r0 r0VarO = f2VarC.o(b1Var.getType(), m2.INVARIANT);
                    sb.g value = b1Var.getValue();
                    m9.t.c(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listL.add(kb.h.c(eVarV, r0VarO, ((sb.f) value).a(), da.h.f9348e.b(), i10));
                    i10 = i11;
                }
            } else {
                listL = z8.u.l();
            }
            s0Var.X0(b1VarI, null, listL, k1Var.z(), listU0, c1VarJ, ca.e0.FINAL, k1Var.h());
            return s0Var;
        }

        private a() {
        }
    }

    public /* synthetic */ s0(xb.n nVar, k1 k1Var, ca.d dVar, q0 q0Var, da.h hVar, ca.b.a aVar, g1 g1Var, m9.k kVar) {
        this(nVar, k1Var, dVar, q0Var, hVar, aVar, g1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s0 x1(s0 s0Var, ca.d dVar) {
        xb.n nVar = s0Var.T;
        k1 k1VarV1 = s0Var.v1();
        da.h annotations = dVar.getAnnotations();
        ca.b.a aVarK = dVar.k();
        m9.t.d(aVarK, "getKind(...)");
        g1 g1VarN = s0Var.v1().n();
        m9.t.d(g1VarN, "getSource(...)");
        s0 s0Var2 = new s0(nVar, k1VarV1, dVar, s0Var, annotations, aVarK, g1VarN);
        f2 f2VarC = X.c(s0Var.v1());
        if (f2VarC == null) {
            return null;
        }
        b1 b1VarI0 = dVar.i0();
        b1 b1VarC = b1VarI0 != null ? b1VarI0.c(f2VarC) : null;
        List listV0 = dVar.v0();
        m9.t.d(listV0, "getContextReceiverParameters(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(listV0, 10));
        Iterator it = listV0.iterator();
        while (it.hasNext()) {
            arrayList.add(((b1) it.next()).c(f2VarC));
        }
        s0Var2.X0(null, b1VarC, arrayList, s0Var.v1().z(), s0Var.l(), s0Var.g(), ca.e0.FINAL, s0Var.v1().h());
        return s0Var2;
    }

    @Override // ca.l
    public boolean G() {
        return r0().G();
    }

    @Override // ca.l
    public ca.e H() {
        ca.e eVarH = r0().H();
        m9.t.d(eVarH, "getConstructedClass(...)");
        return eVarH;
    }

    @Override // fa.s, ca.a
    public yb.r0 g() {
        yb.r0 r0VarG = super.g();
        m9.t.b(r0VarG);
        return r0VarG;
    }

    @Override // fa.q0
    public ca.d r0() {
        return this.W;
    }

    @Override // ca.b
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public q0 B(ca.m mVar, ca.e0 e0Var, ca.u uVar, ca.b.a aVar, boolean z10) {
        m9.t.e(mVar, "newOwner");
        m9.t.e(e0Var, "modality");
        m9.t.e(uVar, "visibility");
        m9.t.e(aVar, "kind");
        ca.z zVarBuild = y().s(mVar).m(e0Var).i(uVar).l(aVar).k(z10).build();
        m9.t.c(zVarBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (q0) zVarBuild;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fa.s
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public s0 R0(ca.m mVar, ca.z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        m9.t.e(mVar, "newOwner");
        m9.t.e(aVar, "kind");
        m9.t.e(hVar, "annotations");
        m9.t.e(g1Var, "source");
        ca.b.a aVar2 = ca.b.a.DECLARATION;
        if (aVar != aVar2) {
            ca.b.a aVar3 = ca.b.a.SYNTHESIZED;
        }
        return new s0(this.T, v1(), r0(), this, hVar, aVar2, g1Var);
    }

    @Override // fa.n, ca.m
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public k1 b() {
        return v1();
    }

    @Override // fa.s, fa.n, fa.m, ca.m
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public q0 a() {
        ca.z zVarA = super.a();
        m9.t.c(zVarA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (q0) zVarA;
    }

    public k1 v1() {
        return this.U;
    }

    @Override // fa.s, ca.z, ca.i1
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public q0 c(f2 f2Var) {
        m9.t.e(f2Var, "substitutor");
        ca.z zVarC = super.c(f2Var);
        m9.t.c(zVarC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        s0 s0Var = (s0) zVarC;
        f2 f2VarG = f2.g(s0Var.g());
        m9.t.d(f2VarG, "create(...)");
        ca.d dVarC = r0().a().c(f2VarG);
        if (dVarC == null) {
            return null;
        }
        s0Var.W = dVarC;
        return s0Var;
    }

    private s0(xb.n nVar, k1 k1Var, ca.d dVar, q0 q0Var, da.h hVar, ca.b.a aVar, g1 g1Var) {
        super(k1Var, q0Var, hVar, gb.h.f10941j, aVar, g1Var);
        this.T = nVar;
        this.U = k1Var;
        b1(v1().K0());
        this.V = nVar.h(new r0(this, dVar));
        this.W = dVar;
    }
}
