package t0;




/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f19031a = x0.j0.j(new l9.a() { // from class: t0.u3
        @Override // l9.a
        public final Object b() {
            return v3.b();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19032a;

        static {
            int[] iArr = new int[w0.y.values().length];
            try {
                iArr[w0.y.DisplayLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.y.DisplayMedium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w0.y.DisplaySmall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w0.y.HeadlineLarge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[w0.y.HeadlineMedium.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[w0.y.HeadlineSmall.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[w0.y.TitleLarge.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[w0.y.TitleMedium.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[w0.y.TitleSmall.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[w0.y.BodyLarge.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[w0.y.BodyMedium.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[w0.y.BodySmall.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[w0.y.LabelLarge.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[w0.y.LabelMedium.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[w0.y.LabelSmall.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[w0.y.DisplayLargeEmphasized.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[w0.y.DisplayMediumEmphasized.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[w0.y.DisplaySmallEmphasized.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[w0.y.HeadlineLargeEmphasized.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[w0.y.HeadlineMediumEmphasized.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[w0.y.HeadlineSmallEmphasized.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[w0.y.TitleLargeEmphasized.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[w0.y.TitleMediumEmphasized.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[w0.y.TitleSmallEmphasized.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[w0.y.BodyLargeEmphasized.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[w0.y.BodyMediumEmphasized.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[w0.y.BodySmallEmphasized.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[w0.y.LabelLargeEmphasized.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[w0.y.LabelMediumEmphasized.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[w0.y.LabelSmallEmphasized.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            f19032a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t3 b() {
        return new t3(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public static final t2.__NativeAlias_x2_2a5bd0 c(t3 t3Var, w0.y yVar) {
        switch (a.f19032a[yVar.ordinal()]) {
            case 1:
                return t3Var.g();
            case 2:
                return t3Var.i();
            case 3:
                return t3Var.k();
            case 4:
                return t3Var.m();
            case 5:
                return t3Var.o();
            case 6:
                return t3Var.q();
            case 7:
                return t3Var.y();
            case 8:
                return t3Var.A();
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return t3Var.C();
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return t3Var.a();
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return t3Var.c();
            case 12:
                return t3Var.e();
            case 13:
                return t3Var.s();
            case 14:
                return t3Var.u();
            case 15:
                return t3Var.w();
            case 16:
                return t3Var.h();
            case 17:
                return t3Var.j();
            case 18:
                return t3Var.l();
            case 19:
                return t3Var.n();
            case 20:
                return t3Var.p();
            case 21:
                return t3Var.r();
            case 22:
                return t3Var.z();
            case 23:
                return t3Var.B();
            case 24:
                return t3Var.D();
            case 25:
                return t3Var.b();
            case 26:
                return t3Var.d();
            case 27:
                return t3Var.f();
            case 28:
                return t3Var.t();
            case 29:
                return t3Var.v();
            case 30 /* 30 */:
                return t3Var.x();
            default:
                throw new y8.t();
        }
    }

    public static final x0.g3 d() {
        return f19031a;
    }

    public static final t2.__NativeAlias_x2_2a5bd0 e(w0.y yVar, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1049072145, i10, -1, "androidx.compose.material3.<get-value> (Typography.kt:524)");
        }
        t2.__NativeAlias_x2_2a5bd0 x2VarC = c(__NativeAlias_s0_f503cc.f18934a.e(oVar, 6), yVar);
        if (x0.y.L()) {
            x0.y.T();
        }
        return x2VarC;
    }
}
