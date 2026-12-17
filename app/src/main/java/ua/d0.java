package ua;

import ca.g1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends fa.h0 {
    static final /* synthetic */ t9.k[] D = {m9.p0.g(new m9.g0(d0.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0)), m9.p0.g(new m9.g0(d0.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0))};
    private final xb.i A;
    private final da.h B;
    private final xb.i C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final xa.u f20307v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ta.k f20308w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final db.c f20309x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final xb.i f20310y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final f f20311z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20312a;

        static {
            int[] iArr = new int[ab.a.EnumC0013a.values().length];
            try {
                iArr[ab.a.EnumC0013a.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ab.a.EnumC0013a.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20312a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ta.k kVar, xa.u uVar) {
        super(kVar.d(), uVar.e());
        m9.t.e(kVar, "outerContext");
        m9.t.e(uVar, "jPackage");
        this.f20307v = uVar;
        ta.k kVarF = ta.c.f(kVar, this, null, 0, 6, null);
        this.f20308w = kVarF;
        this.f20309x = kVar.a().b().f().g().g();
        this.f20310y = kVarF.e().f(new a0(this));
        this.f20311z = new f(kVarF, uVar, this);
        this.A = kVarF.e().g(new b0(this), z8.u.l());
        this.B = kVarF.a().i().a() ? da.h.f9348e.b() : ta.h.a(kVarF, uVar);
        this.C = kVarF.e().f(new c0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map S0(d0 d0Var) {
        List<String> listA = d0Var.f20308w.a().o().a(d0Var.e().a());
        ArrayList arrayList = new ArrayList();
        for (String str : listA) {
            gb.b.a aVar = gb.b.f10911d;
            gb.c cVarE = pb.d.d(str).e();
            m9.t.d(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            za.x xVarA = za.w.a(d0Var.f20308w.a().j(), aVar.c(cVarE), d0Var.f20309x);
            y8.v vVarA = xVarA != null ? y8.c0.a(str, xVarA) : null;
            if (vVarA != null) {
                arrayList.add(vVarA);
            }
        }
        return z8.p0.r(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap X0(d0 d0Var) {
        HashMap map = new HashMap();
        for (Object entryObject : d0Var.U0().entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            String str = (String) entry.getKey();
            za.x xVar = (za.x) entry.getValue();
            pb.d dVarD = pb.d.d(str);
            m9.t.d(dVarD, "byInternalName(...)");
            ab.a aVarB = xVar.b();
            int i10 = a.f20312a[aVarB.c().ordinal()];
            if (i10 == 1) {
                String strE = aVarB.e();
                if (strE != null) {
                    map.put(dVarD, pb.d.d(strE));
                }
            } else if (i10 == 2) {
                map.put(dVarD, dVarD);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Y0(d0 d0Var) {
        Collection collectionC = d0Var.f20307v.C();
        ArrayList arrayList = new ArrayList(z8.u.w(collectionC, 10));
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            arrayList.add(((xa.u) it.next()).e());
        }
        return arrayList;
    }

    public final ca.e T0(xa.g gVar) {
        m9.t.e(gVar, "jClass");
        return this.f20311z.i().k0(gVar);
    }

    public final Map U0() {
        return (Map) xb.m.a(this.f20310y, this, D[0]);
    }

    @Override // ca.n0
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public f u() {
        return this.f20311z;
    }

    public final List W0() {
        return (List) this.A.b();
    }

    @Override // da.b, da.a
    public da.h getAnnotations() {
        return this.B;
    }

    @Override // fa.h0, fa.n, ca.p
    public g1 n() {
        return new za.y(this);
    }

    @Override // fa.h0, fa.m
    public String toString() {
        return "Lazy Java package fragment: " + e() + " of module " + this.f20308w.a().m();
    }
}
