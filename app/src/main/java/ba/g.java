package ba;

import ca.e0;
import ca.g1;
import ca.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import m9.g0;
import m9.p0;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements ea.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gb.f f6316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gb.b f6317h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f6318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f6319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.i f6320c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f6314e = {p0.g(new g0(g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f6313d = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gb.c f6315f = z9.o.B;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final gb.b a() {
            return g.f6317h;
        }

        private a() {
        }
    }

    static {
        gb.d dVar = z9.o.a.f24440d;
        f6316g = dVar.j();
        f6317h = gb.b.f10911d.c(dVar.m());
    }

    public g(xb.n nVar, h0 h0Var, l9.l lVar) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(h0Var, "moduleDescriptor");
        m9.t.e(lVar, "computeContainingDeclaration");
        this.f6318a = h0Var;
        this.f6319b = lVar;
        this.f6320c = nVar.f(new e(this, nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z9.c d(h0 h0Var) {
        m9.t.e(h0Var, "module");
        List listN = h0Var.z0(f6315f).N();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (obj instanceof z9.c) {
                arrayList.add(obj);
            }
        }
        return (z9.c) z8.u.b0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fa.k h(g gVar, xb.n nVar) {
        fa.k kVar = new fa.k((ca.m) gVar.f6319b.m(gVar.f6318a), f6316g, e0.ABSTRACT, ca.f.INTERFACE, z8.u.e(gVar.f6318a.i().i()), g1.f7161a, false, nVar);
        kVar.Q0(new ba.a(nVar, kVar), x0.d(), null);
        return kVar;
    }

    private final fa.k i() {
        return (fa.k) xb.m.a(this.f6320c, this, f6314e[0]);
    }

    @Override // ea.b
    public Collection a(gb.c cVar) {
        m9.t.e(cVar, "packageFqName");
        return m9.t.a(cVar, f6315f) ? x0.c(i()) : x0.d();
    }

    @Override // ea.b
    public ca.e b(gb.b bVar) {
        m9.t.e(bVar, "classId");
        if (m9.t.a(bVar, f6317h)) {
            return i();
        }
        return null;
    }

    @Override // ea.b
    public boolean c(gb.c cVar, gb.f fVar) {
        m9.t.e(cVar, "packageFqName");
        m9.t.e(fVar, "name");
        return m9.t.a(fVar, f6316g) && m9.t.a(cVar, f6315f);
    }

    public /* synthetic */ g(xb.n nVar, h0 h0Var, l9.l lVar, int i10, m9.k kVar) {
        this(nVar, h0Var, (i10 & 4) != 0 ? f.f6312p : lVar);
    }
}
