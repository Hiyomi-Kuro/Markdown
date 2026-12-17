package d0;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import x0.g4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m0.a f8751a = a.f8753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f8752b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements m0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8753a = new a();

        a() {
        }
    }

    static {
        float f10 = 40;
        f8752b = f3.j.a(f3.i.m(f10), f3.i.m(f10));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x0142  */
    /* JADX WARN: Code duplicated, block: B:112:0x0146  */
    /* JADX WARN: Code duplicated, block: B:114:0x0150  */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:117:0x0158  */
    /* JADX WARN: Code duplicated, block: B:120:0x0162  */
    /* JADX WARN: Code duplicated, block: B:122:0x0169  */
    /* JADX WARN: Code duplicated, block: B:124:0x016d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0177  */
    /* JADX WARN: Code duplicated, block: B:127:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x017f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0188  */
    /* JADX WARN: Code duplicated, block: B:133:0x018b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0191  */
    /* JADX WARN: Code duplicated, block: B:137:0x0199  */
    /* JADX WARN: Code duplicated, block: B:138:0x019c  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01be  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:153:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:170:0x0201  */
    /* JADX WARN: Code duplicated, block: B:174:0x0216  */
    /* JADX WARN: Code duplicated, block: B:178:0x0222  */
    /* JADX WARN: Code duplicated, block: B:181:0x022b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0232  */
    /* JADX WARN: Code duplicated, block: B:190:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0260  */
    /* JADX WARN: Code duplicated, block: B:193:0x0265  */
    /* JADX WARN: Code duplicated, block: B:195:0x0268  */
    /* JADX WARN: Code duplicated, block: B:197:0x026b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0274  */
    /* JADX WARN: Code duplicated, block: B:201:0x027d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0284  */
    /* JADX WARN: Code duplicated, block: B:204:0x0287  */
    /* JADX WARN: Code duplicated, block: B:205:0x0289  */
    /* JADX WARN: Code duplicated, block: B:208:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0291  */
    /* JADX WARN: Code duplicated, block: B:210:0x0293  */
    /* JADX WARN: Code duplicated, block: B:212:0x029b  */
    /* JADX WARN: Code duplicated, block: B:214:0x029f  */
    /* JADX WARN: Code duplicated, block: B:215:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:217:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:218:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:220:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:222:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:224:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:226:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:227:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:230:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:231:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:233:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:235:0x0308  */
    /* JADX WARN: Code duplicated, block: B:238:0x0316  */
    /* JADX WARN: Code duplicated, block: B:239:0x0321  */
    /* JADX WARN: Code duplicated, block: B:242:0x0331  */
    /* JADX WARN: Code duplicated, block: B:243:0x0356  */
    /* JADX WARN: Code duplicated, block: B:246:0x0385  */
    /* JADX WARN: Code duplicated, block: B:248:0x038b  */
    /* JADX WARN: Code duplicated, block: B:251:0x039e  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:255:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:257:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:261:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:264:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:265:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:269:0x03de  */
    /* JADX WARN: Code duplicated, block: B:272:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:274:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:277:0x043e  */
    /* JADX WARN: Code duplicated, block: B:280:0x0457  */
    /* JADX WARN: Code duplicated, block: B:283:0x0477  */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void e(final String str, final l9.l lVar, k1.n nVar, boolean z10, boolean z11, t2.__NativeAlias_x2_2a5bd0 x2Var, __NativeAlias_k1_98c4c2 k1Var, j1 j1Var, boolean z12, int i10, int i11, y2.h1 h1Var, l9.l lVar2, x.l lVar3, r1.d1 d1Var, l9.q qVar, x0.o oVar, final int i12, final int i13, final int i14) {
        int i15;
        k1.n nVar2 = nVar;
        int i16;
        int i17;
        boolean z13 = z10;
        int i18;
        int i19;
        int i20;
        boolean z14 = z11;
        int i21;
        int i22;
        t2.__NativeAlias_x2_2a5bd0 x2VarA;
        int i23;
        int i24;
        __NativeAlias_k1_98c4c2 k1VarA;
        int i25;
        int i26;
        j1 j1Var2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        boolean z15;
        x0.o oVar2;
        l9.q qVar2;
        j1 j1Var3;
        boolean z16;
        __NativeAlias_k1_98c4c2 k1Var2;
        boolean z17;
        t2.__NativeAlias_x2_2a5bd0 x2Var2;
        k1.n nVar3;
        boolean z18;
        y2.h1 h1Var2;
        l9.l lVar4;
        x.l lVar5;
        r1.d1 d1Var2;
        int i46;
        int i47;
        g4 g4VarW;
        j1 j1VarA;
        boolean z19;
        int i48;
        int i49;
        y2.h1 h1VarC;
        l9.l lVar6;
        x.l lVar7;
        j1 j1Var4;
        r1.d1 w3Var;
        l9.q qVarA;
        boolean z20;
        boolean z21;
        t2.__NativeAlias_x2_2a5bd0 x2Var3;
        k1.n nVar4;
        y2.h1 h1Var3;
        r1.d1 d1Var3;
        int i50;
        __NativeAlias_k1_98c4c2 k1Var3;
        l9.l lVar8;
        x.l lVar9;
        Object objG;
        Object objG2;
        x0.o.a aVar;
        x0.g2 g2Var;
        y2.w0 w0VarG;
        boolean zU;
        Object objG3;
        boolean z22;
        Object objG4;
        x0.g2 g2Var2;
        int i51;
        int i52;
        boolean zU2;
        Object objG5;
        x0.o oVarP = oVar.p(2026950908);
        if ((i14 & 1) != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i15 = (oVarP.U(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i14 & 2) != 0) {
            i15 |= 48;
        } else if ((i12 & 48) == 0) {
            i15 |= oVarP.l(lVar) ? 32 : 16;
        }
        int i53 = i14 & 4;
        if (i53 == 0) {
            if ((i12 & 384) == 0) {
                nVar2 = nVar;
                i15 |= oVarP.U(nVar2) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
            }
            i16 = i14 & 8;
            i17 = Spliterator.IMMUTABLE;
            if (i16 != 0) {
                if ((i12 & 3072) == 0) {
                    z13 = z10;
                    if (oVarP.c(z13)) {
                        i18 = 2048;
                    } else {
                        i18 = Spliterator.IMMUTABLE;
                    }
                    i15 |= i18;
                }
                i19 = i14 & 16;
                i20 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                if (i19 != 0) {
                    if ((i12 & 24576) == 0) {
                        z14 = z11;
                        if (oVarP.c(z14)) {
                            i21 = Spliterator.SUBSIZED;
                        } else {
                            i21 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        i15 |= i21;
                    }
                    i22 = i14 & 32;
                    if (i22 != 0) {
                        i15 |= 196608;
                        x2VarA = x2Var;
                    } else {
                        x2VarA = x2Var;
                        if ((i12 & 196608) == 0) {
                            if (oVarP.U(x2VarA)) {
                                i23 = 131072;
                            } else {
                                i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                            }
                            i15 |= i23;
                        }
                    }
                    i24 = i14 & 64;
                    if (i24 != 0) {
                        i15 |= 1572864;
                        k1VarA = k1Var;
                    } else {
                        k1VarA = k1Var;
                        if ((i12 & 1572864) == 0) {
                            if (oVarP.U(k1VarA)) {
                                i25 = 1048576;
                            } else {
                                i25 = 524288;
                            }
                            i15 |= i25;
                        }
                    }
                    i26 = i14 & Uuid.SIZE_BITS;
                    if (i26 != 0) {
                        i15 |= 12582912;
                        j1Var2 = j1Var;
                    } else {
                        j1Var2 = j1Var;
                        if ((i12 & 12582912) == 0) {
                            if (oVarP.U(j1Var2)) {
                                i27 = 8388608;
                            } else {
                                i27 = 4194304;
                            }
                            i15 |= i27;
                        }
                    }
                    i28 = i14 & Spliterator.NONNULL;
                    if (i28 != 0) {
                        i15 |= 100663296;
                    } else if ((i12 & 100663296) == 0) {
                        if (oVarP.c(z12)) {
                            i29 = 67108864;
                        } else {
                            i29 = 33554432;
                        }
                        i15 |= i29;
                    }
                    if ((i12 & 805306368) != 0) {
                        i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
                    }
                    i30 = i14 & Spliterator.IMMUTABLE;
                    if (i30 != 0) {
                        i31 = i13 | 6;
                    } else if ((i13 & 6) == 0) {
                        if (oVarP.i(i11)) {
                            i32 = 4;
                        } else {
                            i32 = 2;
                        }
                        i31 = i13 | i32;
                    } else {
                        i31 = i13;
                    }
                    i33 = i14 & 2048;
                    if (i33 != 0) {
                        i31 |= 48;
                    } else if ((i13 & 48) != 0) {
                        if (oVarP.U(h1Var)) {
                            i34 = 32;
                        } else {
                            i34 = 16;
                        }
                        i31 |= i34;
                    }
                    i35 = i31;
                    i36 = i14 & 4096;
                    if (i36 != 0) {
                        i37 = i35 | 384;
                    } else if ((i13 & 384) == 0) {
                        if (oVarP.l(lVar2)) {
                            i38 = Spliterator.NONNULL;
                        } else {
                            i38 = Uuid.SIZE_BITS;
                        }
                        i37 = i35 | i38;
                    } else {
                        i37 = i35;
                    }
                    i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
                    if (i39 != 0) {
                        i41 = i37 | 3072;
                    } else {
                        i40 = i37;
                        if ((i13 & 3072) == 0) {
                            if (oVarP.U(lVar3)) {
                                i17 = 2048;
                            }
                            i41 = i40 | i17;
                        } else {
                            i41 = i40;
                        }
                    }
                    i42 = i14 & Spliterator.SUBSIZED;
                    if (i42 != 0) {
                        i43 = i41;
                        if ((i13 & 24576) == 0) {
                            if (oVarP.U(d1Var)) {
                                i20 = Spliterator.SUBSIZED;
                            }
                            i43 |= i20;
                        }
                        i44 = i14 & 32768;
                        if (i44 != 0) {
                            i43 |= 196608;
                        } else if ((i13 & 196608) == 0) {
                            i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i45 = i43;
                        if ((i15 & 306783379) == 306783378 || (74899 & i45) != 74898) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (oVarP.C(z15, i15 & 1)) {
                            oVarP.o();
                            if ((i12 & 1) != 0 || oVarP.H()) {
                                if (i53 != 0) {
                                    nVar2 = k1.n.f13140a;
                                }
                                if (i16 != 0) {
                                    z13 = true;
                                }
                                if (i19 != 0) {
                                    z14 = false;
                                }
                                if (i22 != 0) {
                                    x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                                }
                                if (i24 != 0) {
                                    k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                                }
                                if (i26 != 0) {
                                    j1VarA = j1.f8697g.a();
                                } else {
                                    j1VarA = j1Var2;
                                }
                                if (i28 != 0) {
                                    z19 = false;
                                } else {
                                    z19 = z12;
                                }
                                if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    if (z19) {
                                        i48 = 1;
                                    } else {
                                        i48 = IntCompanionObject.MAX_VALUE;
                                    }
                                    i15 &= -1879048193;
                                } else {
                                    i48 = i10;
                                }
                                if (i30 != 0) {
                                    i49 = 1;
                                } else {
                                    i49 = i11;
                                }
                                if (i33 != 0) {
                                    h1VarC = y2.h1.f23475a.c();
                                } else {
                                    h1VarC = h1Var;
                                }
                                if (i36 != 0) {
                                    objG = oVarP.g();
                                    if (objG == x0.o.f22761a.a()) {
                                        objG = new d0.i();
                                        oVarP.L(objG);
                                    }
                                    lVar6 = (l9.l) objG;
                                } else {
                                    lVar6 = lVar2;
                                }
                                if (i39 != 0) {
                                    lVar7 = null;
                                } else {
                                    lVar7 = lVar3;
                                }
                                j1Var4 = j1VarA;
                                if (i42 != 0) {
                                    w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                                } else {
                                    w3Var = d1Var;
                                }
                                if (i44 != 0) {
                                    qVarA = s.f8908a.a();
                                } else {
                                    qVarA = qVar;
                                }
                                z20 = z19;
                                i10 = i48;
                                i11 = i49;
                                z21 = z14;
                                x2Var3 = x2VarA;
                                nVar4 = nVar2;
                                h1Var3 = h1VarC;
                                d1Var3 = w3Var;
                                i50 = i15;
                                k1Var3 = k1VarA;
                                lVar8 = lVar6;
                                lVar9 = lVar7;
                            } else {
                                oVarP.z();
                                if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                    i15 &= -1879048193;
                                }
                                z20 = z12;
                                i10 = i10;
                                i11 = i11;
                                h1Var3 = h1Var;
                                qVarA = qVar;
                                j1Var4 = j1Var2;
                                k1Var3 = k1VarA;
                                z21 = z14;
                                x2Var3 = x2VarA;
                                nVar4 = nVar2;
                                lVar9 = lVar3;
                                d1Var3 = d1Var;
                                i50 = i15;
                                lVar8 = lVar2;
                            }
                            oVarP.T();
                            if (x0.y.L()) {
                                x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                            }
                            objG2 = oVarP.g();
                            aVar = x0.o.f22761a;
                            if (objG2 == aVar.a()) {
                                x0.g2 g2VarC = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                                oVarP.L(g2VarC);
                                objG2 = g2VarC;
                            }
                            g2Var = (x0.g2) objG2;
                            w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                            zU = oVarP.U(w0VarG);
                            l9.l lVar10 = lVar8;
                            objG3 = oVarP.g();
                            k1.n nVar5 = nVar4;
                            if (zU || objG3 == aVar.a()) {
                                objG3 = new d0.j(w0VarG, g2Var);
                                oVarP.L(objG3);
                            }
                            x0.b1.e((l9.a) objG3, oVarP, 0);
                            if ((i50 & 14) == 4) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            objG4 = oVarP.g();
                            if (z22 || objG4 == aVar.a()) {
                                objG4 = x0.a5.f(str, x0.a5.n());
                                oVarP.L(objG4);
                            }
                            g2Var2 = (x0.g2) objG4;
                            y2.t tVarG = k1Var3.g(z20);
                            boolean z23 = !z20;
                            if (z20) {
                                i51 = 1;
                            } else {
                                i51 = i11;
                            }
                            if (z20) {
                                i52 = 1;
                            } else {
                                i52 = i10;
                            }
                            __NativeAlias_k1_98c4c2 k1Var4 = k1Var3;
                            zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                            objG5 = oVarP.g();
                            if (zU2 || objG5 == aVar.a()) {
                                objG5 = new d0.k(lVar, g2Var, g2Var2);
                                oVarP.L(objG5);
                            }
                            int i54 = i45 << 9;
                            oVar2 = oVarP;
                            boolean z24 = z13;
                            r0.q(w0VarG, (l9.l) objG5, nVar5, x2Var3, h1Var3, lVar10, lVar9, d1Var3, z23, i52, i51, tVarG, j1Var4, z24, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i54) | (458752 & i54) | (3670016 & i54) | (i54 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                            if (x0.y.L()) {
                                x0.y.T();
                            }
                            x2Var2 = x2Var3;
                            lVar5 = lVar9;
                            d1Var2 = d1Var3;
                            z16 = z24;
                            z17 = z21;
                            qVar2 = qVarA;
                            k1Var2 = k1Var4;
                            z18 = z20;
                            nVar3 = nVar5;
                            h1Var2 = h1Var3;
                            lVar4 = lVar10;
                            j1Var3 = j1Var4;
                        } else {
                            oVar2 = oVarP;
                            oVar2.z();
                            qVar2 = qVar;
                            j1Var3 = j1Var2;
                            z16 = z13;
                            k1Var2 = k1VarA;
                            z17 = z14;
                            x2Var2 = x2VarA;
                            nVar3 = nVar2;
                            z18 = z12;
                            h1Var2 = h1Var;
                            lVar4 = lVar2;
                            lVar5 = lVar3;
                            d1Var2 = d1Var;
                        }
                        i46 = i10;
                        i47 = i11;
                        g4VarW = oVar2.w();
                        if (g4VarW != null) {
                            g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                        }
                    }
                    i43 = i41 | 24576;
                    i44 = i14 & 32768;
                    if (i44 != 0) {
                        i43 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i45 = i43;
                    if ((i15 & 306783379) == 306783378) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (oVarP.C(z15, i15 & 1)) {
                        oVarP.o();
                        if ((i12 & 1) != 0) {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        } else {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objG2 = oVarP.g();
                        aVar = x0.o.f22761a;
                        if (objG2 == aVar.a()) {
                            x0.g2 g2VarC2 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                            oVarP.L(g2VarC2);
                            objG2 = g2VarC2;
                        }
                        g2Var = (x0.g2) objG2;
                        w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                        zU = oVarP.U(w0VarG);
                        l9.l lVar11 = lVar8;
                        objG3 = oVarP.g();
                        k1.n nVar6 = nVar4;
                        if (zU) {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        } else {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        }
                        x0.b1.e((l9.a) objG3, oVarP, 0);
                        if ((i50 & 14) == 4) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        objG4 = oVarP.g();
                        if (z22) {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        } else {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        }
                        g2Var2 = (x0.g2) objG4;
                        y2.t tVarG2 = k1Var3.g(z20);
                        boolean z25 = !z20;
                        if (z20) {
                            i51 = 1;
                        } else {
                            i51 = i11;
                        }
                        if (z20) {
                            i52 = 1;
                        } else {
                            i52 = i10;
                        }
                        __NativeAlias_k1_98c4c2 k1Var5 = k1Var3;
                        zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                        objG5 = oVarP.g();
                        if (zU2) {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        } else {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        }
                        int i55 = i45 << 9;
                        oVar2 = oVarP;
                        boolean z26 = z13;
                        r0.q(w0VarG, (l9.l) objG5, nVar6, x2Var3, h1Var3, lVar11, lVar9, d1Var3, z25, i52, i51, tVarG2, j1Var4, z26, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i55) | (458752 & i55) | (3670016 & i55) | (i55 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        x2Var2 = x2Var3;
                        lVar5 = lVar9;
                        d1Var2 = d1Var3;
                        z16 = z26;
                        z17 = z21;
                        qVar2 = qVarA;
                        k1Var2 = k1Var5;
                        z18 = z20;
                        nVar3 = nVar6;
                        h1Var2 = h1Var3;
                        lVar4 = lVar11;
                        j1Var3 = j1Var4;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        qVar2 = qVar;
                        j1Var3 = j1Var2;
                        z16 = z13;
                        k1Var2 = k1VarA;
                        z17 = z14;
                        x2Var2 = x2VarA;
                        nVar3 = nVar2;
                        z18 = z12;
                        h1Var2 = h1Var;
                        lVar4 = lVar2;
                        lVar5 = lVar3;
                        d1Var2 = d1Var;
                    }
                    i46 = i10;
                    i47 = i11;
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                    }
                }
                i15 |= 24576;
                z14 = z11;
                i22 = i14 & 32;
                if (i22 != 0) {
                    i15 |= 196608;
                    x2VarA = x2Var;
                } else {
                    x2VarA = x2Var;
                    if ((i12 & 196608) == 0) {
                        if (oVarP.U(x2VarA)) {
                            i23 = 131072;
                        } else {
                            i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i14 & 64;
                if (i24 != 0) {
                    i15 |= 1572864;
                    k1VarA = k1Var;
                } else {
                    k1VarA = k1Var;
                    if ((i12 & 1572864) == 0) {
                        if (oVarP.U(k1VarA)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i15 |= i25;
                    }
                }
                i26 = i14 & Uuid.SIZE_BITS;
                if (i26 != 0) {
                    i15 |= 12582912;
                    j1Var2 = j1Var;
                } else {
                    j1Var2 = j1Var;
                    if ((i12 & 12582912) == 0) {
                        if (oVarP.U(j1Var2)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i15 |= i27;
                    }
                }
                i28 = i14 & Spliterator.NONNULL;
                if (i28 != 0) {
                    i15 |= 100663296;
                } else if ((i12 & 100663296) == 0) {
                    if (oVarP.c(z12)) {
                        i29 = 67108864;
                    } else {
                        i29 = 33554432;
                    }
                    i15 |= i29;
                }
                if ((i12 & 805306368) != 0) {
                    i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
                }
                i30 = i14 & Spliterator.IMMUTABLE;
                if (i30 != 0) {
                    i31 = i13 | 6;
                } else if ((i13 & 6) == 0) {
                    if (oVarP.i(i11)) {
                        i32 = 4;
                    } else {
                        i32 = 2;
                    }
                    i31 = i13 | i32;
                } else {
                    i31 = i13;
                }
                i33 = i14 & 2048;
                if (i33 != 0) {
                    i31 |= 48;
                } else if ((i13 & 48) != 0) {
                    if (oVarP.U(h1Var)) {
                        i34 = 32;
                    } else {
                        i34 = 16;
                    }
                    i31 |= i34;
                }
                i35 = i31;
                i36 = i14 & 4096;
                if (i36 != 0) {
                    i37 = i35 | 384;
                } else if ((i13 & 384) == 0) {
                    if (oVarP.l(lVar2)) {
                        i38 = Spliterator.NONNULL;
                    } else {
                        i38 = Uuid.SIZE_BITS;
                    }
                    i37 = i35 | i38;
                } else {
                    i37 = i35;
                }
                i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i41 = i37 | 3072;
                } else {
                    i40 = i37;
                    if ((i13 & 3072) == 0) {
                        if (oVarP.U(lVar3)) {
                            i17 = 2048;
                        }
                        i41 = i40 | i17;
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i14 & Spliterator.SUBSIZED;
                if (i42 != 0) {
                    i43 = i41;
                    if ((i13 & 24576) == 0) {
                        if (oVarP.U(d1Var)) {
                            i20 = Spliterator.SUBSIZED;
                        }
                        i43 |= i20;
                    }
                    i44 = i14 & 32768;
                    if (i44 != 0) {
                        i43 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i45 = i43;
                    if ((i15 & 306783379) == 306783378) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (oVarP.C(z15, i15 & 1)) {
                        oVarP.o();
                        if ((i12 & 1) != 0) {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        } else {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objG2 = oVarP.g();
                        aVar = x0.o.f22761a;
                        if (objG2 == aVar.a()) {
                            x0.g2 g2VarC3 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                            oVarP.L(g2VarC3);
                            objG2 = g2VarC3;
                        }
                        g2Var = (x0.g2) objG2;
                        w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                        zU = oVarP.U(w0VarG);
                        l9.l lVar12 = lVar8;
                        objG3 = oVarP.g();
                        k1.n nVar7 = nVar4;
                        if (zU) {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        } else {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        }
                        x0.b1.e((l9.a) objG3, oVarP, 0);
                        if ((i50 & 14) == 4) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        objG4 = oVarP.g();
                        if (z22) {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        } else {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        }
                        g2Var2 = (x0.g2) objG4;
                        y2.t tVarG3 = k1Var3.g(z20);
                        boolean z27 = !z20;
                        if (z20) {
                            i51 = 1;
                        } else {
                            i51 = i11;
                        }
                        if (z20) {
                            i52 = 1;
                        } else {
                            i52 = i10;
                        }
                        __NativeAlias_k1_98c4c2 k1Var6 = k1Var3;
                        zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                        objG5 = oVarP.g();
                        if (zU2) {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        } else {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        }
                        int i56 = i45 << 9;
                        oVar2 = oVarP;
                        boolean z28 = z13;
                        r0.q(w0VarG, (l9.l) objG5, nVar7, x2Var3, h1Var3, lVar12, lVar9, d1Var3, z27, i52, i51, tVarG3, j1Var4, z28, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i56) | (458752 & i56) | (3670016 & i56) | (i56 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        x2Var2 = x2Var3;
                        lVar5 = lVar9;
                        d1Var2 = d1Var3;
                        z16 = z28;
                        z17 = z21;
                        qVar2 = qVarA;
                        k1Var2 = k1Var6;
                        z18 = z20;
                        nVar3 = nVar7;
                        h1Var2 = h1Var3;
                        lVar4 = lVar12;
                        j1Var3 = j1Var4;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        qVar2 = qVar;
                        j1Var3 = j1Var2;
                        z16 = z13;
                        k1Var2 = k1VarA;
                        z17 = z14;
                        x2Var2 = x2VarA;
                        nVar3 = nVar2;
                        z18 = z12;
                        h1Var2 = h1Var;
                        lVar4 = lVar2;
                        lVar5 = lVar3;
                        d1Var2 = d1Var;
                    }
                    i46 = i10;
                    i47 = i11;
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                    }
                }
                i43 = i41 | 24576;
                i44 = i14 & 32768;
                if (i44 != 0) {
                    i43 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i45 = i43;
                if ((i15 & 306783379) == 306783378) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (oVarP.C(z15, i15 & 1)) {
                    oVarP.o();
                    if ((i12 & 1) != 0) {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    } else {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objG2 = oVarP.g();
                    aVar = x0.o.f22761a;
                    if (objG2 == aVar.a()) {
                        x0.g2 g2VarC4 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                        oVarP.L(g2VarC4);
                        objG2 = g2VarC4;
                    }
                    g2Var = (x0.g2) objG2;
                    w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                    zU = oVarP.U(w0VarG);
                    l9.l lVar13 = lVar8;
                    objG3 = oVarP.g();
                    k1.n nVar8 = nVar4;
                    if (zU) {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    } else {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    }
                    x0.b1.e((l9.a) objG3, oVarP, 0);
                    if ((i50 & 14) == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objG4 = oVarP.g();
                    if (z22) {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    } else {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    }
                    g2Var2 = (x0.g2) objG4;
                    y2.t tVarG4 = k1Var3.g(z20);
                    boolean z29 = !z20;
                    if (z20) {
                        i51 = 1;
                    } else {
                        i51 = i11;
                    }
                    if (z20) {
                        i52 = 1;
                    } else {
                        i52 = i10;
                    }
                    __NativeAlias_k1_98c4c2 k1Var7 = k1Var3;
                    zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                    objG5 = oVarP.g();
                    if (zU2) {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    } else {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    }
                    int i57 = i45 << 9;
                    oVar2 = oVarP;
                    boolean z210 = z13;
                    r0.q(w0VarG, (l9.l) objG5, nVar8, x2Var3, h1Var3, lVar13, lVar9, d1Var3, z29, i52, i51, tVarG4, j1Var4, z210, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i57) | (458752 & i57) | (3670016 & i57) | (i57 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    x2Var2 = x2Var3;
                    lVar5 = lVar9;
                    d1Var2 = d1Var3;
                    z16 = z210;
                    z17 = z21;
                    qVar2 = qVarA;
                    k1Var2 = k1Var7;
                    z18 = z20;
                    nVar3 = nVar8;
                    h1Var2 = h1Var3;
                    lVar4 = lVar13;
                    j1Var3 = j1Var4;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    qVar2 = qVar;
                    j1Var3 = j1Var2;
                    z16 = z13;
                    k1Var2 = k1VarA;
                    z17 = z14;
                    x2Var2 = x2VarA;
                    nVar3 = nVar2;
                    z18 = z12;
                    h1Var2 = h1Var;
                    lVar4 = lVar2;
                    lVar5 = lVar3;
                    d1Var2 = d1Var;
                }
                i46 = i10;
                i47 = i11;
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                }
            }
            i15 |= 3072;
            z13 = z10;
            i19 = i14 & 16;
            i20 = ConstantsKt.DEFAULT_BUFFER_SIZE;
            if (i19 != 0) {
                if ((i12 & 24576) == 0) {
                    z14 = z11;
                    if (oVarP.c(z14)) {
                        i21 = Spliterator.SUBSIZED;
                    } else {
                        i21 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i15 |= i21;
                }
                i22 = i14 & 32;
                if (i22 != 0) {
                    i15 |= 196608;
                    x2VarA = x2Var;
                } else {
                    x2VarA = x2Var;
                    if ((i12 & 196608) == 0) {
                        if (oVarP.U(x2VarA)) {
                            i23 = 131072;
                        } else {
                            i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i14 & 64;
                if (i24 != 0) {
                    i15 |= 1572864;
                    k1VarA = k1Var;
                } else {
                    k1VarA = k1Var;
                    if ((i12 & 1572864) == 0) {
                        if (oVarP.U(k1VarA)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i15 |= i25;
                    }
                }
                i26 = i14 & Uuid.SIZE_BITS;
                if (i26 != 0) {
                    i15 |= 12582912;
                    j1Var2 = j1Var;
                } else {
                    j1Var2 = j1Var;
                    if ((i12 & 12582912) == 0) {
                        if (oVarP.U(j1Var2)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i15 |= i27;
                    }
                }
                i28 = i14 & Spliterator.NONNULL;
                if (i28 != 0) {
                    i15 |= 100663296;
                } else if ((i12 & 100663296) == 0) {
                    if (oVarP.c(z12)) {
                        i29 = 67108864;
                    } else {
                        i29 = 33554432;
                    }
                    i15 |= i29;
                }
                if ((i12 & 805306368) != 0) {
                    i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
                }
                i30 = i14 & Spliterator.IMMUTABLE;
                if (i30 != 0) {
                    i31 = i13 | 6;
                } else if ((i13 & 6) == 0) {
                    if (oVarP.i(i11)) {
                        i32 = 4;
                    } else {
                        i32 = 2;
                    }
                    i31 = i13 | i32;
                } else {
                    i31 = i13;
                }
                i33 = i14 & 2048;
                if (i33 != 0) {
                    i31 |= 48;
                } else if ((i13 & 48) != 0) {
                    if (oVarP.U(h1Var)) {
                        i34 = 32;
                    } else {
                        i34 = 16;
                    }
                    i31 |= i34;
                }
                i35 = i31;
                i36 = i14 & 4096;
                if (i36 != 0) {
                    i37 = i35 | 384;
                } else if ((i13 & 384) == 0) {
                    if (oVarP.l(lVar2)) {
                        i38 = Spliterator.NONNULL;
                    } else {
                        i38 = Uuid.SIZE_BITS;
                    }
                    i37 = i35 | i38;
                } else {
                    i37 = i35;
                }
                i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i41 = i37 | 3072;
                } else {
                    i40 = i37;
                    if ((i13 & 3072) == 0) {
                        if (oVarP.U(lVar3)) {
                            i17 = 2048;
                        }
                        i41 = i40 | i17;
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i14 & Spliterator.SUBSIZED;
                if (i42 != 0) {
                    i43 = i41;
                    if ((i13 & 24576) == 0) {
                        if (oVarP.U(d1Var)) {
                            i20 = Spliterator.SUBSIZED;
                        }
                        i43 |= i20;
                    }
                    i44 = i14 & 32768;
                    if (i44 != 0) {
                        i43 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i45 = i43;
                    if ((i15 & 306783379) == 306783378) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (oVarP.C(z15, i15 & 1)) {
                        oVarP.o();
                        if ((i12 & 1) != 0) {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        } else {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objG2 = oVarP.g();
                        aVar = x0.o.f22761a;
                        if (objG2 == aVar.a()) {
                            x0.g2 g2VarC5 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                            oVarP.L(g2VarC5);
                            objG2 = g2VarC5;
                        }
                        g2Var = (x0.g2) objG2;
                        w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                        zU = oVarP.U(w0VarG);
                        l9.l lVar14 = lVar8;
                        objG3 = oVarP.g();
                        k1.n nVar9 = nVar4;
                        if (zU) {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        } else {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        }
                        x0.b1.e((l9.a) objG3, oVarP, 0);
                        if ((i50 & 14) == 4) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        objG4 = oVarP.g();
                        if (z22) {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        } else {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        }
                        g2Var2 = (x0.g2) objG4;
                        y2.t tVarG5 = k1Var3.g(z20);
                        boolean z211 = !z20;
                        if (z20) {
                            i51 = 1;
                        } else {
                            i51 = i11;
                        }
                        if (z20) {
                            i52 = 1;
                        } else {
                            i52 = i10;
                        }
                        __NativeAlias_k1_98c4c2 k1Var8 = k1Var3;
                        zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                        objG5 = oVarP.g();
                        if (zU2) {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        } else {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        }
                        int i58 = i45 << 9;
                        oVar2 = oVarP;
                        boolean z212 = z13;
                        r0.q(w0VarG, (l9.l) objG5, nVar9, x2Var3, h1Var3, lVar14, lVar9, d1Var3, z211, i52, i51, tVarG5, j1Var4, z212, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i58) | (458752 & i58) | (3670016 & i58) | (i58 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        x2Var2 = x2Var3;
                        lVar5 = lVar9;
                        d1Var2 = d1Var3;
                        z16 = z212;
                        z17 = z21;
                        qVar2 = qVarA;
                        k1Var2 = k1Var8;
                        z18 = z20;
                        nVar3 = nVar9;
                        h1Var2 = h1Var3;
                        lVar4 = lVar14;
                        j1Var3 = j1Var4;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        qVar2 = qVar;
                        j1Var3 = j1Var2;
                        z16 = z13;
                        k1Var2 = k1VarA;
                        z17 = z14;
                        x2Var2 = x2VarA;
                        nVar3 = nVar2;
                        z18 = z12;
                        h1Var2 = h1Var;
                        lVar4 = lVar2;
                        lVar5 = lVar3;
                        d1Var2 = d1Var;
                    }
                    i46 = i10;
                    i47 = i11;
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                    }
                }
                i43 = i41 | 24576;
                i44 = i14 & 32768;
                if (i44 != 0) {
                    i43 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i45 = i43;
                if ((i15 & 306783379) == 306783378) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (oVarP.C(z15, i15 & 1)) {
                    oVarP.o();
                    if ((i12 & 1) != 0) {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    } else {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objG2 = oVarP.g();
                    aVar = x0.o.f22761a;
                    if (objG2 == aVar.a()) {
                        x0.g2 g2VarC6 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                        oVarP.L(g2VarC6);
                        objG2 = g2VarC6;
                    }
                    g2Var = (x0.g2) objG2;
                    w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                    zU = oVarP.U(w0VarG);
                    l9.l lVar15 = lVar8;
                    objG3 = oVarP.g();
                    k1.n nVar10 = nVar4;
                    if (zU) {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    } else {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    }
                    x0.b1.e((l9.a) objG3, oVarP, 0);
                    if ((i50 & 14) == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objG4 = oVarP.g();
                    if (z22) {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    } else {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    }
                    g2Var2 = (x0.g2) objG4;
                    y2.t tVarG6 = k1Var3.g(z20);
                    boolean z213 = !z20;
                    if (z20) {
                        i51 = 1;
                    } else {
                        i51 = i11;
                    }
                    if (z20) {
                        i52 = 1;
                    } else {
                        i52 = i10;
                    }
                    __NativeAlias_k1_98c4c2 k1Var9 = k1Var3;
                    zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                    objG5 = oVarP.g();
                    if (zU2) {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    } else {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    }
                    int i59 = i45 << 9;
                    oVar2 = oVarP;
                    boolean z214 = z13;
                    r0.q(w0VarG, (l9.l) objG5, nVar10, x2Var3, h1Var3, lVar15, lVar9, d1Var3, z213, i52, i51, tVarG6, j1Var4, z214, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i59) | (458752 & i59) | (3670016 & i59) | (i59 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    x2Var2 = x2Var3;
                    lVar5 = lVar9;
                    d1Var2 = d1Var3;
                    z16 = z214;
                    z17 = z21;
                    qVar2 = qVarA;
                    k1Var2 = k1Var9;
                    z18 = z20;
                    nVar3 = nVar10;
                    h1Var2 = h1Var3;
                    lVar4 = lVar15;
                    j1Var3 = j1Var4;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    qVar2 = qVar;
                    j1Var3 = j1Var2;
                    z16 = z13;
                    k1Var2 = k1VarA;
                    z17 = z14;
                    x2Var2 = x2VarA;
                    nVar3 = nVar2;
                    z18 = z12;
                    h1Var2 = h1Var;
                    lVar4 = lVar2;
                    lVar5 = lVar3;
                    d1Var2 = d1Var;
                }
                i46 = i10;
                i47 = i11;
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                }
            }
            i15 |= 24576;
            z14 = z11;
            i22 = i14 & 32;
            if (i22 != 0) {
                i15 |= 196608;
                x2VarA = x2Var;
            } else {
                x2VarA = x2Var;
                if ((i12 & 196608) == 0) {
                    if (oVarP.U(x2VarA)) {
                        i23 = 131072;
                    } else {
                        i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i15 |= i23;
                }
            }
            i24 = i14 & 64;
            if (i24 != 0) {
                i15 |= 1572864;
                k1VarA = k1Var;
            } else {
                k1VarA = k1Var;
                if ((i12 & 1572864) == 0) {
                    if (oVarP.U(k1VarA)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i15 |= i25;
                }
            }
            i26 = i14 & Uuid.SIZE_BITS;
            if (i26 != 0) {
                i15 |= 12582912;
                j1Var2 = j1Var;
            } else {
                j1Var2 = j1Var;
                if ((i12 & 12582912) == 0) {
                    if (oVarP.U(j1Var2)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i15 |= i27;
                }
            }
            i28 = i14 & Spliterator.NONNULL;
            if (i28 != 0) {
                i15 |= 100663296;
            } else if ((i12 & 100663296) == 0) {
                if (oVarP.c(z12)) {
                    i29 = 67108864;
                } else {
                    i29 = 33554432;
                }
                i15 |= i29;
            }
            if ((i12 & 805306368) != 0) {
                i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
            }
            i30 = i14 & Spliterator.IMMUTABLE;
            if (i30 != 0) {
                i31 = i13 | 6;
            } else if ((i13 & 6) == 0) {
                if (oVarP.i(i11)) {
                    i32 = 4;
                } else {
                    i32 = 2;
                }
                i31 = i13 | i32;
            } else {
                i31 = i13;
            }
            i33 = i14 & 2048;
            if (i33 != 0) {
                i31 |= 48;
            } else if ((i13 & 48) != 0) {
                if (oVarP.U(h1Var)) {
                    i34 = 32;
                } else {
                    i34 = 16;
                }
                i31 |= i34;
            }
            i35 = i31;
            i36 = i14 & 4096;
            if (i36 != 0) {
                i37 = i35 | 384;
            } else if ((i13 & 384) == 0) {
                if (oVarP.l(lVar2)) {
                    i38 = Spliterator.NONNULL;
                } else {
                    i38 = Uuid.SIZE_BITS;
                }
                i37 = i35 | i38;
            } else {
                i37 = i35;
            }
            i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
            if (i39 != 0) {
                i41 = i37 | 3072;
            } else {
                i40 = i37;
                if ((i13 & 3072) == 0) {
                    if (oVarP.U(lVar3)) {
                        i17 = 2048;
                    }
                    i41 = i40 | i17;
                } else {
                    i41 = i40;
                }
            }
            i42 = i14 & Spliterator.SUBSIZED;
            if (i42 != 0) {
                i43 = i41;
                if ((i13 & 24576) == 0) {
                    if (oVarP.U(d1Var)) {
                        i20 = Spliterator.SUBSIZED;
                    }
                    i43 |= i20;
                }
                i44 = i14 & 32768;
                if (i44 != 0) {
                    i43 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i45 = i43;
                if ((i15 & 306783379) == 306783378) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (oVarP.C(z15, i15 & 1)) {
                    oVarP.o();
                    if ((i12 & 1) != 0) {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    } else {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objG2 = oVarP.g();
                    aVar = x0.o.f22761a;
                    if (objG2 == aVar.a()) {
                        x0.g2 g2VarC7 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                        oVarP.L(g2VarC7);
                        objG2 = g2VarC7;
                    }
                    g2Var = (x0.g2) objG2;
                    w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                    zU = oVarP.U(w0VarG);
                    l9.l lVar16 = lVar8;
                    objG3 = oVarP.g();
                    k1.n nVar11 = nVar4;
                    if (zU) {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    } else {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    }
                    x0.b1.e((l9.a) objG3, oVarP, 0);
                    if ((i50 & 14) == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objG4 = oVarP.g();
                    if (z22) {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    } else {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    }
                    g2Var2 = (x0.g2) objG4;
                    y2.t tVarG7 = k1Var3.g(z20);
                    boolean z215 = !z20;
                    if (z20) {
                        i51 = 1;
                    } else {
                        i51 = i11;
                    }
                    if (z20) {
                        i52 = 1;
                    } else {
                        i52 = i10;
                    }
                    __NativeAlias_k1_98c4c2 k1Var10 = k1Var3;
                    zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                    objG5 = oVarP.g();
                    if (zU2) {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    } else {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    }
                    int i510 = i45 << 9;
                    oVar2 = oVarP;
                    boolean z216 = z13;
                    r0.q(w0VarG, (l9.l) objG5, nVar11, x2Var3, h1Var3, lVar16, lVar9, d1Var3, z215, i52, i51, tVarG7, j1Var4, z216, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i510) | (458752 & i510) | (3670016 & i510) | (i510 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    x2Var2 = x2Var3;
                    lVar5 = lVar9;
                    d1Var2 = d1Var3;
                    z16 = z216;
                    z17 = z21;
                    qVar2 = qVarA;
                    k1Var2 = k1Var10;
                    z18 = z20;
                    nVar3 = nVar11;
                    h1Var2 = h1Var3;
                    lVar4 = lVar16;
                    j1Var3 = j1Var4;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    qVar2 = qVar;
                    j1Var3 = j1Var2;
                    z16 = z13;
                    k1Var2 = k1VarA;
                    z17 = z14;
                    x2Var2 = x2VarA;
                    nVar3 = nVar2;
                    z18 = z12;
                    h1Var2 = h1Var;
                    lVar4 = lVar2;
                    lVar5 = lVar3;
                    d1Var2 = d1Var;
                }
                i46 = i10;
                i47 = i11;
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                }
            }
            i43 = i41 | 24576;
            i44 = i14 & 32768;
            if (i44 != 0) {
                i43 |= 196608;
            } else if ((i13 & 196608) == 0) {
                i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            }
            i45 = i43;
            if ((i15 & 306783379) == 306783378) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (oVarP.C(z15, i15 & 1)) {
                oVarP.o();
                if ((i12 & 1) != 0) {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                } else {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objG2 = oVarP.g();
                aVar = x0.o.f22761a;
                if (objG2 == aVar.a()) {
                    x0.g2 g2VarC8 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                    oVarP.L(g2VarC8);
                    objG2 = g2VarC8;
                }
                g2Var = (x0.g2) objG2;
                w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                zU = oVarP.U(w0VarG);
                l9.l lVar17 = lVar8;
                objG3 = oVarP.g();
                k1.n nVar12 = nVar4;
                if (zU) {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                } else {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                }
                x0.b1.e((l9.a) objG3, oVarP, 0);
                if ((i50 & 14) == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objG4 = oVarP.g();
                if (z22) {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                } else {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                }
                g2Var2 = (x0.g2) objG4;
                y2.t tVarG8 = k1Var3.g(z20);
                boolean z217 = !z20;
                if (z20) {
                    i51 = 1;
                } else {
                    i51 = i11;
                }
                if (z20) {
                    i52 = 1;
                } else {
                    i52 = i10;
                }
                __NativeAlias_k1_98c4c2 k1Var11 = k1Var3;
                zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                objG5 = oVarP.g();
                if (zU2) {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                } else {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                }
                int i511 = i45 << 9;
                oVar2 = oVarP;
                boolean z218 = z13;
                r0.q(w0VarG, (l9.l) objG5, nVar12, x2Var3, h1Var3, lVar17, lVar9, d1Var3, z217, i52, i51, tVarG8, j1Var4, z218, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i511) | (458752 & i511) | (3670016 & i511) | (i511 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                if (x0.y.L()) {
                    x0.y.T();
                }
                x2Var2 = x2Var3;
                lVar5 = lVar9;
                d1Var2 = d1Var3;
                z16 = z218;
                z17 = z21;
                qVar2 = qVarA;
                k1Var2 = k1Var11;
                z18 = z20;
                nVar3 = nVar12;
                h1Var2 = h1Var3;
                lVar4 = lVar17;
                j1Var3 = j1Var4;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                qVar2 = qVar;
                j1Var3 = j1Var2;
                z16 = z13;
                k1Var2 = k1VarA;
                z17 = z14;
                x2Var2 = x2VarA;
                nVar3 = nVar2;
                z18 = z12;
                h1Var2 = h1Var;
                lVar4 = lVar2;
                lVar5 = lVar3;
                d1Var2 = d1Var;
            }
            i46 = i10;
            i47 = i11;
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
            }
        }
        i15 |= 384;
        nVar2 = nVar;
        i16 = i14 & 8;
        i17 = Spliterator.IMMUTABLE;
        if (i16 != 0) {
            if ((i12 & 3072) == 0) {
                z13 = z10;
                if (oVarP.c(z13)) {
                    i18 = 2048;
                } else {
                    i18 = Spliterator.IMMUTABLE;
                }
                i15 |= i18;
            }
            i19 = i14 & 16;
            i20 = ConstantsKt.DEFAULT_BUFFER_SIZE;
            if (i19 != 0) {
                if ((i12 & 24576) == 0) {
                    z14 = z11;
                    if (oVarP.c(z14)) {
                        i21 = Spliterator.SUBSIZED;
                    } else {
                        i21 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                    }
                    i15 |= i21;
                }
                i22 = i14 & 32;
                if (i22 != 0) {
                    i15 |= 196608;
                    x2VarA = x2Var;
                } else {
                    x2VarA = x2Var;
                    if ((i12 & 196608) == 0) {
                        if (oVarP.U(x2VarA)) {
                            i23 = 131072;
                        } else {
                            i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i14 & 64;
                if (i24 != 0) {
                    i15 |= 1572864;
                    k1VarA = k1Var;
                } else {
                    k1VarA = k1Var;
                    if ((i12 & 1572864) == 0) {
                        if (oVarP.U(k1VarA)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i15 |= i25;
                    }
                }
                i26 = i14 & Uuid.SIZE_BITS;
                if (i26 != 0) {
                    i15 |= 12582912;
                    j1Var2 = j1Var;
                } else {
                    j1Var2 = j1Var;
                    if ((i12 & 12582912) == 0) {
                        if (oVarP.U(j1Var2)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i15 |= i27;
                    }
                }
                i28 = i14 & Spliterator.NONNULL;
                if (i28 != 0) {
                    i15 |= 100663296;
                } else if ((i12 & 100663296) == 0) {
                    if (oVarP.c(z12)) {
                        i29 = 67108864;
                    } else {
                        i29 = 33554432;
                    }
                    i15 |= i29;
                }
                if ((i12 & 805306368) != 0) {
                    i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
                }
                i30 = i14 & Spliterator.IMMUTABLE;
                if (i30 != 0) {
                    i31 = i13 | 6;
                } else if ((i13 & 6) == 0) {
                    if (oVarP.i(i11)) {
                        i32 = 4;
                    } else {
                        i32 = 2;
                    }
                    i31 = i13 | i32;
                } else {
                    i31 = i13;
                }
                i33 = i14 & 2048;
                if (i33 != 0) {
                    i31 |= 48;
                } else if ((i13 & 48) != 0) {
                    if (oVarP.U(h1Var)) {
                        i34 = 32;
                    } else {
                        i34 = 16;
                    }
                    i31 |= i34;
                }
                i35 = i31;
                i36 = i14 & 4096;
                if (i36 != 0) {
                    i37 = i35 | 384;
                } else if ((i13 & 384) == 0) {
                    if (oVarP.l(lVar2)) {
                        i38 = Spliterator.NONNULL;
                    } else {
                        i38 = Uuid.SIZE_BITS;
                    }
                    i37 = i35 | i38;
                } else {
                    i37 = i35;
                }
                i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
                if (i39 != 0) {
                    i41 = i37 | 3072;
                } else {
                    i40 = i37;
                    if ((i13 & 3072) == 0) {
                        if (oVarP.U(lVar3)) {
                            i17 = 2048;
                        }
                        i41 = i40 | i17;
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i14 & Spliterator.SUBSIZED;
                if (i42 != 0) {
                    i43 = i41;
                    if ((i13 & 24576) == 0) {
                        if (oVarP.U(d1Var)) {
                            i20 = Spliterator.SUBSIZED;
                        }
                        i43 |= i20;
                    }
                    i44 = i14 & 32768;
                    if (i44 != 0) {
                        i43 |= 196608;
                    } else if ((i13 & 196608) == 0) {
                        i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i45 = i43;
                    if ((i15 & 306783379) == 306783378) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (oVarP.C(z15, i15 & 1)) {
                        oVarP.o();
                        if ((i12 & 1) != 0) {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        } else {
                            if (i53 != 0) {
                                nVar2 = k1.n.f13140a;
                            }
                            if (i16 != 0) {
                                z13 = true;
                            }
                            if (i19 != 0) {
                                z14 = false;
                            }
                            if (i22 != 0) {
                                x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                            }
                            if (i24 != 0) {
                                k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                            }
                            if (i26 != 0) {
                                j1VarA = j1.f8697g.a();
                            } else {
                                j1VarA = j1Var2;
                            }
                            if (i28 != 0) {
                                z19 = false;
                            } else {
                                z19 = z12;
                            }
                            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                                if (z19) {
                                    i48 = 1;
                                } else {
                                    i48 = IntCompanionObject.MAX_VALUE;
                                }
                                i15 &= -1879048193;
                            } else {
                                i48 = i10;
                            }
                            if (i30 != 0) {
                                i49 = 1;
                            } else {
                                i49 = i11;
                            }
                            if (i33 != 0) {
                                h1VarC = y2.h1.f23475a.c();
                            } else {
                                h1VarC = h1Var;
                            }
                            if (i36 != 0) {
                                objG = oVarP.g();
                                if (objG == x0.o.f22761a.a()) {
                                    objG = new d0.i();
                                    oVarP.L(objG);
                                }
                                lVar6 = (l9.l) objG;
                            } else {
                                lVar6 = lVar2;
                            }
                            if (i39 != 0) {
                                lVar7 = null;
                            } else {
                                lVar7 = lVar3;
                            }
                            j1Var4 = j1VarA;
                            if (i42 != 0) {
                                w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                            } else {
                                w3Var = d1Var;
                            }
                            if (i44 != 0) {
                                qVarA = s.f8908a.a();
                            } else {
                                qVarA = qVar;
                            }
                            z20 = z19;
                            i10 = i48;
                            i11 = i49;
                            z21 = z14;
                            x2Var3 = x2VarA;
                            nVar4 = nVar2;
                            h1Var3 = h1VarC;
                            d1Var3 = w3Var;
                            i50 = i15;
                            k1Var3 = k1VarA;
                            lVar8 = lVar6;
                            lVar9 = lVar7;
                        }
                        oVarP.T();
                        if (x0.y.L()) {
                            x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objG2 = oVarP.g();
                        aVar = x0.o.f22761a;
                        if (objG2 == aVar.a()) {
                            x0.g2 g2VarC9 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                            oVarP.L(g2VarC9);
                            objG2 = g2VarC9;
                        }
                        g2Var = (x0.g2) objG2;
                        w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                        zU = oVarP.U(w0VarG);
                        l9.l lVar18 = lVar8;
                        objG3 = oVarP.g();
                        k1.n nVar13 = nVar4;
                        if (zU) {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        } else {
                            objG3 = new d0.j(w0VarG, g2Var);
                            oVarP.L(objG3);
                        }
                        x0.b1.e((l9.a) objG3, oVarP, 0);
                        if ((i50 & 14) == 4) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        objG4 = oVarP.g();
                        if (z22) {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        } else {
                            objG4 = x0.a5.f(str, x0.a5.n());
                            oVarP.L(objG4);
                        }
                        g2Var2 = (x0.g2) objG4;
                        y2.t tVarG9 = k1Var3.g(z20);
                        boolean z219 = !z20;
                        if (z20) {
                            i51 = 1;
                        } else {
                            i51 = i11;
                        }
                        if (z20) {
                            i52 = 1;
                        } else {
                            i52 = i10;
                        }
                        __NativeAlias_k1_98c4c2 k1Var12 = k1Var3;
                        zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                        objG5 = oVarP.g();
                        if (zU2) {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        } else {
                            objG5 = new d0.k(lVar, g2Var, g2Var2);
                            oVarP.L(objG5);
                        }
                        int i512 = i45 << 9;
                        oVar2 = oVarP;
                        boolean z2110 = z13;
                        r0.q(w0VarG, (l9.l) objG5, nVar13, x2Var3, h1Var3, lVar18, lVar9, d1Var3, z219, i52, i51, tVarG9, j1Var4, z2110, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i512) | (458752 & i512) | (3670016 & i512) | (i512 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                        if (x0.y.L()) {
                            x0.y.T();
                        }
                        x2Var2 = x2Var3;
                        lVar5 = lVar9;
                        d1Var2 = d1Var3;
                        z16 = z2110;
                        z17 = z21;
                        qVar2 = qVarA;
                        k1Var2 = k1Var12;
                        z18 = z20;
                        nVar3 = nVar13;
                        h1Var2 = h1Var3;
                        lVar4 = lVar18;
                        j1Var3 = j1Var4;
                    } else {
                        oVar2 = oVarP;
                        oVar2.z();
                        qVar2 = qVar;
                        j1Var3 = j1Var2;
                        z16 = z13;
                        k1Var2 = k1VarA;
                        z17 = z14;
                        x2Var2 = x2VarA;
                        nVar3 = nVar2;
                        z18 = z12;
                        h1Var2 = h1Var;
                        lVar4 = lVar2;
                        lVar5 = lVar3;
                        d1Var2 = d1Var;
                    }
                    i46 = i10;
                    i47 = i11;
                    g4VarW = oVar2.w();
                    if (g4VarW != null) {
                        g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                    }
                }
                i43 = i41 | 24576;
                i44 = i14 & 32768;
                if (i44 != 0) {
                    i43 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i45 = i43;
                if ((i15 & 306783379) == 306783378) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (oVarP.C(z15, i15 & 1)) {
                    oVarP.o();
                    if ((i12 & 1) != 0) {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    } else {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objG2 = oVarP.g();
                    aVar = x0.o.f22761a;
                    if (objG2 == aVar.a()) {
                        x0.g2 g2VarC10 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                        oVarP.L(g2VarC10);
                        objG2 = g2VarC10;
                    }
                    g2Var = (x0.g2) objG2;
                    w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                    zU = oVarP.U(w0VarG);
                    l9.l lVar19 = lVar8;
                    objG3 = oVarP.g();
                    k1.n nVar14 = nVar4;
                    if (zU) {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    } else {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    }
                    x0.b1.e((l9.a) objG3, oVarP, 0);
                    if ((i50 & 14) == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objG4 = oVarP.g();
                    if (z22) {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    } else {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    }
                    g2Var2 = (x0.g2) objG4;
                    y2.t tVarG10 = k1Var3.g(z20);
                    boolean z2111 = !z20;
                    if (z20) {
                        i51 = 1;
                    } else {
                        i51 = i11;
                    }
                    if (z20) {
                        i52 = 1;
                    } else {
                        i52 = i10;
                    }
                    __NativeAlias_k1_98c4c2 k1Var13 = k1Var3;
                    zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                    objG5 = oVarP.g();
                    if (zU2) {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    } else {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    }
                    int i513 = i45 << 9;
                    oVar2 = oVarP;
                    boolean z2112 = z13;
                    r0.q(w0VarG, (l9.l) objG5, nVar14, x2Var3, h1Var3, lVar19, lVar9, d1Var3, z2111, i52, i51, tVarG10, j1Var4, z2112, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i513) | (458752 & i513) | (3670016 & i513) | (i513 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    x2Var2 = x2Var3;
                    lVar5 = lVar9;
                    d1Var2 = d1Var3;
                    z16 = z2112;
                    z17 = z21;
                    qVar2 = qVarA;
                    k1Var2 = k1Var13;
                    z18 = z20;
                    nVar3 = nVar14;
                    h1Var2 = h1Var3;
                    lVar4 = lVar19;
                    j1Var3 = j1Var4;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    qVar2 = qVar;
                    j1Var3 = j1Var2;
                    z16 = z13;
                    k1Var2 = k1VarA;
                    z17 = z14;
                    x2Var2 = x2VarA;
                    nVar3 = nVar2;
                    z18 = z12;
                    h1Var2 = h1Var;
                    lVar4 = lVar2;
                    lVar5 = lVar3;
                    d1Var2 = d1Var;
                }
                i46 = i10;
                i47 = i11;
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                }
            }
            i15 |= 24576;
            z14 = z11;
            i22 = i14 & 32;
            if (i22 != 0) {
                i15 |= 196608;
                x2VarA = x2Var;
            } else {
                x2VarA = x2Var;
                if ((i12 & 196608) == 0) {
                    if (oVarP.U(x2VarA)) {
                        i23 = 131072;
                    } else {
                        i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i15 |= i23;
                }
            }
            i24 = i14 & 64;
            if (i24 != 0) {
                i15 |= 1572864;
                k1VarA = k1Var;
            } else {
                k1VarA = k1Var;
                if ((i12 & 1572864) == 0) {
                    if (oVarP.U(k1VarA)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i15 |= i25;
                }
            }
            i26 = i14 & Uuid.SIZE_BITS;
            if (i26 != 0) {
                i15 |= 12582912;
                j1Var2 = j1Var;
            } else {
                j1Var2 = j1Var;
                if ((i12 & 12582912) == 0) {
                    if (oVarP.U(j1Var2)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i15 |= i27;
                }
            }
            i28 = i14 & Spliterator.NONNULL;
            if (i28 != 0) {
                i15 |= 100663296;
            } else if ((i12 & 100663296) == 0) {
                if (oVarP.c(z12)) {
                    i29 = 67108864;
                } else {
                    i29 = 33554432;
                }
                i15 |= i29;
            }
            if ((i12 & 805306368) != 0) {
                i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
            }
            i30 = i14 & Spliterator.IMMUTABLE;
            if (i30 != 0) {
                i31 = i13 | 6;
            } else if ((i13 & 6) == 0) {
                if (oVarP.i(i11)) {
                    i32 = 4;
                } else {
                    i32 = 2;
                }
                i31 = i13 | i32;
            } else {
                i31 = i13;
            }
            i33 = i14 & 2048;
            if (i33 != 0) {
                i31 |= 48;
            } else if ((i13 & 48) != 0) {
                if (oVarP.U(h1Var)) {
                    i34 = 32;
                } else {
                    i34 = 16;
                }
                i31 |= i34;
            }
            i35 = i31;
            i36 = i14 & 4096;
            if (i36 != 0) {
                i37 = i35 | 384;
            } else if ((i13 & 384) == 0) {
                if (oVarP.l(lVar2)) {
                    i38 = Spliterator.NONNULL;
                } else {
                    i38 = Uuid.SIZE_BITS;
                }
                i37 = i35 | i38;
            } else {
                i37 = i35;
            }
            i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
            if (i39 != 0) {
                i41 = i37 | 3072;
            } else {
                i40 = i37;
                if ((i13 & 3072) == 0) {
                    if (oVarP.U(lVar3)) {
                        i17 = 2048;
                    }
                    i41 = i40 | i17;
                } else {
                    i41 = i40;
                }
            }
            i42 = i14 & Spliterator.SUBSIZED;
            if (i42 != 0) {
                i43 = i41;
                if ((i13 & 24576) == 0) {
                    if (oVarP.U(d1Var)) {
                        i20 = Spliterator.SUBSIZED;
                    }
                    i43 |= i20;
                }
                i44 = i14 & 32768;
                if (i44 != 0) {
                    i43 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i45 = i43;
                if ((i15 & 306783379) == 306783378) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (oVarP.C(z15, i15 & 1)) {
                    oVarP.o();
                    if ((i12 & 1) != 0) {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    } else {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objG2 = oVarP.g();
                    aVar = x0.o.f22761a;
                    if (objG2 == aVar.a()) {
                        x0.g2 g2VarC11 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                        oVarP.L(g2VarC11);
                        objG2 = g2VarC11;
                    }
                    g2Var = (x0.g2) objG2;
                    w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                    zU = oVarP.U(w0VarG);
                    l9.l lVar110 = lVar8;
                    objG3 = oVarP.g();
                    k1.n nVar15 = nVar4;
                    if (zU) {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    } else {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    }
                    x0.b1.e((l9.a) objG3, oVarP, 0);
                    if ((i50 & 14) == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objG4 = oVarP.g();
                    if (z22) {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    } else {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    }
                    g2Var2 = (x0.g2) objG4;
                    y2.t tVarG11 = k1Var3.g(z20);
                    boolean z2113 = !z20;
                    if (z20) {
                        i51 = 1;
                    } else {
                        i51 = i11;
                    }
                    if (z20) {
                        i52 = 1;
                    } else {
                        i52 = i10;
                    }
                    __NativeAlias_k1_98c4c2 k1Var14 = k1Var3;
                    zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                    objG5 = oVarP.g();
                    if (zU2) {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    } else {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    }
                    int i514 = i45 << 9;
                    oVar2 = oVarP;
                    boolean z2114 = z13;
                    r0.q(w0VarG, (l9.l) objG5, nVar15, x2Var3, h1Var3, lVar110, lVar9, d1Var3, z2113, i52, i51, tVarG11, j1Var4, z2114, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i514) | (458752 & i514) | (3670016 & i514) | (i514 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    x2Var2 = x2Var3;
                    lVar5 = lVar9;
                    d1Var2 = d1Var3;
                    z16 = z2114;
                    z17 = z21;
                    qVar2 = qVarA;
                    k1Var2 = k1Var14;
                    z18 = z20;
                    nVar3 = nVar15;
                    h1Var2 = h1Var3;
                    lVar4 = lVar110;
                    j1Var3 = j1Var4;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    qVar2 = qVar;
                    j1Var3 = j1Var2;
                    z16 = z13;
                    k1Var2 = k1VarA;
                    z17 = z14;
                    x2Var2 = x2VarA;
                    nVar3 = nVar2;
                    z18 = z12;
                    h1Var2 = h1Var;
                    lVar4 = lVar2;
                    lVar5 = lVar3;
                    d1Var2 = d1Var;
                }
                i46 = i10;
                i47 = i11;
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                }
            }
            i43 = i41 | 24576;
            i44 = i14 & 32768;
            if (i44 != 0) {
                i43 |= 196608;
            } else if ((i13 & 196608) == 0) {
                i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            }
            i45 = i43;
            if ((i15 & 306783379) == 306783378) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (oVarP.C(z15, i15 & 1)) {
                oVarP.o();
                if ((i12 & 1) != 0) {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                } else {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objG2 = oVarP.g();
                aVar = x0.o.f22761a;
                if (objG2 == aVar.a()) {
                    x0.g2 g2VarC12 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                    oVarP.L(g2VarC12);
                    objG2 = g2VarC12;
                }
                g2Var = (x0.g2) objG2;
                w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                zU = oVarP.U(w0VarG);
                l9.l lVar111 = lVar8;
                objG3 = oVarP.g();
                k1.n nVar16 = nVar4;
                if (zU) {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                } else {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                }
                x0.b1.e((l9.a) objG3, oVarP, 0);
                if ((i50 & 14) == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objG4 = oVarP.g();
                if (z22) {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                } else {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                }
                g2Var2 = (x0.g2) objG4;
                y2.t tVarG12 = k1Var3.g(z20);
                boolean z2115 = !z20;
                if (z20) {
                    i51 = 1;
                } else {
                    i51 = i11;
                }
                if (z20) {
                    i52 = 1;
                } else {
                    i52 = i10;
                }
                __NativeAlias_k1_98c4c2 k1Var15 = k1Var3;
                zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                objG5 = oVarP.g();
                if (zU2) {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                } else {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                }
                int i515 = i45 << 9;
                oVar2 = oVarP;
                boolean z2116 = z13;
                r0.q(w0VarG, (l9.l) objG5, nVar16, x2Var3, h1Var3, lVar111, lVar9, d1Var3, z2115, i52, i51, tVarG12, j1Var4, z2116, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i515) | (458752 & i515) | (3670016 & i515) | (i515 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                if (x0.y.L()) {
                    x0.y.T();
                }
                x2Var2 = x2Var3;
                lVar5 = lVar9;
                d1Var2 = d1Var3;
                z16 = z2116;
                z17 = z21;
                qVar2 = qVarA;
                k1Var2 = k1Var15;
                z18 = z20;
                nVar3 = nVar16;
                h1Var2 = h1Var3;
                lVar4 = lVar111;
                j1Var3 = j1Var4;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                qVar2 = qVar;
                j1Var3 = j1Var2;
                z16 = z13;
                k1Var2 = k1VarA;
                z17 = z14;
                x2Var2 = x2VarA;
                nVar3 = nVar2;
                z18 = z12;
                h1Var2 = h1Var;
                lVar4 = lVar2;
                lVar5 = lVar3;
                d1Var2 = d1Var;
            }
            i46 = i10;
            i47 = i11;
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
            }
        }
        i15 |= 3072;
        z13 = z10;
        i19 = i14 & 16;
        i20 = ConstantsKt.DEFAULT_BUFFER_SIZE;
        if (i19 != 0) {
            if ((i12 & 24576) == 0) {
                z14 = z11;
                if (oVarP.c(z14)) {
                    i21 = Spliterator.SUBSIZED;
                } else {
                    i21 = ConstantsKt.DEFAULT_BUFFER_SIZE;
                }
                i15 |= i21;
            }
            i22 = i14 & 32;
            if (i22 != 0) {
                i15 |= 196608;
                x2VarA = x2Var;
            } else {
                x2VarA = x2Var;
                if ((i12 & 196608) == 0) {
                    if (oVarP.U(x2VarA)) {
                        i23 = 131072;
                    } else {
                        i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                    }
                    i15 |= i23;
                }
            }
            i24 = i14 & 64;
            if (i24 != 0) {
                i15 |= 1572864;
                k1VarA = k1Var;
            } else {
                k1VarA = k1Var;
                if ((i12 & 1572864) == 0) {
                    if (oVarP.U(k1VarA)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i15 |= i25;
                }
            }
            i26 = i14 & Uuid.SIZE_BITS;
            if (i26 != 0) {
                i15 |= 12582912;
                j1Var2 = j1Var;
            } else {
                j1Var2 = j1Var;
                if ((i12 & 12582912) == 0) {
                    if (oVarP.U(j1Var2)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i15 |= i27;
                }
            }
            i28 = i14 & Spliterator.NONNULL;
            if (i28 != 0) {
                i15 |= 100663296;
            } else if ((i12 & 100663296) == 0) {
                if (oVarP.c(z12)) {
                    i29 = 67108864;
                } else {
                    i29 = 33554432;
                }
                i15 |= i29;
            }
            if ((i12 & 805306368) != 0) {
                i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
            }
            i30 = i14 & Spliterator.IMMUTABLE;
            if (i30 != 0) {
                i31 = i13 | 6;
            } else if ((i13 & 6) == 0) {
                if (oVarP.i(i11)) {
                    i32 = 4;
                } else {
                    i32 = 2;
                }
                i31 = i13 | i32;
            } else {
                i31 = i13;
            }
            i33 = i14 & 2048;
            if (i33 != 0) {
                i31 |= 48;
            } else if ((i13 & 48) != 0) {
                if (oVarP.U(h1Var)) {
                    i34 = 32;
                } else {
                    i34 = 16;
                }
                i31 |= i34;
            }
            i35 = i31;
            i36 = i14 & 4096;
            if (i36 != 0) {
                i37 = i35 | 384;
            } else if ((i13 & 384) == 0) {
                if (oVarP.l(lVar2)) {
                    i38 = Spliterator.NONNULL;
                } else {
                    i38 = Uuid.SIZE_BITS;
                }
                i37 = i35 | i38;
            } else {
                i37 = i35;
            }
            i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
            if (i39 != 0) {
                i41 = i37 | 3072;
            } else {
                i40 = i37;
                if ((i13 & 3072) == 0) {
                    if (oVarP.U(lVar3)) {
                        i17 = 2048;
                    }
                    i41 = i40 | i17;
                } else {
                    i41 = i40;
                }
            }
            i42 = i14 & Spliterator.SUBSIZED;
            if (i42 != 0) {
                i43 = i41;
                if ((i13 & 24576) == 0) {
                    if (oVarP.U(d1Var)) {
                        i20 = Spliterator.SUBSIZED;
                    }
                    i43 |= i20;
                }
                i44 = i14 & 32768;
                if (i44 != 0) {
                    i43 |= 196608;
                } else if ((i13 & 196608) == 0) {
                    i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i45 = i43;
                if ((i15 & 306783379) == 306783378) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (oVarP.C(z15, i15 & 1)) {
                    oVarP.o();
                    if ((i12 & 1) != 0) {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    } else {
                        if (i53 != 0) {
                            nVar2 = k1.n.f13140a;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        }
                        if (i19 != 0) {
                            z14 = false;
                        }
                        if (i22 != 0) {
                            x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                        }
                        if (i24 != 0) {
                            k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                        }
                        if (i26 != 0) {
                            j1VarA = j1.f8697g.a();
                        } else {
                            j1VarA = j1Var2;
                        }
                        if (i28 != 0) {
                            z19 = false;
                        } else {
                            z19 = z12;
                        }
                        if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if (z19) {
                                i48 = 1;
                            } else {
                                i48 = IntCompanionObject.MAX_VALUE;
                            }
                            i15 &= -1879048193;
                        } else {
                            i48 = i10;
                        }
                        if (i30 != 0) {
                            i49 = 1;
                        } else {
                            i49 = i11;
                        }
                        if (i33 != 0) {
                            h1VarC = y2.h1.f23475a.c();
                        } else {
                            h1VarC = h1Var;
                        }
                        if (i36 != 0) {
                            objG = oVarP.g();
                            if (objG == x0.o.f22761a.a()) {
                                objG = new d0.i();
                                oVarP.L(objG);
                            }
                            lVar6 = (l9.l) objG;
                        } else {
                            lVar6 = lVar2;
                        }
                        if (i39 != 0) {
                            lVar7 = null;
                        } else {
                            lVar7 = lVar3;
                        }
                        j1Var4 = j1VarA;
                        if (i42 != 0) {
                            w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                        } else {
                            w3Var = d1Var;
                        }
                        if (i44 != 0) {
                            qVarA = s.f8908a.a();
                        } else {
                            qVarA = qVar;
                        }
                        z20 = z19;
                        i10 = i48;
                        i11 = i49;
                        z21 = z14;
                        x2Var3 = x2VarA;
                        nVar4 = nVar2;
                        h1Var3 = h1VarC;
                        d1Var3 = w3Var;
                        i50 = i15;
                        k1Var3 = k1VarA;
                        lVar8 = lVar6;
                        lVar9 = lVar7;
                    }
                    oVarP.T();
                    if (x0.y.L()) {
                        x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objG2 = oVarP.g();
                    aVar = x0.o.f22761a;
                    if (objG2 == aVar.a()) {
                        x0.g2 g2VarC13 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                        oVarP.L(g2VarC13);
                        objG2 = g2VarC13;
                    }
                    g2Var = (x0.g2) objG2;
                    w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                    zU = oVarP.U(w0VarG);
                    l9.l lVar112 = lVar8;
                    objG3 = oVarP.g();
                    k1.n nVar17 = nVar4;
                    if (zU) {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    } else {
                        objG3 = new d0.j(w0VarG, g2Var);
                        oVarP.L(objG3);
                    }
                    x0.b1.e((l9.a) objG3, oVarP, 0);
                    if ((i50 & 14) == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objG4 = oVarP.g();
                    if (z22) {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    } else {
                        objG4 = x0.a5.f(str, x0.a5.n());
                        oVarP.L(objG4);
                    }
                    g2Var2 = (x0.g2) objG4;
                    y2.t tVarG13 = k1Var3.g(z20);
                    boolean z2117 = !z20;
                    if (z20) {
                        i51 = 1;
                    } else {
                        i51 = i11;
                    }
                    if (z20) {
                        i52 = 1;
                    } else {
                        i52 = i10;
                    }
                    __NativeAlias_k1_98c4c2 k1Var16 = k1Var3;
                    zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                    objG5 = oVarP.g();
                    if (zU2) {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    } else {
                        objG5 = new d0.k(lVar, g2Var, g2Var2);
                        oVarP.L(objG5);
                    }
                    int i516 = i45 << 9;
                    oVar2 = oVarP;
                    boolean z2118 = z13;
                    r0.q(w0VarG, (l9.l) objG5, nVar17, x2Var3, h1Var3, lVar112, lVar9, d1Var3, z2117, i52, i51, tVarG13, j1Var4, z2118, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i516) | (458752 & i516) | (3670016 & i516) | (i516 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                    x2Var2 = x2Var3;
                    lVar5 = lVar9;
                    d1Var2 = d1Var3;
                    z16 = z2118;
                    z17 = z21;
                    qVar2 = qVarA;
                    k1Var2 = k1Var16;
                    z18 = z20;
                    nVar3 = nVar17;
                    h1Var2 = h1Var3;
                    lVar4 = lVar112;
                    j1Var3 = j1Var4;
                } else {
                    oVar2 = oVarP;
                    oVar2.z();
                    qVar2 = qVar;
                    j1Var3 = j1Var2;
                    z16 = z13;
                    k1Var2 = k1VarA;
                    z17 = z14;
                    x2Var2 = x2VarA;
                    nVar3 = nVar2;
                    z18 = z12;
                    h1Var2 = h1Var;
                    lVar4 = lVar2;
                    lVar5 = lVar3;
                    d1Var2 = d1Var;
                }
                i46 = i10;
                i47 = i11;
                g4VarW = oVar2.w();
                if (g4VarW != null) {
                    g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
                }
            }
            i43 = i41 | 24576;
            i44 = i14 & 32768;
            if (i44 != 0) {
                i43 |= 196608;
            } else if ((i13 & 196608) == 0) {
                i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            }
            i45 = i43;
            if ((i15 & 306783379) == 306783378) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (oVarP.C(z15, i15 & 1)) {
                oVarP.o();
                if ((i12 & 1) != 0) {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                } else {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objG2 = oVarP.g();
                aVar = x0.o.f22761a;
                if (objG2 == aVar.a()) {
                    x0.g2 g2VarC14 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                    oVarP.L(g2VarC14);
                    objG2 = g2VarC14;
                }
                g2Var = (x0.g2) objG2;
                w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                zU = oVarP.U(w0VarG);
                l9.l lVar113 = lVar8;
                objG3 = oVarP.g();
                k1.n nVar18 = nVar4;
                if (zU) {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                } else {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                }
                x0.b1.e((l9.a) objG3, oVarP, 0);
                if ((i50 & 14) == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objG4 = oVarP.g();
                if (z22) {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                } else {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                }
                g2Var2 = (x0.g2) objG4;
                y2.t tVarG14 = k1Var3.g(z20);
                boolean z2119 = !z20;
                if (z20) {
                    i51 = 1;
                } else {
                    i51 = i11;
                }
                if (z20) {
                    i52 = 1;
                } else {
                    i52 = i10;
                }
                __NativeAlias_k1_98c4c2 k1Var17 = k1Var3;
                zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                objG5 = oVarP.g();
                if (zU2) {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                } else {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                }
                int i517 = i45 << 9;
                oVar2 = oVarP;
                boolean z21110 = z13;
                r0.q(w0VarG, (l9.l) objG5, nVar18, x2Var3, h1Var3, lVar113, lVar9, d1Var3, z2119, i52, i51, tVarG14, j1Var4, z21110, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i517) | (458752 & i517) | (3670016 & i517) | (i517 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                if (x0.y.L()) {
                    x0.y.T();
                }
                x2Var2 = x2Var3;
                lVar5 = lVar9;
                d1Var2 = d1Var3;
                z16 = z21110;
                z17 = z21;
                qVar2 = qVarA;
                k1Var2 = k1Var17;
                z18 = z20;
                nVar3 = nVar18;
                h1Var2 = h1Var3;
                lVar4 = lVar113;
                j1Var3 = j1Var4;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                qVar2 = qVar;
                j1Var3 = j1Var2;
                z16 = z13;
                k1Var2 = k1VarA;
                z17 = z14;
                x2Var2 = x2VarA;
                nVar3 = nVar2;
                z18 = z12;
                h1Var2 = h1Var;
                lVar4 = lVar2;
                lVar5 = lVar3;
                d1Var2 = d1Var;
            }
            i46 = i10;
            i47 = i11;
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
            }
        }
        i15 |= 24576;
        z14 = z11;
        i22 = i14 & 32;
        if (i22 != 0) {
            i15 |= 196608;
            x2VarA = x2Var;
        } else {
            x2VarA = x2Var;
            if ((i12 & 196608) == 0) {
                if (oVarP.U(x2VarA)) {
                    i23 = 131072;
                } else {
                    i23 = Character.MIN_SUPPLEMENTARY_CODE_POINT;
                }
                i15 |= i23;
            }
        }
        i24 = i14 & 64;
        if (i24 != 0) {
            i15 |= 1572864;
            k1VarA = k1Var;
        } else {
            k1VarA = k1Var;
            if ((i12 & 1572864) == 0) {
                if (oVarP.U(k1VarA)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i15 |= i25;
            }
        }
        i26 = i14 & Uuid.SIZE_BITS;
        if (i26 != 0) {
            i15 |= 12582912;
            j1Var2 = j1Var;
        } else {
            j1Var2 = j1Var;
            if ((i12 & 12582912) == 0) {
                if (oVarP.U(j1Var2)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i15 |= i27;
            }
        }
        i28 = i14 & Spliterator.NONNULL;
        if (i28 != 0) {
            i15 |= 100663296;
        } else if ((i12 & 100663296) == 0) {
            if (oVarP.c(z12)) {
                i29 = 67108864;
            } else {
                i29 = 33554432;
            }
            i15 |= i29;
        }
        if ((i12 & 805306368) != 0) {
            i15 |= ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !oVarP.i(i10)) ? 268435456 : 536870912;
        }
        i30 = i14 & Spliterator.IMMUTABLE;
        if (i30 != 0) {
            i31 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            if (oVarP.i(i11)) {
                i32 = 4;
            } else {
                i32 = 2;
            }
            i31 = i13 | i32;
        } else {
            i31 = i13;
        }
        i33 = i14 & 2048;
        if (i33 != 0) {
            i31 |= 48;
        } else if ((i13 & 48) != 0) {
            if (oVarP.U(h1Var)) {
                i34 = 32;
            } else {
                i34 = 16;
            }
            i31 |= i34;
        }
        i35 = i31;
        i36 = i14 & 4096;
        if (i36 != 0) {
            i37 = i35 | 384;
        } else if ((i13 & 384) == 0) {
            if (oVarP.l(lVar2)) {
                i38 = Spliterator.NONNULL;
            } else {
                i38 = Uuid.SIZE_BITS;
            }
            i37 = i35 | i38;
        } else {
            i37 = i35;
        }
        i39 = i14 & ConstantsKt.DEFAULT_BUFFER_SIZE;
        if (i39 != 0) {
            i41 = i37 | 3072;
        } else {
            i40 = i37;
            if ((i13 & 3072) == 0) {
                if (oVarP.U(lVar3)) {
                    i17 = 2048;
                }
                i41 = i40 | i17;
            } else {
                i41 = i40;
            }
        }
        i42 = i14 & Spliterator.SUBSIZED;
        if (i42 != 0) {
            i43 = i41;
            if ((i13 & 24576) == 0) {
                if (oVarP.U(d1Var)) {
                    i20 = Spliterator.SUBSIZED;
                }
                i43 |= i20;
            }
            i44 = i14 & 32768;
            if (i44 != 0) {
                i43 |= 196608;
            } else if ((i13 & 196608) == 0) {
                i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
            }
            i45 = i43;
            if ((i15 & 306783379) == 306783378) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (oVarP.C(z15, i15 & 1)) {
                oVarP.o();
                if ((i12 & 1) != 0) {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                } else {
                    if (i53 != 0) {
                        nVar2 = k1.n.f13140a;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    }
                    if (i19 != 0) {
                        z14 = false;
                    }
                    if (i22 != 0) {
                        x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                    }
                    if (i24 != 0) {
                        k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                    }
                    if (i26 != 0) {
                        j1VarA = j1.f8697g.a();
                    } else {
                        j1VarA = j1Var2;
                    }
                    if (i28 != 0) {
                        z19 = false;
                    } else {
                        z19 = z12;
                    }
                    if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if (z19) {
                            i48 = 1;
                        } else {
                            i48 = IntCompanionObject.MAX_VALUE;
                        }
                        i15 &= -1879048193;
                    } else {
                        i48 = i10;
                    }
                    if (i30 != 0) {
                        i49 = 1;
                    } else {
                        i49 = i11;
                    }
                    if (i33 != 0) {
                        h1VarC = y2.h1.f23475a.c();
                    } else {
                        h1VarC = h1Var;
                    }
                    if (i36 != 0) {
                        objG = oVarP.g();
                        if (objG == x0.o.f22761a.a()) {
                            objG = new d0.i();
                            oVarP.L(objG);
                        }
                        lVar6 = (l9.l) objG;
                    } else {
                        lVar6 = lVar2;
                    }
                    if (i39 != 0) {
                        lVar7 = null;
                    } else {
                        lVar7 = lVar3;
                    }
                    j1Var4 = j1VarA;
                    if (i42 != 0) {
                        w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                    } else {
                        w3Var = d1Var;
                    }
                    if (i44 != 0) {
                        qVarA = s.f8908a.a();
                    } else {
                        qVarA = qVar;
                    }
                    z20 = z19;
                    i10 = i48;
                    i11 = i49;
                    z21 = z14;
                    x2Var3 = x2VarA;
                    nVar4 = nVar2;
                    h1Var3 = h1VarC;
                    d1Var3 = w3Var;
                    i50 = i15;
                    k1Var3 = k1VarA;
                    lVar8 = lVar6;
                    lVar9 = lVar7;
                }
                oVarP.T();
                if (x0.y.L()) {
                    x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objG2 = oVarP.g();
                aVar = x0.o.f22761a;
                if (objG2 == aVar.a()) {
                    x0.g2 g2VarC15 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                    oVarP.L(g2VarC15);
                    objG2 = g2VarC15;
                }
                g2Var = (x0.g2) objG2;
                w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
                zU = oVarP.U(w0VarG);
                l9.l lVar114 = lVar8;
                objG3 = oVarP.g();
                k1.n nVar19 = nVar4;
                if (zU) {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                } else {
                    objG3 = new d0.j(w0VarG, g2Var);
                    oVarP.L(objG3);
                }
                x0.b1.e((l9.a) objG3, oVarP, 0);
                if ((i50 & 14) == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objG4 = oVarP.g();
                if (z22) {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                } else {
                    objG4 = x0.a5.f(str, x0.a5.n());
                    oVarP.L(objG4);
                }
                g2Var2 = (x0.g2) objG4;
                y2.t tVarG15 = k1Var3.g(z20);
                boolean z21111 = !z20;
                if (z20) {
                    i51 = 1;
                } else {
                    i51 = i11;
                }
                if (z20) {
                    i52 = 1;
                } else {
                    i52 = i10;
                }
                __NativeAlias_k1_98c4c2 k1Var18 = k1Var3;
                zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
                objG5 = oVarP.g();
                if (zU2) {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                } else {
                    objG5 = new d0.k(lVar, g2Var, g2Var2);
                    oVarP.L(objG5);
                }
                int i518 = i45 << 9;
                oVar2 = oVarP;
                boolean z21112 = z13;
                r0.q(w0VarG, (l9.l) objG5, nVar19, x2Var3, h1Var3, lVar114, lVar9, d1Var3, z21111, i52, i51, tVarG15, j1Var4, z21112, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i518) | (458752 & i518) | (3670016 & i518) | (i518 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
                if (x0.y.L()) {
                    x0.y.T();
                }
                x2Var2 = x2Var3;
                lVar5 = lVar9;
                d1Var2 = d1Var3;
                z16 = z21112;
                z17 = z21;
                qVar2 = qVarA;
                k1Var2 = k1Var18;
                z18 = z20;
                nVar3 = nVar19;
                h1Var2 = h1Var3;
                lVar4 = lVar114;
                j1Var3 = j1Var4;
            } else {
                oVar2 = oVarP;
                oVar2.z();
                qVar2 = qVar;
                j1Var3 = j1Var2;
                z16 = z13;
                k1Var2 = k1VarA;
                z17 = z14;
                x2Var2 = x2VarA;
                nVar3 = nVar2;
                z18 = z12;
                h1Var2 = h1Var;
                lVar4 = lVar2;
                lVar5 = lVar3;
                d1Var2 = d1Var;
            }
            i46 = i10;
            i47 = i11;
            g4VarW = oVar2.w();
            if (g4VarW != null) {
                g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
            }
        }
        i43 = i41 | 24576;
        i44 = i14 & 32768;
        if (i44 != 0) {
            i43 |= 196608;
        } else if ((i13 & 196608) == 0) {
            i43 |= oVarP.l(qVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
        }
        i45 = i43;
        if ((i15 & 306783379) == 306783378) {
            z15 = true;
        } else {
            z15 = true;
        }
        if (oVarP.C(z15, i15 & 1)) {
            oVarP.o();
            if ((i12 & 1) != 0) {
                if (i53 != 0) {
                    nVar2 = k1.n.f13140a;
                }
                if (i16 != 0) {
                    z13 = true;
                }
                if (i19 != 0) {
                    z14 = false;
                }
                if (i22 != 0) {
                    x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                }
                if (i24 != 0) {
                    k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                }
                if (i26 != 0) {
                    j1VarA = j1.f8697g.a();
                } else {
                    j1VarA = j1Var2;
                }
                if (i28 != 0) {
                    z19 = false;
                } else {
                    z19 = z12;
                }
                if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if (z19) {
                        i48 = 1;
                    } else {
                        i48 = IntCompanionObject.MAX_VALUE;
                    }
                    i15 &= -1879048193;
                } else {
                    i48 = i10;
                }
                if (i30 != 0) {
                    i49 = 1;
                } else {
                    i49 = i11;
                }
                if (i33 != 0) {
                    h1VarC = y2.h1.f23475a.c();
                } else {
                    h1VarC = h1Var;
                }
                if (i36 != 0) {
                    objG = oVarP.g();
                    if (objG == x0.o.f22761a.a()) {
                        objG = new d0.i();
                        oVarP.L(objG);
                    }
                    lVar6 = (l9.l) objG;
                } else {
                    lVar6 = lVar2;
                }
                if (i39 != 0) {
                    lVar7 = null;
                } else {
                    lVar7 = lVar3;
                }
                j1Var4 = j1VarA;
                if (i42 != 0) {
                    w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                } else {
                    w3Var = d1Var;
                }
                if (i44 != 0) {
                    qVarA = s.f8908a.a();
                } else {
                    qVarA = qVar;
                }
                z20 = z19;
                i10 = i48;
                i11 = i49;
                z21 = z14;
                x2Var3 = x2VarA;
                nVar4 = nVar2;
                h1Var3 = h1VarC;
                d1Var3 = w3Var;
                i50 = i15;
                k1Var3 = k1VarA;
                lVar8 = lVar6;
                lVar9 = lVar7;
            } else {
                if (i53 != 0) {
                    nVar2 = k1.n.f13140a;
                }
                if (i16 != 0) {
                    z13 = true;
                }
                if (i19 != 0) {
                    z14 = false;
                }
                if (i22 != 0) {
                    x2VarA = t2.__NativeAlias_x2_2a5bd0.f19292d.a();
                }
                if (i24 != 0) {
                    k1VarA = __NativeAlias_k1_98c4c2.f8719g.a();
                }
                if (i26 != 0) {
                    j1VarA = j1.f8697g.a();
                } else {
                    j1VarA = j1Var2;
                }
                if (i28 != 0) {
                    z19 = false;
                } else {
                    z19 = z12;
                }
                if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if (z19) {
                        i48 = 1;
                    } else {
                        i48 = IntCompanionObject.MAX_VALUE;
                    }
                    i15 &= -1879048193;
                } else {
                    i48 = i10;
                }
                if (i30 != 0) {
                    i49 = 1;
                } else {
                    i49 = i11;
                }
                if (i33 != 0) {
                    h1VarC = y2.h1.f23475a.c();
                } else {
                    h1VarC = h1Var;
                }
                if (i36 != 0) {
                    objG = oVarP.g();
                    if (objG == x0.o.f22761a.a()) {
                        objG = new d0.i();
                        oVarP.L(objG);
                    }
                    lVar6 = (l9.l) objG;
                } else {
                    lVar6 = lVar2;
                }
                if (i39 != 0) {
                    lVar7 = null;
                } else {
                    lVar7 = lVar3;
                }
                j1Var4 = j1VarA;
                if (i42 != 0) {
                    w3Var = new r1.w3(r1.o1.f17182b.a(), null);
                } else {
                    w3Var = d1Var;
                }
                if (i44 != 0) {
                    qVarA = s.f8908a.a();
                } else {
                    qVarA = qVar;
                }
                z20 = z19;
                i10 = i48;
                i11 = i49;
                z21 = z14;
                x2Var3 = x2VarA;
                nVar4 = nVar2;
                h1Var3 = h1VarC;
                d1Var3 = w3Var;
                i50 = i15;
                k1Var3 = k1VarA;
                lVar8 = lVar6;
                lVar9 = lVar7;
            }
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(2026950908, i50, i45, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
            }
            objG2 = oVarP.g();
            aVar = x0.o.f22761a;
            if (objG2 == aVar.a()) {
                x0.g2 g2VarC16 = x0.a5.f(new y2.w0(str, 0L, (t2.v2) null, 6, (m9.k) null), x0.a5.n());
                oVarP.L(g2VarC16);
                objG2 = g2VarC16;
            }
            g2Var = (x0.g2) objG2;
            w0VarG = y2.w0.g(g(g2Var), str, 0L, null, 6, null);
            zU = oVarP.U(w0VarG);
            l9.l lVar115 = lVar8;
            objG3 = oVarP.g();
            k1.n nVar110 = nVar4;
            if (zU) {
                objG3 = new d0.j(w0VarG, g2Var);
                oVarP.L(objG3);
            } else {
                objG3 = new d0.j(w0VarG, g2Var);
                oVarP.L(objG3);
            }
            x0.b1.e((l9.a) objG3, oVarP, 0);
            if ((i50 & 14) == 4) {
                z22 = true;
            } else {
                z22 = false;
            }
            objG4 = oVarP.g();
            if (z22) {
                objG4 = x0.a5.f(str, x0.a5.n());
                oVarP.L(objG4);
            } else {
                objG4 = x0.a5.f(str, x0.a5.n());
                oVarP.L(objG4);
            }
            g2Var2 = (x0.g2) objG4;
            y2.t tVarG16 = k1Var3.g(z20);
            boolean z21113 = !z20;
            if (z20) {
                i51 = 1;
            } else {
                i51 = i11;
            }
            if (z20) {
                i52 = 1;
            } else {
                i52 = i10;
            }
            __NativeAlias_k1_98c4c2 k1Var19 = k1Var3;
            zU2 = oVarP.U(g2Var2) | ((i50 & 112) == 32);
            objG5 = oVarP.g();
            if (zU2) {
                objG5 = new d0.k(lVar, g2Var, g2Var2);
                oVarP.L(objG5);
            } else {
                objG5 = new d0.k(lVar, g2Var, g2Var2);
                oVarP.L(objG5);
            }
            int i519 = i45 << 9;
            oVar2 = oVarP;
            boolean z21114 = z13;
            r0.q(w0VarG, (l9.l) objG5, nVar110, x2Var3, h1Var3, lVar115, lVar9, d1Var3, z21113, i52, i51, tVarG16, j1Var4, z21114, z21, qVarA, null, oVar2, (i50 & 896) | ((i50 >> 6) & 7168) | (57344 & i519) | (458752 & i519) | (3670016 & i519) | (i519 & 29360128), ((i50 >> 15) & 896) | (i50 & 7168) | (57344 & i50) | (i45 & 458752), Character.MIN_SUPPLEMENTARY_CODE_POINT);
            if (x0.y.L()) {
                x0.y.T();
            }
            x2Var2 = x2Var3;
            lVar5 = lVar9;
            d1Var2 = d1Var3;
            z16 = z21114;
            z17 = z21;
            qVar2 = qVarA;
            k1Var2 = k1Var19;
            z18 = z20;
            nVar3 = nVar110;
            h1Var2 = h1Var3;
            lVar4 = lVar115;
            j1Var3 = j1Var4;
        } else {
            oVar2 = oVarP;
            oVar2.z();
            qVar2 = qVar;
            j1Var3 = j1Var2;
            z16 = z13;
            k1Var2 = k1VarA;
            z17 = z14;
            x2Var2 = x2VarA;
            nVar3 = nVar2;
            z18 = z12;
            h1Var2 = h1Var;
            lVar4 = lVar2;
            lVar5 = lVar3;
            d1Var2 = d1Var;
        }
        i46 = i10;
        i47 = i11;
        g4VarW = oVar2.w();
        if (g4VarW != null) {
            g4VarW.a(new d0.l(str, lVar, nVar3, z16, z17, x2Var2, k1Var2, j1Var3, z18, i46, i47, h1Var2, lVar4, lVar5, d1Var2, qVar2, i12, i13, i14));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(t2.s2 s2Var) {
        return y8.n0.f23721a;
    }

    private static final y2.w0 g(x0.g2 g2Var) {
        return (y2.w0) g2Var.getValue();
    }

    private static final void h(x0.g2 g2Var, y2.w0 w0Var) {
        g2Var.setValue(w0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(y2.w0 w0Var, x0.g2 g2Var) {
        if (!t2.v2.g(w0Var.k(), g(g2Var).k()) || !m9.t.a(w0Var.j(), g(g2Var).j())) {
            h(g2Var, w0Var);
        }
        return y8.n0.f23721a;
    }

    private static final String j(x0.g2 g2Var) {
        return (String) g2Var.getValue();
    }

    private static final void k(x0.g2 g2Var, String str) {
        g2Var.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(l9.l lVar, x0.g2 g2Var, x0.g2 g2Var2, y2.w0 w0Var) {
        h(g2Var, w0Var);
        boolean zA = m9.t.a(j(g2Var2), w0Var.l());
        k(g2Var2, w0Var.l());
        if (!zA) {
            lVar.m(w0Var.l());
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 m(String str, l9.l lVar, k1.n nVar, boolean z10, boolean z11, t2.__NativeAlias_x2_2a5bd0 x2Var, __NativeAlias_k1_98c4c2 k1Var, j1 j1Var, boolean z12, int i10, int i11, y2.h1 h1Var, l9.l lVar2, x.l lVar3, r1.d1 d1Var, l9.q qVar, int i12, int i13, int i14, x0.o oVar, int i15) {
        e(str, lVar, nVar, z10, z11, x2Var, k1Var, j1Var, z12, i10, i11, h1Var, lVar2, lVar3, d1Var, qVar, oVar, x0.l3.a(i12 | 1), x0.l3.a(i13), i14);
        return y8.n0.f23721a;
    }
    public static y8.n0 a(l9.l callback, x0.g2 value, x0.g2 text, y2.w0 next) {
        return l(callback, value, text, next);
    }
    public static y8.n0 b(t2.s2 value) {
        return f(value);
    }
    public static y8.n0 c(String str, l9.l callback, k1.n modifier, boolean z10, boolean z11,
            t2.__NativeAlias_x2_2a5bd0 options, __NativeAlias_k1_98c4c2 style, j1 alignment,
            boolean z12, int first, int second, y2.h1 keyboard, l9.l change, x.l interaction,
            r1.d1 decoration, l9.q content, int changed1, int changed2, int defaults,
            x0.o composer, int changed) {
        return m(str, callback, modifier, z10, z11, options, style, alignment, z12, first, second,
                keyboard, change, interaction, decoration, content, changed1, changed2, defaults, composer, changed);
    }
    public static y8.n0 d(y2.w0 value, x0.g2 state) {
        return i(value, state);
    }
}
