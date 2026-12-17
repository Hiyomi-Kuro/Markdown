package t0;



import java.util.Spliterator;

import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f18827a = x0.j0.j(new l9.a() { // from class: t0.n
        @Override // l9.a
        public final Object b() {
            return p.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x0.g3 f18828b = x0.j0.j(new l9.a() { // from class: t0.o
        @Override // l9.a
        public final Object b() {
            return Boolean.valueOf(p.d());
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18829a;

        static {
            int[] iArr = new int[w0.j.values().length];
            try {
                iArr[w0.j.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.j.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w0.j.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w0.j.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[w0.j.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[w0.j.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[w0.j.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[w0.j.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[w0.j.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[w0.j.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[w0.j.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[w0.j.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[w0.j.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[w0.j.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[w0.j.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[w0.j.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[w0.j.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[w0.j.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[w0.j.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[w0.j.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[w0.j.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[w0.j.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[w0.j.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[w0.j.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[w0.j.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[w0.j.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[w0.j.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[w0.j.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[w0.j.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[w0.j.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[w0.j.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[w0.j.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[w0.j.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[w0.j.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[w0.j.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[w0.j.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[w0.j.PrimaryFixed.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[w0.j.PrimaryFixedDim.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[w0.j.OnPrimaryFixed.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[w0.j.OnPrimaryFixedVariant.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[w0.j.SecondaryFixed.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[w0.j.SecondaryFixedDim.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[w0.j.OnSecondaryFixed.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[w0.j.OnSecondaryFixedVariant.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[w0.j.TertiaryFixed.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[w0.j.TertiaryFixedDim.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[w0.j.OnTertiaryFixed.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[w0.j.OnTertiaryFixedVariant.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f18829a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c() {
        return n(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d() {
        return true;
    }

    public static final long e(m mVar, long j10, float f10, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1610977682, i10, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:1539)");
        }
        boolean zBooleanValue = ((Boolean) oVar.A(f18828b)).booleanValue();
        if (r1.o1.m(j10, mVar.L()) && zBooleanValue) {
            j10 = o(mVar, f10);
        }
        if (x0.y.L()) {
            x0.y.T();
        }
        return j10;
    }

    public static final long f(m mVar, long j10) {
        if (r1.o1.m(j10, mVar.C())) {
            return mVar.m();
        }
        if (r1.o1.m(j10, mVar.H())) {
            return mVar.q();
        }
        if (r1.o1.m(j10, mVar.V())) {
            return mVar.w();
        }
        if (r1.o1.m(j10, mVar.a())) {
            return mVar.j();
        }
        if (r1.o1.m(j10, mVar.e())) {
            return mVar.k();
        }
        if (r1.o1.m(j10, mVar.D())) {
            return mVar.n();
        }
        if (r1.o1.m(j10, mVar.I())) {
            return mVar.r();
        }
        if (r1.o1.m(j10, mVar.W())) {
            return mVar.x();
        }
        if (r1.o1.m(j10, mVar.f())) {
            return mVar.l();
        }
        if (r1.o1.m(j10, mVar.i())) {
            return mVar.g();
        }
        if (r1.o1.m(j10, mVar.L())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.U())) {
            return mVar.v();
        }
        if (r1.o1.m(j10, mVar.M())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.N())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.O())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.P())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.Q())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.R())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.S())) {
            return mVar.u();
        }
        if (r1.o1.m(j10, mVar.E())) {
            return mVar.o();
        }
        if (r1.o1.m(j10, mVar.F())) {
            return mVar.o();
        }
        if (r1.o1.m(j10, mVar.J())) {
            return mVar.s();
        }
        if (r1.o1.m(j10, mVar.K())) {
            return mVar.s();
        }
        if (r1.o1.m(j10, mVar.X())) {
            return mVar.y();
        }
        return r1.o1.m(j10, mVar.Y()) ? mVar.y() : r1.o1.f17182b.e();
    }

    public static final long g(long j10, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(509589638, i10, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:1112)");
        }
        oVar.V(89374938);
        long jF = f(__NativeAlias_s0_f503cc.f18934a.a(oVar, 6), j10);
        if (jF == 16) {
            jF = ((r1.o1) oVar.A(__NativeAlias_s_f503cc.a())).u();
        }
        oVar.K();
        if (x0.y.L()) {
            x0.y.T();
        }
        return jF;
    }

    public static final m h(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57) {
        return new m(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j45, j40, j41, j42, j43, j44, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, null);
    }

    public static /* synthetic */ m i(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57, int i10, int i11, Object obj) {
        long jZ = (i10 & 1) != 0 ? w0.h.f21434a.z() : j10;
        long j58 = (i10 & 2) != 0 ? w0.h.f21434a.j() : j11;
        long jA = (i10 & 4) != 0 ? w0.h.f21434a.A() : j12;
        long jK = (i10 & 8) != 0 ? w0.h.f21434a.k() : j13;
        long jE = (i10 & 16) != 0 ? w0.h.f21434a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? w0.h.f21434a.E() : j15;
        long jN = (i10 & 64) != 0 ? w0.h.f21434a.n() : j16;
        long j59 = jZ;
        long jF = (i10 & Uuid.SIZE_BITS) != 0 ? w0.h.f21434a.F() : j17;
        long jO = (i10 & Spliterator.NONNULL) != 0 ? w0.h.f21434a.o() : j18;
        long jR = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? w0.h.f21434a.R() : j19;
        long jT = (i10 & Spliterator.IMMUTABLE) != 0 ? w0.h.f21434a.t() : j20;
        long jS = (i10 & 2048) != 0 ? w0.h.f21434a.S() : j21;
        long jU = (i10 & 4096) != 0 ? w0.h.f21434a.u() : j22;
        long jA2 = (i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? w0.h.f21434a.a() : j23;
        long jG = (i10 & Spliterator.SUBSIZED) != 0 ? w0.h.f21434a.g() : j24;
        long jI = (i10 & 32768) != 0 ? w0.h.f21434a.I() : j25;
        long jR2 = (i10 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 0 ? w0.h.f21434a.r() : j26;
        long jQ = (i10 & 131072) != 0 ? w0.h.f21434a.Q() : j27;
        long jS2 = (i10 & 262144) != 0 ? w0.h.f21434a.s() : j28;
        long j60 = (i10 & 524288) != 0 ? j59 : j29;
        long jF2 = (i10 & 1048576) != 0 ? w0.h.f21434a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? w0.h.f21434a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? w0.h.f21434a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? w0.h.f21434a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? w0.h.f21434a.c() : j34;
        long jI2 = (i10 & 33554432) != 0 ? w0.h.f21434a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? w0.h.f21434a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? w0.h.f21434a.y() : j37;
        long jD2 = (i10 & 268435456) != 0 ? w0.h.f21434a.D() : j38;
        long J = (i10 & 536870912) != 0 ? w0.h.f21434a.J() : j39;
        long jK2 = (i10 & 1073741824) != 0 ? w0.h.f21434a.K() : j40;
        long jL = (i10 & IntCompanionObject.MIN_VALUE) != 0 ? w0.h.f21434a.L() : j41;
        long jM = (i11 & 1) != 0 ? w0.h.f21434a.M() : j42;
        long jN2 = (i11 & 2) != 0 ? w0.h.f21434a.N() : j43;
        long jO2 = (i11 & 4) != 0 ? w0.h.f21434a.O() : j44;
        long jP = (i11 & 8) != 0 ? w0.h.f21434a.P() : j45;
        long jB2 = (i11 & 16) != 0 ? w0.h.f21434a.B() : j46;
        long jC2 = (i11 & 32) != 0 ? w0.h.f21434a.C() : j47;
        long jL2 = (i11 & 64) != 0 ? w0.h.f21434a.l() : j48;
        long jM2 = (i11 & Uuid.SIZE_BITS) != 0 ? w0.h.f21434a.m() : j49;
        long jG2 = (i11 & Spliterator.NONNULL) != 0 ? w0.h.f21434a.G() : j50;
        long jH2 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? w0.h.f21434a.H() : j51;
        long jP2 = (i11 & Spliterator.IMMUTABLE) != 0 ? w0.h.f21434a.p() : j52;
        long jQ2 = (i11 & 2048) != 0 ? w0.h.f21434a.q() : j53;
        long jT2 = (i11 & 4096) != 0 ? w0.h.f21434a.T() : j54;
        long jU2 = (i11 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? w0.h.f21434a.U() : j55;
        long jV = (i11 & Spliterator.SUBSIZED) != 0 ? w0.h.f21434a.v() : j56;
        if ((i11 & 32768) != 0) {
            j57 = w0.h.f21434a.w();
        }
        return h(j59, j58, jA, jK, jE, jE2, jN, jF, jO, jR, jT, jS, jU, jA2, jG, jI, jR2, jQ, jS2, j60, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, jP, jB2, jC2, jL2, jM2, jG2, jH2, jP2, jQ2, jT2, jU2, jV, j57);
    }

    public static final long j(m mVar, w0.j jVar) {
        switch (a.f18829a[jVar.ordinal()]) {
            case 1:
                return mVar.a();
            case 2:
                return mVar.e();
            case 3:
                return mVar.f();
            case 4:
                return mVar.g();
            case 5:
                return mVar.h();
            case 6:
                return mVar.i();
            case 7:
                return mVar.j();
            case 8:
                return mVar.k();
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return mVar.l();
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return mVar.m();
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return mVar.n();
            case 12:
                return mVar.q();
            case 13:
                return mVar.r();
            case 14:
                return mVar.u();
            case 15:
                return mVar.v();
            case 16:
                return mVar.T();
            case 17:
                return mVar.w();
            case 18:
                return mVar.x();
            case 19:
                return mVar.A();
            case 20:
                return mVar.B();
            case 21:
                return mVar.C();
            case 22:
                return mVar.D();
            case 23:
                return mVar.G();
            case 24:
                return mVar.H();
            case 25:
                return mVar.I();
            case 26:
                return mVar.L();
            case 27:
                return mVar.U();
            case 28:
                return mVar.M();
            case 29:
                return mVar.N();
            case 30 /* 30 */:
                return mVar.O();
            case 31:
                return mVar.P();
            case 32:
                return mVar.Q();
            case 33:
                return mVar.R();
            case 34:
                return mVar.S();
            case 35:
                return mVar.V();
            case 36:
                return mVar.W();
            case 37:
                return mVar.E();
            case 38:
                return mVar.F();
            case 39:
                return mVar.o();
            case 40:
                return mVar.p();
            case 41:
                return mVar.J();
            case 42:
                return mVar.K();
            case 43:
                return mVar.s();
            case 44:
                return mVar.t();
            case 45:
                return mVar.X();
            case 46:
                return mVar.Y();
            case 47:
                return mVar.y();
            case 48:
                return mVar.z();
            default:
                throw new y8.t();
        }
    }

    public static final x0.g3 k() {
        return f18827a;
    }

    public static final long l(w0.j jVar, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-810780884, i10, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1524)");
        }
        long j10 = j(__NativeAlias_s0_f503cc.f18934a.a(oVar, 6), jVar);
        if (x0.y.L()) {
            x0.y.T();
        }
        return j10;
    }

    public static final m m(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57) {
        return new m(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j45, j40, j41, j42, j43, j44, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, null);
    }

    public static /* synthetic */ m n(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57, int i10, int i11, Object obj) {
        long jZ = (i10 & 1) != 0 ? w0.i.f21460a.z() : j10;
        long j58 = (i10 & 2) != 0 ? w0.i.f21460a.j() : j11;
        long jA = (i10 & 4) != 0 ? w0.i.f21460a.A() : j12;
        long jK = (i10 & 8) != 0 ? w0.i.f21460a.k() : j13;
        long jE = (i10 & 16) != 0 ? w0.i.f21460a.e() : j14;
        long jE2 = (i10 & 32) != 0 ? w0.i.f21460a.E() : j15;
        long jN = (i10 & 64) != 0 ? w0.i.f21460a.n() : j16;
        long j59 = jZ;
        long jF = (i10 & Uuid.SIZE_BITS) != 0 ? w0.i.f21460a.F() : j17;
        long jO = (i10 & Spliterator.NONNULL) != 0 ? w0.i.f21460a.o() : j18;
        long jR = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? w0.i.f21460a.R() : j19;
        long jT = (i10 & Spliterator.IMMUTABLE) != 0 ? w0.i.f21460a.t() : j20;
        long jS = (i10 & 2048) != 0 ? w0.i.f21460a.S() : j21;
        long jU = (i10 & 4096) != 0 ? w0.i.f21460a.u() : j22;
        long jA2 = (i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? w0.i.f21460a.a() : j23;
        long jG = (i10 & Spliterator.SUBSIZED) != 0 ? w0.i.f21460a.g() : j24;
        long jI = (i10 & 32768) != 0 ? w0.i.f21460a.I() : j25;
        long jR2 = (i10 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 0 ? w0.i.f21460a.r() : j26;
        long jQ = (i10 & 131072) != 0 ? w0.i.f21460a.Q() : j27;
        long jS2 = (i10 & 262144) != 0 ? w0.i.f21460a.s() : j28;
        long j60 = (i10 & 524288) != 0 ? j59 : j29;
        long jF2 = (i10 & 1048576) != 0 ? w0.i.f21460a.f() : j30;
        long jD = (i10 & 2097152) != 0 ? w0.i.f21460a.d() : j31;
        long jB = (i10 & 4194304) != 0 ? w0.i.f21460a.b() : j32;
        long jH = (i10 & 8388608) != 0 ? w0.i.f21460a.h() : j33;
        long jC = (i10 & 16777216) != 0 ? w0.i.f21460a.c() : j34;
        long jI2 = (i10 & 33554432) != 0 ? w0.i.f21460a.i() : j35;
        long jX = (i10 & 67108864) != 0 ? w0.i.f21460a.x() : j36;
        long jY = (i10 & 134217728) != 0 ? w0.i.f21460a.y() : j37;
        long jD2 = (i10 & 268435456) != 0 ? w0.i.f21460a.D() : j38;
        long J = (i10 & 536870912) != 0 ? w0.i.f21460a.J() : j39;
        long jK2 = (i10 & 1073741824) != 0 ? w0.i.f21460a.K() : j40;
        long jL = (i10 & IntCompanionObject.MIN_VALUE) != 0 ? w0.i.f21460a.L() : j41;
        long jM = (i11 & 1) != 0 ? w0.i.f21460a.M() : j42;
        long jN2 = (i11 & 2) != 0 ? w0.i.f21460a.N() : j43;
        long jO2 = (i11 & 4) != 0 ? w0.i.f21460a.O() : j44;
        long jP = (i11 & 8) != 0 ? w0.i.f21460a.P() : j45;
        long jB2 = (i11 & 16) != 0 ? w0.i.f21460a.B() : j46;
        long jC2 = (i11 & 32) != 0 ? w0.i.f21460a.C() : j47;
        long jL2 = (i11 & 64) != 0 ? w0.i.f21460a.l() : j48;
        long jM2 = (i11 & Uuid.SIZE_BITS) != 0 ? w0.i.f21460a.m() : j49;
        long jG2 = (i11 & Spliterator.NONNULL) != 0 ? w0.i.f21460a.G() : j50;
        long jH2 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? w0.i.f21460a.H() : j51;
        long jP2 = (i11 & Spliterator.IMMUTABLE) != 0 ? w0.i.f21460a.p() : j52;
        long jQ2 = (i11 & 2048) != 0 ? w0.i.f21460a.q() : j53;
        long jT2 = (i11 & 4096) != 0 ? w0.i.f21460a.T() : j54;
        long jU2 = (i11 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? w0.i.f21460a.U() : j55;
        long jV = (i11 & Spliterator.SUBSIZED) != 0 ? w0.i.f21460a.v() : j56;
        if ((i11 & 32768) != 0) {
            j57 = w0.i.f21460a.w();
        }
        return m(j59, j58, jA, jK, jE, jE2, jN, jF, jO, jR, jT, jS, jU, jA2, jG, jI, jR2, jQ, jS2, j60, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, jP, jB2, jC2, jL2, jM2, jG2, jH2, jP2, jQ2, jT2, jU2, jV, j57);
    }

    public static final long o(m mVar, float f10) {
        if (f3.i.o(f10, f3.i.m(0))) {
            return mVar.L();
        }
        return r1.p1.g(r1.o1.k(mVar.T(), ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), mVar.L());
    }
}
