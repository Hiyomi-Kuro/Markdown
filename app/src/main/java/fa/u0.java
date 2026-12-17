package fa;

import ca.g1;
import ca.s1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import yb.f2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class u0 extends w0 implements s1 {
    public static final a A = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f10471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f10472v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f10473w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f10474x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final yb.r0 f10475y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final s1 f10476z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final u0 a(ca.a aVar, s1 s1Var, int i10, da.h hVar, gb.f fVar, yb.r0 r0Var, boolean z10, boolean z11, boolean z12, yb.r0 r0Var2, g1 g1Var, l9.a aVar2) {
            m9.t.e(aVar, "containingDeclaration");
            m9.t.e(hVar, "annotations");
            m9.t.e(fVar, "name");
            m9.t.e(r0Var, "outType");
            m9.t.e(g1Var, "source");
            return aVar2 == null ? new u0(aVar, s1Var, i10, hVar, fVar, r0Var, z10, z11, z12, r0Var2, g1Var) : new b(aVar, s1Var, i10, hVar, fVar, r0Var, z10, z11, z12, r0Var2, g1Var, aVar2);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends u0 {
        private final y8.o B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ca.a aVar, s1 s1Var, int i10, da.h hVar, gb.f fVar, yb.r0 r0Var, boolean z10, boolean z11, boolean z12, yb.r0 r0Var2, g1 g1Var, l9.a aVar2) {
            super(aVar, s1Var, i10, hVar, fVar, r0Var, z10, z11, z12, r0Var2, g1Var);
            m9.t.e(aVar, "containingDeclaration");
            m9.t.e(hVar, "annotations");
            m9.t.e(fVar, "name");
            m9.t.e(r0Var, "outType");
            m9.t.e(g1Var, "source");
            m9.t.e(aVar2, "destructuringVariables");
            this.B = y8.p.a(aVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List U0(b bVar) {
            return bVar.V0();
        }

        public final List V0() {
            return (List) this.B.getValue();
        }

        @Override // fa.u0, ca.s1
        public s1 e0(ca.a aVar, gb.f fVar, int i10) {
            m9.t.e(aVar, "newOwner");
            m9.t.e(fVar, "newName");
            da.h annotations = getAnnotations();
            m9.t.d(annotations, "<get-annotations>(...)");
            yb.r0 type = getType();
            m9.t.d(type, "getType(...)");
            boolean zY0 = y0();
            boolean zD0 = d0();
            boolean zB0 = b0();
            yb.r0 r0VarM0 = m0();
            g1 g1Var = g1.f7161a;
            m9.t.d(g1Var, "NO_SOURCE");
            return new b(aVar, null, i10, annotations, fVar, type, zY0, zD0, zB0, r0VarM0, g1Var, new v0(this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ca.a aVar, s1 s1Var, int i10, da.h hVar, gb.f fVar, yb.r0 r0Var, boolean z10, boolean z11, boolean z12, yb.r0 r0Var2, g1 g1Var) {
        super(aVar, hVar, fVar, r0Var, g1Var);
        m9.t.e(aVar, "containingDeclaration");
        m9.t.e(hVar, "annotations");
        m9.t.e(fVar, "name");
        m9.t.e(r0Var, "outType");
        m9.t.e(g1Var, "source");
        this.f10471u = i10;
        this.f10472v = z10;
        this.f10473w = z11;
        this.f10474x = z12;
        this.f10475y = r0Var2;
        this.f10476z = s1Var == null ? this : s1Var;
    }

    public static final u0 Q0(ca.a aVar, s1 s1Var, int i10, da.h hVar, gb.f fVar, yb.r0 r0Var, boolean z10, boolean z11, boolean z12, yb.r0 r0Var2, g1 g1Var, l9.a aVar2) {
        return A.a(aVar, s1Var, i10, hVar, fVar, r0Var, z10, z11, z12, r0Var2, g1Var, aVar2);
    }

    public Void R0() {
        return null;
    }

    @Override // ca.i1
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public s1 c(f2 f2Var) {
        m9.t.e(f2Var, "substitutor");
        if (f2Var.l()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // ca.t1
    public /* bridge */ /* synthetic */ mb.g a0() {
        return (mb.g) (Object) R0();
    }

    @Override // ca.s1
    public boolean b0() {
        return this.f10474x;
    }

    @Override // ca.s1
    public boolean d0() {
        return this.f10473w;
    }

    @Override // ca.s1
    public s1 e0(ca.a aVar, gb.f fVar, int i10) {
        m9.t.e(aVar, "newOwner");
        m9.t.e(fVar, "newName");
        da.h annotations = getAnnotations();
        m9.t.d(annotations, "<get-annotations>(...)");
        yb.r0 type = getType();
        m9.t.d(type, "getType(...)");
        boolean zY0 = y0();
        boolean zD0 = d0();
        boolean zB0 = b0();
        yb.r0 r0VarM0 = m0();
        g1 g1Var = g1.f7161a;
        m9.t.d(g1Var, "NO_SOURCE");
        return new u0(aVar, null, i10, annotations, fVar, type, zY0, zD0, zB0, r0VarM0, g1Var);
    }

    @Override // ca.a
    public Collection f() {
        Collection collectionF = b().f();
        m9.t.d(collectionF, "getOverriddenDescriptors(...)");
        Collection collection = collectionF;
        ArrayList arrayList = new ArrayList(z8.u.w(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((s1) ((ca.a) it.next()).l().get(getIndex()));
        }
        return arrayList;
    }

    @Override // ca.s1
    public int getIndex() {
        return this.f10471u;
    }

    @Override // ca.q
    public ca.u h() {
        ca.u uVar = ca.t.f7190f;
        m9.t.d(uVar, "LOCAL");
        return uVar;
    }

    @Override // ca.t1
    public boolean l0() {
        return false;
    }

    @Override // ca.s1
    public yb.r0 m0() {
        return this.f10475y;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        m9.t.e(oVar, "visitor");
        return oVar.m(this, obj);
    }

    @Override // ca.s1
    public boolean y0() {
        if (!this.f10472v) {
            return false;
        }
        ca.a aVarB = b();
        m9.t.c(aVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
        return ((ca.b) aVarB).k().a();
    }

    @Override // fa.n, ca.m
    public ca.a b() {
        ca.m mVarB = super.b();
        m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (ca.a) mVarB;
    }

    @Override // fa.n, fa.m, ca.m
    public s1 a() {
        s1 s1Var = this.f10476z;
        return s1Var == this ? this : s1Var.a();
    }


    public boolean w0() { return false; }


    public java.util.List v0() { return java.util.Collections.emptyList(); }


    public Object T(ca.a.InterfaceC0120a ignored) { return null; }


    public boolean F() { return false; }
}
