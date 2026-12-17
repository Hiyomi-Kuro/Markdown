package cc;

import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7242a;

        static {
            int[] iArr = new int[m2.values().length];
            try {
                iArr[m2.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m2.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m2.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7242a = iArr;
        }
    }

    public static final x a(m2 m2Var) {
        m9.t.e(m2Var, "<this>");
        int i10 = a.f7242a[m2Var.ordinal()];
        if (i10 == 1) {
            return x.INV;
        }
        if (i10 == 2) {
            return x.IN;
        }
        if (i10 == 3) {
            return x.OUT;
        }
        throw new y8.t();
    }
}
