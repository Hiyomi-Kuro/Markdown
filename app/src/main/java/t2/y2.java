package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19300a;

        static {
            int[] iArr = new int[f3.v.values().length];
            try {
                iArr[f3.v.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f3.v.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19300a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 b(g0 g0Var, f0 f0Var) {
        if (g0Var == null && f0Var == null) {
            return null;
        }
        return d.a(g0Var, f0Var);
    }

    public static final __NativeAlias_x2_2a5bd0 c(__NativeAlias_x2_2a5bd0 x2Var, __NativeAlias_x2_2a5bd0 x2Var2, float f10) {
        return new __NativeAlias_x2_2a5bd0(k2.c(x2Var.M(), x2Var2.M(), f10), d0.b(x2Var.L(), x2Var2.L(), f10));
    }

    public static final __NativeAlias_x2_2a5bd0 d(__NativeAlias_x2_2a5bd0 x2Var, f3.v vVar) {
        return new __NativeAlias_x2_2a5bd0(k2.h(x2Var.y()), d0.e(x2Var.v(), vVar), x2Var.w());
    }

    public static final int e(f3.v vVar, int i10) {
        e3.l.a aVar = e3.l.f9630b;
        if (e3.l.j(i10, aVar.a())) {
            int i11 = a.f19300a[vVar.ordinal()];
            if (i11 == 1) {
                return aVar.b();
            }
            if (i11 == 2) {
                return aVar.c();
            }
            throw new y8.t();
        }
        if (!e3.l.j(i10, aVar.f())) {
            return i10;
        }
        int i12 = a.f19300a[vVar.ordinal()];
        if (i12 == 1) {
            return aVar.d();
        }
        if (i12 == 2) {
            return aVar.e();
        }
        throw new y8.t();
    }
}
