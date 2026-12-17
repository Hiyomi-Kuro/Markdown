package za;

import ca.m0;
import kotlin.io.ConstantsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f24593b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ub.n f24594a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: za.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0422a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f24595a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final n f24596b;

            public C0422a(k kVar, n nVar) {
                m9.t.e(kVar, "deserializationComponentsForJava");
                m9.t.e(nVar, "deserializedDescriptorResolver");
                this.f24595a = kVar;
                this.f24596b = nVar;
            }

            public final k a() {
                return this.f24595a;
            }

            public final n b() {
                return this.f24596b;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final C0422a a(v vVar, v vVar2, qa.u uVar, String str, ub.w wVar, wa.b bVar) {
            m9.t.e(vVar, "kotlinClassFinder");
            m9.t.e(vVar2, "jvmBuiltInsKotlinClassFinder");
            m9.t.e(uVar, "javaClassFinder");
            m9.t.e(str, "moduleName");
            m9.t.e(wVar, "errorReporter");
            m9.t.e(bVar, "javaSourceElementFactory");
            xb.f fVar = new xb.f("DeserializationComponentsForJava.ModuleData");
            ba.k kVar = new ba.k(fVar, ba.k.a.FROM_DEPENDENCIES);
            gb.f fVarO = gb.f.o(Typography.less + str + Typography.greater);
            m9.t.d(fVarO, "special(...)");
            fa.f0 f0Var = new fa.f0(fVarO, fVar, kVar, null, null, null, 56, null);
            kVar.F0(f0Var);
            kVar.N0(f0Var, true);
            n nVar = new n();
            ta.o oVar = new ta.o();
            m0 m0Var = new m0(fVar, f0Var);
            ta.j jVarB = l.b(uVar, f0Var, fVar, m0Var, vVar, nVar, wVar, bVar, oVar, (ConstantsKt.MINIMUM_BLOCK_SIZE & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? d0.a.f24526a : null);
            k kVarA = l.a(f0Var, fVar, m0Var, jVarB, vVar, nVar, wVar, db.c.f9442i);
            nVar.p(kVarA);
            ra.j jVar = ra.j.f17321a;
            m9.t.d(jVar, "EMPTY");
            pb.c cVar = new pb.c(jVarB, jVar);
            oVar.c(cVar);
            ba.w wVar2 = new ba.w(fVar, vVar2, f0Var, m0Var, kVar.M0(), kVar.M0(), ub.o.a.f20513a, zb.p.f24659b.a(), new qb.b(fVar, z8.u.l()));
            f0Var.c1(f0Var);
            f0Var.U0(new fa.l(z8.u.o(cVar.a(), wVar2), "CompositeProvider@RuntimeModuleData for " + f0Var));
            return new C0422a(kVarA, nVar);
        }

        private a() {
        }
    }

    public k(xb.n nVar, ca.h0 h0Var, ub.o oVar, o oVar2, h hVar, ta.j jVar, m0 m0Var, ub.w wVar, ka.c cVar, ub.m mVar, zb.p pVar, bc.a aVar) {
        ea.c cVarM0;
        ea.a aVarM0;
        m9.t.e(nVar, "storageManager");
        m9.t.e(h0Var, "moduleDescriptor");
        m9.t.e(oVar, "configuration");
        m9.t.e(oVar2, "classDataFinder");
        m9.t.e(hVar, "annotationAndConstantLoader");
        m9.t.e(jVar, "packageFragmentProvider");
        m9.t.e(m0Var, "notFoundClasses");
        m9.t.e(wVar, "errorReporter");
        m9.t.e(cVar, "lookupTracker");
        m9.t.e(mVar, "contractDeserializer");
        m9.t.e(pVar, "kotlinTypeChecker");
        m9.t.e(aVar, "typeAttributeTranslators");
        z9.i iVarI = h0Var.i();
        ba.k kVar = iVarI instanceof ba.k ? (ba.k) iVarI : null;
        this.f24594a = new ub.n(nVar, h0Var, oVar, oVar2, hVar, jVar, ub.b0.a.f20424a, wVar, cVar, p.f24607a, z8.u.l(), m0Var, mVar, (kVar == null || (aVarM0 = kVar.M0()) == null) ? ea.a.C0159a.f9703a : aVarM0, (kVar == null || (cVarM0 = kVar.M0()) == null) ? ea.c.b.f9705a : cVarM0, fb.h.f10520a.a(), pVar, new qb.b(nVar, z8.u.l()), aVar.a(), ub.z.f20578a);
    }

    public final ub.n a() {
        return this.f24594a;
    }
}
