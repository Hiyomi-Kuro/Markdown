package p4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l9.p f16143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final oc.v f16144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d0 f16145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c9.i f16146d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l9.p pVar, oc.v vVar, d0 d0Var, c9.i iVar) {
            super(null);
            m9.t.e(pVar, "transform");
            m9.t.e(vVar, "ack");
            m9.t.e(iVar, "callerContext");
            this.f16143a = pVar;
            this.f16144b = vVar;
            this.f16145c = d0Var;
            this.f16146d = iVar;
        }

        public final oc.v a() {
            return this.f16144b;
        }

        public final c9.i b() {
            return this.f16146d;
        }

        public d0 c() {
            return this.f16145c;
        }

        public final l9.p d() {
            return this.f16143a;
        }
    }

    public /* synthetic */ w(m9.k kVar) {
        this();
    }

    private w() {
    }
}
