package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f18805a = x0.j0.j(new l9.a() { // from class: t0.m2
        @Override // l9.a
        public final Object b() {
            return n2.b();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18806a;

        static {
            int[] iArr = new int[w0.r.values().length];
            try {
                iArr[w0.r.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.r.CornerExtraLargeIncreased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w0.r.CornerExtraExtraLarge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w0.r.CornerExtraLargeTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[w0.r.CornerExtraSmall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[w0.r.CornerExtraSmallTop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[w0.r.CornerFull.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[w0.r.CornerLarge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[w0.r.CornerLargeIncreased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[w0.r.CornerLargeEnd.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[w0.r.CornerLargeTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[w0.r.CornerMedium.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[w0.r.CornerNone.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[w0.r.CornerSmall.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[w0.r.CornerLargeStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f18806a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l2 b() {
        return new l2(null, null, null, null, null, 31, null);
    }

    public static final c0.a c(c0.a aVar, c0.b bVar) {
        return c0.a.c(aVar, bVar, null, null, bVar, 6, null);
    }

    public static /* synthetic */ c0.a d(c0.a aVar, c0.b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = k2.f18668a.a();
        }
        return c(aVar, bVar);
    }

    public static final r1.v3 e(l2 l2Var, w0.r rVar) {
        switch (a.f18806a[rVar.ordinal()]) {
            case 1:
                return l2Var.b();
            case 2:
                return l2Var.c();
            case 3:
                return l2Var.a();
            case 4:
                return k(l2Var.b(), null, 1, null);
            case 5:
                return l2Var.d();
            case 6:
                return k(l2Var.d(), null, 1, null);
            case 7:
                return c0.g.e();
            case 8:
                return l2Var.e();
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return l2Var.f();
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return d(l2Var.e(), null, 1, null);
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return k(l2Var.e(), null, 1, null);
            case 12:
                return l2Var.g();
            case 13:
                return r1.q3.a();
            case 14:
                return l2Var.h();
            case 15:
                return i(l2Var.e(), null, 1, null);
            default:
                throw new y8.t();
        }
    }

    public static final x0.g3 f() {
        return f18805a;
    }

    public static final r1.v3 g(w0.r rVar, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(1629172543, i10, -1, "androidx.compose.material3.<get-value> (Shapes.kt:358)");
        }
        r1.v3 v3VarE = e(__NativeAlias_s0_f503cc.f18934a.d(oVar, 6), rVar);
        if (x0.y.L()) {
            x0.y.T();
        }
        return v3VarE;
    }

    public static final c0.a h(c0.a aVar, c0.b bVar) {
        return c0.a.c(aVar, null, bVar, bVar, null, 9, null);
    }

    public static /* synthetic */ c0.a i(c0.a aVar, c0.b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = k2.f18668a.a();
        }
        return h(aVar, bVar);
    }

    public static final c0.a j(c0.a aVar, c0.b bVar) {
        return c0.a.c(aVar, null, null, bVar, bVar, 3, null);
    }

    public static /* synthetic */ c0.a k(c0.a aVar, c0.b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = k2.f18668a.a();
        }
        return j(aVar, bVar);
    }
}
