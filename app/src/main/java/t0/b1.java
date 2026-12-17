package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18413a;

        static {
            int[] iArr = new int[w0.m.values().length];
            try {
                iArr[w0.m.DefaultSpatial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.m.FastSpatial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w0.m.SlowSpatial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w0.m.DefaultEffects.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[w0.m.FastEffects.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[w0.m.SlowEffects.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f18413a = iArr;
        }
    }

    public static final s.i0 a(a1 a1Var, w0.m mVar) {
        switch (a.f18413a[mVar.ordinal()]) {
            case 1:
                return a1Var.f();
            case 2:
                return a1Var.c();
            case 3:
                return a1Var.e();
            case 4:
                return a1Var.d();
            case 5:
                return a1Var.b();
            case 6:
                return a1Var.a();
            default:
                throw new y8.t();
        }
    }

    public static final s.i0 b(w0.m mVar, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-19828261, i10, -1, "androidx.compose.material3.value (MotionScheme.kt:288)");
        }
        s.i0 i0VarA = a(__NativeAlias_s0_f503cc.f18934a.c(oVar, 6), mVar);
        if (x0.y.L()) {
            x0.y.T();
        }
        return i0VarA;
    }
}
