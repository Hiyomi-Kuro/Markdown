package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ yc.b f7256a;

        a(yc.b bVar) {
            this.f7256a = bVar;
        }

        @Override // yc.b, yc.j, yc.a
        public ad.f a() {
            throw new IllegalStateException("unsupported");
        }

        @Override // cd.a0
        public /* synthetic */ yc.b[] b() {
            return z.a(this);
        }

        @Override // cd.a0
        public yc.b[] c() {
            return new yc.b[]{this.f7256a};
        }

        @Override // yc.j
        public void d(bd.j jVar, Object obj) {
            m9.t.e(jVar, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // yc.a
        public Object e(bd.h hVar) {
            m9.t.e(hVar, "decoder");
            throw new IllegalStateException("unsupported");
        }
    }

    public static final ad.f a(String str, yc.b bVar) {
        m9.t.e(str, "name");
        m9.t.e(bVar, "primitiveSerializer");
        return new b0(str, new a(bVar));
    }
}
