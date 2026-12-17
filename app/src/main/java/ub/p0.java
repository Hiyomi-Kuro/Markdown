package ub;

import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f20533a = new p0();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f20535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f20536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f20537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f20538e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f20539f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int[] f20540g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ int[] f20541h;

        static {
            int[] iArr = new int[bb.l.values().length];
            try {
                iArr[bb.l.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bb.l.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bb.l.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bb.l.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20534a = iArr;
            int[] iArr2 = new int[ca.e0.values().length];
            try {
                iArr2[ca.e0.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ca.e0.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ca.e0.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ca.e0.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f20535b = iArr2;
            int[] iArr3 = new int[bb.y.values().length];
            try {
                iArr3[bb.y.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[bb.y.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[bb.y.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[bb.y.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[bb.y.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[bb.y.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f20536c = iArr3;
            int[] iArr4 = new int[bb.c.EnumC0108c.values().length];
            try {
                iArr4[bb.c.EnumC0108c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[bb.c.EnumC0108c.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[bb.c.EnumC0108c.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[bb.c.EnumC0108c.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[bb.c.EnumC0108c.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[bb.c.EnumC0108c.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[bb.c.EnumC0108c.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f20537d = iArr4;
            int[] iArr5 = new int[ca.f.values().length];
            try {
                iArr5[ca.f.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[ca.f.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[ca.f.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[ca.f.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[ca.f.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[ca.f.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            f20538e = iArr5;
            int[] iArr6 = new int[bb.t.c.values().length];
            try {
                iArr6[bb.t.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[bb.t.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[bb.t.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f20539f = iArr6;
            int[] iArr7 = new int[bb.r.b.c.values().length];
            try {
                iArr7[bb.r.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[bb.r.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[bb.r.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[bb.r.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f20540g = iArr7;
            int[] iArr8 = new int[m2.values().length];
            try {
                iArr8[m2.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[m2.OUT_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[m2.INVARIANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            f20541h = iArr8;
        }
    }

    private p0() {
    }

    public final ca.f a(bb.c.EnumC0108c enumC0108c) {
        switch (enumC0108c == null ? -1 : a.f20537d[enumC0108c.ordinal()]) {
            case 1:
                return ca.f.CLASS;
            case 2:
                return ca.f.INTERFACE;
            case 3:
                return ca.f.ENUM_CLASS;
            case 4:
                return ca.f.ENUM_ENTRY;
            case 5:
                return ca.f.ANNOTATION_CLASS;
            case 6:
            case 7:
                return ca.f.OBJECT;
            default:
                return ca.f.CLASS;
        }
    }

    public final ca.e0 b(bb.l lVar) {
        int i10 = lVar == null ? -1 : a.f20534a[lVar.ordinal()];
        if (i10 == 1) {
            return ca.e0.FINAL;
        }
        if (i10 == 2) {
            return ca.e0.OPEN;
        }
        if (i10 != 3) {
            return i10 != 4 ? ca.e0.FINAL : ca.e0.SEALED;
        }
        return ca.e0.ABSTRACT;
    }

    public final m2 c(bb.r.b.c cVar) {
        m9.t.e(cVar, "projection");
        int i10 = a.f20540g[cVar.ordinal()];
        if (i10 == 1) {
            return m2.IN_VARIANCE;
        }
        if (i10 == 2) {
            return m2.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return m2.INVARIANT;
        }
        if (i10 != 4) {
            throw new y8.t();
        }
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + cVar);
    }

    public final m2 d(bb.t.c cVar) {
        m9.t.e(cVar, "variance");
        int i10 = a.f20539f[cVar.ordinal()];
        if (i10 == 1) {
            return m2.IN_VARIANCE;
        }
        if (i10 == 2) {
            return m2.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return m2.INVARIANT;
        }
        throw new y8.t();
    }
}
