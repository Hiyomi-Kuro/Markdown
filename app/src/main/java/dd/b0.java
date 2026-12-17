package dd;

import java.util.List;
import java.util.Map;
import m9.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f9478a = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f9479b = a.f9480b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements ad.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9480b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f9481c = "kotlinx.serialization.json.JsonObject";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ ad.f f9482a = zc.a.i(zc.a.y(u0.f14430a), p.f9508a).a();

        private a() {
        }

        @Override // ad.f
        public List getAnnotations() {
            return this.f9482a.getAnnotations();
        }

        @Override // ad.f
        public ad.l k() {
            return this.f9482a.k();
        }

        @Override // ad.f
        public boolean m() {
            return this.f9482a.m();
        }

        @Override // ad.f
        public String n() {
            return f9481c;
        }

        @Override // ad.f
        public boolean o() {
            return this.f9482a.o();
        }

        @Override // ad.f
        public int p(String str) {
            m9.t.e(str, "name");
            return this.f9482a.p(str);
        }

        @Override // ad.f
        public int q() {
            return this.f9482a.q();
        }

        @Override // ad.f
        public String r(int i10) {
            return this.f9482a.r(i10);
        }

        @Override // ad.f
        public List s(int i10) {
            return this.f9482a.s(i10);
        }

        @Override // ad.f
        public ad.f t(int i10) {
            return this.f9482a.t(i10);
        }

        @Override // ad.f
        public boolean u(int i10) {
            return this.f9482a.u(i10);
        }
    }

    private b0() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f9479b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a0 e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        q.g(hVar);
        return new a0((Map) zc.a.i(zc.a.y(u0.f14430a), p.f9508a).e(hVar));
    }


    @Override
    public void d(bd.j jVar, Object obj) {
        g(jVar, (a0) obj);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void g(bd.j jVar, a0 a0Var) {
        m9.t.e(jVar, "encoder");
        m9.t.e(a0Var, "value");
        q.h(jVar);
        zc.a.i(zc.a.y(u0.f14430a), p.f9508a).d(jVar, a0Var);
    }
}
