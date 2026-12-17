package p1;

import y8.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum p implements o {
    Active,
    ActiveParent,
    Captured,
    Inactive;


    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ f9.a f15797u = f9.b.a(values());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15798a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.Captured.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15798a = iArr;
        }
    }

    @Override // p1.o
    public boolean a() {
        int i10 = a.f15798a[ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return true;
        }
        if (i10 == 4) {
            return false;
        }
        throw new t();
    }

    @Override // p1.o
    public boolean f() {
        int i10 = a.f15798a[ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        throw new t();
    }
}
