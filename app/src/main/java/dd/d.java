package dd;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f9484a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f9485b = a.f9486b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements ad.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9486b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f9487c = "kotlinx.serialization.json.JsonArray";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ ad.f f9488a = zc.a.g(p.f9508a).a();

        private a() {
        }

        @Override // ad.f
        public List getAnnotations() {
            return this.f9488a.getAnnotations();
        }

        @Override // ad.f
        public ad.l k() {
            return this.f9488a.k();
        }

        @Override // ad.f
        public boolean m() {
            return this.f9488a.m();
        }

        @Override // ad.f
        public String n() {
            return f9487c;
        }

        @Override // ad.f
        public boolean o() {
            return this.f9488a.o();
        }

        @Override // ad.f
        public int p(String str) {
            m9.t.e(str, "name");
            return this.f9488a.p(str);
        }

        @Override // ad.f
        public int q() {
            return this.f9488a.q();
        }

        @Override // ad.f
        public String r(int i10) {
            return this.f9488a.r(i10);
        }

        @Override // ad.f
        public List s(int i10) {
            return this.f9488a.s(i10);
        }

        @Override // ad.f
        public ad.f t(int i10) {
            return this.f9488a.t(i10);
        }

        @Override // ad.f
        public boolean u(int i10) {
            return this.f9488a.u(i10);
        }
    }

    private d() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f9485b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        q.g(hVar);
        return new c((List) zc.a.g(p.f9508a).e(hVar));
    }


    @Override
    public void d(bd.j jVar, Object obj) {
        g(jVar, (c) obj);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void g(bd.j jVar, c cVar) {
        m9.t.e(jVar, "encoder");
        m9.t.e(cVar, "value");
        q.h(jVar);
        zc.a.g(p.f9508a).d(jVar, cVar);
    }
}
