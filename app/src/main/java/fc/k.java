package fc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10549a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f10550b = new a();

        private a() {
            super("must be a member function", null);
        }

        @Override // fc.f
        public boolean b(ca.z zVar) {
            m9.t.e(zVar, "functionDescriptor");
            return zVar.i0() != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f10551b = new b();

        private b() {
            super("must be a member or an extension function", null);
        }

        @Override // fc.f
        public boolean b(ca.z zVar) {
            m9.t.e(zVar, "functionDescriptor");
            return (zVar.i0() == null && zVar.n0() == null) ? false : true;
        }
    }

    public /* synthetic */ k(String str, m9.k kVar) {
        this(str);
    }

    @Override // fc.f
    public /* bridge */ String a(ca.z zVar) {
        return f.a.a(this, zVar);
    }

    @Override // fc.f
    public String getDescription() {
        return this.f10549a;
    }

    private k(String str) {
        this.f10549a = str;
    }
}
