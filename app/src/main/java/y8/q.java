package y8;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23724a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23724a = iArr;
        }
    }

    public static o a(l9.a aVar) {
        m9.t.e(aVar, "initializer");
        m9.k kVar = null;
        return new a0(aVar, kVar, 2, kVar);
    }

    public static o b(s sVar, l9.a aVar) {
        m9.t.e(sVar, "mode");
        m9.t.e(aVar, "initializer");
        int i10 = a.f23724a[sVar.ordinal()];
        int i11 = 2;
        if (i10 == 1) {
            m9.k kVar = null;
            return new a0(aVar, kVar, i11, kVar);
        }
        if (i10 == 2) {
            return new z(aVar);
        }
        if (i10 == 3) {
            return new o0(aVar);
        }
        throw new t();
    }
}
