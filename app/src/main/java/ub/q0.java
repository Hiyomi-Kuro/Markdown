package ub;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f20544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f20545c;

        static {
            int[] iArr = new int[bb.k.values().length];
            try {
                iArr[bb.k.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bb.k.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bb.k.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bb.k.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20543a = iArr;
            int[] iArr2 = new int[ca.b.a.values().length];
            try {
                iArr2[ca.b.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ca.b.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ca.b.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ca.b.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f20544b = iArr2;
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
            f20545c = iArr3;
        }
    }

    public static final ca.u a(p0 p0Var, bb.y yVar) {
        m9.t.e(p0Var, "<this>");
        switch (yVar == null ? -1 : a.f20545c[yVar.ordinal()]) {
            case 1:
                ca.u uVar = ca.t.f7188d;
                m9.t.d(uVar, "INTERNAL");
                return uVar;
            case 2:
                ca.u uVar2 = ca.t.f7185a;
                m9.t.d(uVar2, "PRIVATE");
                return uVar2;
            case 3:
                ca.u uVar3 = ca.t.f7186b;
                m9.t.d(uVar3, "PRIVATE_TO_THIS");
                return uVar3;
            case 4:
                ca.u uVar4 = ca.t.f7187c;
                m9.t.d(uVar4, "PROTECTED");
                return uVar4;
            case 5:
                ca.u uVar5 = ca.t.f7189e;
                m9.t.d(uVar5, "PUBLIC");
                return uVar5;
            case 6:
                ca.u uVar6 = ca.t.f7190f;
                m9.t.d(uVar6, "LOCAL");
                return uVar6;
            default:
                ca.u uVar7 = ca.t.f7185a;
                m9.t.d(uVar7, "PRIVATE");
                return uVar7;
        }
    }

    public static final ca.b.a b(p0 p0Var, bb.k kVar) {
        m9.t.e(p0Var, "<this>");
        int i10 = kVar == null ? -1 : a.f20543a[kVar.ordinal()];
        if (i10 == 1) {
            return ca.b.a.DECLARATION;
        }
        if (i10 == 2) {
            return ca.b.a.FAKE_OVERRIDE;
        }
        if (i10 != 3) {
            return i10 != 4 ? ca.b.a.DECLARATION : ca.b.a.SYNTHESIZED;
        }
        return ca.b.a.DELEGATION;
    }
}
