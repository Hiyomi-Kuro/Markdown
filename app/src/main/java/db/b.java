package db;

import bb.l;
import bb.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final C0155b A;
    public static final C0155b B;
    public static final C0155b C;
    public static final C0155b D;
    public static final C0155b E;
    public static final C0155b F;
    public static final C0155b G;
    public static final C0155b H;
    public static final C0155b I;
    public static final C0155b J;
    public static final C0155b K;
    public static final C0155b L;
    public static final C0155b M;
    public static final C0155b N;
    public static final C0155b O;
    public static final C0155b P;
    public static final C0155b Q;
    public static final C0155b R;
    public static final C0155b S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0155b f9412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0155b f9413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0155b f9414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f9415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f9416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f9417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0155b f9418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0155b f9419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0155b f9420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0155b f9421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0155b f9422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0155b f9423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0155b f9424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0155b f9425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0155b f9426o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0155b f9427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f9428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0155b f9429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0155b f9430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0155b f9431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0155b f9432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0155b f9433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C0155b f9434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C0155b f9435x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C0155b f9436y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C0155b f9437z;

    /* JADX INFO: renamed from: db.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class C0155b extends d {
        public C0155b(int i10) {
            super(i10, 1);
        }

        @Override // db.b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean d(int i10) {
            return Boolean.valueOf((i10 & (1 << this.f9439a)) != 0);
        }

        public int g(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f9439a;
            }
            return 0;
        }

        @Override // db.b.d
        public int e(Object obj) {
            return g((Boolean) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ib.j.a[] f9438c;

        public c(int i10, ib.j.a[] aVarArr) {
            super(i10, g(aVarArr));
            this.f9438c = aVarArr;
        }

        private static /* synthetic */ void f(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        private static int g(Object[] objArr) {
            if (objArr == null) {
                f(0);
            }
            int length = objArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    return i10 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + objArr.getClass());
        }

        @Override // db.b.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public ib.j.a d(int i10) {
            int i11 = (1 << this.f9440b) - 1;
            int i12 = this.f9439a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (ib.j.a aVar : this.f9438c) {
                if (aVar.b() == i13) {
                    return aVar;
                }
            }
            return null;
        }

        public int i(ib.j.a aVar) {
            return aVar.b() << this.f9439a;
        }

        @Override // db.b.d
        public int e(Object obj) {
            return i((ib.j.a) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9440b;

        public static d a(d dVar, ib.j.a[] aVarArr) {
            return new c(dVar.f9439a + dVar.f9440b, aVarArr);
        }

        public static C0155b b(d dVar) {
            return new C0155b(dVar.f9439a + dVar.f9440b);
        }

        public static C0155b c() {
            return new C0155b(0);
        }

        public abstract Object d(int i10);

        public abstract int e(Object obj);

        private d(int i10, int i11) {
            this.f9439a = i10;
            this.f9440b = i11;
        }
    }

    static {
        C0155b c0155bC = d.c();
        f9412a = c0155bC;
        f9413b = d.b(c0155bC);
        C0155b c0155bC2 = d.c();
        f9414c = c0155bC2;
        d dVarA = d.a(c0155bC2, y.values());
        f9415d = dVarA;
        d dVarA2 = d.a(dVarA, l.values());
        f9416e = dVarA2;
        d dVarA3 = d.a(dVarA2, bb.c.EnumC0108c.values());
        f9417f = dVarA3;
        C0155b c0155bB = d.b(dVarA3);
        f9418g = c0155bB;
        C0155b c0155bB2 = d.b(c0155bB);
        f9419h = c0155bB2;
        C0155b c0155bB3 = d.b(c0155bB2);
        f9420i = c0155bB3;
        C0155b c0155bB4 = d.b(c0155bB3);
        f9421j = c0155bB4;
        C0155b c0155bB5 = d.b(c0155bB4);
        f9422k = c0155bB5;
        C0155b c0155bB6 = d.b(c0155bB5);
        f9423l = c0155bB6;
        f9424m = d.b(c0155bB6);
        C0155b c0155bB7 = d.b(dVarA);
        f9425n = c0155bB7;
        C0155b c0155bB8 = d.b(c0155bB7);
        f9426o = c0155bB8;
        f9427p = d.b(c0155bB8);
        d dVarA4 = d.a(dVarA2, bb.k.values());
        f9428q = dVarA4;
        C0155b c0155bB9 = d.b(dVarA4);
        f9429r = c0155bB9;
        C0155b c0155bB10 = d.b(c0155bB9);
        f9430s = c0155bB10;
        C0155b c0155bB11 = d.b(c0155bB10);
        f9431t = c0155bB11;
        C0155b c0155bB12 = d.b(c0155bB11);
        f9432u = c0155bB12;
        C0155b c0155bB13 = d.b(c0155bB12);
        f9433v = c0155bB13;
        C0155b c0155bB14 = d.b(c0155bB13);
        f9434w = c0155bB14;
        C0155b c0155bB15 = d.b(c0155bB14);
        f9435x = c0155bB15;
        C0155b c0155bB16 = d.b(c0155bB15);
        f9436y = c0155bB16;
        f9437z = d.b(c0155bB16);
        C0155b c0155bB17 = d.b(dVarA4);
        A = c0155bB17;
        C0155b c0155bB18 = d.b(c0155bB17);
        B = c0155bB18;
        C0155b c0155bB19 = d.b(c0155bB18);
        C = c0155bB19;
        C0155b c0155bB20 = d.b(c0155bB19);
        D = c0155bB20;
        C0155b c0155bB21 = d.b(c0155bB20);
        E = c0155bB21;
        C0155b c0155bB22 = d.b(c0155bB21);
        F = c0155bB22;
        C0155b c0155bB23 = d.b(c0155bB22);
        G = c0155bB23;
        C0155b c0155bB24 = d.b(c0155bB23);
        H = c0155bB24;
        C0155b c0155bB25 = d.b(c0155bB24);
        I = c0155bB25;
        J = d.b(c0155bB25);
        C0155b c0155bB26 = d.b(c0155bC2);
        K = c0155bB26;
        C0155b c0155bB27 = d.b(c0155bB26);
        L = c0155bB27;
        M = d.b(c0155bB27);
        C0155b c0155bB28 = d.b(dVarA2);
        N = c0155bB28;
        C0155b c0155bB29 = d.b(c0155bB28);
        O = c0155bB29;
        P = d.b(c0155bB29);
        C0155b c0155bC3 = d.c();
        Q = c0155bC3;
        R = d.b(c0155bC3);
        S = d.c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 == 5) {
            objArr[0] = "modality";
        } else if (i10 == 6) {
            objArr[0] = "memberKind";
        } else if (i10 == 8) {
            objArr[0] = "modality";
        } else if (i10 == 9) {
            objArr[0] = "memberKind";
        } else if (i10 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "getPropertyFlags";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static int b(boolean z10, y yVar, l lVar, boolean z11, boolean z12, boolean z13) {
        if (yVar == null) {
            a(10);
        }
        if (lVar == null) {
            a(11);
        }
        return f9414c.e(Boolean.valueOf(z10)) | f9416e.e(lVar) | f9415d.e(yVar) | N.e(Boolean.valueOf(z11)) | O.e(Boolean.valueOf(z12)) | P.e(Boolean.valueOf(z13));
    }
}
