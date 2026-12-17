package m9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 implements t9.p {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f14433p = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: m9.w0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class C0269a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14434a;

            static {
                int[] iArr = new int[t9.r.values().length];
                try {
                    iArr[t9.r.INVARIANT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[t9.r.IN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[t9.r.OUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14434a = iArr;
            }
        }

        public /* synthetic */ a(k kVar) {
            this();
        }

        public final String a(t9.p pVar) {
            t.e(pVar, "typeParameter");
            StringBuilder sb2 = new StringBuilder();
            int i10 = C0269a.f14434a[pVar.t().ordinal()];
            if (i10 == 1) {
                y8.n0 n0Var = y8.n0.f23721a;
            } else if (i10 == 2) {
                sb2.append("in ");
            } else {
                if (i10 != 3) {
                    throw new y8.t();
                }
                sb2.append("out ");
            }
            sb2.append(pVar.getName());
            return sb2.toString();
        }

        private a() {
        }
    }
}
