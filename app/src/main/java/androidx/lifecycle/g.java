package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f f4976p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f4977q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4978a;

        static {
            int[] iArr = new int[l.a.values().length];
            try {
                iArr[l.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[l.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[l.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f4978a = iArr;
        }
    }

    public g(f fVar, n nVar) {
        m9.t.e(fVar, "defaultLifecycleObserver");
        this.f4976p = fVar;
        this.f4977q = nVar;
    }

    @Override // androidx.lifecycle.n
    public void i(p pVar, l.a aVar) {
        m9.t.e(pVar, "source");
        m9.t.e(aVar, "event");
        switch (a.f4978a[aVar.ordinal()]) {
            case 1:
                this.f4976p.g(pVar);
                break;
            case 2:
                this.f4976p.E(pVar);
                break;
            case 3:
                this.f4976p.f(pVar);
                break;
            case 4:
                this.f4976p.l(pVar);
                break;
            case 5:
                this.f4976p.t(pVar);
                break;
            case 6:
                this.f4976p.v(pVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new y8.t();
        }
        n nVar = this.f4977q;
        if (nVar != null) {
            nVar.i(pVar, aVar);
        }
    }
}
