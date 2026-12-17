package fc;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb.f f10538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lc.n f10539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f10540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.l f10541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f[] f10542e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f10543p = new a();

        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void m(ca.z zVar) {
            m9.t.e(zVar, "<this>");
            return null;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.z) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f10544p = new b();

        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void m(ca.z zVar) {
            m9.t.e(zVar, "<this>");
            return null;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.z) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final c f10545p = new c();

        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void m(ca.z zVar) {
            m9.t.e(zVar, "<this>");
            return null;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.z) codexArg1);
        }
    }

    private h(gb.f fVar, lc.n nVar, Collection collection, l9.l lVar, f... fVarArr) {
        this.f10538a = fVar;
        this.f10539b = nVar;
        this.f10540c = collection;
        this.f10541d = lVar;
        this.f10542e = fVarArr;
    }

    public final g a(ca.z zVar) {
        m9.t.e(zVar, "functionDescriptor");
        for (f fVar : this.f10542e) {
            String strA = fVar.a(zVar);
            if (strA != null) {
                return new g.b(strA);
            }
        }
        String str = (String) this.f10541d.m(zVar);
        return str != null ? new g.b(str) : g.c.f10537b;
    }

    public final boolean b(ca.z zVar) {
        m9.t.e(zVar, "functionDescriptor");
        if (this.f10538a != null && !m9.t.a(zVar.getName(), this.f10538a)) {
            return false;
        }
        if (this.f10539b != null) {
            String strF = zVar.getName().f();
            m9.t.d(strF, "asString(...)");
            if (!this.f10539b.d(strF)) {
                return false;
            }
        }
        Collection collection = this.f10540c;
        return collection == null || collection.contains(zVar.getName());
    }

    public /* synthetic */ h(gb.f fVar, f[] fVarArr, l9.l lVar, int i10, m9.k kVar) {
        this(fVar, fVarArr, (i10 & 4) != 0 ? a.f10543p : lVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(gb.f fVar, f[] fVarArr, l9.l lVar) {
        this(fVar, (lc.n) null, (Collection) null, lVar, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        m9.t.e(fVar, "name");
        m9.t.e(fVarArr, "checks");
        m9.t.e(lVar, "additionalChecks");
    }

    public /* synthetic */ h(lc.n nVar, f[] fVarArr, l9.l lVar, int i10, m9.k kVar) {
        this(nVar, fVarArr, (i10 & 4) != 0 ? b.f10544p : lVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(lc.n nVar, f[] fVarArr, l9.l lVar) {
        this((gb.f) null, nVar, (Collection) null, lVar, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        m9.t.e(nVar, "regex");
        m9.t.e(fVarArr, "checks");
        m9.t.e(lVar, "additionalChecks");
    }

    public /* synthetic */ h(Collection collection, f[] fVarArr, l9.l lVar, int i10, m9.k kVar) {
        this(collection, fVarArr, (i10 & 4) != 0 ? c.f10545p : lVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Collection collection, f[] fVarArr, l9.l lVar) {
        this((gb.f) null, (lc.n) null, collection, lVar, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        m9.t.e(collection, "nameList");
        m9.t.e(fVarArr, "checks");
        m9.t.e(lVar, "additionalChecks");
    }
}
