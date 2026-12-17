package fc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10523a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10524b;

        private static String message(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must have at least ");
            sb2.append(i10);
            sb2.append(" value parameter");
            sb2.append(i10 > 1 ? "s" : "");
            return sb2.toString();
        }

        public a(int i10) {
            super(message(i10), null);
            this.f10524b = i10;
        }

        @Override // fc.f
        public boolean b(ca.z zVar) {
            m9.t.e(zVar, "functionDescriptor");
            return zVar.l().size() >= this.f10524b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10525b;

        public b(int i10) {
            super("must have exactly " + i10 + " value parameters", null);
            this.f10525b = i10;
        }

        @Override // fc.f
        public boolean b(ca.z zVar) {
            m9.t.e(zVar, "functionDescriptor");
            return zVar.l().size() == this.f10525b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f10526b = new c();

        private c() {
            super("must have no value parameters", null);
        }

        @Override // fc.f
        public boolean b(ca.z zVar) {
            m9.t.e(zVar, "functionDescriptor");
            return zVar.l().isEmpty();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f10527b = new d();

        private d() {
            super("must have a single value parameter", null);
        }

        @Override // fc.f
        public boolean b(ca.z zVar) {
            m9.t.e(zVar, "functionDescriptor");
            return zVar.l().size() == 1;
        }
    }

    public /* synthetic */ a0(String str, m9.k kVar) {
        this(str);
    }

    @Override // fc.f
    public /* bridge */ String a(ca.z zVar) {
        return f.a.a(this, zVar);
    }

    @Override // fc.f
    public String getDescription() {
        return this.f10523a;
    }

    private a0(String str) {
        this.f10523a = str;
    }
}
