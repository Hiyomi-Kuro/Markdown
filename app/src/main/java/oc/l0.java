package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum l0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;


    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ f9.a f14996u = f9.b.a(values());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14997a;

        static {
            int[] iArr = new int[l0.values().length];
            try {
                iArr[l0.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14997a = iArr;
        }
    }

    public final void f(l9.p pVar, Object obj, c9.e eVar) {
        int i10 = a.f14997a[ordinal()];
        if (i10 == 1) {
            uc.a.d(pVar, obj, eVar, null, 4, null);
            return;
        }
        if (i10 == 2) {
            c9.g.b(pVar, obj, eVar);
        } else if (i10 == 3) {
            uc.b.a(pVar, obj, eVar);
        } else if (i10 != 4) {
            throw new y8.t();
        }
    }

    public final boolean g() {
        return this == LAZY;
    }
}
