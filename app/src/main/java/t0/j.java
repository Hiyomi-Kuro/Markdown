package t0;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f18611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final x0.g3 f18615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final x0.g3 f18616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final s.z f18617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f18618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f18619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f18620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f18621k;

    static {
        float f10 = 16;
        float f11 = 12;
        float fM = f3.i.m(f3.i.m(f10) - f3.i.m(f11));
        f18611a = fM;
        float fM2 = f3.i.m(f3.i.m(f10) - f3.i.m(f11));
        f18612b = fM2;
        f18613c = f3.i.m(f3.i.m(f10) - fM);
        f18614d = f3.i.m(f3.i.m(f11) - fM2);
        f18615e = x0.j0.h(null, new l9.a() { // from class: t0.b
            @Override // l9.a
            public final Object b() {
                return j.j();
            }
        }, 1, null);
        f18616f = x0.j0.h(null, new l9.a() { // from class: t0.c
            @Override // l9.a
            public final Object b() {
                return j.k();
            }
        }, 1, null);
        f18617g = new s.z(0.8f, 0.0f, 0.8f, 0.15f);
        f18618h = f3.i.m(24);
        f18619i = f3.i.m(28);
        float fM3 = f3.i.m(4);
        f18620j = fM3;
        f18621k = f3.i.m(f3.i.m(f10) - fM3);
    }

    public static final float x() {
        return f18621k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o2 j() {
        return y.f19067a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s3 k() {
        return __NativeAlias_z_f503cc.f19077a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0115  */
    /* JADX WARN: Code duplicated, block: B:104:0x011a  */
    /* JADX WARN: Code duplicated, block: B:106:0x011e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0126  */
    /* JADX WARN: Code duplicated, block: B:109:0x0129  */
    /* JADX WARN: Code duplicated, block: B:113:0x0131  */
    /* JADX WARN: Code duplicated, block: B:114:0x0138  */
    /* JADX WARN: Code duplicated, block: B:116:0x013c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0144  */
    /* JADX WARN: Code duplicated, block: B:119:0x0147  */
    /* JADX WARN: Code duplicated, block: B:121:0x014c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0154  */
    /* JADX WARN: Code duplicated, block: B:126:0x0159  */
    /* JADX WARN: Code duplicated, block: B:128:0x015d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0165  */
    /* JADX WARN: Code duplicated, block: B:131:0x0168  */
    /* JADX WARN: Code duplicated, block: B:133:0x016d  */
    /* JADX WARN: Code duplicated, block: B:136:0x017d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0186  */
    /* JADX WARN: Code duplicated, block: B:143:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x0191  */
    /* JADX WARN: Code duplicated, block: B:145:0x0196  */
    /* JADX WARN: Code duplicated, block: B:148:0x019e  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:152:0x01da  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x010b  */
private static final void l(k1.n nVar, final l9.p pVar, final t2.__NativeAlias_x2_2a5bd0 x2Var, final l9.p pVar2, final t2.__NativeAlias_x2_2a5bd0 x2Var2, final k1.e.b bVar, final l9.p pVar3, final l9.q qVar, final float f10, final z.i1 i1Var, final m3 m3Var, final q3 q3Var, x0.o oVar, final int i10, final int i11, final int i12) {
        new LState(nVar, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, oVar, i10, i11, i12).run();
    }

    private static final class LState {
        private k1.n nVar;
        private l9.p pVar;
        private t2.__NativeAlias_x2_2a5bd0 x2Var;
        private l9.p pVar2;
        private t2.__NativeAlias_x2_2a5bd0 x2Var2;
        private k1.e.b bVar;
        private l9.p pVar3;
        private l9.q qVar;
        private float f10;
        private z.i1 i1Var;
        private m3 m3Var;
        private q3 q3Var;
        private x0.o oVar;
        private int i10;
        private int i11;
        private int i12;
        private k1.n nVar2;
        private int i13;
        private l9.p pVar4;
        private t2.__NativeAlias_x2_2a5bd0 x2Var3;
        private int i14;
        private l9.p pVar5;
        private int i15;
        private t2.__NativeAlias_x2_2a5bd0 x2Var4;
        private int i16;
        private k1.e.b bVar2;
        private int i17;
        private int i18;
        private int i19;
        private float f11;
        private int i20;
        private z.i1 i1Var2;
        private int i21;
        private int i22;
        private int i23;
        private int i24;
        private int i25;
        private boolean z10;
        private k1.n nVar3;
        private g4 g4VarW;
        private x0.o oVarP;

        private LState(k1.n nVar, l9.p pVar, t2.__NativeAlias_x2_2a5bd0 x2Var, l9.p pVar2, t2.__NativeAlias_x2_2a5bd0 x2Var2, k1.e.b bVar, l9.p pVar3, l9.q qVar, float f10, z.i1 i1Var, m3 m3Var, q3 q3Var, x0.o oVar, int i10, int i11, int i12) {
            this.nVar = nVar;
            this.pVar = pVar;
            this.x2Var = x2Var;
            this.pVar2 = pVar2;
            this.x2Var2 = x2Var2;
            this.bVar = bVar;
            this.pVar3 = pVar3;
            this.qVar = qVar;
            this.f10 = f10;
            this.i1Var = i1Var;
            this.m3Var = m3Var;
            this.q3Var = q3Var;
            this.oVar = oVar;
            this.i10 = i10;
            this.i11 = i11;
            this.i12 = i12;
        }

        private void run() {
            pVar4 = pVar;
            x2Var3 = x2Var;
            pVar5 = pVar2;
            x2Var4 = x2Var2;
            bVar2 = bVar;
        oVarP = oVar.p(-2033800111);
        int i26 = i12 & 1;
        if (i26 != 0) {
            i13 = i10 | 6;
            nVar2 = nVar;
        } else if ((i10 & 6) == 0) {
            nVar2 = nVar;
            i13 = (oVarP.U(nVar2) ? 4 : 2) | i10;
        } else {
            nVar2 = nVar;
            i13 = i10;
        }
        if ((i12 & 2) == 0) { part0(i26); }
        i13 |= 48;
        pVar4 = pVar;
        if ((i12 & 4) != 0) { part1(i26); }
        i13 |= 384;
        x2Var3 = x2Var;
        if ((i12 & 8) != 0) { part2(i26); }
        i13 |= 3072;
        pVar5 = pVar2;
        if ((i12 & 16) != 0) { part3(i26); }
        i13 |= 24576;
        x2Var4 = x2Var2;
        if ((i12 & 32) != 0) {
            if ((i10 & 196608) == 0) {
                bVar2 = bVar;
                if (oVarP.U(bVar2)) {
                    i17 = 131072;
                } else {
                    i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i13 |= i17;
            }
            if ((i12 & 64) != 0) {
                i13 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (oVarP.l(pVar3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
            if ((i12 & Uuid.SIZE_BITS) != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.l(qVar)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i13 |= i19;
                }
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111111111114 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111111115 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111111116 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111111111111111117 = nVar3;
                    g4VarW.a(new d(nVar1111111111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 12582912;
            if ((i12 & Spliterator.NONNULL) != 0) {
                if ((i10 & 100663296) == 0) {
                    f11 = f10;
                    if (oVarP.h(f11)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111111118 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111111111111111119 = nVar3;
                    g4VarW.a(new d(nVar1111111111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 100663296;
            f11 = f10;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    i1Var2 = i1Var;
                    if (oVarP.U(i1Var2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111111110 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 805306368;
            i1Var2 = i1Var;
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar11111111111111111111111111 = nVar3;
                g4VarW.a(new d(nVar11111111111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }
        i13 |= 196608;
        bVar2 = bVar;
        if ((i12 & 64) != 0) {
            i13 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (oVarP.l(pVar3)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i13 |= i18;
        }
        if ((i12 & Uuid.SIZE_BITS) != 0) {
            if ((i10 & 12582912) == 0) {
                if (oVarP.l(qVar)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i13 |= i19;
            }
            if ((i12 & Spliterator.NONNULL) != 0) {
                if ((i10 & 100663296) == 0) {
                    f11 = f10;
                    if (oVarP.h(f11)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111111111111112 = nVar3;
                        g4VarW.a(new d(nVar11111111111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111111113 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 100663296;
            f11 = f10;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    i1Var2 = i1Var;
                    if (oVarP.U(i1Var2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111111114 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 805306368;
            i1Var2 = i1Var;
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar11111111111111111111111115 = nVar3;
                g4VarW.a(new d(nVar11111111111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }
        i13 |= 12582912;
        if ((i12 & Spliterator.NONNULL) != 0) {
            if ((i10 & 100663296) == 0) {
                f11 = f10;
                if (oVarP.h(f11)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i13 |= i20;
            }
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    i1Var2 = i1Var;
                    if (oVarP.U(i1Var2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111111116 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 805306368;
            i1Var2 = i1Var;
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar11111111111111111111111117 = nVar3;
                g4VarW.a(new d(nVar11111111111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }
        i13 |= 100663296;
        f11 = f10;
        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            if ((i10 & 805306368) == 0) {
                i1Var2 = i1Var;
                if (oVarP.U(i1Var2)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i13 |= i21;
            }
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar11111111111111111111111118 = nVar3;
                g4VarW.a(new d(nVar11111111111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }
        i13 |= 805306368;
        i1Var2 = i1Var;
        if ((i12 & Spliterator.IMMUTABLE) != 0) {
            i22 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            if (oVarP.U(m3Var)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i11 | i23;
        } else {
            i22 = i11;
        }
        if ((i12 & 2048) != 0) {
            i22 |= 48;
        } else if ((i11 & 48) != 0) {
            if (oVarP.U(q3Var)) {
                i24 = 32;
            } else {
                i24 = 16;
            }
            i22 |= i24;
        }
        i25 = i22;
        if ((i13 & 306783379) == 306783378) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (oVarP.C(z10, i13 & 1)) {
            if (i26 != 0) {
                nVar3 = k1.n.f13140a;
            } else {
                nVar3 = nVar2;
            }
            if (x0.y.L()) {
                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
            }
            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
            nVar3 = nVar2;
        }
        g4VarW = oVarP.w();
        if (g4VarW != null) {
            final k1.n nVar11111111111111111111111119 = nVar3;
            g4VarW.a(new d(nVar11111111111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
        }
            }

        private void part0(int i26) {
            if ((i10 & 48) == 0) {
                pVar4 = pVar;
                i13 |= oVarP.l(pVar4) ? 32 : 16;
            }
            if ((i12 & 4) != 0) { part4(i26); }
            i13 |= 384;
            x2Var3 = x2Var;
            if ((i12 & 8) != 0) { part5(i26); }
            i13 |= 3072;
            pVar5 = pVar2;
            if ((i12 & 16) != 0) { part6(i26); }
            i13 |= 24576;
            x2Var4 = x2Var2;
            if ((i12 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    bVar2 = bVar;
                    if (oVarP.U(bVar2)) {
                        i17 = 131072;
                    } else {
                        i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i13 |= i17;
                }
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111116 = nVar3;
                                g4VarW.a(new d(nVar111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111117 = nVar3;
                            g4VarW.a(new d(nVar111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111118 = nVar3;
                            g4VarW.a(new d(nVar111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111119 = nVar3;
                        g4VarW.a(new d(nVar111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111110 = nVar3;
                            g4VarW.a(new d(nVar1111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111 = nVar3;
                        g4VarW.a(new d(nVar1111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111112 = nVar3;
                        g4VarW.a(new d(nVar1111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111113 = nVar3;
                    g4VarW.a(new d(nVar1111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 196608;
            bVar2 = bVar;
            if ((i12 & 64) != 0) {
                i13 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (oVarP.l(pVar3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
            if ((i12 & Uuid.SIZE_BITS) != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.l(qVar)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i13 |= i19;
                }
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111114 = nVar3;
                            g4VarW.a(new d(nVar1111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111115 = nVar3;
                        g4VarW.a(new d(nVar1111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111116 = nVar3;
                        g4VarW.a(new d(nVar1111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111117 = nVar3;
                    g4VarW.a(new d(nVar1111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 12582912;
            if ((i12 & Spliterator.NONNULL) != 0) {
                if ((i10 & 100663296) == 0) {
                    f11 = f10;
                    if (oVarP.h(f11)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111118 = nVar3;
                        g4VarW.a(new d(nVar1111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111119 = nVar3;
                    g4VarW.a(new d(nVar1111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 100663296;
            f11 = f10;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    i1Var2 = i1Var;
                    if (oVarP.U(i1Var2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111110 = nVar3;
                    g4VarW.a(new d(nVar11111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 805306368;
            i1Var2 = i1Var;
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar11111111111111 = nVar3;
                g4VarW.a(new d(nVar11111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }

        private void part1(int i26) {
            if ((i10 & 384) == 0) {
                x2Var3 = x2Var;
                if (oVarP.U(x2Var3)) {
                    i14 = Spliterator.NONNULL;
                } else {
                    i14 = Uuid.SIZE_BITS;
                }
                i13 |= i14;
            }
            if ((i12 & 8) != 0) { part15(i26); }
            i13 |= 3072;
            pVar5 = pVar2;
            if ((i12 & 16) != 0) { part16(i26); }
            i13 |= 24576;
            x2Var4 = x2Var2;
            if ((i12 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    bVar2 = bVar;
                    if (oVarP.U(bVar2)) {
                        i17 = 131072;
                    } else {
                        i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i13 |= i17;
                }
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1111111111111111110 = nVar3;
                                g4VarW.a(new d(nVar1111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111111 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111112 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111113 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111114 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111115 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111116 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111111111117 = nVar3;
                    g4VarW.a(new d(nVar1111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 196608;
            bVar2 = bVar;
            if ((i12 & 64) != 0) {
                i13 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (oVarP.l(pVar3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
            if ((i12 & Uuid.SIZE_BITS) != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.l(qVar)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i13 |= i19;
                }
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111118 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111119 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111111110 = nVar3;
                        g4VarW.a(new d(nVar11111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 12582912;
            if ((i12 & Spliterator.NONNULL) != 0) {
                if ((i10 & 100663296) == 0) {
                    f11 = f10;
                    if (oVarP.h(f11)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111111112 = nVar3;
                        g4VarW.a(new d(nVar11111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111113 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 100663296;
            f11 = f10;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    i1Var2 = i1Var;
                    if (oVarP.U(i1Var2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111114 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 805306368;
            i1Var2 = i1Var;
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar11111111111111111115 = nVar3;
                g4VarW.a(new d(nVar11111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }

        private void part2(int i26) {
            if ((i10 & 3072) == 0) {
                pVar5 = pVar2;
                if (oVarP.l(pVar5)) {
                    i15 = 2048;
                } else {
                    i15 = Spliterator.IMMUTABLE;
                }
                i13 |= i15;
            }
            if ((i12 & 16) != 0) { part19(i26); }
            i13 |= 24576;
            x2Var4 = x2Var2;
            if ((i12 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    bVar2 = bVar;
                    if (oVarP.U(bVar2)) {
                        i17 = 131072;
                    } else {
                        i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i13 |= i17;
                }
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1111111111111111111112 = nVar3;
                                g4VarW.a(new d(nVar1111111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111111113 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111111114 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111115 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111111116 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111117 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111118 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111111111111119 = nVar3;
                    g4VarW.a(new d(nVar1111111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 196608;
            bVar2 = bVar;
            if ((i12 & 64) != 0) {
                i13 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (oVarP.l(pVar3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
            if ((i12 & Uuid.SIZE_BITS) != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.l(qVar)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i13 |= i19;
                }
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111111111111111110 = nVar3;
                            g4VarW.a(new d(nVar11111111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111111111111 = nVar3;
                        g4VarW.a(new d(nVar11111111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111111111112 = nVar3;
                        g4VarW.a(new d(nVar11111111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111113 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 12582912;
            if ((i12 & Spliterator.NONNULL) != 0) {
                if ((i10 & 100663296) == 0) {
                    f11 = f10;
                    if (oVarP.h(f11)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111111111114 = nVar3;
                        g4VarW.a(new d(nVar11111111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111115 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 100663296;
            f11 = f10;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    i1Var2 = i1Var;
                    if (oVarP.U(i1Var2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111111111116 = nVar3;
                    g4VarW.a(new d(nVar11111111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 805306368;
            i1Var2 = i1Var;
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar11111111111111111111117 = nVar3;
                g4VarW.a(new d(nVar11111111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }

        private void part3(int i26) {
            if ((i10 & 24576) == 0) {
                x2Var4 = x2Var2;
                if (oVarP.U(x2Var4)) {
                    i16 = Spliterator.SUBSIZED;
                } else {
                    i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                }
                i13 |= i16;
            }
            if ((i12 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    bVar2 = bVar;
                    if (oVarP.U(bVar2)) {
                        i17 = 131072;
                    } else {
                        i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i13 |= i17;
                }
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111111111111118 = nVar3;
                                g4VarW.a(new d(nVar11111111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111111111111111119 = nVar3;
                            g4VarW.a(new d(nVar11111111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111111110 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111111111 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111111112 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111111113 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111111114 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar111111111111111111111115 = nVar3;
                    g4VarW.a(new d(nVar111111111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 196608;
            bVar2 = bVar;
            if ((i12 & 64) != 0) {
                i13 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (oVarP.l(pVar3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
            if ((i12 & Uuid.SIZE_BITS) != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.l(qVar)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i13 |= i19;
                }
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111111116 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111111117 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111111118 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar111111111111111111111119 = nVar3;
                    g4VarW.a(new d(nVar111111111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 12582912;
            if ((i12 & Spliterator.NONNULL) != 0) {
                if ((i10 & 100663296) == 0) {
                    f11 = f10;
                    if (oVarP.h(f11)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111111110 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111111111111111111 = nVar3;
                    g4VarW.a(new d(nVar1111111111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 100663296;
            f11 = f10;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    i1Var2 = i1Var;
                    if (oVarP.U(i1Var2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111111111111111112 = nVar3;
                    g4VarW.a(new d(nVar1111111111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
            i13 |= 805306368;
            i1Var2 = i1Var;
            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                i22 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (oVarP.U(m3Var)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i11 | i23;
            } else {
                i22 = i11;
            }
            if ((i12 & 2048) != 0) {
                i22 |= 48;
            } else if ((i11 & 48) != 0) {
                if (oVarP.U(q3Var)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i22 |= i24;
            }
            i25 = i22;
            if ((i13 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (oVarP.C(z10, i13 & 1)) {
                if (i26 != 0) {
                    nVar3 = k1.n.f13140a;
                } else {
                    nVar3 = nVar2;
                }
                if (x0.y.L()) {
                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                }
                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            } else {
                oVarP.z();
                nVar3 = nVar2;
            }
            g4VarW = oVarP.w();
            if (g4VarW != null) {
                final k1.n nVar1111111111111111111111113 = nVar3;
                g4VarW.a(new d(nVar1111111111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
            }
        }

        private void part4(int i26) {
                if ((i10 & 384) == 0) {
                    x2Var3 = x2Var;
                    if (oVarP.U(x2Var3)) {
                        i14 = Spliterator.NONNULL;
                    } else {
                        i14 = Uuid.SIZE_BITS;
                    }
                    i13 |= i14;
                }
                if ((i12 & 8) != 0) { part7(i26); }
                i13 |= 3072;
                pVar5 = pVar2;
                if ((i12 & 16) != 0) { part8(i26); }
                i13 |= 24576;
                x2Var4 = x2Var2;
                if ((i12 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        bVar2 = bVar;
                        if (oVarP.U(bVar2)) {
                            i17 = 131072;
                        } else {
                            i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i13 |= i17;
                    }
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar111112 = nVar3;
                                    g4VarW.a(new d(nVar111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111113 = nVar3;
                                g4VarW.a(new d(nVar111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111114 = nVar3;
                                g4VarW.a(new d(nVar111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111115 = nVar3;
                            g4VarW.a(new d(nVar111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111116 = nVar3;
                                g4VarW.a(new d(nVar111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111117 = nVar3;
                            g4VarW.a(new d(nVar111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111118 = nVar3;
                            g4VarW.a(new d(nVar111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111119 = nVar3;
                        g4VarW.a(new d(nVar111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 196608;
                bVar2 = bVar;
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1111110 = nVar3;
                                g4VarW.a(new d(nVar1111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111 = nVar3;
                            g4VarW.a(new d(nVar1111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111112 = nVar3;
                            g4VarW.a(new d(nVar1111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111113 = nVar3;
                        g4VarW.a(new d(nVar1111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111114 = nVar3;
                            g4VarW.a(new d(nVar1111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111115 = nVar3;
                        g4VarW.a(new d(nVar1111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111116 = nVar3;
                        g4VarW.a(new d(nVar1111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111117 = nVar3;
                    g4VarW.a(new d(nVar1111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }

        private void part5(int i26) {
                if ((i10 & 3072) == 0) {
                    pVar5 = pVar2;
                    if (oVarP.l(pVar5)) {
                        i15 = 2048;
                    } else {
                        i15 = Spliterator.IMMUTABLE;
                    }
                    i13 |= i15;
                }
                if ((i12 & 16) != 0) { part13(i26); }
                i13 |= 24576;
                x2Var4 = x2Var2;
                if ((i12 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        bVar2 = bVar;
                        if (oVarP.U(bVar2)) {
                            i17 = 131072;
                        } else {
                            i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i13 |= i17;
                    }
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar111111114 = nVar3;
                                    g4VarW.a(new d(nVar111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111115 = nVar3;
                                g4VarW.a(new d(nVar111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111116 = nVar3;
                                g4VarW.a(new d(nVar111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111117 = nVar3;
                            g4VarW.a(new d(nVar111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111118 = nVar3;
                                g4VarW.a(new d(nVar111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111119 = nVar3;
                            g4VarW.a(new d(nVar111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111110 = nVar3;
                            g4VarW.a(new d(nVar1111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111 = nVar3;
                        g4VarW.a(new d(nVar1111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 196608;
                bVar2 = bVar;
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1111111112 = nVar3;
                                g4VarW.a(new d(nVar1111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111113 = nVar3;
                            g4VarW.a(new d(nVar1111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111114 = nVar3;
                            g4VarW.a(new d(nVar1111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111115 = nVar3;
                        g4VarW.a(new d(nVar1111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111116 = nVar3;
                            g4VarW.a(new d(nVar1111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111117 = nVar3;
                        g4VarW.a(new d(nVar1111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111118 = nVar3;
                        g4VarW.a(new d(nVar1111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111119 = nVar3;
                    g4VarW.a(new d(nVar1111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }

        private void part6(int i26) {
                if ((i10 & 24576) == 0) {
                    x2Var4 = x2Var2;
                    if (oVarP.U(x2Var4)) {
                        i16 = Spliterator.SUBSIZED;
                    } else {
                        i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i13 |= i16;
                }
                if ((i12 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        bVar2 = bVar;
                        if (oVarP.U(bVar2)) {
                            i17 = 131072;
                        } else {
                            i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i13 |= i17;
                    }
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111111110 = nVar3;
                                    g4VarW.a(new d(nVar11111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111 = nVar3;
                                g4VarW.a(new d(nVar11111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111112 = nVar3;
                                g4VarW.a(new d(nVar11111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111113 = nVar3;
                            g4VarW.a(new d(nVar11111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111114 = nVar3;
                                g4VarW.a(new d(nVar11111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111115 = nVar3;
                            g4VarW.a(new d(nVar11111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111116 = nVar3;
                            g4VarW.a(new d(nVar11111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111117 = nVar3;
                        g4VarW.a(new d(nVar11111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 196608;
                bVar2 = bVar;
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111118 = nVar3;
                                g4VarW.a(new d(nVar11111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111119 = nVar3;
                            g4VarW.a(new d(nVar11111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111110 = nVar3;
                            g4VarW.a(new d(nVar111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111 = nVar3;
                        g4VarW.a(new d(nVar111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111112 = nVar3;
                            g4VarW.a(new d(nVar111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111113 = nVar3;
                        g4VarW.a(new d(nVar111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111114 = nVar3;
                        g4VarW.a(new d(nVar111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar111111111115 = nVar3;
                    g4VarW.a(new d(nVar111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }

        private void part7(int i26) {
                    if ((i10 & 3072) == 0) {
                        pVar5 = pVar2;
                        if (oVarP.l(pVar5)) {
                            i15 = 2048;
                        } else {
                            i15 = Spliterator.IMMUTABLE;
                        }
                        i13 |= i15;
                    }
                    if ((i12 & 16) != 0) { part9(i26); }
                    i13 |= 24576;
                    x2Var4 = x2Var2;
                    if ((i12 & 32) != 0) { part10(i26); }
                    i13 |= 196608;
                    bVar2 = bVar;
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar118 = nVar3;
                                    g4VarW.a(new d(nVar118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar119 = nVar3;
                                g4VarW.a(new d(nVar119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1110 = nVar3;
                                g4VarW.a(new d(nVar1110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111 = nVar3;
                            g4VarW.a(new d(nVar1111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1112 = nVar3;
                                g4VarW.a(new d(nVar1112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1113 = nVar3;
                            g4VarW.a(new d(nVar1113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1114 = nVar3;
                            g4VarW.a(new d(nVar1114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1115 = nVar3;
                        g4VarW.a(new d(nVar1115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }

        private void part8(int i26) {
                    if ((i10 & 24576) == 0) {
                        x2Var4 = x2Var2;
                        if (oVarP.U(x2Var4)) {
                            i16 = Spliterator.SUBSIZED;
                        } else {
                            i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        i13 |= i16;
                    }
                    if ((i12 & 32) != 0) { part12(i26); }
                    i13 |= 196608;
                    bVar2 = bVar;
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11114 = nVar3;
                                    g4VarW.a(new d(nVar11114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11115 = nVar3;
                                g4VarW.a(new d(nVar11115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11116 = nVar3;
                                g4VarW.a(new d(nVar11116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11117 = nVar3;
                            g4VarW.a(new d(nVar11117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11118 = nVar3;
                                g4VarW.a(new d(nVar11118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11119 = nVar3;
                            g4VarW.a(new d(nVar11119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111110 = nVar3;
                            g4VarW.a(new d(nVar111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111 = nVar3;
                        g4VarW.a(new d(nVar111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }

        private void part9(int i26) {
                        if ((i10 & 24576) == 0) {
                            x2Var4 = x2Var2;
                            if (oVarP.U(x2Var4)) {
                                i16 = Spliterator.SUBSIZED;
                            } else {
                                i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                            }
                            i13 |= i16;
                        }
                        if ((i12 & 32) != 0) { part11(i26); }
                        i13 |= 196608;
                        bVar2 = bVar;
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (oVarP.l(pVar3)) {
                                i18 = 1048576;
                            } else {
                                i18 = 524288;
                            }
                            i13 |= i18;
                        }
                        if ((i12 & Uuid.SIZE_BITS) != 0) {
                            if ((i10 & 12582912) == 0) {
                                if (oVarP.l(qVar)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i13 |= i19;
                            }
                            if ((i12 & Spliterator.NONNULL) != 0) {
                                if ((i10 & 100663296) == 0) {
                                    f11 = f10;
                                    if (oVarP.h(f11)) {
                                        i20 = 67108864;
                                    } else {
                                        i20 = 33554432;
                                    }
                                    i13 |= i20;
                                }
                                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i1Var2 = i1Var;
                                        if (oVarP.U(i1Var2)) {
                                            i21 = 536870912;
                                        } else {
                                            i21 = 268435456;
                                        }
                                        i13 |= i21;
                                    }
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar12 = nVar3;
                                        g4VarW.a(new d(nVar12, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 805306368;
                                i1Var2 = i1Var;
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar13 = nVar3;
                                    g4VarW.a(new d(nVar13, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 100663296;
                            f11 = f10;
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar14 = nVar3;
                                    g4VarW.a(new d(nVar14, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar15 = nVar3;
                                g4VarW.a(new d(nVar15, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 12582912;
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar16 = nVar3;
                                    g4VarW.a(new d(nVar16, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar17 = nVar3;
                                g4VarW.a(new d(nVar17, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar18 = nVar3;
                                g4VarW.a(new d(nVar18, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar19 = nVar3;
                            g4VarW.a(new d(nVar19, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }

        private void part10(int i26) {
                        if ((i10 & 196608) == 0) {
                            bVar2 = bVar;
                            if (oVarP.U(bVar2)) {
                                i17 = 131072;
                            } else {
                                i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                            }
                            i13 |= i17;
                        }
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (oVarP.l(pVar3)) {
                                i18 = 1048576;
                            } else {
                                i18 = 524288;
                            }
                            i13 |= i18;
                        }
                        if ((i12 & Uuid.SIZE_BITS) != 0) {
                            if ((i10 & 12582912) == 0) {
                                if (oVarP.l(qVar)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i13 |= i19;
                            }
                            if ((i12 & Spliterator.NONNULL) != 0) {
                                if ((i10 & 100663296) == 0) {
                                    f11 = f10;
                                    if (oVarP.h(f11)) {
                                        i20 = 67108864;
                                    } else {
                                        i20 = 33554432;
                                    }
                                    i13 |= i20;
                                }
                                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i1Var2 = i1Var;
                                        if (oVarP.U(i1Var2)) {
                                            i21 = 536870912;
                                        } else {
                                            i21 = 268435456;
                                        }
                                        i13 |= i21;
                                    }
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar110 = nVar3;
                                        g4VarW.a(new d(nVar110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 805306368;
                                i1Var2 = i1Var;
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar111 = nVar3;
                                    g4VarW.a(new d(nVar111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 100663296;
                            f11 = f10;
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar112 = nVar3;
                                    g4VarW.a(new d(nVar112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar113 = nVar3;
                                g4VarW.a(new d(nVar113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 12582912;
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar114 = nVar3;
                                    g4VarW.a(new d(nVar114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar115 = nVar3;
                                g4VarW.a(new d(nVar115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar116 = nVar3;
                                g4VarW.a(new d(nVar116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar117 = nVar3;
                            g4VarW.a(new d(nVar117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }

        private void part11(int i26) {
                            if ((i10 & 196608) == 0) {
                                bVar2 = bVar;
                                if (oVarP.U(bVar2)) {
                                    i17 = 131072;
                                } else {
                                    i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                                }
                                i13 |= i17;
                            }
                            if ((i12 & 64) != 0) {
                                i13 |= 1572864;
                            } else if ((i10 & 1572864) == 0) {
                                if (oVarP.l(pVar3)) {
                                    i18 = 1048576;
                                } else {
                                    i18 = 524288;
                                }
                                i13 |= i18;
                            }
                            if ((i12 & Uuid.SIZE_BITS) != 0) {
                                if ((i10 & 12582912) == 0) {
                                    if (oVarP.l(qVar)) {
                                        i19 = 8388608;
                                    } else {
                                        i19 = 4194304;
                                    }
                                    i13 |= i19;
                                }
                                if ((i12 & Spliterator.NONNULL) != 0) {
                                    if ((i10 & 100663296) == 0) {
                                        f11 = f10;
                                        if (oVarP.h(f11)) {
                                            i20 = 67108864;
                                        } else {
                                            i20 = 33554432;
                                        }
                                        i13 |= i20;
                                    }
                                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                        if ((i10 & 805306368) == 0) {
                                            i1Var2 = i1Var;
                                            if (oVarP.U(i1Var2)) {
                                                i21 = 536870912;
                                            } else {
                                                i21 = 268435456;
                                            }
                                            i13 |= i21;
                                        }
                                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                            i22 = i11 | 6;
                                        } else if ((i11 & 6) == 0) {
                                            if (oVarP.U(m3Var)) {
                                                i23 = 4;
                                            } else {
                                                i23 = 2;
                                            }
                                            i22 = i11 | i23;
                                        } else {
                                            i22 = i11;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            i22 |= 48;
                                        } else if ((i11 & 48) != 0) {
                                            if (oVarP.U(q3Var)) {
                                                i24 = 32;
                                            } else {
                                                i24 = 16;
                                            }
                                            i22 |= i24;
                                        }
                                        i25 = i22;
                                        if ((i13 & 306783379) == 306783378 || (i25 & 19) != 18) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (oVarP.C(z10, i13 & 1)) {
                                            if (i26 != 0) {
                                                nVar3 = k1.n.f13140a;
                                            } else {
                                                nVar3 = nVar2;
                                            }
                                            if (x0.y.L()) {
                                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                            }
                                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                            if (x0.y.L()) {
                                                x0.y.T();
                                            }
                                        } else {
                                            oVarP.z();
                                            nVar3 = nVar2;
                                        }
                                        g4VarW = oVarP.w();
                                        if (g4VarW != null) {
                                            final k1.n nVar4 = nVar3;
                                            g4VarW.a(new d(nVar4, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                        }
                                    }
                                    i13 |= 805306368;
                                    i1Var2 = i1Var;
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar5 = nVar3;
                                        g4VarW.a(new d(nVar5, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 100663296;
                                f11 = f10;
                                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i1Var2 = i1Var;
                                        if (oVarP.U(i1Var2)) {
                                            i21 = 536870912;
                                        } else {
                                            i21 = 268435456;
                                        }
                                        i13 |= i21;
                                    }
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar6 = nVar3;
                                        g4VarW.a(new d(nVar6, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 805306368;
                                i1Var2 = i1Var;
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar7 = nVar3;
                                    g4VarW.a(new d(nVar7, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 12582912;
                            if ((i12 & Spliterator.NONNULL) != 0) {
                                if ((i10 & 100663296) == 0) {
                                    f11 = f10;
                                    if (oVarP.h(f11)) {
                                        i20 = 67108864;
                                    } else {
                                        i20 = 33554432;
                                    }
                                    i13 |= i20;
                                }
                                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i1Var2 = i1Var;
                                        if (oVarP.U(i1Var2)) {
                                            i21 = 536870912;
                                        } else {
                                            i21 = 268435456;
                                        }
                                        i13 |= i21;
                                    }
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar8 = nVar3;
                                        g4VarW.a(new d(nVar8, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 805306368;
                                i1Var2 = i1Var;
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar9 = nVar3;
                                    g4VarW.a(new d(nVar9, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 100663296;
                            f11 = f10;
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar10 = nVar3;
                                    g4VarW.a(new d(nVar10, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11 = nVar3;
                                g4VarW.a(new d(nVar11, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }

        private void part12(int i26) {
                        if ((i10 & 196608) == 0) {
                            bVar2 = bVar;
                            if (oVarP.U(bVar2)) {
                                i17 = 131072;
                            } else {
                                i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                            }
                            i13 |= i17;
                        }
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (oVarP.l(pVar3)) {
                                i18 = 1048576;
                            } else {
                                i18 = 524288;
                            }
                            i13 |= i18;
                        }
                        if ((i12 & Uuid.SIZE_BITS) != 0) {
                            if ((i10 & 12582912) == 0) {
                                if (oVarP.l(qVar)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i13 |= i19;
                            }
                            if ((i12 & Spliterator.NONNULL) != 0) {
                                if ((i10 & 100663296) == 0) {
                                    f11 = f10;
                                    if (oVarP.h(f11)) {
                                        i20 = 67108864;
                                    } else {
                                        i20 = 33554432;
                                    }
                                    i13 |= i20;
                                }
                                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i1Var2 = i1Var;
                                        if (oVarP.U(i1Var2)) {
                                            i21 = 536870912;
                                        } else {
                                            i21 = 268435456;
                                        }
                                        i13 |= i21;
                                    }
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar1116 = nVar3;
                                        g4VarW.a(new d(nVar1116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 805306368;
                                i1Var2 = i1Var;
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar1117 = nVar3;
                                    g4VarW.a(new d(nVar1117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 100663296;
                            f11 = f10;
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar1118 = nVar3;
                                    g4VarW.a(new d(nVar1118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1119 = nVar3;
                                g4VarW.a(new d(nVar1119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 12582912;
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11110 = nVar3;
                                    g4VarW.a(new d(nVar11110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111 = nVar3;
                                g4VarW.a(new d(nVar11111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11112 = nVar3;
                                g4VarW.a(new d(nVar11112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11113 = nVar3;
                            g4VarW.a(new d(nVar11113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }

        private void part13(int i26) {
                    if ((i10 & 24576) == 0) {
                        x2Var4 = x2Var2;
                        if (oVarP.U(x2Var4)) {
                            i16 = Spliterator.SUBSIZED;
                        } else {
                            i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        i13 |= i16;
                    }
                    if ((i12 & 32) != 0) { part14(i26); }
                    i13 |= 196608;
                    bVar2 = bVar;
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111116 = nVar3;
                                    g4VarW.a(new d(nVar11111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111117 = nVar3;
                                g4VarW.a(new d(nVar11111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111118 = nVar3;
                                g4VarW.a(new d(nVar11111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111119 = nVar3;
                            g4VarW.a(new d(nVar11111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111110 = nVar3;
                                g4VarW.a(new d(nVar111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111 = nVar3;
                            g4VarW.a(new d(nVar111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111112 = nVar3;
                            g4VarW.a(new d(nVar111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111113 = nVar3;
                        g4VarW.a(new d(nVar111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }

        private void part14(int i26) {
                        if ((i10 & 196608) == 0) {
                            bVar2 = bVar;
                            if (oVarP.U(bVar2)) {
                                i17 = 131072;
                            } else {
                                i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                            }
                            i13 |= i17;
                        }
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (oVarP.l(pVar3)) {
                                i18 = 1048576;
                            } else {
                                i18 = 524288;
                            }
                            i13 |= i18;
                        }
                        if ((i12 & Uuid.SIZE_BITS) != 0) {
                            if ((i10 & 12582912) == 0) {
                                if (oVarP.l(qVar)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i13 |= i19;
                            }
                            if ((i12 & Spliterator.NONNULL) != 0) {
                                if ((i10 & 100663296) == 0) {
                                    f11 = f10;
                                    if (oVarP.h(f11)) {
                                        i20 = 67108864;
                                    } else {
                                        i20 = 33554432;
                                    }
                                    i13 |= i20;
                                }
                                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i1Var2 = i1Var;
                                        if (oVarP.U(i1Var2)) {
                                            i21 = 536870912;
                                        } else {
                                            i21 = 268435456;
                                        }
                                        i13 |= i21;
                                    }
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar1111118 = nVar3;
                                        g4VarW.a(new d(nVar1111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 805306368;
                                i1Var2 = i1Var;
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar1111119 = nVar3;
                                    g4VarW.a(new d(nVar1111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 100663296;
                            f11 = f10;
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111110 = nVar3;
                                    g4VarW.a(new d(nVar11111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111 = nVar3;
                                g4VarW.a(new d(nVar11111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 12582912;
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111112 = nVar3;
                                    g4VarW.a(new d(nVar11111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111113 = nVar3;
                                g4VarW.a(new d(nVar11111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111114 = nVar3;
                                g4VarW.a(new d(nVar11111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111115 = nVar3;
                            g4VarW.a(new d(nVar11111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }

        private void part15(int i26) {
                if ((i10 & 3072) == 0) {
                    pVar5 = pVar2;
                    if (oVarP.l(pVar5)) {
                        i15 = 2048;
                    } else {
                        i15 = Spliterator.IMMUTABLE;
                    }
                    i13 |= i15;
                }
                if ((i12 & 16) != 0) { part17(i26); }
                i13 |= 24576;
                x2Var4 = x2Var2;
                if ((i12 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        bVar2 = bVar;
                        if (oVarP.U(bVar2)) {
                            i17 = 131072;
                        } else {
                            i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i13 |= i17;
                    }
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar111111111111118 = nVar3;
                                    g4VarW.a(new d(nVar111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111111119 = nVar3;
                                g4VarW.a(new d(nVar111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1111111111111110 = nVar3;
                                g4VarW.a(new d(nVar1111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111111 = nVar3;
                            g4VarW.a(new d(nVar1111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1111111111111112 = nVar3;
                                g4VarW.a(new d(nVar1111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111113 = nVar3;
                            g4VarW.a(new d(nVar1111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111114 = nVar3;
                            g4VarW.a(new d(nVar1111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111115 = nVar3;
                        g4VarW.a(new d(nVar1111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 196608;
                bVar2 = bVar;
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar1111111111111116 = nVar3;
                                g4VarW.a(new d(nVar1111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111117 = nVar3;
                            g4VarW.a(new d(nVar1111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar1111111111111118 = nVar3;
                            g4VarW.a(new d(nVar1111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111119 = nVar3;
                        g4VarW.a(new d(nVar1111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111111111110 = nVar3;
                            g4VarW.a(new d(nVar11111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111111 = nVar3;
                        g4VarW.a(new d(nVar11111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar11111111111111112 = nVar3;
                        g4VarW.a(new d(nVar11111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar11111111111111113 = nVar3;
                    g4VarW.a(new d(nVar11111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }

        private void part16(int i26) {
                if ((i10 & 24576) == 0) {
                    x2Var4 = x2Var2;
                    if (oVarP.U(x2Var4)) {
                        i16 = Spliterator.SUBSIZED;
                    } else {
                        i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i13 |= i16;
                }
                if ((i12 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        bVar2 = bVar;
                        if (oVarP.U(bVar2)) {
                            i17 = 131072;
                        } else {
                            i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i13 |= i17;
                    }
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111111111111114 = nVar3;
                                    g4VarW.a(new d(nVar11111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111111115 = nVar3;
                                g4VarW.a(new d(nVar11111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111111116 = nVar3;
                                g4VarW.a(new d(nVar11111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111111111117 = nVar3;
                            g4VarW.a(new d(nVar11111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111111118 = nVar3;
                                g4VarW.a(new d(nVar11111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111111111119 = nVar3;
                            g4VarW.a(new d(nVar11111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111110 = nVar3;
                            g4VarW.a(new d(nVar111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 196608;
                bVar2 = bVar;
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111111111112 = nVar3;
                                g4VarW.a(new d(nVar111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111113 = nVar3;
                            g4VarW.a(new d(nVar111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111114 = nVar3;
                            g4VarW.a(new d(nVar111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111115 = nVar3;
                        g4VarW.a(new d(nVar111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111116 = nVar3;
                            g4VarW.a(new d(nVar111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111117 = nVar3;
                        g4VarW.a(new d(nVar111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111118 = nVar3;
                        g4VarW.a(new d(nVar111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar111111111111111119 = nVar3;
                    g4VarW.a(new d(nVar111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }

        private void part17(int i26) {
                    if ((i10 & 24576) == 0) {
                        x2Var4 = x2Var2;
                        if (oVarP.U(x2Var4)) {
                            i16 = Spliterator.SUBSIZED;
                        } else {
                            i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        i13 |= i16;
                    }
                    if ((i12 & 32) != 0) { part18(i26); }
                    i13 |= 196608;
                    bVar2 = bVar;
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar111111111111110 = nVar3;
                                    g4VarW.a(new d(nVar111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111111111 = nVar3;
                                g4VarW.a(new d(nVar111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111111112 = nVar3;
                                g4VarW.a(new d(nVar111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111113 = nVar3;
                            g4VarW.a(new d(nVar111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111111114 = nVar3;
                                g4VarW.a(new d(nVar111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111115 = nVar3;
                            g4VarW.a(new d(nVar111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111116 = nVar3;
                            g4VarW.a(new d(nVar111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111117 = nVar3;
                        g4VarW.a(new d(nVar111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }

        private void part18(int i26) {
                        if ((i10 & 196608) == 0) {
                            bVar2 = bVar;
                            if (oVarP.U(bVar2)) {
                                i17 = 131072;
                            } else {
                                i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                            }
                            i13 |= i17;
                        }
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (oVarP.l(pVar3)) {
                                i18 = 1048576;
                            } else {
                                i18 = 524288;
                            }
                            i13 |= i18;
                        }
                        if ((i12 & Uuid.SIZE_BITS) != 0) {
                            if ((i10 & 12582912) == 0) {
                                if (oVarP.l(qVar)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i13 |= i19;
                            }
                            if ((i12 & Spliterator.NONNULL) != 0) {
                                if ((i10 & 100663296) == 0) {
                                    f11 = f10;
                                    if (oVarP.h(f11)) {
                                        i20 = 67108864;
                                    } else {
                                        i20 = 33554432;
                                    }
                                    i13 |= i20;
                                }
                                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if ((i10 & 805306368) == 0) {
                                        i1Var2 = i1Var;
                                        if (oVarP.U(i1Var2)) {
                                            i21 = 536870912;
                                        } else {
                                            i21 = 268435456;
                                        }
                                        i13 |= i21;
                                    }
                                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                        i22 = i11 | 6;
                                    } else if ((i11 & 6) == 0) {
                                        if (oVarP.U(m3Var)) {
                                            i23 = 4;
                                        } else {
                                            i23 = 2;
                                        }
                                        i22 = i11 | i23;
                                    } else {
                                        i22 = i11;
                                    }
                                    if ((i12 & 2048) != 0) {
                                        i22 |= 48;
                                    } else if ((i11 & 48) != 0) {
                                        if (oVarP.U(q3Var)) {
                                            i24 = 32;
                                        } else {
                                            i24 = 16;
                                        }
                                        i22 |= i24;
                                    }
                                    i25 = i22;
                                    if ((i13 & 306783379) == 306783378) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (oVarP.C(z10, i13 & 1)) {
                                        if (i26 != 0) {
                                            nVar3 = k1.n.f13140a;
                                        } else {
                                            nVar3 = nVar2;
                                        }
                                        if (x0.y.L()) {
                                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                        }
                                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                        if (x0.y.L()) {
                                            x0.y.T();
                                        }
                                    } else {
                                        oVarP.z();
                                        nVar3 = nVar2;
                                    }
                                    g4VarW = oVarP.w();
                                    if (g4VarW != null) {
                                        final k1.n nVar11111111111112 = nVar3;
                                        g4VarW.a(new d(nVar11111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                    }
                                }
                                i13 |= 805306368;
                                i1Var2 = i1Var;
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111111111113 = nVar3;
                                    g4VarW.a(new d(nVar11111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 100663296;
                            f11 = f10;
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111111111114 = nVar3;
                                    g4VarW.a(new d(nVar11111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111115 = nVar3;
                                g4VarW.a(new d(nVar11111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 12582912;
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111111111116 = nVar3;
                                    g4VarW.a(new d(nVar11111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111117 = nVar3;
                                g4VarW.a(new d(nVar11111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111118 = nVar3;
                                g4VarW.a(new d(nVar11111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111111119 = nVar3;
                            g4VarW.a(new d(nVar11111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }

        private void part19(int i26) {
                if ((i10 & 24576) == 0) {
                    x2Var4 = x2Var2;
                    if (oVarP.U(x2Var4)) {
                        i16 = Spliterator.SUBSIZED;
                    } else {
                        i16 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i13 |= i16;
                }
                if ((i12 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        bVar2 = bVar;
                        if (oVarP.U(bVar2)) {
                            i17 = 131072;
                        } else {
                            i17 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i13 |= i17;
                    }
                    if ((i12 & 64) != 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (oVarP.l(pVar3)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((i12 & Uuid.SIZE_BITS) != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.l(qVar)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i13 |= i19;
                        }
                        if ((i12 & Spliterator.NONNULL) != 0) {
                            if ((i10 & 100663296) == 0) {
                                f11 = f10;
                                if (oVarP.h(f11)) {
                                    i20 = 67108864;
                                } else {
                                    i20 = 33554432;
                                }
                                i13 |= i20;
                            }
                            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i1Var2 = i1Var;
                                    if (oVarP.U(i1Var2)) {
                                        i21 = 536870912;
                                    } else {
                                        i21 = 268435456;
                                    }
                                    i13 |= i21;
                                }
                                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    if (oVarP.U(m3Var)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i11 | i23;
                                } else {
                                    i22 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 |= 48;
                                } else if ((i11 & 48) != 0) {
                                    if (oVarP.U(q3Var)) {
                                        i24 = 32;
                                    } else {
                                        i24 = 16;
                                    }
                                    i22 |= i24;
                                }
                                i25 = i22;
                                if ((i13 & 306783379) == 306783378) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (oVarP.C(z10, i13 & 1)) {
                                    if (i26 != 0) {
                                        nVar3 = k1.n.f13140a;
                                    } else {
                                        nVar3 = nVar2;
                                    }
                                    if (x0.y.L()) {
                                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                    }
                                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                    if (x0.y.L()) {
                                        x0.y.T();
                                    }
                                } else {
                                    oVarP.z();
                                    nVar3 = nVar2;
                                }
                                g4VarW = oVarP.w();
                                if (g4VarW != null) {
                                    final k1.n nVar11111111111111111116 = nVar3;
                                    g4VarW.a(new d(nVar11111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                                }
                            }
                            i13 |= 805306368;
                            i1Var2 = i1Var;
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111111111117 = nVar3;
                                g4VarW.a(new d(nVar11111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 100663296;
                        f11 = f10;
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar11111111111111111118 = nVar3;
                                g4VarW.a(new d(nVar11111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar11111111111111111119 = nVar3;
                            g4VarW.a(new d(nVar11111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111111111111110 = nVar3;
                                g4VarW.a(new d(nVar111111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111111 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111112 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111112, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111113 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111113, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 196608;
                bVar2 = bVar;
                if ((i12 & 64) != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (oVarP.l(pVar3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((i12 & Uuid.SIZE_BITS) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.l(qVar)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i13 |= i19;
                    }
                    if ((i12 & Spliterator.NONNULL) != 0) {
                        if ((i10 & 100663296) == 0) {
                            f11 = f10;
                            if (oVarP.h(f11)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i10 & 805306368) == 0) {
                                i1Var2 = i1Var;
                                if (oVarP.U(i1Var2)) {
                                    i21 = 536870912;
                                } else {
                                    i21 = 268435456;
                                }
                                i13 |= i21;
                            }
                            if ((i12 & Spliterator.IMMUTABLE) != 0) {
                                i22 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                if (oVarP.U(m3Var)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i11 | i23;
                            } else {
                                i22 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                i22 |= 48;
                            } else if ((i11 & 48) != 0) {
                                if (oVarP.U(q3Var)) {
                                    i24 = 32;
                                } else {
                                    i24 = 16;
                                }
                                i22 |= i24;
                            }
                            i25 = i22;
                            if ((i13 & 306783379) == 306783378) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (oVarP.C(z10, i13 & 1)) {
                                if (i26 != 0) {
                                    nVar3 = k1.n.f13140a;
                                } else {
                                    nVar3 = nVar2;
                                }
                                if (x0.y.L()) {
                                    x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                }
                                ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                            } else {
                                oVarP.z();
                                nVar3 = nVar2;
                            }
                            g4VarW = oVarP.w();
                            if (g4VarW != null) {
                                final k1.n nVar111111111111111111114 = nVar3;
                                g4VarW.a(new d(nVar111111111111111111114, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                            }
                        }
                        i13 |= 805306368;
                        i1Var2 = i1Var;
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111115 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111115, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 100663296;
                    f11 = f10;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111116 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111116, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111117 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111117, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 12582912;
                if ((i12 & Spliterator.NONNULL) != 0) {
                    if ((i10 & 100663296) == 0) {
                        f11 = f10;
                        if (oVarP.h(f11)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i1Var2 = i1Var;
                            if (oVarP.U(i1Var2)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        if ((i12 & Spliterator.IMMUTABLE) != 0) {
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            if (oVarP.U(m3Var)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i11 | i23;
                        } else {
                            i22 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i22 |= 48;
                        } else if ((i11 & 48) != 0) {
                            if (oVarP.U(q3Var)) {
                                i24 = 32;
                            } else {
                                i24 = 16;
                            }
                            i22 |= i24;
                        }
                        i25 = i22;
                        if ((i13 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (oVarP.C(z10, i13 & 1)) {
                            if (i26 != 0) {
                                nVar3 = k1.n.f13140a;
                            } else {
                                nVar3 = nVar2;
                            }
                            if (x0.y.L()) {
                                x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                            }
                            ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                        } else {
                            oVarP.z();
                            nVar3 = nVar2;
                        }
                        g4VarW = oVarP.w();
                        if (g4VarW != null) {
                            final k1.n nVar111111111111111111118 = nVar3;
                            g4VarW.a(new d(nVar111111111111111111118, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                        }
                    }
                    i13 |= 805306368;
                    i1Var2 = i1Var;
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar111111111111111111119 = nVar3;
                        g4VarW.a(new d(nVar111111111111111111119, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 100663296;
                f11 = f10;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        i1Var2 = i1Var;
                        if (oVarP.U(i1Var2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    if ((i12 & Spliterator.IMMUTABLE) != 0) {
                        i22 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        if (oVarP.U(m3Var)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i11 | i23;
                    } else {
                        i22 = i11;
                    }
                    if ((i12 & 2048) != 0) {
                        i22 |= 48;
                    } else if ((i11 & 48) != 0) {
                        if (oVarP.U(q3Var)) {
                            i24 = 32;
                        } else {
                            i24 = 16;
                        }
                        i22 |= i24;
                    }
                    i25 = i22;
                    if ((i13 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (oVarP.C(z10, i13 & 1)) {
                        if (i26 != 0) {
                            nVar3 = k1.n.f13140a;
                        } else {
                            nVar3 = nVar2;
                        }
                        if (x0.y.L()) {
                            x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                        }
                        ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                    } else {
                        oVarP.z();
                        nVar3 = nVar2;
                    }
                    g4VarW = oVarP.w();
                    if (g4VarW != null) {
                        final k1.n nVar1111111111111111111110 = nVar3;
                        g4VarW.a(new d(nVar1111111111111111111110, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                    }
                }
                i13 |= 805306368;
                i1Var2 = i1Var;
                if ((i12 & Spliterator.IMMUTABLE) != 0) {
                    i22 = i11 | 6;
                } else if ((i11 & 6) == 0) {
                    if (oVarP.U(m3Var)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i11 | i23;
                } else {
                    i22 = i11;
                }
                if ((i12 & 2048) != 0) {
                    i22 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (oVarP.U(q3Var)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i22 |= i24;
                }
                i25 = i22;
                if ((i13 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (oVarP.C(z10, i13 & 1)) {
                    if (i26 != 0) {
                        nVar3 = k1.n.f13140a;
                    } else {
                        nVar3 = nVar2;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-2033800111, i13, i25, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                    }
                    ((o2) oVarP.A(f18615e)).a(new p2(nVar3, pVar4, x2Var3, pVar5, x2Var4, bVar2, pVar3, qVar, f11, i1Var2, m3Var, q3Var, null), oVarP, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                } else {
                    oVarP.z();
                    nVar3 = nVar2;
                }
                g4VarW = oVarP.w();
                if (g4VarW != null) {
                    final k1.n nVar1111111111111111111111 = nVar3;
                    g4VarW.a(new d(nVar1111111111111111111111, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12));
                }
            }
    }



    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 m(k1.n nVar, l9.p pVar, t2.__NativeAlias_x2_2a5bd0 x2Var, l9.p pVar2, t2.__NativeAlias_x2_2a5bd0 x2Var2, k1.e.b bVar, l9.p pVar3, l9.q qVar, float f10, z.i1 i1Var, m3 m3Var, q3 q3Var, int i10, int i11, int i12, x0.o oVar, int i13) {
        l(nVar, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, oVar, x0.l3.a(i10 | 1), x0.l3.a(i11), i12);
        return y8.n0.f23721a;
    }

    public static y8.n0 f(k1.n nVar, l9.p pVar, t2.__NativeAlias_x2_2a5bd0 x2Var, l9.p pVar2, t2.__NativeAlias_x2_2a5bd0 x2Var2, k1.e.b bVar, l9.p pVar3, l9.q qVar, float f10, z.i1 i1Var, m3 m3Var, q3 q3Var, int i10, int i11, int i12, x0.o oVar, int i13) {
        return m(nVar, pVar, x2Var, pVar2, x2Var2, bVar, pVar3, qVar, f10, i1Var, m3Var, q3Var, i10, i11, i12, oVar, i13);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x013d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0140  */
    /* JADX WARN: Code duplicated, block: B:113:0x0143  */
    /* JADX WARN: Code duplicated, block: B:115:0x014c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0155  */
    /* JADX WARN: Code duplicated, block: B:120:0x0160  */
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0170  */
    /* JADX WARN: Code duplicated, block: B:126:0x017b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0189  */
    /* JADX WARN: Code duplicated, block: B:131:0x0196  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:141:0x0205  */
    /* JADX WARN: Code duplicated, block: B:143:0x0215  */
    /* JADX WARN: Code duplicated, block: B:146:0x0228  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0106  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
public static final void n(final l9.p pVar, k1.n nVar, l9.p pVar2, l9.q qVar, float f10, z.i1 i1Var, m3 m3Var, q3 q3Var, x0.o oVar, final int i10, final int i11) {
        new NState(pVar, nVar, pVar2, qVar, f10, i1Var, m3Var, q3Var, oVar, i10, i11).run();
    }

    private static final class NState {
        private l9.p pVar;
        private k1.n nVar;
        private l9.p pVar2;
        private l9.q qVar;
        private float f10;
        private z.i1 i1Var;
        private m3 m3Var;
        private q3 q3Var;
        private x0.o oVar;
        private int i10;
        private int i11;
        private l9.p pVar3;
        private int i12;
        private k1.n nVar2;
        private int i13;
        private l9.p pVarB;
        private int i14;
        private int i15;
        private l9.q qVarA;
        private int i16;
        private int i17;
        private float fB;
        private int i18;
        private z.i1 i1VarC;
        private m3 m3VarD;
        private int i19;
        private int i20;
        private int i21;
        private boolean z10;
        private x0.o oVar2;
        private k1.n nVar3;
        private l9.p pVar4;
        private l9.q qVar2;
        private float f11;
        private z.i1 i1Var2;
        private m3 m3Var2;
        private q3 q3Var2;
        private g4 g4VarW;
        private k1.n nVar4;
        private int i22;
        private q3 q3Var3;
        private l9.p pVar5;
        private l9.q qVar3;
        private float f12;
        private z.i1 i1Var3;
        private m3 m3Var3;
        private f3.i.a aVar;
        private float fB2;
        private int i23;
        private x0.o oVarP;

        private NState(l9.p pVar, k1.n nVar, l9.p pVar2, l9.q qVar, float f10, z.i1 i1Var, m3 m3Var, q3 q3Var, x0.o oVar, int i10, int i11) {
            this.pVar = pVar;
            this.nVar = nVar;
            this.pVar2 = pVar2;
            this.qVar = qVar;
            this.f10 = f10;
            this.i1Var = i1Var;
            this.m3Var = m3Var;
            this.q3Var = q3Var;
            this.oVar = oVar;
            this.i10 = i10;
            this.i11 = i11;
        }

        private void run() {
            nVar2 = nVar;
            pVarB = pVar2;
            qVarA = qVar;
            fB = f10;
            i1VarC = i1Var;
            m3VarD = m3Var;
        oVarP = oVar.p(1784421840);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            pVar3 = pVar;
        } else {
            pVar3 = pVar;
            if ((i10 & 6) == 0) {
                i12 = (oVarP.l(pVar3) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i24 = i11 & 2;
        if (i24 == 0) { part0(i24); }
        i12 |= 48;
        nVar2 = nVar;
        i13 = i11 & 4;
        if (i13 != 0) { part1(i24); }
        i12 |= 384;
        pVarB = pVar2;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                qVarA = qVar;
                if (oVarP.l(qVarA)) {
                    i16 = 2048;
                } else {
                    i16 = Spliterator.IMMUTABLE;
                }
                i12 |= i16;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    fB = f10;
                    if (oVarP.h(fB)) {
                        i18 = Spliterator.SUBSIZED;
                    } else {
                        i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i12 |= i18;
                }
                if ((196608 & i10) == 0) {
                    i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                } else {
                    i1VarC = i1Var;
                }
                if ((1572864 & i10) == 0) {
                    int i25;
                    if ((i11 & 64) == 0) {
                        m3VarD = m3Var;
                        i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                    } else {
                        m3VarD = m3Var;
                        i25 = 524288;
                    }
                    i12 |= i25;
                } else {
                    m3VarD = m3Var;
                }
                i19 = i11 & Uuid.SIZE_BITS;
                if (i19 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.U(q3Var)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE115 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA115 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI115 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i21111 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE115, null, x2VarA115, bVarI115, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21111) | (29360128 & i21111) | (i21111 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 12582912;
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE116 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA116 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI116 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i21112 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE116, null, x2VarA116, bVarI116, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21112) | (29360128 & i21112) | (i21112 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 24576;
            fB = f10;
            if ((196608 & i10) == 0) {
                i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            } else {
                i1VarC = i1Var;
            }
            if ((1572864 & i10) == 0) {
                int i25;
                if ((i11 & 64) == 0) {
                    m3VarD = m3Var;
                    i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                } else {
                    m3VarD = m3Var;
                    i25 = 524288;
                }
                i12 |= i25;
            } else {
                m3VarD = m3Var;
            }
            i19 = i11 & Uuid.SIZE_BITS;
            if (i19 != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.U(q3Var)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE117 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA117 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI117 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i21113 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE117, null, x2VarA117, bVarI117, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21113) | (29360128 & i21113) | (i21113 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 12582912;
            i21 = i12;
            if ((i12 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (oVarP.C(z10, i21 & 1)) {
                oVarP.o();
                if ((i10 & 1) != 0) {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                } else {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                }
                t2.__NativeAlias_x2_2a5bd0 x2VarE118 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                t2.__NativeAlias_x2_2a5bd0 x2VarA118 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                k1.e.b bVarI118 = k1.e.f13092a.i();
                aVar = f3.i.f9992q;
                if (f3.i.o(f12, aVar.c())) {
                    fB2 = n3.f18807a.b();
                } else {
                    fB2 = n3.f18807a.b();
                }
                int i21114 = i22 << 12;
                oVar2 = oVarP;
                l(nVar4, pVar3, x2VarE118, null, x2VarA118, bVarI118, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21114) | (29360128 & i21114) | (i21114 & 1879048192), (i22 >> 18) & 126, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
                f11 = f12;
                nVar3 = nVar4;
                pVar4 = pVar5;
                qVar2 = qVar3;
                i1Var2 = i1Var3;
                m3Var2 = m3Var3;
                q3Var2 = q3Var3;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                nVar3 = nVar2;
                pVar4 = pVarB;
                qVar2 = qVarA;
                f11 = fB;
                i1Var2 = i1VarC;
                m3Var2 = m3VarD;
                q3Var2 = q3Var;
            }
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
            }
        }
        i12 |= 3072;
        qVarA = qVar;
        i17 = i11 & 16;
        if (i17 != 0) {
            if ((i10 & 24576) == 0) {
                fB = f10;
                if (oVarP.h(fB)) {
                    i18 = Spliterator.SUBSIZED;
                } else {
                    i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                }
                i12 |= i18;
            }
            if ((196608 & i10) == 0) {
                i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            } else {
                i1VarC = i1Var;
            }
            if ((1572864 & i10) == 0) {
                int i25;
                if ((i11 & 64) == 0) {
                    m3VarD = m3Var;
                    i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                } else {
                    m3VarD = m3Var;
                    i25 = 524288;
                }
                i12 |= i25;
            } else {
                m3VarD = m3Var;
            }
            i19 = i11 & Uuid.SIZE_BITS;
            if (i19 != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.U(q3Var)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE119 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA119 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI119 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i21115 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE119, null, x2VarA119, bVarI119, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21115) | (29360128 & i21115) | (i21115 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 12582912;
            i21 = i12;
            if ((i12 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (oVarP.C(z10, i21 & 1)) {
                oVarP.o();
                if ((i10 & 1) != 0) {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                } else {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                }
                t2.__NativeAlias_x2_2a5bd0 x2VarE1110 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                t2.__NativeAlias_x2_2a5bd0 x2VarA1110 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                k1.e.b bVarI1110 = k1.e.f13092a.i();
                aVar = f3.i.f9992q;
                if (f3.i.o(f12, aVar.c())) {
                    fB2 = n3.f18807a.b();
                } else {
                    fB2 = n3.f18807a.b();
                }
                int i21116 = i22 << 12;
                oVar2 = oVarP;
                l(nVar4, pVar3, x2VarE1110, null, x2VarA1110, bVarI1110, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21116) | (29360128 & i21116) | (i21116 & 1879048192), (i22 >> 18) & 126, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
                f11 = f12;
                nVar3 = nVar4;
                pVar4 = pVar5;
                qVar2 = qVar3;
                i1Var2 = i1Var3;
                m3Var2 = m3Var3;
                q3Var2 = q3Var3;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                nVar3 = nVar2;
                pVar4 = pVarB;
                qVar2 = qVarA;
                f11 = fB;
                i1Var2 = i1VarC;
                m3Var2 = m3VarD;
                q3Var2 = q3Var;
            }
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
            }
        }
        i12 |= 24576;
        fB = f10;
        if ((196608 & i10) == 0) {
            i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
        } else {
            i1VarC = i1Var;
        }
        if ((1572864 & i10) == 0) {
            int i25;
            if ((i11 & 64) == 0) {
                m3VarD = m3Var;
                i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
            } else {
                m3VarD = m3Var;
                i25 = 524288;
            }
            i12 |= i25;
        } else {
            m3VarD = m3Var;
        }
        i19 = i11 & Uuid.SIZE_BITS;
        if (i19 != 0) {
            if ((i10 & 12582912) == 0) {
                if (oVarP.U(q3Var)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i12 |= i20;
            }
            i21 = i12;
            if ((i12 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (oVarP.C(z10, i21 & 1)) {
                oVarP.o();
                if ((i10 & 1) != 0) {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                } else {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                }
                t2.__NativeAlias_x2_2a5bd0 x2VarE1111 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                t2.__NativeAlias_x2_2a5bd0 x2VarA1111 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                k1.e.b bVarI1111 = k1.e.f13092a.i();
                aVar = f3.i.f9992q;
                if (f3.i.o(f12, aVar.c())) {
                    fB2 = n3.f18807a.b();
                } else {
                    fB2 = n3.f18807a.b();
                }
                int i21117 = i22 << 12;
                oVar2 = oVarP;
                l(nVar4, pVar3, x2VarE1111, null, x2VarA1111, bVarI1111, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21117) | (29360128 & i21117) | (i21117 & 1879048192), (i22 >> 18) & 126, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
                f11 = f12;
                nVar3 = nVar4;
                pVar4 = pVar5;
                qVar2 = qVar3;
                i1Var2 = i1Var3;
                m3Var2 = m3Var3;
                q3Var2 = q3Var3;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                nVar3 = nVar2;
                pVar4 = pVarB;
                qVar2 = qVarA;
                f11 = fB;
                i1Var2 = i1VarC;
                m3Var2 = m3VarD;
                q3Var2 = q3Var;
            }
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
            }
        }
        i12 |= 12582912;
        i21 = i12;
        if ((i12 & 4793491) != 4793490) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (oVarP.C(z10, i21 & 1)) {
            oVarP.o();
            if ((i10 & 1) != 0) {
                if (i24 != 0) {
                    nVar4 = k1.n.f13140a;
                } else {
                    nVar4 = nVar2;
                }
                if (i13 != 0) {
                    pVarB = q.f18846a.b();
                }
                if (i15 != 0) {
                    qVarA = q.f18846a.a();
                }
                if (i17 != 0) {
                    fB = n3.f18807a.b();
                }
                if ((i11 & 32) != 0) {
                    i22 = i21 & (-458753);
                    i1VarC = n3.f18807a.c(oVarP, 6);
                } else {
                    i22 = i21;
                }
                if ((i11 & 64) != 0) {
                    i22 &= -3670017;
                    m3VarD = n3.f18807a.d(oVarP, 6);
                }
                if (i19 != 0) {
                    q3Var3 = null;
                } else {
                    q3Var3 = q3Var;
                }
                pVar5 = pVarB;
                qVar3 = qVarA;
                f12 = fB;
                i1Var3 = i1VarC;
                m3Var3 = m3VarD;
            } else {
                if (i24 != 0) {
                    nVar4 = k1.n.f13140a;
                } else {
                    nVar4 = nVar2;
                }
                if (i13 != 0) {
                    pVarB = q.f18846a.b();
                }
                if (i15 != 0) {
                    qVarA = q.f18846a.a();
                }
                if (i17 != 0) {
                    fB = n3.f18807a.b();
                }
                if ((i11 & 32) != 0) {
                    i22 = i21 & (-458753);
                    i1VarC = n3.f18807a.c(oVarP, 6);
                } else {
                    i22 = i21;
                }
                if ((i11 & 64) != 0) {
                    i22 &= -3670017;
                    m3VarD = n3.f18807a.d(oVarP, 6);
                }
                if (i19 != 0) {
                    q3Var3 = null;
                } else {
                    q3Var3 = q3Var;
                }
                pVar5 = pVarB;
                qVar3 = qVarA;
                f12 = fB;
                i1Var3 = i1VarC;
                m3Var3 = m3VarD;
            }
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
            }
            t2.__NativeAlias_x2_2a5bd0 x2VarE1112 = v3.e(w0.e.f21407a.b(), oVarP, 6);
            t2.__NativeAlias_x2_2a5bd0 x2VarA1112 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
            k1.e.b bVarI1112 = k1.e.f13092a.i();
            aVar = f3.i.f9992q;
            if (f3.i.o(f12, aVar.c())) {
                fB2 = n3.f18807a.b();
            } else {
                fB2 = n3.f18807a.b();
            }
            int i21118 = i22 << 12;
            oVar2 = oVarP;
            l(nVar4, pVar3, x2VarE1112, null, x2VarA1112, bVarI1112, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21118) | (29360128 & i21118) | (i21118 & 1879048192), (i22 >> 18) & 126, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
            f11 = f12;
            nVar3 = nVar4;
            pVar4 = pVar5;
            qVar2 = qVar3;
            i1Var2 = i1Var3;
            m3Var2 = m3Var3;
            q3Var2 = q3Var3;
        } else {
            oVar2 = oVarP;
            oVar2.z();
            nVar3 = nVar2;
            pVar4 = pVarB;
            qVar2 = qVarA;
            f11 = fB;
            i1Var2 = i1VarC;
            m3Var2 = m3VarD;
            q3Var2 = q3Var;
        }
        g4VarW = oVar2.w();
        if (g4VarW != null) {
            g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
        }
            }

        private void part0(int i24) {
            if ((i10 & 48) == 0) {
                nVar2 = nVar;
                i12 |= oVarP.U(nVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) { part2(i24); }
            i12 |= 384;
            pVarB = pVar2;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    qVarA = qVar;
                    if (oVarP.l(qVarA)) {
                        i16 = 2048;
                    } else {
                        i16 = Spliterator.IMMUTABLE;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        fB = f10;
                        if (oVarP.h(fB)) {
                            i18 = Spliterator.SUBSIZED;
                        } else {
                            i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        i12 |= i18;
                    }
                    if ((196608 & i10) == 0) {
                        i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    } else {
                        i1VarC = i1Var;
                    }
                    if ((1572864 & i10) == 0) {
                        int i25;
                        if ((i11 & 64) == 0) {
                            m3VarD = m3Var;
                            i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                        } else {
                            m3VarD = m3Var;
                            i25 = 524288;
                        }
                        i12 |= i25;
                    } else {
                        m3VarD = m3Var;
                    }
                    i19 = i11 & Uuid.SIZE_BITS;
                    if (i19 != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.U(q3Var)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (oVarP.C(z10, i21 & 1)) {
                            oVarP.o();
                            if ((i10 & 1) != 0) {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            } else {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            }
                            oVarP.T();
                            if (x0.y.L()) {
                                x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                            }
                            t2.__NativeAlias_x2_2a5bd0 x2VarE9 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                            t2.__NativeAlias_x2_2a5bd0 x2VarA9 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            k1.e.b bVarI9 = k1.e.f13092a.i();
                            aVar = f3.i.f9992q;
                            if (f3.i.o(f12, aVar.c())) {
                                fB2 = n3.f18807a.b();
                            } else {
                                fB2 = n3.f18807a.b();
                            }
                            int i215 = i22 << 12;
                            oVar2 = oVarP;
                            l(nVar4, pVar3, x2VarE9, null, x2VarA9, bVarI9, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i215) | (29360128 & i215) | (i215 & 1879048192), (i22 >> 18) & 126, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                            f11 = f12;
                            nVar3 = nVar4;
                            pVar4 = pVar5;
                            qVar2 = qVar3;
                            i1Var2 = i1Var3;
                            m3Var2 = m3Var3;
                            q3Var2 = q3Var3;
                        } else {
                            oVar2 = oVarP;
                            oVar2.z();
                            nVar3 = nVar2;
                            pVar4 = pVarB;
                            qVar2 = qVarA;
                            f11 = fB;
                            i1Var2 = i1VarC;
                            m3Var2 = m3VarD;
                            q3Var2 = q3Var;
                        }
                        g4VarW = oVar2.w();
                        if (g4VarW != null) {
                            g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                        }
                    }
                    i12 |= 12582912;
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE10 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA10 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI10 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i216 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE10, null, x2VarA10, bVarI10, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i216) | (29360128 & i216) | (i216 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 24576;
                fB = f10;
                if ((196608 & i10) == 0) {
                    i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                } else {
                    i1VarC = i1Var;
                }
                if ((1572864 & i10) == 0) {
                    int i25;
                    if ((i11 & 64) == 0) {
                        m3VarD = m3Var;
                        i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                    } else {
                        m3VarD = m3Var;
                        i25 = 524288;
                    }
                    i12 |= i25;
                } else {
                    m3VarD = m3Var;
                }
                i19 = i11 & Uuid.SIZE_BITS;
                if (i19 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.U(q3Var)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE11 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA11 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI11 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i217 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE11, null, x2VarA11, bVarI11, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i217) | (29360128 & i217) | (i217 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 12582912;
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE12 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA12 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI12 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i218 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE12, null, x2VarA12, bVarI12, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i218) | (29360128 & i218) | (i218 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 3072;
            qVarA = qVar;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    fB = f10;
                    if (oVarP.h(fB)) {
                        i18 = Spliterator.SUBSIZED;
                    } else {
                        i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i12 |= i18;
                }
                if ((196608 & i10) == 0) {
                    i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                } else {
                    i1VarC = i1Var;
                }
                if ((1572864 & i10) == 0) {
                    int i25;
                    if ((i11 & 64) == 0) {
                        m3VarD = m3Var;
                        i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                    } else {
                        m3VarD = m3Var;
                        i25 = 524288;
                    }
                    i12 |= i25;
                } else {
                    m3VarD = m3Var;
                }
                i19 = i11 & Uuid.SIZE_BITS;
                if (i19 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.U(q3Var)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE13 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA13 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI13 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i219 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE13, null, x2VarA13, bVarI13, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i219) | (29360128 & i219) | (i219 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 12582912;
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE14 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA14 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI14 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i2110 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE14, null, x2VarA14, bVarI14, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2110) | (29360128 & i2110) | (i2110 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 24576;
            fB = f10;
            if ((196608 & i10) == 0) {
                i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            } else {
                i1VarC = i1Var;
            }
            if ((1572864 & i10) == 0) {
                int i25;
                if ((i11 & 64) == 0) {
                    m3VarD = m3Var;
                    i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                } else {
                    m3VarD = m3Var;
                    i25 = 524288;
                }
                i12 |= i25;
            } else {
                m3VarD = m3Var;
            }
            i19 = i11 & Uuid.SIZE_BITS;
            if (i19 != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.U(q3Var)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE15 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA15 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI15 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i2111 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE15, null, x2VarA15, bVarI15, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2111) | (29360128 & i2111) | (i2111 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 12582912;
            i21 = i12;
            if ((i12 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (oVarP.C(z10, i21 & 1)) {
                oVarP.o();
                if ((i10 & 1) != 0) {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                } else {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                }
                t2.__NativeAlias_x2_2a5bd0 x2VarE16 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                t2.__NativeAlias_x2_2a5bd0 x2VarA16 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                k1.e.b bVarI16 = k1.e.f13092a.i();
                aVar = f3.i.f9992q;
                if (f3.i.o(f12, aVar.c())) {
                    fB2 = n3.f18807a.b();
                } else {
                    fB2 = n3.f18807a.b();
                }
                int i2112 = i22 << 12;
                oVar2 = oVarP;
                l(nVar4, pVar3, x2VarE16, null, x2VarA16, bVarI16, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2112) | (29360128 & i2112) | (i2112 & 1879048192), (i22 >> 18) & 126, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
                f11 = f12;
                nVar3 = nVar4;
                pVar4 = pVar5;
                qVar2 = qVar3;
                i1Var2 = i1Var3;
                m3Var2 = m3Var3;
                q3Var2 = q3Var3;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                nVar3 = nVar2;
                pVar4 = pVarB;
                qVar2 = qVarA;
                f11 = fB;
                i1Var2 = i1VarC;
                m3Var2 = m3VarD;
                q3Var2 = q3Var;
            }
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
            }
        }

        private void part1(int i24) {
            if ((i10 & 384) == 0) {
                pVarB = pVar2;
                if (oVarP.l(pVarB)) {
                    i14 = Spliterator.NONNULL;
                } else {
                    i14 = Uuid.SIZE_BITS;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) { part4(i24); }
            i12 |= 3072;
            qVarA = qVar;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    fB = f10;
                    if (oVarP.h(fB)) {
                        i18 = Spliterator.SUBSIZED;
                    } else {
                        i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i12 |= i18;
                }
                if ((196608 & i10) == 0) {
                    i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                } else {
                    i1VarC = i1Var;
                }
                if ((1572864 & i10) == 0) {
                    int i25;
                    if ((i11 & 64) == 0) {
                        m3VarD = m3Var;
                        i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                    } else {
                        m3VarD = m3Var;
                        i25 = 524288;
                    }
                    i12 |= i25;
                } else {
                    m3VarD = m3Var;
                }
                i19 = i11 & Uuid.SIZE_BITS;
                if (i19 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.U(q3Var)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE111 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA111 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI111 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i2117 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE111, null, x2VarA111, bVarI111, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2117) | (29360128 & i2117) | (i2117 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 12582912;
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE112 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA112 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI112 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i2118 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE112, null, x2VarA112, bVarI112, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2118) | (29360128 & i2118) | (i2118 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 24576;
            fB = f10;
            if ((196608 & i10) == 0) {
                i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            } else {
                i1VarC = i1Var;
            }
            if ((1572864 & i10) == 0) {
                int i25;
                if ((i11 & 64) == 0) {
                    m3VarD = m3Var;
                    i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                } else {
                    m3VarD = m3Var;
                    i25 = 524288;
                }
                i12 |= i25;
            } else {
                m3VarD = m3Var;
            }
            i19 = i11 & Uuid.SIZE_BITS;
            if (i19 != 0) {
                if ((i10 & 12582912) == 0) {
                    if (oVarP.U(q3Var)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE113 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA113 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI113 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i2119 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE113, null, x2VarA113, bVarI113, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2119) | (29360128 & i2119) | (i2119 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
            i12 |= 12582912;
            i21 = i12;
            if ((i12 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (oVarP.C(z10, i21 & 1)) {
                oVarP.o();
                if ((i10 & 1) != 0) {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                } else {
                    if (i24 != 0) {
                        nVar4 = k1.n.f13140a;
                    } else {
                        nVar4 = nVar2;
                    }
                    if (i13 != 0) {
                        pVarB = q.f18846a.b();
                    }
                    if (i15 != 0) {
                        qVarA = q.f18846a.a();
                    }
                    if (i17 != 0) {
                        fB = n3.f18807a.b();
                    }
                    if ((i11 & 32) != 0) {
                        i22 = i21 & (-458753);
                        i1VarC = n3.f18807a.c(oVarP, 6);
                    } else {
                        i22 = i21;
                    }
                    if ((i11 & 64) != 0) {
                        i22 &= -3670017;
                        m3VarD = n3.f18807a.d(oVarP, 6);
                    }
                    if (i19 != 0) {
                        q3Var3 = null;
                    } else {
                        q3Var3 = q3Var;
                    }
                    pVar5 = pVarB;
                    qVar3 = qVarA;
                    f12 = fB;
                    i1Var3 = i1VarC;
                    m3Var3 = m3VarD;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                }
                t2.__NativeAlias_x2_2a5bd0 x2VarE114 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                t2.__NativeAlias_x2_2a5bd0 x2VarA114 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                k1.e.b bVarI114 = k1.e.f13092a.i();
                aVar = f3.i.f9992q;
                if (f3.i.o(f12, aVar.c())) {
                    fB2 = n3.f18807a.b();
                } else {
                    fB2 = n3.f18807a.b();
                }
                int i21110 = i22 << 12;
                oVar2 = oVarP;
                l(nVar4, pVar3, x2VarE114, null, x2VarA114, bVarI114, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i21110) | (29360128 & i21110) | (i21110 & 1879048192), (i22 >> 18) & 126, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
                f11 = f12;
                nVar3 = nVar4;
                pVar4 = pVar5;
                qVar2 = qVar3;
                i1Var2 = i1Var3;
                m3Var2 = m3Var3;
                q3Var2 = q3Var3;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                nVar3 = nVar2;
                pVar4 = pVarB;
                qVar2 = qVarA;
                f11 = fB;
                i1Var2 = i1VarC;
                m3Var2 = m3VarD;
                q3Var2 = q3Var;
            }
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
            }
        }

        private void part2(int i24) {
                if ((i10 & 384) == 0) {
                    pVarB = pVar2;
                    if (oVarP.l(pVarB)) {
                        i14 = Spliterator.NONNULL;
                    } else {
                        i14 = Uuid.SIZE_BITS;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) { part3(i24); }
                i12 |= 3072;
                qVarA = qVar;
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        fB = f10;
                        if (oVarP.h(fB)) {
                            i18 = Spliterator.SUBSIZED;
                        } else {
                            i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        i12 |= i18;
                    }
                    if ((196608 & i10) == 0) {
                        i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    } else {
                        i1VarC = i1Var;
                    }
                    if ((1572864 & i10) == 0) {
                        int i25;
                        if ((i11 & 64) == 0) {
                            m3VarD = m3Var;
                            i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                        } else {
                            m3VarD = m3Var;
                            i25 = 524288;
                        }
                        i12 |= i25;
                    } else {
                        m3VarD = m3Var;
                    }
                    i19 = i11 & Uuid.SIZE_BITS;
                    if (i19 != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.U(q3Var)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (oVarP.C(z10, i21 & 1)) {
                            oVarP.o();
                            if ((i10 & 1) != 0) {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            } else {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            }
                            oVarP.T();
                            if (x0.y.L()) {
                                x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                            }
                            t2.__NativeAlias_x2_2a5bd0 x2VarE5 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                            t2.__NativeAlias_x2_2a5bd0 x2VarA5 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            k1.e.b bVarI5 = k1.e.f13092a.i();
                            aVar = f3.i.f9992q;
                            if (f3.i.o(f12, aVar.c())) {
                                fB2 = n3.f18807a.b();
                            } else {
                                fB2 = n3.f18807a.b();
                            }
                            int i211 = i22 << 12;
                            oVar2 = oVarP;
                            l(nVar4, pVar3, x2VarE5, null, x2VarA5, bVarI5, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i211) | (29360128 & i211) | (i211 & 1879048192), (i22 >> 18) & 126, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                            f11 = f12;
                            nVar3 = nVar4;
                            pVar4 = pVar5;
                            qVar2 = qVar3;
                            i1Var2 = i1Var3;
                            m3Var2 = m3Var3;
                            q3Var2 = q3Var3;
                        } else {
                            oVar2 = oVarP;
                            oVar2.z();
                            nVar3 = nVar2;
                            pVar4 = pVarB;
                            qVar2 = qVarA;
                            f11 = fB;
                            i1Var2 = i1VarC;
                            m3Var2 = m3VarD;
                            q3Var2 = q3Var;
                        }
                        g4VarW = oVar2.w();
                        if (g4VarW != null) {
                            g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                        }
                    }
                    i12 |= 12582912;
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE6 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA6 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI6 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i212 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE6, null, x2VarA6, bVarI6, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i212) | (29360128 & i212) | (i212 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 24576;
                fB = f10;
                if ((196608 & i10) == 0) {
                    i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                } else {
                    i1VarC = i1Var;
                }
                if ((1572864 & i10) == 0) {
                    int i25;
                    if ((i11 & 64) == 0) {
                        m3VarD = m3Var;
                        i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                    } else {
                        m3VarD = m3Var;
                        i25 = 524288;
                    }
                    i12 |= i25;
                } else {
                    m3VarD = m3Var;
                }
                i19 = i11 & Uuid.SIZE_BITS;
                if (i19 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.U(q3Var)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE7 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA7 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI7 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i213 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE7, null, x2VarA7, bVarI7, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i213) | (29360128 & i213) | (i213 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 12582912;
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE8 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA8 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI8 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i214 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE8, null, x2VarA8, bVarI8, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i214) | (29360128 & i214) | (i214 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }

        private void part3(int i24) {
                    if ((i10 & 3072) == 0) {
                        qVarA = qVar;
                        if (oVarP.l(qVarA)) {
                            i16 = 2048;
                        } else {
                            i16 = Spliterator.IMMUTABLE;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 16;
                    if (i17 != 0) {
                        if ((i10 & 24576) == 0) {
                            fB = f10;
                            if (oVarP.h(fB)) {
                                i18 = Spliterator.SUBSIZED;
                            } else {
                                i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                            }
                            i12 |= i18;
                        }
                        if ((196608 & i10) == 0) {
                            i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        } else {
                            i1VarC = i1Var;
                        }
                        if ((1572864 & i10) == 0) {
                            int i25;
                            if ((i11 & 64) == 0) {
                                m3VarD = m3Var;
                                i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                            } else {
                                m3VarD = m3Var;
                                i25 = 524288;
                            }
                            i12 |= i25;
                        } else {
                            m3VarD = m3Var;
                        }
                        i19 = i11 & Uuid.SIZE_BITS;
                        if (i19 != 0) {
                            if ((i10 & 12582912) == 0) {
                                if (oVarP.U(q3Var)) {
                                    i20 = 8388608;
                                } else {
                                    i20 = 4194304;
                                }
                                i12 |= i20;
                            }
                            i21 = i12;
                            if ((i12 & 4793491) != 4793490) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (oVarP.C(z10, i21 & 1)) {
                                oVarP.o();
                                if ((i10 & 1) != 0 || oVarP.H()) {
                                    if (i24 != 0) {
                                        nVar4 = k1.n.f13140a;
                                    } else {
                                        nVar4 = nVar2;
                                    }
                                    if (i13 != 0) {
                                        pVarB = q.f18846a.b();
                                    }
                                    if (i15 != 0) {
                                        qVarA = q.f18846a.a();
                                    }
                                    if (i17 != 0) {
                                        fB = n3.f18807a.b();
                                    }
                                    if ((i11 & 32) != 0) {
                                        i22 = i21 & (-458753);
                                        i1VarC = n3.f18807a.c(oVarP, 6);
                                    } else {
                                        i22 = i21;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i22 &= -3670017;
                                        m3VarD = n3.f18807a.d(oVarP, 6);
                                    }
                                    if (i19 != 0) {
                                        q3Var3 = null;
                                    } else {
                                        q3Var3 = q3Var;
                                    }
                                    pVar5 = pVarB;
                                    qVar3 = qVarA;
                                    f12 = fB;
                                    i1Var3 = i1VarC;
                                    m3Var3 = m3VarD;
                                } else {
                                    oVarP.z();
                                    int i26 = (i11 & 32) != 0 ? i21 & (-458753) : i21;
                                    if ((i11 & 64) != 0) {
                                        i26 &= -3670017;
                                    }
                                    q3Var3 = q3Var;
                                    nVar4 = nVar2;
                                    pVar5 = pVarB;
                                    qVar3 = qVarA;
                                    i1Var3 = i1VarC;
                                    m3Var3 = m3VarD;
                                    i22 = i26;
                                    f12 = fB;
                                }
                                oVarP.T();
                                if (x0.y.L()) {
                                    x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                                }
                                t2.__NativeAlias_x2_2a5bd0 x2VarE = v3.e(w0.e.f21407a.b(), oVarP, 6);
                                t2.__NativeAlias_x2_2a5bd0 x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                                k1.e.b bVarI = k1.e.f13092a.i();
                                aVar = f3.i.f9992q;
                                if (!f3.i.o(f12, aVar.c()) || f3.i.o(f12, aVar.b())) {
                                    fB2 = n3.f18807a.b();
                                } else {
                                    fB2 = f12;
                                }
                                int i27 = i22 << 12;
                                oVar2 = oVarP;
                                l(nVar4, pVar3, x2VarE, null, x2VarA, bVarI, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i27) | (29360128 & i27) | (i27 & 1879048192), (i22 >> 18) & 126, 0);
                                if (x0.y.L()) {
                                    x0.y.T();
                                }
                                f11 = f12;
                                nVar3 = nVar4;
                                pVar4 = pVar5;
                                qVar2 = qVar3;
                                i1Var2 = i1Var3;
                                m3Var2 = m3Var3;
                                q3Var2 = q3Var3;
                            } else {
                                oVar2 = oVarP;
                                oVar2.z();
                                nVar3 = nVar2;
                                pVar4 = pVarB;
                                qVar2 = qVarA;
                                f11 = fB;
                                i1Var2 = i1VarC;
                                m3Var2 = m3VarD;
                                q3Var2 = q3Var;
                            }
                            g4VarW = oVar2.w();
                            if (g4VarW != null) {
                                g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                            }
                        }
                        i12 |= 12582912;
                        i21 = i12;
                        if ((i12 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (oVarP.C(z10, i21 & 1)) {
                            oVarP.o();
                            if ((i10 & 1) != 0) {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            } else {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            }
                            oVarP.T();
                            if (x0.y.L()) {
                                x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                            }
                            t2.__NativeAlias_x2_2a5bd0 x2VarE2 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                            t2.__NativeAlias_x2_2a5bd0 x2VarA2 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            k1.e.b bVarI2 = k1.e.f13092a.i();
                            aVar = f3.i.f9992q;
                            if (f3.i.o(f12, aVar.c())) {
                                fB2 = n3.f18807a.b();
                            } else {
                                fB2 = n3.f18807a.b();
                            }
                            int i28 = i22 << 12;
                            oVar2 = oVarP;
                            l(nVar4, pVar3, x2VarE2, null, x2VarA2, bVarI2, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i28) | (29360128 & i28) | (i28 & 1879048192), (i22 >> 18) & 126, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                            f11 = f12;
                            nVar3 = nVar4;
                            pVar4 = pVar5;
                            qVar2 = qVar3;
                            i1Var2 = i1Var3;
                            m3Var2 = m3Var3;
                            q3Var2 = q3Var3;
                        } else {
                            oVar2 = oVarP;
                            oVar2.z();
                            nVar3 = nVar2;
                            pVar4 = pVarB;
                            qVar2 = qVarA;
                            f11 = fB;
                            i1Var2 = i1VarC;
                            m3Var2 = m3VarD;
                            q3Var2 = q3Var;
                        }
                        g4VarW = oVar2.w();
                        if (g4VarW != null) {
                            g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                        }
                    }
                    i12 |= 24576;
                    fB = f10;
                    if ((196608 & i10) == 0) {
                        i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    } else {
                        i1VarC = i1Var;
                    }
                    if ((1572864 & i10) == 0) {
                        int i25;
                        if ((i11 & 64) == 0) {
                            m3VarD = m3Var;
                            i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                        } else {
                            m3VarD = m3Var;
                            i25 = 524288;
                        }
                        i12 |= i25;
                    } else {
                        m3VarD = m3Var;
                    }
                    i19 = i11 & Uuid.SIZE_BITS;
                    if (i19 != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.U(q3Var)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (oVarP.C(z10, i21 & 1)) {
                            oVarP.o();
                            if ((i10 & 1) != 0) {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            } else {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            }
                            oVarP.T();
                            if (x0.y.L()) {
                                x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                            }
                            t2.__NativeAlias_x2_2a5bd0 x2VarE3 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                            t2.__NativeAlias_x2_2a5bd0 x2VarA3 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            k1.e.b bVarI3 = k1.e.f13092a.i();
                            aVar = f3.i.f9992q;
                            if (f3.i.o(f12, aVar.c())) {
                                fB2 = n3.f18807a.b();
                            } else {
                                fB2 = n3.f18807a.b();
                            }
                            int i29 = i22 << 12;
                            oVar2 = oVarP;
                            l(nVar4, pVar3, x2VarE3, null, x2VarA3, bVarI3, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i29) | (29360128 & i29) | (i29 & 1879048192), (i22 >> 18) & 126, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                            f11 = f12;
                            nVar3 = nVar4;
                            pVar4 = pVar5;
                            qVar2 = qVar3;
                            i1Var2 = i1Var3;
                            m3Var2 = m3Var3;
                            q3Var2 = q3Var3;
                        } else {
                            oVar2 = oVarP;
                            oVar2.z();
                            nVar3 = nVar2;
                            pVar4 = pVarB;
                            qVar2 = qVarA;
                            f11 = fB;
                            i1Var2 = i1VarC;
                            m3Var2 = m3VarD;
                            q3Var2 = q3Var;
                        }
                        g4VarW = oVar2.w();
                        if (g4VarW != null) {
                            g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                        }
                    }
                    i12 |= 12582912;
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE4 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA4 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI4 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i210 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE4, null, x2VarA4, bVarI4, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i210) | (29360128 & i210) | (i210 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }

        private void part4(int i24) {
                if ((i10 & 3072) == 0) {
                    qVarA = qVar;
                    if (oVarP.l(qVarA)) {
                        i16 = 2048;
                    } else {
                        i16 = Spliterator.IMMUTABLE;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        fB = f10;
                        if (oVarP.h(fB)) {
                            i18 = Spliterator.SUBSIZED;
                        } else {
                            i18 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        i12 |= i18;
                    }
                    if ((196608 & i10) == 0) {
                        i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    } else {
                        i1VarC = i1Var;
                    }
                    if ((1572864 & i10) == 0) {
                        int i25;
                        if ((i11 & 64) == 0) {
                            m3VarD = m3Var;
                            i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                        } else {
                            m3VarD = m3Var;
                            i25 = 524288;
                        }
                        i12 |= i25;
                    } else {
                        m3VarD = m3Var;
                    }
                    i19 = i11 & Uuid.SIZE_BITS;
                    if (i19 != 0) {
                        if ((i10 & 12582912) == 0) {
                            if (oVarP.U(q3Var)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (oVarP.C(z10, i21 & 1)) {
                            oVarP.o();
                            if ((i10 & 1) != 0) {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            } else {
                                if (i24 != 0) {
                                    nVar4 = k1.n.f13140a;
                                } else {
                                    nVar4 = nVar2;
                                }
                                if (i13 != 0) {
                                    pVarB = q.f18846a.b();
                                }
                                if (i15 != 0) {
                                    qVarA = q.f18846a.a();
                                }
                                if (i17 != 0) {
                                    fB = n3.f18807a.b();
                                }
                                if ((i11 & 32) != 0) {
                                    i22 = i21 & (-458753);
                                    i1VarC = n3.f18807a.c(oVarP, 6);
                                } else {
                                    i22 = i21;
                                }
                                if ((i11 & 64) != 0) {
                                    i22 &= -3670017;
                                    m3VarD = n3.f18807a.d(oVarP, 6);
                                }
                                if (i19 != 0) {
                                    q3Var3 = null;
                                } else {
                                    q3Var3 = q3Var;
                                }
                                pVar5 = pVarB;
                                qVar3 = qVarA;
                                f12 = fB;
                                i1Var3 = i1VarC;
                                m3Var3 = m3VarD;
                            }
                            oVarP.T();
                            if (x0.y.L()) {
                                x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                            }
                            t2.__NativeAlias_x2_2a5bd0 x2VarE17 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                            t2.__NativeAlias_x2_2a5bd0 x2VarA17 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            k1.e.b bVarI17 = k1.e.f13092a.i();
                            aVar = f3.i.f9992q;
                            if (f3.i.o(f12, aVar.c())) {
                                fB2 = n3.f18807a.b();
                            } else {
                                fB2 = n3.f18807a.b();
                            }
                            int i2113 = i22 << 12;
                            oVar2 = oVarP;
                            l(nVar4, pVar3, x2VarE17, null, x2VarA17, bVarI17, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2113) | (29360128 & i2113) | (i2113 & 1879048192), (i22 >> 18) & 126, 0);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                            f11 = f12;
                            nVar3 = nVar4;
                            pVar4 = pVar5;
                            qVar2 = qVar3;
                            i1Var2 = i1Var3;
                            m3Var2 = m3Var3;
                            q3Var2 = q3Var3;
                        } else {
                            oVar2 = oVarP;
                            oVar2.z();
                            nVar3 = nVar2;
                            pVar4 = pVarB;
                            qVar2 = qVarA;
                            f11 = fB;
                            i1Var2 = i1VarC;
                            m3Var2 = m3VarD;
                            q3Var2 = q3Var;
                        }
                        g4VarW = oVar2.w();
                        if (g4VarW != null) {
                            g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                        }
                    }
                    i12 |= 12582912;
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE18 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA18 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI18 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i2114 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE18, null, x2VarA18, bVarI18, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2114) | (29360128 & i2114) | (i2114 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 24576;
                fB = f10;
                if ((196608 & i10) == 0) {
                    i1VarC = i1Var;
                                i12 |= (i11 & 32) == 0 && oVarP.U(i1VarC) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                } else {
                    i1VarC = i1Var;
                }
                if ((1572864 & i10) == 0) {
                    int i25;
                    if ((i11 & 64) == 0) {
                        m3VarD = m3Var;
                        i25 = oVarP.U(m3VarD) ? 1048576 : 524288;
                    } else {
                        m3VarD = m3Var;
                        i25 = 524288;
                    }
                    i12 |= i25;
                } else {
                    m3VarD = m3Var;
                }
                i19 = i11 & Uuid.SIZE_BITS;
                if (i19 != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (oVarP.U(q3Var)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (oVarP.C(z10, i21 & 1)) {
                        oVarP.o();
                        if ((i10 & 1) != 0) {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        } else {
                            if (i24 != 0) {
                                nVar4 = k1.n.f13140a;
                            } else {
                                nVar4 = nVar2;
                            }
                            if (i13 != 0) {
                                pVarB = q.f18846a.b();
                            }
                            if (i15 != 0) {
                                qVarA = q.f18846a.a();
                            }
                            if (i17 != 0) {
                                fB = n3.f18807a.b();
                            }
                            if ((i11 & 32) != 0) {
                                i22 = i21 & (-458753);
                                i1VarC = n3.f18807a.c(oVarP, 6);
                            } else {
                                i22 = i21;
                            }
                            if ((i11 & 64) != 0) {
                                i22 &= -3670017;
                                m3VarD = n3.f18807a.d(oVarP, 6);
                            }
                            if (i19 != 0) {
                                q3Var3 = null;
                            } else {
                                q3Var3 = q3Var;
                            }
                            pVar5 = pVarB;
                            qVar3 = qVarA;
                            f12 = fB;
                            i1Var3 = i1VarC;
                            m3Var3 = m3VarD;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                        }
                        t2.__NativeAlias_x2_2a5bd0 x2VarE19 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                        t2.__NativeAlias_x2_2a5bd0 x2VarA19 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        k1.e.b bVarI19 = k1.e.f13092a.i();
                        aVar = f3.i.f9992q;
                        if (f3.i.o(f12, aVar.c())) {
                            fB2 = n3.f18807a.b();
                        } else {
                            fB2 = n3.f18807a.b();
                        }
                        int i2115 = i22 << 12;
                        oVar2 = oVarP;
                        l(nVar4, pVar3, x2VarE19, null, x2VarA19, bVarI19, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2115) | (29360128 & i2115) | (i2115 & 1879048192), (i22 >> 18) & 126, 0);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        f11 = f12;
                        nVar3 = nVar4;
                        pVar4 = pVar5;
                        qVar2 = qVar3;
                        i1Var2 = i1Var3;
                        m3Var2 = m3Var3;
                        q3Var2 = q3Var3;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        nVar3 = nVar2;
                        pVar4 = pVarB;
                        qVar2 = qVarA;
                        f11 = fB;
                        i1Var2 = i1VarC;
                        m3Var2 = m3VarD;
                        q3Var2 = q3Var;
                    }
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                    }
                }
                i12 |= 12582912;
                i21 = i12;
                if ((i12 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (oVarP.C(z10, i21 & 1)) {
                    oVarP.o();
                    if ((i10 & 1) != 0) {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    } else {
                        if (i24 != 0) {
                            nVar4 = k1.n.f13140a;
                        } else {
                            nVar4 = nVar2;
                        }
                        if (i13 != 0) {
                            pVarB = q.f18846a.b();
                        }
                        if (i15 != 0) {
                            qVarA = q.f18846a.a();
                        }
                        if (i17 != 0) {
                            fB = n3.f18807a.b();
                        }
                        if ((i11 & 32) != 0) {
                            i22 = i21 & (-458753);
                            i1VarC = n3.f18807a.c(oVarP, 6);
                        } else {
                            i22 = i21;
                        }
                        if ((i11 & 64) != 0) {
                            i22 &= -3670017;
                            m3VarD = n3.f18807a.d(oVarP, 6);
                        }
                        if (i19 != 0) {
                            q3Var3 = null;
                        } else {
                            q3Var3 = q3Var;
                        }
                        pVar5 = pVarB;
                        qVar3 = qVarA;
                        f12 = fB;
                        i1Var3 = i1VarC;
                        m3Var3 = m3VarD;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(1784421840, i22, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                    }
                    t2.__NativeAlias_x2_2a5bd0 x2VarE110 = v3.e(w0.e.f21407a.b(), oVarP, 6);
                    t2.__NativeAlias_x2_2a5bd0 x2VarA110 = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    k1.e.b bVarI110 = k1.e.f13092a.i();
                    aVar = f3.i.f9992q;
                    if (f3.i.o(f12, aVar.c())) {
                        fB2 = n3.f18807a.b();
                    } else {
                        fB2 = n3.f18807a.b();
                    }
                    int i2116 = i22 << 12;
                    oVar2 = oVarP;
                    l(nVar4, pVar3, x2VarE110, null, x2VarA110, bVarI110, pVar5, qVar3, fB2, i1Var3, m3Var3, q3Var3, oVar2, ((i22 >> 3) & 14) | 224256 | ((i22 << 3) & 112) | (3670016 & i2116) | (29360128 & i2116) | (i2116 & 1879048192), (i22 >> 18) & 126, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    f11 = f12;
                    nVar3 = nVar4;
                    pVar4 = pVar5;
                    qVar2 = qVar3;
                    i1Var2 = i1Var3;
                    m3Var2 = m3Var3;
                    q3Var2 = q3Var3;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    nVar3 = nVar2;
                    pVar4 = pVarB;
                    qVar2 = qVarA;
                    f11 = fB;
                    i1Var2 = i1VarC;
                    m3Var2 = m3VarD;
                    q3Var2 = q3Var;
                }
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new a(pVar, nVar3, pVar4, qVar2, f11, i1Var2, m3Var2, q3Var2, i10, i11));
                }
            }
    }



    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(final k1.n nVar, final u0.g gVar, final long j10, final long j11, final long j12, final long j13, final l9.p pVar, final t2.__NativeAlias_x2_2a5bd0 x2Var, final l9.p pVar2, final t2.__NativeAlias_x2_2a5bd0 x2Var2, final l9.a aVar, final z.d.m mVar, k1.e.b bVar, final int i10, final boolean z10, final l9.p pVar3, final l9.p pVar4, final float f10, x0.o oVar, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        x0.o oVar2;
        k1.n.a aVar2;
        float f11;
        k1.n nVarA;
        boolean z11;
        k1.n nVarA2;
        x0.o oVarP = oVar.p(126395868);
        if ((i11 & 6) == 0) {
            i13 = (oVarP.U(nVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= ((i11 & 64) == 0 ? oVarP.U(gVar) : oVarP.l(gVar)) ? 32 : 16;
        }
        int i18 = i11 & 384;
        int i19 = Uuid.SIZE_BITS;
        if (i18 == 0) {
            i13 |= oVarP.j(j10) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        int i20 = i11 & 3072;
        int i21 = Spliterator.IMMUTABLE;
        if (i20 == 0) {
            i14 = i13 | (oVarP.j(j11) ? 2048 : Spliterator.IMMUTABLE);
        } else {
            i14 = i13;
        }
        int i22 = i11 & 24576;
        int i23 = Spliterator.SUBSIZED;
        if (i22 == 0) {
            i14 |= oVarP.j(j12) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        int i24 = i11 & 196608;
        int i25 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
        if (i24 == 0) {
            i14 |= oVarP.j(j13) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= oVarP.l(pVar) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i15 = 12582912;
            i14 |= oVarP.U(x2Var) ? 8388608 : 4194304;
        } else {
            i15 = 12582912;
        }
        if ((i11 & 100663296) == 0) {
            i14 |= oVarP.l(pVar2) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i14 |= oVarP.U(x2Var2) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i16 = i12 | (oVarP.l(aVar) ? 4 : 2);
        } else {
            i16 = i12;
        }
        if ((i12 & 48) == 0) {
            i16 |= oVarP.U(mVar) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            if (oVarP.U(bVar)) {
                i19 = Spliterator.NONNULL;
            }
            i16 |= i19;
        }
        if ((i12 & 3072) == 0) {
            i17 = i10;
            if (oVarP.i(i17)) {
                i21 = 2048;
            }
            i16 |= i21;
        } else {
            i17 = i10;
        }
        if ((i12 & 24576) == 0) {
            if (!oVarP.c(z10)) {
                i23 = ConstantsKt.DEFAULT_BUFFER_SIZE;
            }
            i16 |= i23;
        }
        if ((i12 & 196608) == 0) {
            if (oVarP.l(pVar3)) {
                i25 = 131072;
            }
            i16 |= i25;
        }
        if ((i12 & 1572864) == 0) {
            i16 |= oVarP.l(pVar4) ? 1048576 : 524288;
        }
        if ((i12 & i15) == 0) {
            i16 |= oVarP.h(f10) ? 8388608 : 4194304;
        }
        int i26 = i16;
        if (oVarP.C(((i14 & 306783379) == 306783378 && (4793491 & i26) == 4793490) ? false : true, i14 & 1)) {
            if (x0.y.L()) {
                x0.y.U(126395868, i14, i26, "androidx.compose.material3.TopAppBarLayout (AppBar.kt:2994)");
            }
            int i27 = i26 & 896;
            boolean z12 = ((i14 & 112) == 32 || ((i14 & 64) != 0 && oVarP.U(gVar))) | ((i26 & 112) == 32) | (i27 == 256) | ((i26 & 7168) == 2048) | ((29360128 & i26) == 8388608);
            Object objG = oVarP.g();
            if (z12 || objG == x0.o.f22761a.a()) {
                p3 p3Var = new p3(gVar, mVar, bVar, i17, f10, null);
                oVarP.L(p3Var);
                objG = p3Var;
            }
            p3 p3Var2 = (p3) objG;
            int iA = x0.i.a(oVarP, 0);
            x0.k0 k0VarG = oVarP.G();
            k1.n nVarE = k1.k.e(oVarP, nVar);
            j2.g.a aVar3 = j2.g.f12423f;
            l9.a aVarA = aVar3.a();
            if (!c.j0.a(oVarP.u())) {
                x0.i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, p3Var2, aVar3.c());
            r5.b(oVarA, k0VarG, aVar3.e());
            l9.p pVarB = aVar3.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar3.d());
            k1.n.a aVar4 = k1.n.f13140a;
            k1.n nVarB = androidx.compose.ui.layout.h.b(aVar4, "navigationIcon");
            float f12 = f18620j;
            k1.n nVarQ = androidx.compose.foundation.layout.g.q(nVarB, f12, 0.0f, 0.0f, 0.0f, 14, null);
            k1.e.a aVar5 = k1.e.f13092a;
            h2.d0 d0VarI = z.j.i(aVar5.m(), false);
            int iA2 = x0.i.a(oVarP, 0);
            x0.k0 k0VarG2 = oVarP.G();
            k1.n nVarE2 = k1.k.e(oVarP, nVarQ);
            l9.a aVarA2 = aVar3.a();
            if (!c.j0.a(oVarP.u())) {
                x0.i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA2);
            } else {
                oVarP.I();
            }
            x0.o oVarA2 = r5.a(oVarP);
            r5.b(oVarA2, d0VarI, aVar3.c());
            r5.b(oVarA2, k0VarG2, aVar3.e());
            l9.p pVarB2 = aVar3.b();
            if (oVarA2.m() || !m9.t.a(oVarA2.g(), Integer.valueOf(iA2))) {
                oVarA2.L(Integer.valueOf(iA2));
                oVarA2.r(Integer.valueOf(iA2), pVarB2);
            }
            r5.b(oVarA2, nVarE2, aVar3.d());
            z.o oVar3 = z.o.f24186a;
            x0.h3 h3VarD = __NativeAlias_s_f503cc.a().d(r1.o1.g(j10));
            int i28 = x0.h3.f22623i;
            x0.j0.c(h3VarD, pVar3, oVarP, ((i26 >> 12) & 112) | i28);
            oVarP.R();
            if (pVar2 != null) {
                oVarP.V(-1360720648);
                k1.n nVarO = androidx.compose.foundation.layout.g.o(androidx.compose.ui.layout.h.b(aVar4, "title"), f12, 0.0f, 2, null);
                if (z10) {
                    oVarP.V(510303260);
                    Object objG2 = oVarP.g();
                    if (objG2 == x0.o.f22761a.a()) {
                        objG2 = new l9.l() { // from class: t0.e
                            @Override // l9.l
                            public final Object m(Object obj) {
                                return j.p((q2.b0) obj);
                            }
                        };
                        oVarP.L(objG2);
                    }
                    nVarA2 = q2.q.a(aVar4, (l9.l) objG2);
                    oVarP.K();
                } else {
                    oVarP.V(510305197);
                    oVarP.K();
                    nVarA2 = aVar4;
                }
                k1.n nVarE3 = nVarO.e(nVarA2);
                z11 = (i26 & 14) == 4;
                Object objG3 = oVarP.g();
                if (z11 || objG3 == x0.o.f22761a.a()) {
                    objG3 = new l9.l() { // from class: t0.f
                        @Override // l9.l
                        public final Object m(Object obj) {
                            return j.q(aVar, (androidx.compose.ui.graphics.g) obj);
                        }
                    };
                    oVarP.L(objG3);
                }
                k1.n nVarA3 = androidx.compose.ui.graphics.f.a(nVarE3, (l9.l) objG3);
                h2.d0 d0VarA = z.__NativeAlias_p_395df8.a(z.d.f24073a.f(), bVar, oVarP, (i27 >> 3) & 112);
                int iA3 = x0.i.a(oVarP, 0);
                x0.k0 k0VarG3 = oVarP.G();
                k1.n nVarE4 = k1.k.e(oVarP, nVarA3);
                l9.a aVarA3 = aVar3.a();
                if (!c.j0.a(oVarP.u())) {
                    x0.i.d();
                }
                oVarP.s();
                if (oVarP.m()) {
                    oVarP.f(aVarA3);
                } else {
                    oVarP.I();
                }
                x0.o oVarA3 = r5.a(oVarP);
                r5.b(oVarA3, d0VarA, aVar3.c());
                r5.b(oVarA3, k0VarG3, aVar3.e());
                l9.p pVarB3 = aVar3.b();
                if (oVarA3.m() || !m9.t.a(oVarA3.g(), Integer.valueOf(iA3))) {
                    oVarA3.L(Integer.valueOf(iA3));
                    oVarA3.r(Integer.valueOf(iA3), pVarB3);
                }
                r5.b(oVarA3, nVarE4, aVar3.d());
                z.t tVar = z.t.f24222a;
                int i29 = i14 >> 18;
                int i30 = i14 >> 12;
                u0.m.b(j11, x2Var, pVar, oVarP, ((i14 >> 9) & 14) | (i29 & 112) | (i30 & 896));
                aVar2 = aVar4;
                f11 = f12;
                u0.m.b(j12, x2Var2, pVar2, oVarP, (i30 & 14) | ((i14 >> 24) & 112) | (i29 & 896));
                oVar2 = oVarP;
                oVar2.R();
                oVar2.K();
            } else {
                aVar2 = aVar4;
                f11 = f12;
                oVar2 = oVarP;
                oVar2.V(-1359701523);
                k1.n nVarO2 = androidx.compose.foundation.layout.g.o(androidx.compose.ui.layout.h.b(aVar2, "title"), f11, 0.0f, 2, null);
                if (z10) {
                    oVar2.V(510338172);
                    Object objG4 = oVar2.g();
                    if (objG4 == x0.o.f22761a.a()) {
                        objG4 = new l9.l() { // from class: t0.g
                            @Override // l9.l
                            public final Object m(Object obj) {
                                return j.r((q2.b0) obj);
                            }
                        };
                        oVar2.L(objG4);
                    }
                    nVarA = q2.q.a(aVar2, (l9.l) objG4);
                    oVar2.K();
                } else {
                    oVar2.V(510340109);
                    oVar2.K();
                    nVarA = aVar2;
                }
                k1.n nVarE5 = nVarO2.e(nVarA);
                z11 = (i26 & 14) == 4;
                Object objG5 = oVar2.g();
                if (z11 || objG5 == x0.o.f22761a.a()) {
                    objG5 = new l9.l() { // from class: t0.h
                        @Override // l9.l
                        public final Object m(Object obj) {
                            return j.s(aVar, (androidx.compose.ui.graphics.g) obj);
                        }
                    };
                    oVar2.L(objG5);
                }
                k1.n nVarA4 = androidx.compose.ui.graphics.f.a(nVarE5, (l9.l) objG5);
                h2.d0 d0VarI2 = z.j.i(aVar5.m(), false);
                int iA4 = x0.i.a(oVar2, 0);
                x0.k0 k0VarG4 = oVar2.G();
                k1.n nVarE6 = k1.k.e(oVar2, nVarA4);
                l9.a aVarA4 = aVar3.a();
                if (!c.j0.a(oVar2.u())) {
                    x0.i.d();
                }
                oVar2.s();
                if (oVar2.m()) {
                    oVar2.f(aVarA4);
                } else {
                    oVar2.I();
                }
                x0.o oVarA4 = r5.a(oVar2);
                r5.b(oVarA4, d0VarI2, aVar3.c());
                r5.b(oVarA4, k0VarG4, aVar3.e());
                l9.p pVarB4 = aVar3.b();
                if (oVarA4.m() || !m9.t.a(oVarA4.g(), Integer.valueOf(iA4))) {
                    oVarA4.L(Integer.valueOf(iA4));
                    oVarA4.r(Integer.valueOf(iA4), pVarB4);
                }
                r5.b(oVarA4, nVarE6, aVar3.d());
                u0.m.b(j11, x2Var, pVar, oVar2, ((i14 >> 9) & 14) | ((i14 >> 18) & 112) | ((i14 >> 12) & 896));
                oVar2.R();
                oVar2.K();
            }
            k1.n nVarQ2 = androidx.compose.foundation.layout.g.q(androidx.compose.ui.layout.h.b(aVar2, "actionIcons"), 0.0f, 0.0f, f11, 0.0f, 11, null);
            h2.d0 d0VarI3 = z.j.i(aVar5.m(), false);
            int iA5 = x0.i.a(oVar2, 0);
            x0.k0 k0VarG5 = oVar2.G();
            k1.n nVarE7 = k1.k.e(oVar2, nVarQ2);
            l9.a aVarA5 = aVar3.a();
            if (!c.j0.a(oVar2.u())) {
                x0.i.d();
            }
            oVar2.s();
            if (oVar2.m()) {
                oVar2.f(aVarA5);
            } else {
                oVar2.I();
            }
            x0.o oVarA5 = r5.a(oVar2);
            r5.b(oVarA5, d0VarI3, aVar3.c());
            r5.b(oVarA5, k0VarG5, aVar3.e());
            l9.p pVarB5 = aVar3.b();
            if (oVarA5.m() || !m9.t.a(oVarA5.g(), Integer.valueOf(iA5))) {
                oVarA5.L(Integer.valueOf(iA5));
                oVarA5.r(Integer.valueOf(iA5), pVarB5);
            }
            r5.b(oVarA5, nVarE7, aVar3.d());
            x0.j0.c(__NativeAlias_s_f503cc.a().d(r1.o1.g(j13)), pVar4, oVar2, ((i26 >> 15) & 112) | i28);
            oVar2.R();
            oVar2.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVar2 = oVarP;
            oVar2.z();
        }
        g4 g4VarW = oVar2.w();
        if (g4VarW != null) {
            final k1.e.b bVar3 = bVar;
            g4VarW.a(new l9.p() { // from class: t0.i
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j.t(nVar, gVar, j10, j11, j12, j13, pVar, x2Var, pVar2, x2Var2, aVar, mVar, bVar3, i10, z10, pVar3, pVar4, f10, i11, i12, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(q2.b0 b0Var) {
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 q(l9.a aVar, androidx.compose.ui.graphics.g gVar) {
        gVar.e(((Number) aVar.b()).floatValue());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 r(q2.b0 b0Var) {
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 s(l9.a aVar, androidx.compose.ui.graphics.g gVar) {
        gVar.e(((Number) aVar.b()).floatValue());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 t(k1.n nVar, u0.g gVar, long j10, long j11, long j12, long j13, l9.p pVar, t2.__NativeAlias_x2_2a5bd0 x2Var, l9.p pVar2, t2.__NativeAlias_x2_2a5bd0 x2Var2, l9.a aVar, z.d.m mVar, k1.e.b bVar, int i10, boolean z10, l9.p pVar3, l9.p pVar4, float f10, int i11, int i12, x0.o oVar, int i13) {
        o(nVar, gVar, j10, j11, j12, j13, pVar, x2Var, pVar2, x2Var2, aVar, mVar, bVar, i10, z10, pVar3, pVar4, f10, oVar, x0.l3.a(i11 | 1), x0.l3.a(i12));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 u(l9.p pVar, k1.n nVar, l9.p pVar2, l9.q qVar, float f10, z.i1 i1Var, m3 m3Var, q3 q3Var, int i10, int i11, x0.o oVar, int i12) {
        n(pVar, nVar, pVar2, qVar, f10, i1Var, m3Var, q3Var, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.n y(k1.n nVar, q3 q3Var) {
        if (q3Var != null) {
            q3Var.getState();
        }
        return nVar;
    }
}
