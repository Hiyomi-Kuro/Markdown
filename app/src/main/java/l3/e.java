package l3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.IntCompanionObject;
import m3.n;
import m3.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e {
    public static float K0 = 0.5f;
    int A0;
    boolean B0;
    boolean C0;
    public float[] D0;
    protected e[] E0;
    protected e[] F0;
    e G0;
    e H0;
    public int I0;
    public int J0;
    private boolean K;
    public d V;
    public d[] W;
    protected ArrayList X;
    private boolean[] Y;
    public b[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public e f13675a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    int f13677b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m3.c f13678c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    int f13679c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m3.c f13680d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f13681d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    protected int f13683e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected int f13685f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected int f13687g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    int f13689h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    int f13691i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    protected int f13693j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected int f13695k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    int f13697l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected int f13699m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    protected int f13701n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f13702o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    float f13703o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    float f13705p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Object f13707q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f13709r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f13711s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f13713t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private String f13715u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private String f13717v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    boolean f13719w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    boolean f13721x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    boolean f13723y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    int f13725z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13674a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p[] f13676b = new p[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m3.l f13682e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f13684f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f13686g = {true, true};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f13688h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13690i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f13692j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13694k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f13696l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f13698m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k3.a f13700n = new k3.a(this);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13704p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13706q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f13708r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f13710s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13712t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13714u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13716v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13718w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13720x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f13722y = new int[2];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f13724z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    int F = -1;
    float G = 1.0f;
    private int[] H = {IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE};
    private float I = 0.0f;
    private boolean J = false;
    private boolean L = false;
    private int M = 0;
    private int N = 0;
    public d O = new d(this, d.b.LEFT);
    public d P = new d(this, d.b.TOP);
    public d Q = new d(this, d.b.RIGHT);
    public d R = new d(this, d.b.BOTTOM);
    public d S = new d(this, d.b.BASELINE);
    d T = new d(this, d.b.CENTER_X);
    d U = new d(this, d.b.CENTER_Y);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f13727b;

        static {
            int[] iArr = new int[b.values().length];
            f13727b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13727b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13727b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13727b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f13726a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13726a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13726a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13726a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13726a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13726a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13726a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13726a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13726a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.V = dVar;
        this.W = new d[]{this.O, this.Q, this.P, this.R, this.S, dVar};
        this.X = new ArrayList();
        this.Y = new boolean[2];
        b bVar = b.FIXED;
        this.Z = new b[]{bVar, bVar};
        this.f13675a0 = null;
        this.f13677b0 = 0;
        this.f13679c0 = 0;
        this.f13681d0 = 0.0f;
        this.f13683e0 = -1;
        this.f13685f0 = 0;
        this.f13687g0 = 0;
        this.f13689h0 = 0;
        this.f13691i0 = 0;
        this.f13693j0 = 0;
        this.f13695k0 = 0;
        this.f13697l0 = 0;
        float f10 = K0;
        this.f13703o0 = f10;
        this.f13705p0 = f10;
        this.f13709r0 = 0;
        this.f13711s0 = 0;
        this.f13713t0 = false;
        this.f13715u0 = null;
        this.f13717v0 = null;
        this.f13723y0 = false;
        this.f13725z0 = 0;
        this.A0 = 0;
        this.D0 = new float[]{-1.0f, -1.0f};
        this.E0 = new e[]{null, null};
        this.F0 = new e[]{null, null};
        this.G0 = null;
        this.H0 = null;
        this.I0 = -1;
        this.J0 = -1;
        d();
    }

    private void P(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        y0(sb2, "      size", i10, 0);
        y0(sb2, "      min", i11, 0);
        y0(sb2, "      max", i12, IntCompanionObject.MAX_VALUE);
        y0(sb2, "      matchMin", i14, 0);
        y0(sb2, "      matchDef", i15, 0);
        x0(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    private void Q(StringBuilder sb2, String str, d dVar) {
        if (dVar.f13659f == null) {
            return;
        }
        sb2.append("    ");
        sb2.append(str);
        sb2.append(" : [ '");
        sb2.append(dVar.f13659f);
        sb2.append("'");
        if (dVar.f13661h != Integer.MIN_VALUE || dVar.f13660g != 0) {
            sb2.append(",");
            sb2.append(dVar.f13660g);
            if (dVar.f13661h != Integer.MIN_VALUE) {
                sb2.append(",");
                sb2.append(dVar.f13661h);
                sb2.append(",");
            }
        }
        sb2.append(" ] ,\n");
    }

    private void d() {
        this.X.add(this.O);
        this.X.add(this.P);
        this.X.add(this.Q);
        this.X.add(this.R);
        this.X.add(this.T);
        this.X.add(this.U);
        this.X.add(this.V);
        this.X.add(this.S);
    }

    private boolean f0(int i10) {
        d dVar;
        d dVar2;
        int i11 = i10 * 2;
        d[] dVarArr = this.W;
        d dVar3 = dVarArr[i11];
        d dVar4 = dVar3.f13659f;
        return (dVar4 == null || dVar4.f13659f == dVar3 || (dVar2 = (dVar = dVarArr[i11 + 1]).f13659f) == null || dVar2.f13659f != dVar) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0180  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0226 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:325:0x0502 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:346:0x0531  */
    /* JADX WARN: Code duplicated, block: B:348:0x053a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:367:0x056f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:374:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106  */
    /* JADX WARN: Code duplicated, block: B:72:0x0109  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x0125  */
    /* JADX WARN: Code duplicated, block: B:89:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0136  */
    /* JADX WARN: Code duplicated, block: B:93:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0152  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155  */
    private void i(i3.d dVar, boolean z10, boolean z11, boolean z12, boolean z13, i3.i iVar, i3.i iVar2, b bVar, boolean z14, d dVar2, d dVar3, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, int i16, int i17, float f11, boolean z20) {
        int i18;
        boolean z21 = false;
        int i19;
        int i20;
        int i21;
        int iMin;
        int i22;
        int i23;
        int i24;
        boolean z22;
        d.b bVarK;
        d.b bVar2;
        i3.i iVarQ;
        i3.i iVarQ2;
        int i25;
        char c10;
        char c11;
        d dVar4;
        i3.i iVar3;
        int i26;
        int i27;
        int i28;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        i3.i iVar4;
        e eVar;
        int i29;
        boolean z27;
        boolean z28;
        int iMin2;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        e eVar2;
        int i36;
        e eVar3;
        dVar = dVar;
        int i37 = i17;
        i3.i iVarQ3 = dVar.q(dVar2);
        i3.i iVarQ4 = dVar.q(dVar3);
        i3.i iVarQ5 = dVar.q(dVar2.j());
        i3.i iVarQ6 = dVar.q(dVar3.j());
        i3.d.w();
        boolean zO = dVar2.o();
        boolean zO2 = dVar3.o();
        boolean zO3 = this.V.o();
        int i38 = zO2 ? (zO ? 1 : 0) + 1 : zO ? 1 : 0;
        if (zO3) {
            i38++;
        }
        int i39 = z15 ? 3 : i14;
        int i40 = a.f13727b[bVar.ordinal()];
        if (i40 != 1 && i40 != 2 && i40 != 3 && i40 == 4) {
            i18 = i39;
            z21 = i18 != 4;
            i19 = this.f13696l;
            if (i19 != -1 && z10) {
                this.f13696l = -1;
                i11 = i19;
                z21 = false;
            }
            i20 = this.f13698m;
            if (i20 != -1 || z10) {
                i20 = i11;
            } else {
                this.f13698m = -1;
                z21 = false;
            }
            i21 = i20;
            if (this.f13711s0 == 8) {
                iMin = 0;
                z21 = false;
            } else {
                iMin = i21;
            }
            i23 = i16 == -2 ? iMin : i16;
            if (z20) {
                if (zO && !zO2 && !zO3) {
                    dVar.f(iVarQ3, i10);
                } else if (zO && !zO2) {
                    i22 = 8;
                    dVar.e(iVarQ3, iVarQ5, dVar2.f(), 8);
                }
                i22 = 8;
            } else {
                i22 = 8;
            }
            if (!z21) {
                if (i38 == 2 && !z15 && (i18 == 1 || i18 == 0)) {
                    int iMax = Math.max(i16, iMin);
                    if (i37 > 0) {
                        iMax = Math.min(i37, iMax);
                    }
                    dVar.e(iVarQ4, iVarQ3, iMax, 8);
                    z22 = false;
                } else {
                    if (i16 == -2) {
                        i23 = iMin;
                    } else {
                        i23 = i16;
                    }
                    if (i37 == -2) {
                        i24 = iMin;
                    } else {
                        i24 = i37;
                    }
                    if (iMin > 0 && i18 != 1) {
                        iMin = 0;
                    }
                    if (i23 > 0) {
                        dVar.h(iVarQ4, iVarQ3, i23, 8);
                        iMin = Math.max(iMin, i23);
                    }
                    if (i24 > 0) {
                        if (z11 || i18 != 1) {
                            dVar.j(iVarQ4, iVarQ3, i24, 8);
                        }
                        iMin = Math.min(iMin, i24);
                    }
                    if (i18 == 1) {
                        if (z11) {
                            dVar.e(iVarQ4, iVarQ3, iMin, 8);
                        } else if (z17) {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, 8);
                        } else {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, 8);
                        }
                        iVarQ4 = iVarQ4;
                        z22 = z21;
                        iVarQ6 = iVarQ6;
                        z13 = z13;
                        i23 = i23;
                        i37 = i24;
                            } else {
                        if (i18 == 2) {
                            bVarK = dVar2.k();
                            bVar2 = d.b.TOP;
                            if (bVarK != bVar2 || dVar2.k() == d.b.BOTTOM) {
                                iVarQ = dVar.q(this.f13675a0.o(bVar2));
                                iVarQ2 = dVar.q(this.f13675a0.o(d.b.BOTTOM));
                            } else {
                                iVarQ = dVar.q(this.f13675a0.o(d.b.LEFT));
                                iVarQ2 = dVar.q(this.f13675a0.o(d.b.RIGHT));
                            }
                            i3.i iVar5 = iVarQ2;
                            iVarQ4 = iVarQ4;
                            dVar.d(dVar.r().k(iVarQ4, iVarQ3, iVar5, iVarQ, f11));
                            if (z11) {
                                z21 = false;
                            }
                            z22 = z21;
                            z13 = z13;
                        } else {
                            iVarQ4 = iVarQ4;
                            z22 = z21;
                            z13 = true;
                        }
                        i37 = i24;
                    }
                }
                if (z20) {
                    i25 = 8;
                    c10 = 1;
                    c11 = 2;
                } else {
                    if (z17) {
                        if (zO && !zO2 && !zO3) {
                            z28 = z11;
                            i36 = 5;
                        } else if (zO || zO2) {
                            if (zO && zO2) {
                                dVar.e(iVarQ4, iVarQ6, -dVar3.f(), 8);
                                if (z11) {
                                    if (this.f13692j && iVarQ3.f11888v && (eVar2 = this.f13675a0) != null) {
                                        f fVar = (f) eVar2;
                                        if (z10) {
                                            fVar.z1(dVar2);
                                        } else {
                                            fVar.E1(dVar2);
                                        }
                                    } else {
                                        dVar.h(iVarQ3, iVar, 0, 5);
                                    }
                                }
                                z28 = z11;
                                i36 = 5;
                            } else {
                                if (!zO && zO2) {
                                    e eVar4 = dVar2.f13659f.f13657d;
                                    e eVar5 = dVar3.f13659f.f13657d;
                                    e eVarK = K();
                                    int i41 = 6;
                                    if (z22) {
                                        if (i18 == 0) {
                                            if (i37 != 0 || i23 != 0) {
                                                i34 = 5;
                                                i35 = 5;
                                                z24 = true;
                                                z25 = false;
                                                z23 = true;
                                            } else if (iVarQ5.f11888v && iVarQ6.f11888v) {
                                                dVar.e(iVarQ3, iVarQ5, dVar2.f(), 8);
                                                dVar.e(iVarQ4, iVarQ6, -dVar3.f(), 8);
                                                return;
                                            } else {
                                                i34 = 8;
                                                i35 = 8;
                                                z24 = false;
                                                z25 = true;
                                                z23 = false;
                                            }
                                            if ((eVar4 instanceof l3.a) || (eVar5 instanceof l3.a)) {
                                                iVar3 = iVarQ6;
                                                i26 = 6;
                                                i27 = 4;
                                            } else {
                                                iVar3 = iVarQ6;
                                                i27 = i35;
                                                i26 = 6;
                                            }
                                            i28 = i34;
                                            iVarQ5 = iVarQ5;
                                        } else {
                                            if (i18 == 2) {
                                                if ((eVar4 instanceof l3.a) || (eVar5 instanceof l3.a)) {
                                                    iVar3 = iVarQ6;
                                                    i26 = 6;
                                                    i27 = 4;
                                                } else {
                                                    iVar3 = iVarQ6;
                                                    i26 = 6;
                                                    i27 = 5;
                                                }
                                                i28 = 5;
                                            } else if (i18 == 1) {
                                                i3.i iVar6 = iVarQ6;
                                                iVarQ3 = iVarQ3;
                                                iVar3 = iVar6;
                                                iVarQ5 = iVarQ5;
                                                i26 = 6;
                                                i27 = 4;
                                                i28 = 8;
                                            } else if (i18 == 3) {
                                                if (this.F == -1) {
                                                    if (z18) {
                                                        i3.i iVar7 = iVarQ6;
                                                        iVarQ3 = iVarQ3;
                                                        iVar3 = iVar7;
                                                        dVar = dVar;
                                                        iVarQ5 = iVarQ5;
                                                        i26 = z11 ? 5 : 4;
                                                    } else {
                                                        i3.i iVar8 = iVarQ6;
                                                        iVarQ3 = iVarQ3;
                                                        iVar3 = iVar8;
                                                        dVar = dVar;
                                                        iVarQ5 = iVarQ5;
                                                        i26 = 8;
                                                    }
                                                    i27 = 5;
                                                    i28 = 8;
                                                } else {
                                                    if (z15) {
                                                        if (i15 == 2 || i15 == 1) {
                                                            i32 = 5;
                                                            i33 = 4;
                                                        } else {
                                                            i32 = 8;
                                                            i33 = 5;
                                                        }
                                                        iVar3 = iVarQ6;
                                                        i28 = i32;
                                                        i27 = i33;
                                                        i26 = 6;
                                                    } else {
                                                        if (i37 > 0) {
                                                            iVar3 = iVarQ6;
                                                            i26 = 6;
                                                            i27 = 5;
                                                        } else if (i37 != 0 || i23 != 0) {
                                                            iVar3 = iVarQ6;
                                                            i26 = 6;
                                                            i27 = 4;
                                                        } else if (z18) {
                                                            iVar3 = iVarQ6;
                                                            i28 = (eVar4 == eVarK || eVar5 == eVarK) ? 5 : 4;
                                                            i26 = 6;
                                                            i27 = 4;
                                                        } else {
                                                            iVar3 = iVarQ6;
                                                            i26 = 6;
                                                            i27 = 8;
                                                        }
                                                        i28 = 5;
                                                    }
                                                    z23 = true;
                                                    z24 = true;
                                                    z25 = true;
                                                    dVar = dVar;
                                                }
                                                z23 = true;
                                                z24 = true;
                                                z25 = true;
                                            } else {
                                                i3.i iVar9 = iVarQ6;
                                                iVarQ3 = iVarQ3;
                                                iVar3 = iVar9;
                                                dVar = dVar;
                                                iVarQ5 = iVarQ5;
                                                i26 = 6;
                                                i27 = 4;
                                                i28 = 5;
                                                z23 = false;
                                                z24 = false;
                                                z25 = false;
                                            }
                                            z23 = true;
                                            z24 = true;
                                            z25 = false;
                                        }
                                    } else {
                                        if (iVarQ5.f11888v && iVarQ6.f11888v) {
                                            i3.i iVar10 = iVarQ6;
                                            dVar.c(iVarQ3, iVarQ5, dVar2.f(), f10, iVar10, iVarQ4, dVar3.f(), 8);
                                            if (z11 && z13) {
                                                int iF = dVar3.f13659f != null ? dVar3.f() : 0;
                                                if (iVar10 != iVar2) {
                                                    dVar.h(iVar2, iVarQ4, iF, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        i3.i iVar11 = iVarQ6;
                                        iVarQ3 = iVarQ3;
                                        iVar3 = iVar11;
                                        dVar = dVar;
                                        iVarQ5 = iVarQ5;
                                        i26 = 6;
                                        i27 = 4;
                                        i28 = 5;
                                        z23 = true;
                                        z24 = true;
                                        z25 = false;
                                    }
                                    if (z23 && iVarQ5 == iVar3 && eVar4 != eVarK) {
                                        z23 = false;
                                        z26 = false;
                                    } else {
                                        z26 = true;
                                    }
                                    if (z24) {
                                        if (z22 || z16 || z18 || iVarQ5 != iVar || iVar3 != iVar2) {
                                            i31 = i26;
                                            z28 = z11;
                                        } else {
                                            i31 = 8;
                                            z28 = false;
                                            i28 = 8;
                                            z26 = false;
                                        }
                                        z27 = true;
                                        i3.i iVar12 = iVarQ3;
                                        eVar = eVarK;
                                        i29 = 8;
                                        i3.i iVar13 = iVarQ4;
                                        dVar.c(iVar12, iVarQ5, dVar2.f(), f10, iVar3, iVar13, dVar3.f(), i31);
                                        i3.i iVar14 = iVar3;
                                        iVar4 = iVar12;
                                        iVarQ6 = iVar14;
                                        iVarQ4 = iVar13;
                                    } else {
                                        iVarQ6 = iVar3;
                                        iVar4 = iVarQ3;
                                        eVar = eVarK;
                                        i29 = 8;
                                        z27 = true;
                                        z28 = z11;
                                    }
                                    if (this.f13711s0 == i29 && !dVar3.m()) {
                                        return;
                                    }
                                    if (z23) {
                                        int i42 = (!z28 || iVarQ5 == iVarQ6 || z22 || !((eVar4 instanceof l3.a) || (eVar5 instanceof l3.a))) ? i28 : 6;
                                        dVar.h(iVar4, iVarQ5, dVar2.f(), i42);
                                        dVar.j(iVarQ4, iVarQ6, -dVar3.f(), i42);
                                        i28 = i42;
                                    }
                                    if (!z28 || !z19 || (eVar4 instanceof l3.a) || (eVar5 instanceof l3.a) || eVar5 == eVar) {
                                        iMin2 = i27;
                                        i30 = i28;
                                        z27 = z26;
                                    } else {
                                        iMin2 = 6;
                                        i30 = 6;
                                    }
                                    if (z27) {
                                        if (z25 && (!z18 || z12)) {
                                            if (eVar4 != eVar && eVar5 != eVar) {
                                                i41 = iMin2;
                                            }
                                            if ((eVar4 instanceof h) || (eVar5 instanceof h)) {
                                                i41 = 5;
                                            }
                                            if ((eVar4 instanceof l3.a) || (eVar5 instanceof l3.a)) {
                                                i41 = 5;
                                            }
                                            iMin2 = Math.max(z18 ? 5 : i41, iMin2);
                                        }
                                        if (z28) {
                                            iMin2 = Math.min(i30, iMin2);
                                            if (z15 && !z18 && (eVar4 == eVar || eVar5 == eVar)) {
                                                iMin2 = 4;
                                            }
                                        }
                                        dVar.e(iVar4, iVarQ5, dVar2.f(), iMin2);
                                        dVar.e(iVarQ4, iVarQ6, -dVar3.f(), iMin2);
                                    }
                                    if (z28) {
                                        int iF2 = iVar == iVarQ5 ? dVar2.f() : 0;
                                        if (iVarQ5 != iVar) {
                                            dVar.h(iVar4, iVar, iF2, 5);
                                        }
                                    }
                                    if (z28 && z22 && i12 == 0 && i23 == 0) {
                                        if (z22 && i18 == 3) {
                                            dVar.h(iVarQ4, iVar4, 0, i29);
                                        } else {
                                            dVar.h(iVarQ4, iVar4, 0, 5);
                                        }
                                    }
                                }
                                i36 = 5;
                            }
                            z28 = z11;
                            i36 = 5;
                        } else {
                            i36 = (z11 && (dVar2.f13659f.f13657d instanceof l3.a)) ? 8 : 5;
                            z28 = z11;
                            iVarQ6 = iVarQ6;
                        }
                        if (z28 || !z13) {
                            return;
                        }
                        int iF3 = dVar3.f13659f != null ? dVar3.f() : 0;
                        if (iVarQ6 != iVar2) {
                            if (!this.f13692j || !iVarQ4.f11888v || (eVar3 = this.f13675a0) == null) {
                                dVar.h(iVar2, iVarQ4, iF3, i36);
                                return;
                            }
                            f fVar2 = (f) eVar3;
                            if (z10) {
                                fVar2.y1(dVar3);
                                return;
                            } else {
                                fVar2.D1(dVar3);
                                return;
                            }
                        }
                        return;
                    }
                    c11 = 2;
                    i25 = 8;
                    c10 = 1;
                }
                if (i38 >= c11 && z11 && z13) {
                    dVar.h(iVarQ3, iVar, 0, i25);
                    boolean z29 = z10 || this.S.f13659f == null;
                    if (!z10 && (dVar4 = this.S.f13659f) != null) {
                        e eVar6 = dVar4.f13657d;
                        if (eVar6.f13681d0 != 0.0f) {
                            b[] bVarArr = eVar6.Z;
                            b bVar3 = bVarArr[0];
                            b bVar4 = b.MATCH_CONSTRAINT;
                            if (bVar3 == bVar4 && bVarArr[c10] == bVar4) {
                                z29 = true;
                            } else {
                                z29 = false;
                            }
                        } else {
                            z29 = false;
                        }
                    }
                    if (z29) {
                        dVar.h(iVar2, iVarQ4, 0, i25);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z14) {
                dVar.e(iVarQ4, iVarQ3, 0, 3);
                if (i12 > 0) {
                    dVar.h(iVarQ4, iVarQ3, i12, 8);
                }
                if (i13 < Integer.MAX_VALUE) {
                    dVar.j(iVarQ4, iVarQ3, i13, 8);
                }
            } else {
                dVar.e(iVarQ4, iVarQ3, iMin, i22);
            }
            z22 = z21;
            i23 = i16;
            if (z20) {
                i25 = 8;
                c10 = 1;
                c11 = 2;
            } else {
                if (z17) {
                    if (zO) {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            z28 = z11;
                        } else {
                            if (!zO) {
                            }
                            z28 = z11;
                        }
                        i36 = 5;
                    } else {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            z28 = z11;
                        } else {
                            if (!zO) {
                            }
                            z28 = z11;
                        }
                        i36 = 5;
                    }
                    if (z28) {
                        return;
                    } else {
                        return;
                    }
                }
                c11 = 2;
                i25 = 8;
                c10 = 1;
            }
            if (i38 >= c11) {
            }
        }
        i18 = i39;
        i19 = this.f13696l;
        if (i19 != -1) {
            this.f13696l = -1;
            i11 = i19;
            z21 = false;
        }
        i20 = this.f13698m;
        if (i20 != -1) {
            i20 = i11;
        } else {
            i20 = i11;
        }
        i21 = i20;
        if (this.f13711s0 == 8) {
            iMin = 0;
            z21 = false;
        } else {
            iMin = i21;
        }
        if (z20) {
            i22 = 8;
        } else if (zO) {
            if (zO) {
                i22 = 8;
            } else {
                i22 = 8;
            }
        } else if (zO) {
            i22 = 8;
        } else {
            i22 = 8;
        }
        i23 = i16 == -2 ? iMin : i16;
        if (!z21) {
            if (i38 == 2) {
            }
            if (i16 == -2) {
                i23 = iMin;
            } else {
                i23 = i16;
            }
            if (i37 == -2) {
                i24 = iMin;
            } else {
                i24 = i37;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i23 > 0) {
                dVar.h(iVarQ4, iVarQ3, i23, 8);
                iMin = Math.max(iMin, i23);
            }
            if (i24 > 0) {
                if (z11) {
                    dVar.j(iVarQ4, iVarQ3, i24, 8);
                } else {
                    dVar.j(iVarQ4, iVarQ3, i24, 8);
                }
                iMin = Math.min(iMin, i24);
            }
            if (i18 == 1) {
                if (z11) {
                    dVar.e(iVarQ4, iVarQ3, iMin, 8);
                } else if (z17) {
                    dVar.e(iVarQ4, iVarQ3, iMin, 5);
                    dVar.j(iVarQ4, iVarQ3, iMin, 8);
                } else {
                    dVar.e(iVarQ4, iVarQ3, iMin, 5);
                    dVar.j(iVarQ4, iVarQ3, iMin, 8);
                }
                iVarQ4 = iVarQ4;
                z22 = z21;
                iVarQ6 = iVarQ6;
                z13 = z13;
                i23 = i23;
                i37 = i24;
            } else {
                if (i18 == 2) {
                    bVarK = dVar2.k();
                    bVar2 = d.b.TOP;
                    if (bVarK != bVar2) {
                        iVarQ = dVar.q(this.f13675a0.o(bVar2));
                        iVarQ2 = dVar.q(this.f13675a0.o(d.b.BOTTOM));
                    } else {
                        iVarQ = dVar.q(this.f13675a0.o(bVar2));
                        iVarQ2 = dVar.q(this.f13675a0.o(d.b.BOTTOM));
                    }
                    i3.i iVar15 = iVarQ2;
                    iVarQ4 = iVarQ4;
                    dVar.d(dVar.r().k(iVarQ4, iVarQ3, iVar15, iVarQ, f11));
                    if (z11) {
                        z21 = false;
                    }
                    z22 = z21;
                    z13 = z13;
                } else {
                    iVarQ4 = iVarQ4;
                    z22 = z21;
                    z13 = true;
                }
                i37 = i24;
            }
            if (z20) {
                i25 = 8;
                c10 = 1;
                c11 = 2;
            } else {
                if (z17) {
                    if (zO) {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            z28 = z11;
                        } else {
                            if (!zO) {
                            }
                            z28 = z11;
                        }
                        i36 = 5;
                    } else {
                        if (zO) {
                        }
                        if (zO) {
                            if (!zO) {
                            }
                            z28 = z11;
                        } else {
                            if (!zO) {
                            }
                            z28 = z11;
                        }
                        i36 = 5;
                    }
                    if (z28) {
                        return;
                    } else {
                        return;
                    }
                }
                c11 = 2;
                i25 = 8;
                c10 = 1;
            }
            if (i38 >= c11) {
            }
        }
        if (z14) {
            dVar.e(iVarQ4, iVarQ3, 0, 3);
            if (i12 > 0) {
                dVar.h(iVarQ4, iVarQ3, i12, 8);
            }
            if (i13 < Integer.MAX_VALUE) {
                dVar.j(iVarQ4, iVarQ3, i13, 8);
            }
        } else {
            dVar.e(iVarQ4, iVarQ3, iMin, i22);
        }
        z22 = z21;
        i23 = i16;
        if (z20) {
            i25 = 8;
            c10 = 1;
            c11 = 2;
        } else {
            if (z17) {
                if (zO) {
                    if (zO) {
                    }
                    if (zO) {
                        if (!zO) {
                        }
                        z28 = z11;
                    } else {
                        if (!zO) {
                        }
                        z28 = z11;
                    }
                    i36 = 5;
                } else {
                    if (zO) {
                    }
                    if (zO) {
                        if (!zO) {
                        }
                        z28 = z11;
                    } else {
                        if (!zO) {
                        }
                        z28 = z11;
                    }
                    i36 = 5;
                }
                if (z28) {
                    return;
                } else {
                    return;
                }
            }
            c11 = 2;
            i25 = 8;
            c10 = 1;
        }
        if (i38 >= c11) {
        }
    }

    private void x0(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 == f11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    private void y0(StringBuilder sb2, String str, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(i10);
        sb2.append(",\n");
    }

    private void z0(StringBuilder sb2, String str, float f10, int i10) {
        if (f10 == 0.0f) {
            return;
        }
        sb2.append(str);
        sb2.append(" :  [");
        sb2.append(f10);
        sb2.append(",");
        sb2.append(i10);
        sb2.append("");
        sb2.append("],\n");
    }

    public b A() {
        return this.Z[0];
    }

    public void A0(int i10) {
        this.f13697l0 = i10;
        this.J = i10 > 0;
    }

    public int B() {
        d dVar = this.O;
        int i10 = dVar != null ? dVar.f13660g : 0;
        d dVar2 = this.Q;
        return dVar2 != null ? i10 + dVar2.f13660g : i10;
    }

    public void B0(Object obj) {
        this.f13707q0 = obj;
    }

    public int C() {
        return this.M;
    }

    public void C0(String str) {
        this.f13715u0 = str;
    }

    public int D() {
        return this.N;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0087 A[PHI: r0
  0x0087: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:39:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0087 -> B:41:0x0088). Please report as a decompilation issue!!! */
    public void D0(String str) {
        float fAbs;
        int i10 = 0;
        if (str == null || str.length() == 0) {
            this.f13681d0 = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i11 = 0;
        int i12 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i11 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i12 = i11;
            i11 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i11);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = 0.0f;
                }
            } else {
                String strSubstring3 = str.substring(i11, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = 0.0f;
                } else {
                    float f10 = Float.parseFloat(strSubstring3);
                    float f11 = Float.parseFloat(strSubstring4);
                    if (f10 <= 0.0f || f11 <= 0.0f) {
                        fAbs = 0.0f;
                    } else {
                        fAbs = i12 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                    }
                }
            }
        } catch (NumberFormatException unused) {
            fAbs = 0.0f;
        }
        i10 = (fAbs > i10 ? 1 : (fAbs == i10 ? 0 : -1));
        if (i10 > 0) {
            this.f13681d0 = fAbs;
            this.f13683e0 = i12;
        }
    }

    public int E(int i10) {
        if (i10 == 0) {
            return W();
        }
        if (i10 == 1) {
            return x();
        }
        return 0;
    }

    public void E0(int i10) {
        if (this.J) {
            int i11 = i10 - this.f13697l0;
            int i12 = this.f13679c0 + i11;
            this.f13687g0 = i11;
            this.P.t(i11);
            this.R.t(i12);
            this.S.t(i10);
            this.f13706q = true;
        }
    }

    public int F() {
        return this.H[1];
    }

    public void F0(int i10, int i11) {
        if (this.f13704p) {
            return;
        }
        this.O.t(i10);
        this.Q.t(i11);
        this.f13685f0 = i10;
        this.f13677b0 = i11 - i10;
        this.f13704p = true;
    }

    public int G() {
        return this.H[0];
    }

    public void G0(int i10) {
        this.O.t(i10);
        this.f13685f0 = i10;
    }

    public int H() {
        return this.f13701n0;
    }

    public void H0(int i10) {
        this.P.t(i10);
        this.f13687g0 = i10;
    }

    public int I() {
        return this.f13699m0;
    }

    public void I0(int i10, int i11) {
        if (this.f13706q) {
            return;
        }
        this.P.t(i10);
        this.R.t(i11);
        this.f13687g0 = i10;
        this.f13679c0 = i11 - i10;
        if (this.J) {
            this.S.t(i10 + this.f13697l0);
        }
        this.f13706q = true;
    }

    public e J(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.R).f13659f) != null && dVar2.f13659f == dVar) {
                return dVar2.f13657d;
            }
            return null;
        }
        d dVar3 = this.Q;
        d dVar4 = dVar3.f13659f;
        if (dVar4 == null || dVar4.f13659f != dVar3) {
            return null;
        }
        return dVar4.f13657d;
    }

    public void J0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f13685f0 = i10;
        this.f13687g0 = i11;
        if (this.f13711s0 == 8) {
            this.f13677b0 = 0;
            this.f13679c0 = 0;
            return;
        }
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i16 < (i15 = this.f13677b0)) {
            i16 = i15;
        }
        if (bVarArr[1] == bVar2 && i17 < (i14 = this.f13679c0)) {
            i17 = i14;
        }
        this.f13677b0 = i16;
        this.f13679c0 = i17;
        int i18 = this.f13701n0;
        if (i17 < i18) {
            this.f13679c0 = i18;
        }
        int i19 = this.f13699m0;
        if (i16 < i19) {
            this.f13677b0 = i19;
        }
        int i20 = this.A;
        if (i20 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f13677b0 = Math.min(this.f13677b0, i20);
        }
        int i21 = this.D;
        if (i21 > 0 && this.Z[1] == b.MATCH_CONSTRAINT) {
            this.f13679c0 = Math.min(this.f13679c0, i21);
        }
        int i22 = this.f13677b0;
        if (i16 != i22) {
            this.f13696l = i22;
        }
        int i23 = this.f13679c0;
        if (i17 != i23) {
            this.f13698m = i23;
        }
    }

    public e K() {
        return this.f13675a0;
    }

    public void K0(boolean z10) {
        this.J = z10;
    }

    public e L(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.P).f13659f) != null && dVar2.f13659f == dVar) {
                return dVar2.f13657d;
            }
            return null;
        }
        d dVar3 = this.O;
        d dVar4 = dVar3.f13659f;
        if (dVar4 == null || dVar4.f13659f != dVar3) {
            return null;
        }
        return dVar4.f13657d;
    }

    public void L0(int i10) {
        this.f13679c0 = i10;
        int i11 = this.f13701n0;
        if (i10 < i11) {
            this.f13679c0 = i11;
        }
    }

    public int M() {
        return X() + this.f13677b0;
    }

    public void M0(float f10) {
        this.f13703o0 = f10;
    }

    public p N(int i10) {
        if (i10 == 0) {
            return this.f13682e;
        }
        if (i10 == 1) {
            return this.f13684f;
        }
        return null;
    }

    public void N0(int i10) {
        this.f13725z0 = i10;
    }

    public void O(StringBuilder sb2) {
        sb2.append("  " + this.f13702o + ":{\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("    actualWidth:");
        sb3.append(this.f13677b0);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.f13679c0);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f13685f0);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f13687g0);
        sb2.append("\n");
        Q(sb2, "left", this.O);
        Q(sb2, "top", this.P);
        Q(sb2, "right", this.Q);
        Q(sb2, "bottom", this.R);
        Q(sb2, "baseline", this.S);
        Q(sb2, "centerX", this.T);
        Q(sb2, "centerY", this.U);
        P(sb2, "    width", this.f13677b0, this.f13699m0, this.H[0], this.f13696l, this.f13724z, this.f13718w, this.B, this.D0[0]);
        P(sb2, "    height", this.f13679c0, this.f13701n0, this.H[1], this.f13698m, this.C, this.f13720x, this.E, this.D0[1]);
        z0(sb2, "    dimensionRatio", this.f13681d0, this.f13683e0);
        x0(sb2, "    horizontalBias", this.f13703o0, K0);
        x0(sb2, "    verticalBias", this.f13705p0, K0);
        y0(sb2, "    horizontalChainStyle", this.f13725z0, 0);
        y0(sb2, "    verticalChainStyle", this.A0, 0);
        sb2.append("  }");
    }

    public void O0(int i10, int i11) {
        this.f13685f0 = i10;
        int i12 = i11 - i10;
        this.f13677b0 = i12;
        int i13 = this.f13699m0;
        if (i12 < i13) {
            this.f13677b0 = i13;
        }
    }

    public void P0(b bVar) {
        this.Z[0] = bVar;
    }

    public void Q0(int i10, int i11, int i12, float f10) {
        this.f13718w = i10;
        this.f13724z = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.A = i12;
        this.B = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f13718w = 2;
    }

    public float R() {
        return this.f13705p0;
    }

    public void R0(float f10) {
        this.D0[0] = f10;
    }

    public int S() {
        return this.A0;
    }

    protected void S0(int i10, boolean z10) {
        this.Y[i10] = z10;
    }

    public b T() {
        return this.Z[1];
    }

    public void T0(boolean z10) {
        this.K = z10;
    }

    public int U() {
        int i10 = this.O != null ? this.P.f13660g : 0;
        return this.Q != null ? i10 + this.R.f13660g : i10;
    }

    public void U0(boolean z10) {
        this.L = z10;
    }

    public int V() {
        return this.f13711s0;
    }

    public void V0(int i10, int i11) {
        this.M = i10;
        this.N = i11;
        Y0(false);
    }

    public int W() {
        if (this.f13711s0 == 8) {
            return 0;
        }
        return this.f13677b0;
    }

    public void W0(int i10) {
        this.H[1] = i10;
    }

    public int X() {
        e eVar = this.f13675a0;
        return (eVar == null || !(eVar instanceof f)) ? this.f13685f0 : ((f) eVar).S0 + this.f13685f0;
    }

    public void X0(int i10) {
        this.H[0] = i10;
    }

    public int Y() {
        e eVar = this.f13675a0;
        return (eVar == null || !(eVar instanceof f)) ? this.f13687g0 : ((f) eVar).T0 + this.f13687g0;
    }

    public void Y0(boolean z10) {
        this.f13690i = z10;
    }

    public boolean Z() {
        return this.J;
    }

    public void Z0(int i10) {
        if (i10 < 0) {
            this.f13701n0 = 0;
        } else {
            this.f13701n0 = i10;
        }
    }

    public boolean a0(int i10) {
        if (i10 == 0) {
            return (this.O.f13659f != null ? 1 : 0) + (this.Q.f13659f != null ? 1 : 0) < 2;
        }
        return ((this.P.f13659f != null ? 1 : 0) + (this.R.f13659f != null ? 1 : 0)) + (this.S.f13659f != null ? 1 : 0) < 2;
    }

    public void a1(int i10) {
        if (i10 < 0) {
            this.f13699m0 = 0;
        } else {
            this.f13699m0 = i10;
        }
    }

    public boolean b0() {
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((d) this.X.get(i10)).m()) {
                return true;
            }
        }
        return false;
    }

    public void b1(int i10, int i11) {
        this.f13685f0 = i10;
        this.f13687g0 = i11;
    }

    public boolean c0() {
        return (this.f13696l == -1 && this.f13698m == -1) ? false : true;
    }

    public void c1(e eVar) {
        this.f13675a0 = eVar;
    }

    public boolean d0(int i10, int i11) {
        d dVar;
        d dVar2;
        if (i10 == 0) {
            d dVar3 = this.O.f13659f;
            return dVar3 != null && dVar3.n() && (dVar2 = this.Q.f13659f) != null && dVar2.n() && (this.Q.f13659f.e() - this.Q.f()) - (this.O.f13659f.e() + this.O.f()) >= i11;
        }
        d dVar4 = this.P.f13659f;
        if (dVar4 != null && dVar4.n() && (dVar = this.R.f13659f) != null && dVar.n() && (this.R.f13659f.e() - this.R.f()) - (this.P.f13659f.e() + this.P.f()) >= i11) {
            return true;
        }
        return false;
    }

    public void d1(float f10) {
        this.f13705p0 = f10;
    }

    public void e(f fVar, i3.d dVar, HashSet hashSet, int i10, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            k.a(fVar, dVar, this);
            hashSet.remove(this);
            g(dVar, fVar.T1(64));
        }
        if (i10 == 0) {
            HashSet hashSetD = this.O.d();
            if (hashSetD != null) {
                Iterator it = hashSetD.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f13657d.e(fVar, dVar, hashSet, i10, true);
                }
            }
            HashSet hashSetD2 = this.Q.d();
            if (hashSetD2 != null) {
                Iterator it2 = hashSetD2.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).f13657d.e(fVar, dVar, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetD3 = this.P.d();
        if (hashSetD3 != null) {
            Iterator it3 = hashSetD3.iterator();
            while (it3.hasNext()) {
                ((d) it3.next()).f13657d.e(fVar, dVar, hashSet, i10, true);
            }
        }
        HashSet hashSetD4 = this.R.d();
        if (hashSetD4 != null) {
            Iterator it4 = hashSetD4.iterator();
            while (it4.hasNext()) {
                ((d) it4.next()).f13657d.e(fVar, dVar, hashSet, i10, true);
            }
        }
        HashSet hashSetD5 = this.S.d();
        if (hashSetD5 != null) {
            Iterator it5 = hashSetD5.iterator();
            while (it5.hasNext()) {
                ((d) it5.next()).f13657d.e(fVar, dVar, hashSet, i10, true);
            }
        }
    }

    public void e0(d.b bVar, e eVar, d.b bVar2, int i10, int i11) {
        o(bVar).b(eVar.o(bVar2), i10, i11, true);
    }

    public void e1(int i10) {
        this.A0 = i10;
    }

    boolean f() {
        return (this instanceof l) || (this instanceof h);
    }

    public void f1(int i10, int i11) {
        this.f13687g0 = i10;
        int i12 = i11 - i10;
        this.f13679c0 = i12;
        int i13 = this.f13701n0;
        if (i12 < i13) {
            this.f13679c0 = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:184:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:186:0x02bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:192:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:196:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:199:0x02de  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:208:0x0304  */
    /* JADX WARN: Code duplicated, block: B:229:0x0363  */
    /* JADX WARN: Code duplicated, block: B:244:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:260:0x0442  */
    /* JADX WARN: Code duplicated, block: B:263:0x0453  */
    /* JADX WARN: Code duplicated, block: B:264:0x0455  */
    /* JADX WARN: Code duplicated, block: B:266:0x0458  */
    /* JADX WARN: Code duplicated, block: B:303:0x052e  */
    /* JADX WARN: Code duplicated, block: B:305:0x0535  */
    /* JADX WARN: Code duplicated, block: B:307:0x053c  */
    /* JADX WARN: Code duplicated, block: B:308:0x054b  */
    /* JADX WARN: Code duplicated, block: B:309:0x054e  */
    /* JADX WARN: Code duplicated, block: B:312:0x0566  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r13 != 3) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(i3.d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        e eVar;
        e eVar2;
        boolean z13;
        boolean z14;
        int i10;
        i3.i iVar;
        int i11;
        int i12;
        boolean z15 = false;
        int i13 = 8;
        int i14;
        boolean z16;
        b bVar;
        b bVar2;
        boolean z17;
        int i15;
        int i16;
        boolean z18;
        i3.i iVar2;
        i3.i iVar3;
        i3.i iVar4;
        int i17;
        int i18;
        char c10;
        boolean z19;
        boolean z20;
        i3.d dVar2;
        n nVar;
        m3.l lVar;
        int i19;
        int i20;
        boolean zI0;
        boolean zK0;
        m3.l lVar2;
        n nVar2;
        i3.d dVar3 = dVar;
        i3.i iVarQ = dVar3.q(this.O);
        i3.i iVarQ2 = dVar3.q(this.Q);
        i3.i iVarQ3 = dVar3.q(this.P);
        i3.i iVarQ4 = dVar3.q(this.R);
        i3.i iVarQ5 = dVar3.q(this.S);
        e eVar3 = this.f13675a0;
        if (eVar3 == null) {
            z11 = false;
            z12 = false;
        } else {
            z12 = eVar3 != null && eVar3.Z[0] == b.WRAP_CONTENT;
            z11 = eVar3 != null && eVar3.Z[1] == b.WRAP_CONTENT;
            int i21 = this.f13716v;
            if (i21 == 1) {
                z11 = false;
            } else if (i21 == 2) {
                z12 = false;
            }
        }
        if (this.f13711s0 == 8 && !this.f13713t0 && !b0()) {
            boolean[] zArr = this.Y;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z21 = this.f13704p;
        if (z21 || this.f13706q) {
            if (z21) {
                dVar3.f(iVarQ, this.f13685f0);
                dVar3.f(iVarQ2, this.f13685f0 + this.f13677b0);
                if (z12 && (eVar2 = this.f13675a0) != null) {
                    if (this.f13694k) {
                        f fVar = (f) eVar2;
                        fVar.z1(this.O);
                        fVar.y1(this.Q);
                    } else {
                        dVar3.h(dVar3.q(eVar2.Q), iVarQ2, 0, 5);
                    }
                }
            }
            if (this.f13706q) {
                dVar3.f(iVarQ3, this.f13687g0);
                dVar3.f(iVarQ4, this.f13687g0 + this.f13679c0);
                if (this.S.m()) {
                    dVar3.f(iVarQ5, this.f13687g0 + this.f13697l0);
                }
                if (z11 && (eVar = this.f13675a0) != null) {
                    if (this.f13694k) {
                        f fVar2 = (f) eVar;
                        fVar2.E1(this.P);
                        fVar2.D1(this.R);
                    } else {
                        dVar3.h(dVar3.q(eVar.R), iVarQ4, 0, 5);
                    }
                }
            }
            if (this.f13704p && this.f13706q) {
                this.f13704p = false;
                this.f13706q = false;
                return;
            }
        }
        boolean z22 = i3.d.f11844r;
        if (z10 && (lVar2 = this.f13682e) != null && (nVar2 = this.f13684f) != null) {
            m3.f fVar3 = lVar2.f14355h;
            if (fVar3.f14304j && lVar2.f14356i.f14304j && nVar2.f14355h.f14304j && nVar2.f14356i.f14304j) {
                dVar3.f(iVarQ, fVar3.f14301g);
                dVar3.f(iVarQ2, this.f13682e.f14356i.f14301g);
                dVar3.f(iVarQ3, this.f13684f.f14355h.f14301g);
                dVar3.f(iVarQ4, this.f13684f.f14356i.f14301g);
                dVar3.f(iVarQ5, this.f13684f.f14330k.f14301g);
                if (this.f13675a0 != null) {
                    if (z12 && this.f13686g[0] && !i0()) {
                        dVar3.h(dVar3.q(this.f13675a0.Q), iVarQ2, 0, 8);
                    }
                    if (z11 && this.f13686g[1] && !k0()) {
                        dVar3.h(dVar3.q(this.f13675a0.R), iVarQ4, 0, 8);
                    }
                }
                this.f13704p = false;
                this.f13706q = false;
                return;
            }
        }
        if (this.f13675a0 != null) {
            if (f0(0)) {
                ((f) this.f13675a0).v1(this, 0);
                zI0 = true;
            } else {
                zI0 = i0();
            }
            if (f0(1)) {
                ((f) this.f13675a0).v1(this, 1);
                zK0 = true;
            } else {
                zK0 = k0();
            }
            if (!zI0 && z12 && this.f13711s0 != 8 && this.O.f13659f == null && this.Q.f13659f == null) {
                dVar3.h(dVar3.q(this.f13675a0.Q), iVarQ2, 0, 1);
            }
            if (!zK0 && z11 && this.f13711s0 != 8 && this.P.f13659f == null && this.R.f13659f == null && this.S == null) {
                dVar3.h(dVar3.q(this.f13675a0.R), iVarQ4, 0, 1);
            }
            z13 = zI0;
            z14 = zK0;
        } else {
            z13 = false;
            z14 = false;
        }
        int i22 = this.f13677b0;
        int i23 = this.f13699m0;
        if (i22 >= i23) {
            i23 = i22;
        }
        int i24 = this.f13679c0;
        int i25 = this.f13701n0;
        if (i24 >= i25) {
            i25 = i24;
        }
        b[] bVarArr = this.Z;
        b bVar3 = bVarArr[0];
        b bVar4 = b.MATCH_CONSTRAINT;
        boolean z23 = bVar3 != bVar4;
        b bVar5 = bVarArr[1];
        boolean z24 = bVar5 != bVar4;
        int i26 = this.f13683e0;
        this.F = i26;
        int i27 = i23;
        float f10 = this.f13681d0;
        this.G = f10;
        int i28 = this.f13718w;
        int i29 = this.f13720x;
        iVar = iVarQ2;
        i11 = i28;
        i12 = i29;
        if (f10 > 0.0f) {
            i10 = i25;
            if (this.f13711s0 != 8) {
                i11 = (bVar3 == bVar4 && i28 == 0) ? 3 : i28;
                int i30 = (bVar5 == bVar4 && i29 == 0) ? 3 : i29;
                if (bVar3 == bVar4 && bVar5 == bVar4) {
                    iVar = iVarQ2;
                    i20 = 3;
                    if (i11 == 3 && i30 == 3) {
                        o1(z12, z11, z23, z24);
                    }
                    i12 = i30;
                    z15 = true;
                } else {
                    iVar = iVarQ2;
                    i20 = 3;
                }
                if (bVar3 == bVar4 && i11 == i20) {
                    this.F = 0;
                    i27 = (int) (i24 * f10);
                    i12 = i30;
                    if (bVar5 != bVar4) {
                        z15 = false;
                        i11 = 4;
                    } else {
                        z15 = true;
                    }
                } else {
                    if (bVar5 == bVar4 && i30 == i20) {
                        this.F = 1;
                        if (i26 == -1) {
                            this.G = 1.0f / f10;
                        }
                        i10 = (int) (this.G * i22);
                        if (bVar3 != bVar4) {
                            z15 = false;
                            i13 = 8;
                            i12 = 4;
                        }
                    }
                    i12 = i30;
                    z15 = true;
                }
                int[] iArr = this.f13722y;
                iArr[0] = i11;
                iArr[1] = i12;
                this.f13688h = z15;
                if (z15) {
                    int i31 = this.F;
                    i14 = -1;
                    boolean z25 = i31 != 0 || i31 == -1;
                    if (z15 || !((i19 = this.F) == 1 || i19 == i14)) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    bVar = this.Z[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2 || !(this instanceof f)) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    if (z17) {
                        i15 = 0;
                    } else {
                        i15 = i27;
                    }
                    boolean z26 = !this.V.o();
                    boolean[] zArr2 = this.Y;
                    boolean z27 = zArr2[0];
                    boolean z28 = zArr2[1];
                    if (this.f13712t != 2 || this.f13704p) {
                        i16 = i11;
                        z18 = z12;
                    } else {
                        if (z10 && (lVar = this.f13682e) != null) {
                            m3.f fVar4 = lVar.f14355h;
                            if (fVar4.f14304j && lVar.f14356i.f14304j) {
                                if (z10) {
                                    dVar3.f(iVarQ, fVar4.f14301g);
                                    i3.i iVar5 = iVar;
                                    dVar3.f(iVar5, this.f13682e.f14356i.f14301g);
                                    if (this.f13675a0 != null && z12 && this.f13686g[0] && !i0()) {
                                        dVar3.h(dVar3.q(this.f13675a0.Q), iVar5, 0, i13);
                                    }
                                    iVar = iVar5;
                                }
                                i16 = i11;
                                z18 = z12;
                            }
                        }
                        i3.i iVar6 = iVar;
                        e eVar4 = this.f13675a0;
                        i3.i iVarQ6 = eVar4 != null ? dVar3.q(eVar4.Q) : null;
                        e eVar5 = this.f13675a0;
                        i3.i iVarQ7 = eVar5 != null ? dVar3.q(eVar5.O) : null;
                        boolean z29 = this.f13686g[0];
                        b[] bVarArr2 = this.Z;
                        iVar = iVar6;
                        b bVar6 = bVarArr2[0];
                        d dVar4 = this.O;
                        i3.i iVar7 = iVarQ7;
                        d dVar5 = this.Q;
                        z15 = z15;
                        z18 = z12;
                        int i32 = this.f13685f0;
                        int i33 = this.f13699m0;
                        int i34 = this.H[0];
                        float f11 = this.f13703o0;
                        boolean z30 = bVarArr2[1] == bVar4;
                        iVarQ = iVarQ;
                        boolean z31 = z11;
                        i3.i iVar8 = iVarQ6;
                        z11 = z31;
                        i16 = i11;
                        bVar2 = bVar2;
                        dVar3 = dVar;
                        i(dVar3, true, z18, z11, z29, iVar7, iVar8, bVar6, z17, dVar4, dVar5, i32, i15, i33, i34, f11, z25, z30, z13, z14, z27, i16, i12, this.f13724z, this.A, this.B, z26);
                    }
                    if (z10 || (nVar = this.f13684f) == null) {
                        iVar2 = iVarQ3;
                        iVar3 = iVarQ4;
                        iVar4 = iVarQ5;
                        i17 = 0;
                        i18 = 8;
                        c10 = 1;
                        z19 = true;
                    } else {
                        m3.f fVar5 = nVar.f14355h;
                        if (fVar5.f14304j && nVar.f14356i.f14304j) {
                            int i35 = fVar5.f14301g;
                            iVar2 = iVarQ3;
                            dVar3.f(iVar2, i35);
                            iVar3 = iVarQ4;
                            dVar3.f(iVar3, this.f13684f.f14356i.f14301g);
                            iVar4 = iVarQ5;
                            dVar3.f(iVar4, this.f13684f.f14330k.f14301g);
                            e eVar6 = this.f13675a0;
                            if (eVar6 == null || z14 || !z11) {
                                i17 = 0;
                                i18 = 8;
                                c10 = 1;
                            } else {
                                c10 = 1;
                                if (this.f13686g[1]) {
                                    i17 = 0;
                                    i18 = 8;
                                    dVar3.h(dVar3.q(eVar6.R), iVar3, 0, 8);
                                } else {
                                    i17 = 0;
                                    i18 = 8;
                                }
                            }
                            z19 = false;
                        } else {
                            iVar2 = iVarQ3;
                            iVar3 = iVarQ4;
                            iVar4 = iVarQ5;
                            i17 = 0;
                            i18 = 8;
                            c10 = 1;
                            z19 = true;
                        }
                    }
                    if (this.f13714u == 2) {
                        z20 = false;
                    } else {
                        z20 = z19;
                    }
                    if (!z20 && !this.f13706q) {
                        boolean z32 = this.Z[c10] == bVar2 && (this instanceof f);
                        int i36 = z32 ? 0 : i10;
                        e eVar7 = this.f13675a0;
                        i3.i iVarQ8 = eVar7 != null ? dVar3.q(eVar7.R) : null;
                        e eVar8 = this.f13675a0;
                        i3.i iVarQ9 = eVar8 != null ? dVar3.q(eVar8.P) : null;
                        if (this.f13697l0 > 0 || this.f13711s0 == i18) {
                            d dVar6 = this.S;
                            if (dVar6.f13659f != null) {
                                dVar3.e(iVar4, iVar2, p(), i18);
                                dVar3.e(iVar4, dVar3.q(this.S.f13659f), this.S.f(), i18);
                                if (z11) {
                                    dVar3.h(iVarQ8, dVar3.q(this.R), i17, 5);
                                }
                                z26 = false;
                            } else if (this.f13711s0 == i18) {
                                dVar3.e(iVar4, iVar2, dVar6.f(), i18);
                            } else {
                                dVar3.e(iVar4, iVar2, p(), i18);
                            }
                        }
                        boolean z33 = this.f13686g[c10];
                        b[] bVarArr3 = this.Z;
                        i(dVar, false, z11, z18, z33, iVarQ9, iVarQ8, bVarArr3[c10], z32, this.P, this.R, this.f13687g0, i36, this.f13701n0, this.H[c10], this.f13705p0, z16, bVarArr3[0] == bVar4, z14, z13, z28, i12, i16, this.C, this.D, this.E, z26);
                    }
                    if (!z15) {
                        dVar2 = dVar;
                    } else if (this.F == 1) {
                        dVar.k(iVar3, iVar2, iVar, iVarQ, this.G, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(iVar, iVarQ, iVar3, iVar2, this.G, 8);
                        dVar2 = dVar;
                    }
                    if (this.V.o()) {
                        dVar2.b(this, this.V.j().h(), (float) Math.toRadians(this.I + 90.0f), this.V.f());
                    }
                    this.f13704p = false;
                    this.f13706q = false;
                }
                i14 = -1;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                bVar = this.Z[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i15 = 0;
                } else {
                    i15 = i27;
                }
                boolean z210 = !this.V.o();
                boolean[] zArr3 = this.Y;
                boolean z211 = zArr3[0];
                boolean z212 = zArr3[1];
                if (this.f13712t != 2) {
                    i16 = i11;
                    z18 = z12;
                } else {
                    i16 = i11;
                    z18 = z12;
                }
                if (z10) {
                    iVar2 = iVarQ3;
                    iVar3 = iVarQ4;
                    iVar4 = iVarQ5;
                    i17 = 0;
                    i18 = 8;
                    c10 = 1;
                    z19 = true;
                } else {
                    iVar2 = iVarQ3;
                    iVar3 = iVarQ4;
                    iVar4 = iVarQ5;
                    i17 = 0;
                    i18 = 8;
                    c10 = 1;
                    z19 = true;
                }
                if (this.f13714u == 2) {
                    z20 = false;
                } else {
                    z20 = z19;
                }
                if (!z20) {
                }
                if (!z15) {
                    dVar2 = dVar;
                } else if (this.F == 1) {
                    dVar.k(iVar3, iVar2, iVar, iVarQ, this.G, 8);
                    dVar2 = dVar;
                } else {
                    dVar.k(iVar, iVarQ, iVar3, iVar2, this.G, 8);
                    dVar2 = dVar;
                }
                if (this.V.o()) {
                    dVar2.b(this, this.V.j().h(), (float) Math.toRadians(this.I + 90.0f), this.V.f());
                }
                this.f13704p = false;
                this.f13706q = false;
            }
            i13 = 8;
            int[] iArr2 = this.f13722y;
            iArr2[0] = i11;
            iArr2[1] = i12;
            this.f13688h = z15;
            if (z15) {
                int i37 = this.F;
                i14 = -1;
                if (i37 != 0) {
                }
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                bVar = this.Z[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i15 = 0;
                } else {
                    i15 = i27;
                }
                boolean z213 = !this.V.o();
                boolean[] zArr4 = this.Y;
                boolean z214 = zArr4[0];
                boolean z215 = zArr4[1];
                if (this.f13712t != 2) {
                    i16 = i11;
                    z18 = z12;
                } else {
                    i16 = i11;
                    z18 = z12;
                }
                if (z10) {
                    iVar2 = iVarQ3;
                    iVar3 = iVarQ4;
                    iVar4 = iVarQ5;
                    i17 = 0;
                    i18 = 8;
                    c10 = 1;
                    z19 = true;
                } else {
                    iVar2 = iVarQ3;
                    iVar3 = iVarQ4;
                    iVar4 = iVarQ5;
                    i17 = 0;
                    i18 = 8;
                    c10 = 1;
                    z19 = true;
                }
                if (this.f13714u == 2) {
                    z20 = false;
                } else {
                    z20 = z19;
                }
                if (!z20) {
                }
                if (!z15) {
                    dVar2 = dVar;
                } else if (this.F == 1) {
                    dVar.k(iVar3, iVar2, iVar, iVarQ, this.G, 8);
                    dVar2 = dVar;
                } else {
                    dVar.k(iVar, iVarQ, iVar3, iVar2, this.G, 8);
                    dVar2 = dVar;
                }
                if (this.V.o()) {
                    dVar2.b(this, this.V.j().h(), (float) Math.toRadians(this.I + 90.0f), this.V.f());
                }
                this.f13704p = false;
                this.f13706q = false;
            }
            i14 = -1;
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            bVar = this.Z[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i15 = 0;
            } else {
                i15 = i27;
            }
            boolean z216 = !this.V.o();
            boolean[] zArr5 = this.Y;
            boolean z217 = zArr5[0];
            boolean z218 = zArr5[1];
            if (this.f13712t != 2) {
                i16 = i11;
                z18 = z12;
            } else {
                i16 = i11;
                z18 = z12;
            }
            if (z10) {
                iVar2 = iVarQ3;
                iVar3 = iVarQ4;
                iVar4 = iVarQ5;
                i17 = 0;
                i18 = 8;
                c10 = 1;
                z19 = true;
            } else {
                iVar2 = iVarQ3;
                iVar3 = iVarQ4;
                iVar4 = iVarQ5;
                i17 = 0;
                i18 = 8;
                c10 = 1;
                z19 = true;
            }
            if (this.f13714u == 2) {
                z20 = false;
            } else {
                z20 = z19;
            }
            if (!z20) {
            }
            if (!z15) {
                dVar2 = dVar;
            } else if (this.F == 1) {
                dVar.k(iVar3, iVar2, iVar, iVarQ, this.G, 8);
                dVar2 = dVar;
            } else {
                dVar.k(iVar, iVarQ, iVar3, iVar2, this.G, 8);
                dVar2 = dVar;
            }
            if (this.V.o()) {
                dVar2.b(this, this.V.j().h(), (float) Math.toRadians(this.I + 90.0f), this.V.f());
            }
            this.f13704p = false;
            this.f13706q = false;
        }
        i10 = i25;
        iVar = iVarQ2;
        i11 = i28;
        i12 = i29;
        z15 = false;
        i13 = 8;
        int[] iArr3 = this.f13722y;
        iArr3[0] = i11;
        iArr3[1] = i12;
        this.f13688h = z15;
        if (z15) {
            int i38 = this.F;
            i14 = -1;
            if (i38 != 0) {
            }
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            bVar = this.Z[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i15 = 0;
            } else {
                i15 = i27;
            }
            boolean z219 = !this.V.o();
            boolean[] zArr6 = this.Y;
            boolean z2110 = zArr6[0];
            boolean z2111 = zArr6[1];
            if (this.f13712t != 2) {
                i16 = i11;
                z18 = z12;
            } else {
                i16 = i11;
                z18 = z12;
            }
            if (z10) {
                iVar2 = iVarQ3;
                iVar3 = iVarQ4;
                iVar4 = iVarQ5;
                i17 = 0;
                i18 = 8;
                c10 = 1;
                z19 = true;
            } else {
                iVar2 = iVarQ3;
                iVar3 = iVarQ4;
                iVar4 = iVarQ5;
                i17 = 0;
                i18 = 8;
                c10 = 1;
                z19 = true;
            }
            if (this.f13714u == 2) {
                z20 = false;
            } else {
                z20 = z19;
            }
            if (!z20) {
            }
            if (!z15) {
                dVar2 = dVar;
            } else if (this.F == 1) {
                dVar.k(iVar3, iVar2, iVar, iVarQ, this.G, 8);
                dVar2 = dVar;
            } else {
                dVar.k(iVar, iVarQ, iVar3, iVar2, this.G, 8);
                dVar2 = dVar;
            }
            if (this.V.o()) {
                dVar2.b(this, this.V.j().h(), (float) Math.toRadians(this.I + 90.0f), this.V.f());
            }
            this.f13704p = false;
            this.f13706q = false;
        }
        i14 = -1;
        if (z15) {
            z16 = false;
        } else {
            z16 = false;
        }
        bVar = this.Z[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            i15 = 0;
        } else {
            i15 = i27;
        }
        boolean z2112 = !this.V.o();
        boolean[] zArr7 = this.Y;
        boolean z2113 = zArr7[0];
        boolean z2114 = zArr7[1];
        if (this.f13712t != 2) {
            i16 = i11;
            z18 = z12;
        } else {
            i16 = i11;
            z18 = z12;
        }
        if (z10) {
            iVar2 = iVarQ3;
            iVar3 = iVarQ4;
            iVar4 = iVarQ5;
            i17 = 0;
            i18 = 8;
            c10 = 1;
            z19 = true;
        } else {
            iVar2 = iVarQ3;
            iVar3 = iVarQ4;
            iVar4 = iVarQ5;
            i17 = 0;
            i18 = 8;
            c10 = 1;
            z19 = true;
        }
        if (this.f13714u == 2) {
            z20 = false;
        } else {
            z20 = z19;
        }
        if (!z20) {
        }
        if (!z15) {
            dVar2 = dVar;
        } else if (this.F == 1) {
            dVar.k(iVar3, iVar2, iVar, iVarQ, this.G, 8);
            dVar2 = dVar;
        } else {
            dVar.k(iVar, iVarQ, iVar3, iVar2, this.G, 8);
            dVar2 = dVar;
        }
        if (this.V.o()) {
            dVar2.b(this, this.V.j().h(), (float) Math.toRadians(this.I + 90.0f), this.V.f());
        }
        this.f13704p = false;
        this.f13706q = false;
    }

    public boolean g0() {
        return this.f13708r;
    }

    public void g1(b bVar) {
        this.Z[1] = bVar;
    }

    public boolean h() {
        return this.f13711s0 != 8;
    }

    public boolean h0(int i10) {
        return this.Y[i10];
    }

    public void h1(int i10, int i11, int i12, float f10) {
        this.f13720x = i10;
        this.C = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.D = i12;
        this.E = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f13720x = 2;
    }

    public boolean i0() {
        d dVar = this.O;
        d dVar2 = dVar.f13659f;
        if (dVar2 != null && dVar2.f13659f == dVar) {
            return true;
        }
        d dVar3 = this.Q;
        d dVar4 = dVar3.f13659f;
        return dVar4 != null && dVar4.f13659f == dVar3;
    }

    public void i1(float f10) {
        this.D0[1] = f10;
    }

    public void j(d.b bVar, e eVar, d.b bVar2, int i10) {
        d.b bVar3;
        d.b bVar4;
        boolean z10;
        d.b bVar5 = d.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 != bVar5) {
                d.b bVar6 = d.b.LEFT;
                if (bVar2 == bVar6 || bVar2 == d.b.RIGHT) {
                    j(bVar6, eVar, bVar2, 0);
                    j(d.b.RIGHT, eVar, bVar2, 0);
                    o(bVar5).a(eVar.o(bVar2), 0);
                    return;
                }
                d.b bVar7 = d.b.TOP;
                if (bVar2 == bVar7 || bVar2 == d.b.BOTTOM) {
                    j(bVar7, eVar, bVar2, 0);
                    j(d.b.BOTTOM, eVar, bVar2, 0);
                    o(bVar5).a(eVar.o(bVar2), 0);
                    return;
                }
                return;
            }
            d.b bVar8 = d.b.LEFT;
            d dVarO = o(bVar8);
            d.b bVar9 = d.b.RIGHT;
            d dVarO2 = o(bVar9);
            d.b bVar10 = d.b.TOP;
            d dVarO3 = o(bVar10);
            d.b bVar11 = d.b.BOTTOM;
            d dVarO4 = o(bVar11);
            boolean z11 = true;
            if ((dVarO == null || !dVarO.o()) && (dVarO2 == null || !dVarO2.o())) {
                j(bVar8, eVar, bVar8, 0);
                j(bVar9, eVar, bVar9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((dVarO3 == null || !dVarO3.o()) && (dVarO4 == null || !dVarO4.o())) {
                j(bVar10, eVar, bVar10, 0);
                j(bVar11, eVar, bVar11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                o(bVar5).a(eVar.o(bVar5), 0);
                return;
            }
            if (z10) {
                d.b bVar12 = d.b.CENTER_X;
                o(bVar12).a(eVar.o(bVar12), 0);
                return;
            } else {
                if (z11) {
                    d.b bVar13 = d.b.CENTER_Y;
                    o(bVar13).a(eVar.o(bVar13), 0);
                    return;
                }
                return;
            }
        }
        d.b bVar14 = d.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = d.b.LEFT) || bVar2 == d.b.RIGHT)) {
            d dVarO5 = o(bVar4);
            d dVarO6 = eVar.o(bVar2);
            d dVarO7 = o(d.b.RIGHT);
            dVarO5.a(dVarO6, 0);
            dVarO7.a(dVarO6, 0);
            o(bVar14).a(dVarO6, 0);
            return;
        }
        d.b bVar15 = d.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = d.b.TOP) || bVar2 == d.b.BOTTOM)) {
            d dVarO8 = eVar.o(bVar2);
            o(bVar3).a(dVarO8, 0);
            o(d.b.BOTTOM).a(dVarO8, 0);
            o(bVar15).a(dVarO8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            d.b bVar16 = d.b.LEFT;
            o(bVar16).a(eVar.o(bVar16), 0);
            d.b bVar17 = d.b.RIGHT;
            o(bVar17).a(eVar.o(bVar17), 0);
            o(bVar14).a(eVar.o(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            d.b bVar18 = d.b.TOP;
            o(bVar18).a(eVar.o(bVar18), 0);
            d.b bVar19 = d.b.BOTTOM;
            o(bVar19).a(eVar.o(bVar19), 0);
            o(bVar15).a(eVar.o(bVar2), 0);
            return;
        }
        d dVarO9 = o(bVar);
        d dVarO10 = eVar.o(bVar2);
        if (dVarO9.p(dVarO10)) {
            d.b bVar20 = d.b.BASELINE;
            if (bVar == bVar20) {
                d dVarO11 = o(d.b.TOP);
                d dVarO12 = o(d.b.BOTTOM);
                if (dVarO11 != null) {
                    dVarO11.q();
                }
                if (dVarO12 != null) {
                    dVarO12.q();
                }
            } else if (bVar == d.b.TOP || bVar == d.b.BOTTOM) {
                d dVarO13 = o(bVar20);
                if (dVarO13 != null) {
                    dVarO13.q();
                }
                d dVarO14 = o(bVar5);
                if (dVarO14.j() != dVarO10) {
                    dVarO14.q();
                }
                d dVarG = o(bVar).g();
                d dVarO15 = o(bVar15);
                if (dVarO15.o()) {
                    dVarG.q();
                    dVarO15.q();
                }
            } else if (bVar == d.b.LEFT || bVar == d.b.RIGHT) {
                d dVarO16 = o(bVar5);
                if (dVarO16.j() != dVarO10) {
                    dVarO16.q();
                }
                d dVarG2 = o(bVar).g();
                d dVarO17 = o(bVar14);
                if (dVarO17.o()) {
                    dVarG2.q();
                    dVarO17.q();
                }
            }
            dVarO9.a(dVarO10, i10);
        }
    }

    public boolean j0() {
        return this.K;
    }

    public void j1(int i10) {
        this.f13711s0 = i10;
    }

    public void k(d dVar, d dVar2, int i10) {
        if (dVar.h() == this) {
            j(dVar.k(), dVar2.h(), dVar2.k(), i10);
        }
    }

    public boolean k0() {
        d dVar = this.P;
        d dVar2 = dVar.f13659f;
        if (dVar2 != null && dVar2.f13659f == dVar) {
            return true;
        }
        d dVar3 = this.R;
        d dVar4 = dVar3.f13659f;
        return dVar4 != null && dVar4.f13659f == dVar3;
    }

    public void k1(int i10) {
        this.f13677b0 = i10;
        int i11 = this.f13699m0;
        if (i10 < i11) {
            this.f13677b0 = i11;
        }
    }

    public void l(e eVar, float f10, int i10) {
        d.b bVar = d.b.CENTER;
        e0(bVar, eVar, bVar, i10, 0);
        this.I = f10;
    }

    public boolean l0() {
        return this.L;
    }

    public void l1(int i10) {
        if (i10 < 0 || i10 > 3) {
            return;
        }
        this.f13716v = i10;
    }

    public void m(i3.d dVar) {
        dVar.q(this.O);
        dVar.q(this.P);
        dVar.q(this.Q);
        dVar.q(this.R);
        if (this.f13697l0 > 0) {
            dVar.q(this.S);
        }
    }

    public boolean m0() {
        return this.f13690i && this.f13711s0 != 8;
    }

    public void m1(int i10) {
        this.f13685f0 = i10;
    }

    public void n() {
        if (this.f13682e == null) {
            this.f13682e = new m3.l(this);
        }
        if (this.f13684f == null) {
            this.f13684f = new n(this);
        }
    }

    public boolean n0() {
        if (this.f13704p) {
            return true;
        }
        return this.O.n() && this.Q.n();
    }

    public void n1(int i10) {
        this.f13687g0 = i10;
    }

    public d o(d.b bVar) {
        switch (a.f13726a[bVar.ordinal()]) {
            case 1:
                return this.O;
            case 2:
                return this.P;
            case 3:
                return this.Q;
            case 4:
                return this.R;
            case 5:
                return this.S;
            case 6:
                return this.V;
            case 7:
                return this.T;
            case 8:
                return this.U;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public boolean o0() {
        if (this.f13706q) {
            return true;
        }
        return this.P.n() && this.R.n();
    }

    public void o1(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.F == -1) {
            if (z12 && !z13) {
                this.F = 0;
            } else if (!z12 && z13) {
                this.F = 1;
                if (this.f13683e0 == -1) {
                    this.G = 1.0f / this.G;
                }
            }
        }
        if (this.F == 0 && (!this.P.o() || !this.R.o())) {
            this.F = 1;
        } else if (this.F == 1 && (!this.O.o() || !this.Q.o())) {
            this.F = 0;
        }
        if (this.F == -1 && (!this.P.o() || !this.R.o() || !this.O.o() || !this.Q.o())) {
            if (this.P.o() && this.R.o()) {
                this.F = 0;
            } else if (this.O.o() && this.Q.o()) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
        if (this.F == -1) {
            int i10 = this.f13724z;
            if (i10 > 0 && this.C == 0) {
                this.F = 0;
            } else {
                if (i10 != 0 || this.C <= 0) {
                    return;
                }
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
    }

    public int p() {
        return this.f13697l0;
    }

    public boolean p0() {
        return this.f13710s;
    }

    public void p1(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean zK = z10 & this.f13682e.k();
        boolean zK2 = z11 & this.f13684f.k();
        m3.l lVar = this.f13682e;
        int i12 = lVar.f14355h.f14301g;
        n nVar = this.f13684f;
        int i13 = nVar.f14355h.f14301g;
        int i14 = lVar.f14356i.f14301g;
        int i15 = nVar.f14356i.f14301g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (zK) {
            this.f13685f0 = i12;
        }
        if (zK2) {
            this.f13687g0 = i13;
        }
        if (this.f13711s0 == 8) {
            this.f13677b0 = 0;
            this.f13679c0 = 0;
            return;
        }
        if (zK) {
            if (this.Z[0] == b.FIXED && i17 < (i11 = this.f13677b0)) {
                i17 = i11;
            }
            this.f13677b0 = i17;
            int i19 = this.f13699m0;
            if (i17 < i19) {
                this.f13677b0 = i19;
            }
        }
        if (zK2) {
            if (this.Z[1] == b.FIXED && i18 < (i10 = this.f13679c0)) {
                i18 = i10;
            }
            this.f13679c0 = i18;
            int i20 = this.f13701n0;
            if (i18 < i20) {
                this.f13679c0 = i20;
            }
        }
    }

    public float q(int i10) {
        if (i10 == 0) {
            return this.f13703o0;
        }
        if (i10 == 1) {
            return this.f13705p0;
        }
        return -1.0f;
    }

    public void q0() {
        this.f13708r = true;
    }

    public void q1(i3.d dVar, boolean z10) {
        n nVar;
        m3.l lVar;
        int iX = dVar.x(this.O);
        int iX2 = dVar.x(this.P);
        int iX3 = dVar.x(this.Q);
        int iX4 = dVar.x(this.R);
        if (z10 && (lVar = this.f13682e) != null) {
            m3.f fVar = lVar.f14355h;
            if (fVar.f14304j) {
                m3.f fVar2 = lVar.f14356i;
                if (fVar2.f14304j) {
                    iX = fVar.f14301g;
                    iX3 = fVar2.f14301g;
                }
            }
        }
        if (z10 && (nVar = this.f13684f) != null) {
            m3.f fVar3 = nVar.f14355h;
            if (fVar3.f14304j) {
                m3.f fVar4 = nVar.f14356i;
                if (fVar4.f14304j) {
                    iX2 = fVar3.f14301g;
                    iX4 = fVar4.f14301g;
                }
            }
        }
        int i10 = iX4 - iX2;
        if (iX3 - iX < 0 || i10 < 0 || iX == Integer.MIN_VALUE || iX == Integer.MAX_VALUE || iX2 == Integer.MIN_VALUE || iX2 == Integer.MAX_VALUE || iX3 == Integer.MIN_VALUE || iX3 == Integer.MAX_VALUE || iX4 == Integer.MIN_VALUE || iX4 == Integer.MAX_VALUE) {
            iX = 0;
            iX4 = 0;
            iX2 = 0;
            iX3 = 0;
        }
        J0(iX, iX2, iX3, iX4);
    }

    public int r() {
        return Y() + this.f13679c0;
    }

    public void r0() {
        this.f13710s = true;
    }

    public Object s() {
        return this.f13707q0;
    }

    public boolean s0() {
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public String t() {
        return this.f13715u0;
    }

    public void t0() {
        this.O.q();
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.f13675a0 = null;
        this.I = 0.0f;
        this.f13677b0 = 0;
        this.f13679c0 = 0;
        this.f13681d0 = 0.0f;
        this.f13683e0 = -1;
        this.f13685f0 = 0;
        this.f13687g0 = 0;
        this.f13693j0 = 0;
        this.f13695k0 = 0;
        this.f13697l0 = 0;
        this.f13699m0 = 0;
        this.f13701n0 = 0;
        float f10 = K0;
        this.f13703o0 = f10;
        this.f13705p0 = f10;
        b[] bVarArr = this.Z;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f13707q0 = null;
        this.f13709r0 = 0;
        this.f13711s0 = 0;
        this.f13717v0 = null;
        this.f13719w0 = false;
        this.f13721x0 = false;
        this.f13725z0 = 0;
        this.A0 = 0;
        this.B0 = false;
        this.C0 = false;
        float[] fArr = this.D0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f13712t = -1;
        this.f13714u = -1;
        int[] iArr = this.H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f13718w = 0;
        this.f13720x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = IntCompanionObject.MAX_VALUE;
        this.D = IntCompanionObject.MAX_VALUE;
        this.f13724z = 0;
        this.C = 0;
        this.f13688h = false;
        this.F = -1;
        this.G = 1.0f;
        this.f13723y0 = false;
        boolean[] zArr = this.f13686g;
        zArr[0] = true;
        zArr[1] = true;
        this.L = false;
        boolean[] zArr2 = this.Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f13690i = true;
        int[] iArr2 = this.f13722y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f13696l = -1;
        this.f13698m = -1;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f13717v0 != null) {
            str = "type: " + this.f13717v0 + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f13715u0 != null) {
            str2 = "id: " + this.f13715u0 + " ";
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f13685f0);
        sb2.append(", ");
        sb2.append(this.f13687g0);
        sb2.append(") - (");
        sb2.append(this.f13677b0);
        sb2.append(" x ");
        sb2.append(this.f13679c0);
        sb2.append(")");
        return sb2.toString();
    }

    public b u(int i10) {
        if (i10 == 0) {
            return A();
        }
        if (i10 == 1) {
            return T();
        }
        return null;
    }

    public void u0() {
        e eVarK = K();
        if (eVarK != null && (eVarK instanceof f) && ((f) K()).L1()) {
            return;
        }
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((d) this.X.get(i10)).q();
        }
    }

    public float v() {
        return this.f13681d0;
    }

    public void v0() {
        this.f13704p = false;
        this.f13706q = false;
        this.f13708r = false;
        this.f13710s = false;
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((d) this.X.get(i10)).r();
        }
    }

    public int w() {
        return this.f13683e0;
    }

    public void w0(i3.c cVar) {
        this.O.s(cVar);
        this.P.s(cVar);
        this.Q.s(cVar);
        this.R.s(cVar);
        this.S.s(cVar);
        this.V.s(cVar);
        this.T.s(cVar);
        this.U.s(cVar);
    }

    public int x() {
        if (this.f13711s0 == 8) {
            return 0;
        }
        return this.f13679c0;
    }

    public float y() {
        return this.f13703o0;
    }

    public int z() {
        return this.f13725z0;
    }
}
