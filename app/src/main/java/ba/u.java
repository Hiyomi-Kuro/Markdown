package ba;

import c.j0;
import ca.e0;
import ca.f1;
import ca.g1;
import ca.h0;
import ca.m0;
import ca.s1;
import ca.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m9.g0;
import m9.o0;
import m9.p0;
import y8.n0;
import yb.c1;
import yb.f2;
import yb.r0;
import yb.x0;
import za.b0;
import za.c0;
import za.f0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements ea.a, ea.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f6349i = {p0.g(new g0(u.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0)), p0.g(new g0(u.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), p0.g(new g0(u.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f6350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ba.d f6351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.i f6352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r0 f6353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.i f6354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final xb.a f6355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final xb.i f6356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final xb.g f6357h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum a {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ f9.a f6364v = f9.b.a(a.values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6365a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f6365a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends fa.h0 {
        c(h0 h0Var, gb.c cVar) {
            super(h0Var, cVar);
        }

        @Override // ca.n0
        /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
        public rb.k.b u() {
            return rb.k.b.f17382b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends ic.b.AbstractC0217b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f6367b;

        d(String str, o0 o0Var) {
            this.f6366a = str;
            this.f6367b = o0Var;
        }


        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean d(ca.e eVar) {
            m9.t.e(eVar, "javaClassDescriptor");
            String strA = b0.a(f0.f24538a, eVar, this.f6366a);
            x xVar = x.f6371a;
            if (xVar.f().contains(strA)) {
                this.f6367b.f14422p = a.HIDDEN;
            } else if (xVar.i().contains(strA)) {
                this.f6367b.f14422p = a.VISIBLE;
            } else if (xVar.c().contains(strA)) {
                this.f6367b.f14422p = a.DEPRECATED_LIST_METHODS;
            } else if (xVar.d().contains(strA)) {
                this.f6367b.f14422p = a.DROP;
            }
            return this.f6367b.f14422p == null;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a e() {
            a aVar = (a) this.f6367b.f14422p;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }

        @Override // ic.b.d
        public Object a() {
            return e();
        }

        @Override // ic.b.d
        public boolean c(Object obj) {
            return d((ca.e) obj);
        }
    }

    public u(h0 h0Var, xb.n nVar, l9.a aVar) {
        m9.t.e(h0Var, "moduleDescriptor");
        m9.t.e(nVar, "storageManager");
        m9.t.e(aVar, "settingsComputation");
        this.f6350a = h0Var;
        this.f6351b = ba.d.f6309a;
        this.f6352c = nVar.f(aVar);
        this.f6353d = q(nVar);
        this.f6354e = nVar.f(new l(this, nVar));
        this.f6355f = nVar.d();
        this.f6356g = nVar.f(new m(this));
        this.f6357h = nVar.e(new n(this));
    }

    private final a A(z zVar) {
        ca.m mVarB = zVar.b();
        m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objB = ic.b.b(z8.u.e((ca.e) mVarB), new t(this), new d(c0.c(zVar, false, false, 3, null), new o0()));
        m9.t.d(objB, "dfs(...)");
        return (a) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable B(u uVar, ca.e eVar) {
        Collection collectionC = eVar.o().c();
        m9.t.d(collectionC, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            ca.h hVarD = ((r0) it.next()).T0().d();
            ca.e eVarZ = null;
            ca.h hVarA = hVarD != null ? hVarD.a() : null;
            ca.e eVar2 = hVarA instanceof ca.e ? (ca.e) hVarA : null;
            if (eVar2 != null && (eVarZ = uVar.z(eVar2)) == null) {
                eVarZ = eVar2;
            }
            if (eVarZ != null) {
                arrayList.add(eVarZ);
            }
        }
        return arrayList;
    }

    private final da.h C() {
        return (da.h) xb.m.a(this.f6356g, this, f6349i[2]);
    }

    private final k.b D() {
        return (k.b) xb.m.a(this.f6352c, this, f6349i[0]);
    }

    private final boolean E(f1 f1Var, boolean z10) {
        ca.m mVarB = f1Var.b();
        m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strC = c0.c(f1Var, false, false, 3, null);
        if (z10 ^ x.f6371a.g().contains(b0.a(f0.f24538a, (ca.e) mVarB, strC))) {
            return true;
        }
        Boolean boolE = ic.b.e(z8.u.e(f1Var), r.f6346a, new s(this));
        m9.t.d(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable F(ca.b bVar) {
        return bVar.a().f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final Boolean G(u uVar, ca.b bVar) {
        boolean z10;
        if (bVar.k() == ca.b.a.DECLARATION) {
            ba.d dVar = uVar.f6351b;
            ca.m mVarB = bVar.b();
            m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (dVar.c((ca.e) mVarB)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private final boolean H(ca.l lVar, ca.e eVar) {
        if (lVar.l().size() != 1) {
            return false;
        }
        List listL = lVar.l();
        m9.t.d(listL, "getValueParameters(...)");
        ca.h hVarD = ((s1) z8.u.x0(listL)).getType().T0().d();
        return m9.t.a(hVarD != null ? ob.e.p(hVarD) : null, ob.e.p(eVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final da.h I(u uVar) {
        return da.h.f9348e.a(z8.u.e(da.g.c(uVar.f6350a.i(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 o(u uVar, xb.n nVar) {
        return ca.y.d(uVar.D().a(), g.f6313d.a(), new m0(nVar, uVar.D().a())).w();
    }

    private final f1 p(wb.m mVar, f1 f1Var) {
        z.a aVarY = f1Var.y();
        aVarY.s(mVar);
        aVarY.i(ca.t.f7189e);
        aVarY.o(mVar.w());
        aVarY.f(mVar.P0());
        z zVarBuild = aVarY.build();
        m9.t.b(zVarBuild);
        return (f1) zVarBuild;
    }

    private final r0 q(xb.n nVar) {
        fa.k kVar = new fa.k(new c(this.f6350a, new gb.c("java.io")), gb.f.l("Serializable"), e0.ABSTRACT, ca.f.INTERFACE, z8.u.e(new x0(nVar, new o(this))), g1.f7161a, false, nVar);
        kVar.Q0(rb.k.b.f17382b, z8.x0.d(), null);
        c1 c1VarW = kVar.w();
        m9.t.d(c1VarW, "getDefaultType(...)");
        return c1VarW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 r(u uVar) {
        c1 c1VarI = uVar.f6350a.i().i();
        m9.t.d(c1VarI, "getAnyType(...)");
        return c1VarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final da.h s(u uVar, y8.v vVar) {
        m9.t.e(vVar, "<destruct>");
        String str = (String) vVar.a();
        String str2 = (String) vVar.b();
        return da.h.f9348e.a(z8.u.e(da.g.b(uVar.f6350a.i(), '\'' + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", "HIDDEN", false)));
    }

    private final Collection t(ca.e eVar, l9.l lVar) {
        ua.n nVarZ = z(eVar);
        if (nVarZ == null) {
            return z8.u.l();
        }
        Collection collectionG = this.f6351b.g(ob.e.o(nVarZ), ba.b.f6287h.a());
        ca.e eVar2 = (ca.e) z8.u.n0(collectionG);
        if (eVar2 == null) {
            return z8.u.l();
        }
        ic.k.b bVar = ic.k.f12172r;
        ArrayList arrayList = new ArrayList(z8.u.w(collectionG, 10));
        Iterator it = collectionG.iterator();
        while (it.hasNext()) {
            arrayList.add(ob.e.o((ca.e) it.next()));
        }
        ic.k kVarB = bVar.b(arrayList);
        boolean zC = this.f6351b.c(eVar);
        rb.k kVarJ0 = ((ca.e) this.f6355f.a(ob.e.o(nVarZ), new q(nVarZ, eVar2))).J0();
        m9.t.d(kVarJ0, "getUnsubstitutedMemberScope(...)");
        Iterable iterable = (Iterable) lVar.m(kVarJ0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            f1 f1Var = (f1) obj;
            if (f1Var.k() == ca.b.a.DECLARATION && f1Var.h().d() && !z9.i.l0(f1Var)) {
                Collection collectionF = f1Var.f();
                m9.t.d(collectionF, "getOverriddenDescriptors(...)");
                Collection collection = collectionF;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            ca.m mVarB = ((z) it2.next()).b();
                            m9.t.d(mVarB, "getContainingDeclaration(...)");
                            if (kVarB.contains(ob.e.o(mVarB))) {
                            }
                        }
                    }
                }
                if (!E(f1Var, zC)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.e u(ua.n nVar, ca.e eVar) {
        ra.j jVar = ra.j.f17321a;
        m9.t.d(jVar, "EMPTY");
        return nVar.V0(jVar, eVar);
    }

    private final c1 v() {
        return (c1) xb.m.a(this.f6354e, this, f6349i[1]);
    }

    private static final boolean w(ca.l lVar, f2 f2Var, ca.l lVar2) {
        return kb.o.x(lVar, lVar2.c(f2Var)) == kb.o.i.a.OVERRIDABLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection x(gb.f fVar, rb.k kVar) {
        m9.t.e(kVar, "it");
        return kVar.d(fVar, ka.d.FROM_BUILTINS);
    }

    private final ua.n z(ca.e eVar) {
        gb.b bVarN;
        gb.c cVarA;
        if (z9.i.b0(eVar) || !z9.i.C0(eVar)) {
            return null;
        }
        gb.d dVarP = ob.e.p(eVar);
        if (dVarP.f() && (bVarN = ba.c.f6289a.n(dVarP)) != null && (cVarA = bVarN.a()) != null) {
            ca.e eVarD = ca.s.d(D().a(), cVarA, ka.d.FROM_BUILTINS);
            if (eVarD instanceof ua.n) {
                return (ua.n) eVarD;
            }
        }
        return null;
    }

    @Override // ea.a
    public Collection a(ca.e eVar) {
        m9.t.e(eVar, "classDescriptor");
        gb.d dVarP = ob.e.p(eVar);
        x xVar = x.f6371a;
        if (xVar.j(dVarP)) {
            return z8.u.o(v(), this.f6353d);
        }
        return xVar.k(dVarP) ? z8.u.e(this.f6353d) : z8.u.l();
    }

    @Override // ea.a
    public Collection b(gb.f fVar, ca.e eVar) {
        da.h hVar;
        m9.t.e(fVar, "name");
        m9.t.e(eVar, "classDescriptor");
        if (m9.t.a(fVar, ba.a.f6285e.a()) && (eVar instanceof wb.m) && z9.i.e0(eVar)) {
            wb.m mVar = (wb.m) eVar;
            List listK0 = mVar.k1().K0();
            m9.t.d(listK0, "getFunctionList(...)");
            if (!j0.a(listK0) || !listK0.isEmpty()) {
                Iterator it = listK0.iterator();
                while (it.hasNext()) {
                    if (m9.t.a(ub.m0.b(mVar.j1().g(), ((bb.j) it.next()).w0()), ba.a.f6285e.a())) {
                        return z8.u.l();
                    }
                }
            }
            return z8.u.e(p(mVar, (f1) z8.u.w0(v().u().d(fVar, ka.d.FROM_BUILTINS))));
        }
        if (!D().b()) {
            return z8.u.l();
        }
        Collection<f1> collectionT = t(eVar, new p(fVar));
        ArrayList arrayList = new ArrayList();
        for (f1 f1Var : collectionT) {
            ca.m mVarB = f1Var.b();
            m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            z zVarC = f1Var.c(y.a((ca.e) mVarB, eVar).c());
            m9.t.c(zVarC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            z.a aVarY = ((f1) zVarC).y();
            aVarY.s(eVar);
            aVarY.f(eVar.P0());
            aVarY.g();
            int i10 = b.f6365a[A(f1Var).ordinal()];
            f1 f1Var2 = null;
            if (i10 != 1) {
                if (i10 == 2) {
                    gb.f name = f1Var.getName();
                    if (m9.t.a(name, v.a())) {
                        hVar = (da.h) this.f6357h.m(y8.c0.a(f1Var.getName().f(), "first"));
                    } else {
                        if (!m9.t.a(name, v.b())) {
                            throw new IllegalStateException(("Unexpected name: " + f1Var.getName()).toString());
                        }
                        hVar = (da.h) this.f6357h.m(y8.c0.a(f1Var.getName().f(), "last"));
                    }
                    aVarY.e(hVar);
                } else if (i10 == 3) {
                    aVarY.e(C());
                } else if (i10 != 4) {
                    if (i10 != 5) {
                        throw new y8.t();
                    }
                    n0 n0Var = n0.f23721a;
                }
                z zVarBuild = aVarY.build();
                m9.t.b(zVarBuild);
                f1Var2 = (f1) zVarBuild;
            } else if (!ca.f0.a(eVar)) {
                aVarY.j();
                z zVarBuild2 = aVarY.build();
                m9.t.b(zVarBuild2);
                f1Var2 = (f1) zVarBuild2;
            }
            if (f1Var2 != null) {
                arrayList.add(f1Var2);
            }
        }
        return arrayList;
    }

    @Override // ea.a
    public Collection d(ca.e eVar) {
        m9.t.e(eVar, "classDescriptor");
        if (eVar.k() != ca.f.CLASS || !D().b()) {
            return z8.u.l();
        }
        ua.n nVarZ = z(eVar);
        if (nVarZ == null) {
            return z8.u.l();
        }
        ca.e eVarF = ba.d.f(this.f6351b, ob.e.o(nVarZ), ba.b.f6287h.a(), null, 4, null);
        if (eVarF == null) {
            return z8.u.l();
        }
        f2 f2VarC = y.a(eVarF, nVarZ).c();
        List listX0 = nVarZ.r();
        ArrayList<ca.d> arrayList = new ArrayList();
        for (Object obj : listX0) {
            ca.d dVar = (ca.d) obj;
            if (dVar.h().d()) {
                Collection collectionR = eVarF.r();
                m9.t.d(collectionR, "getConstructors(...)");
                Collection collection = collectionR;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ca.d dVar2 = (ca.d) it.next();
                            m9.t.b(dVar2);
                            if (w(dVar2, f2VarC, dVar)) {
                            }
                        }
                    }
                }
                if (!H(dVar, eVar) && !z9.i.l0(dVar) && !x.f6371a.e().contains(b0.a(f0.f24538a, nVarZ, c0.c(dVar, false, false, 3, null)))) {
                    arrayList.add(dVar);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
        for (ca.d dVar3 : arrayList) {
            z.a aVarY = dVar3.y();
            aVarY.s(eVar);
            aVarY.o(eVar.w());
            aVarY.g();
            aVarY.b(f2VarC.k());
            if (!x.f6371a.h().contains(b0.a(f0.f24538a, nVarZ, c0.c(dVar3, false, false, 3, null)))) {
                aVarY.e(C());
            }
            z zVarBuild = aVarY.build();
            m9.t.c(zVarBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((ca.d) zVarBuild);
        }
        return arrayList2;
    }

    @Override // ea.c
    public boolean e(ca.e eVar, f1 f1Var) {
        m9.t.e(eVar, "classDescriptor");
        m9.t.e(f1Var, "functionDescriptor");
        ua.n nVarZ = z(eVar);
        if (nVarZ == null || !f1Var.getAnnotations().i(ea.d.a())) {
            return true;
        }
        if (!D().b()) {
            return false;
        }
        String strC = c0.c(f1Var, false, false, 3, null);
        ua.z zVarA1 = nVarZ.J0();
        gb.f name = f1Var.getName();
        m9.t.d(name, "getName(...)");
        Collection collectionD = zVarA1.d(name, ka.d.FROM_BUILTINS);
        if ((collectionD instanceof Collection) && collectionD.isEmpty()) {
            return false;
        }
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            if (m9.t.a(c0.c((f1) it.next(), false, false, 3, null), strC)) {
                return true;
            }
        }
        return false;
    }

    @Override // ea.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Set c(ca.e eVar) {
        ua.z zVarA1;
        Set setA;
        m9.t.e(eVar, "classDescriptor");
        if (!D().b()) {
            return z8.x0.d();
        }
        ua.n nVarZ = z(eVar);
        return (nVarZ == null || (zVarA1 = nVarZ.J0()) == null || (setA = zVarA1.a()) == null) ? z8.x0.d() : setA;
    }
}
