package fc;

import yb.c1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f10599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10600c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f10601d = new a();

        private a() {
            super("Boolean", u.f10597p, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 c(z9.i iVar) {
            m9.t.e(iVar, "<this>");
            c1 c1VarO = iVar.o();
            m9.t.d(c1VarO, "getBooleanType(...)");
            return c1VarO;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f10602d = new b();

        private b() {
            super("Int", w.f10604p, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 c(z9.i iVar) {
            m9.t.e(iVar, "<this>");
            c1 c1VarE = iVar.E();
            m9.t.d(c1VarE, "getIntType(...)");
            return c1VarE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f10603d = new c();

        private c() {
            super("Unit", x.f10605p, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 c(z9.i iVar) {
            m9.t.e(iVar, "<this>");
            c1 c1VarA0 = iVar.a0();
            m9.t.d(c1VarA0, "getUnitType(...)");
            return c1VarA0;
        }
    }

    public /* synthetic */ v(String str, l9.l lVar, m9.k kVar) {
        this(str, lVar);
    }

    @Override // fc.f
    public /* bridge */ String a(ca.z zVar) {
        return f.a.a(this, zVar);
    }

    @Override // fc.f
    public boolean b(ca.z zVar) {
        m9.t.e(zVar, "functionDescriptor");
        return m9.t.a(zVar.g(), this.f10599b.m(ob.e.m(zVar)));
    }

    @Override // fc.f
    public String getDescription() {
        return this.f10600c;
    }

    private v(String str, l9.l lVar) {
        this.f10598a = str;
        this.f10599b = lVar;
        this.f10600c = "must return " + str;
    }
}
