package t0;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import r.e;
import s.i0;
import u.k;
import u.r;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f18470a = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18471b = f3.i.m(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18472c = f3.i.m(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18473d = f3.i.m(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18474e = f3.i.m(2);

    /* synthetic property reference to x0.n5.value; real class t0.e1$a */
    static final class a extends m9.e0 {

        a(Object obj) {
            super(obj, n5.class, "value", "getValue()Ljava/lang/Object;", 0);
        }

        @Override // t9.l
        public Object get() {
            return ((n5) this.f14404q).getValue();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f18475p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f18476q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ x.j f18477r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ u2 f18478s;

        b(boolean z10, boolean z11, x.j jVar, u2 u2Var) {
            this.f18475p = z10;
            this.f18476q = z11;
            this.f18477r = jVar;
            this.f18478s = u2Var;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-896270173, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
            }
            e1 e1Var = e1.f18470a;
            e1Var.c(this.f18475p, this.f18476q, this.f18477r, k1.n.f13140a, this.f18478s, e1Var.n(oVar, 6), e1Var.k(), e1Var.o(), oVar, 114822144, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.p f18479p;

        c(l9.p pVar) {
            this.f18479p = pVar;
        }

        public final void a(a3 a3Var, x0.o oVar, int i10) {
            if (!oVar.C((i10 & 17) != 16, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1459717586, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
            }
            this.f18479p.u(oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a((a3) obj, (x0.o) obj2, ((Number) obj3).intValue());
            return y8.n0.f23721a;
        }
    }

    private e1() {
    }

    public static y8.n0 a(e1 e1Var, String str, l9.p pVar, boolean z10,
                            boolean z11, y2.h1 h1Var, x.j jVar, boolean z12,
                            l9.p pVar2, l9.p pVar3, l9.p pVar4, l9.p pVar5,
                            l9.p pVar6, l9.p pVar7, l9.p pVar8, u2 u2Var,
                            z.p0 p0Var, l9.p pVar9, int i10, int i11, int i12,
                            x0.o oVar, int i13) {
        return f(e1Var, str, pVar, z10, z11, h1Var, jVar, z12, pVar2, pVar3,
                pVar4, pVar5, pVar6, pVar7, pVar8, u2Var, p0Var, pVar9, i10,
                i11, i12, oVar, i13);
    }

    public static y8.n0 b(e1 e1Var, boolean z10, boolean z11, x.j jVar, k1.n nVar, u2 u2Var, r1.v3 v3Var, float f10, float f11, int i10, int i11, x0.o oVar, int i12) {
        return d(e1Var, z10, z11, jVar, nVar, u2Var, v3Var, f10, f11, i10, i11, oVar, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final y8.n0 d(e1 e1Var, boolean z10, boolean z11, x.j jVar, k1.n nVar, u2 u2Var, r1.v3 v3Var, float f10, float f11, int i10, int i11, x0.o oVar, int i12) {
        e1Var.c(z10, z11, jVar, nVar, u2Var, v3Var, f10, f11, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final y8.n0 f(e1 e1Var, String str, l9.p pVar, boolean z10, boolean z11, y2.h1 h1Var, x.j jVar, boolean z12, l9.p pVar2, l9.p pVar3, l9.p pVar4, l9.p pVar5, l9.p pVar6, l9.p pVar7, l9.p pVar8, u2 u2Var, z.p0 p0Var, l9.p pVar9, int i10, int i11, int i12, x0.o oVar, int i13) {
        e1Var.e(str, pVar, z10, z11, h1Var, jVar, z12, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, u2Var, p0Var, pVar9, oVar, x0.l3.a(i10 | 1), x0.l3.a(i11), i12);
        return y8.n0.f23721a;
    }

    public static /* synthetic */ z.p0 i(e1 e1Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = u0.c0.J();
        }
        if ((i10 & 2) != 0) {
            f11 = u0.c0.J();
        }
        if ((i10 & 4) != 0) {
            f12 = u0.c0.J();
        }
        if ((i10 & 8) != 0) {
            f13 = u0.c0.J();
        }
        return e1Var.h(f10, f11, f12, f13);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0106  */
    /* JADX WARN: Code duplicated, block: B:101:0x0108  */
    /* JADX WARN: Code duplicated, block: B:104:0x0111  */
    /* JADX WARN: Code duplicated, block: B:123:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0150  */
    /* JADX WARN: Code duplicated, block: B:125:0x0153  */
    /* JADX WARN: Code duplicated, block: B:128:0x0158  */
    /* JADX WARN: Code duplicated, block: B:129:0x0163  */
    /* JADX WARN: Code duplicated, block: B:132:0x0168  */
    /* JADX WARN: Code duplicated, block: B:133:0x0171  */
    /* JADX WARN: Code duplicated, block: B:136:0x0176  */
    /* JADX WARN: Code duplicated, block: B:137:0x017b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0180  */
    /* JADX WARN: Code duplicated, block: B:141:0x018b  */
    /* JADX WARN: Code duplicated, block: B:144:0x019a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0209  */
    /* JADX WARN: Code duplicated, block: B:149:0x0212  */
    /* JADX WARN: Code duplicated, block: B:152:0x0221  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fa  */
    public final void c(boolean z10, boolean z11, x.j jVar, k1.n nVar, u2 u2Var, r1.v3 v3Var, float f10, float f11, x0.o oVar, int i10, int i11) {
        int i12 = i10;
        x0.o oVarP = oVar.p(1035477640);
        if ((i11 & 1) != 0) {
            i12 |= 6;
        } else if ((i10 & 6) == 0) {
            i12 |= oVarP.c(z10) ? 4 : 2;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.c(z11) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.U(jVar) ? 256 : 128;
        }
        int i17 = i11 & 8;
        k1.n nVar2 = nVar;
        if (i17 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= oVarP.U(nVar2) ? 2048 : 1024;
        }
        u2 u2Var2 = u2Var;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) != 0) {
                i12 |= 8192;
            } else {
                i12 |= oVarP.U(u2Var2) ? 16384 : 8192;
            }
        }
        r1.v3 v3Var2 = v3Var;
        if ((i10 & 196608) == 0) {
            if ((i11 & 32) != 0) {
                i12 |= 65536;
            } else {
                i12 |= oVarP.U(v3Var2) ? 131072 : 65536;
            }
        }
        float f12 = f10;
        if ((i10 & 1572864) == 0) {
            if ((i11 & 64) != 0) {
                i12 |= 524288;
            } else {
                i12 |= oVarP.h(f12) ? 1048576 : 524288;
            }
        }
        float f13 = f11;
        if ((i10 & 12582912) == 0) {
            if ((i11 & 128) != 0) {
                i12 |= 4194304;
            } else {
                i12 |= oVarP.h(f13) ? 8388608 : 4194304;
            }
        }
        if ((i11 & 256) != 0) {
            i12 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            i12 |= oVarP.U(this) ? 67108864 : 33554432;
        }

        k1.n nVar3;
        u2 u2Var3;
        r1.v3 v3Var3;
        float f14;
        float f15;
        x0.o oVar2;
        if (oVarP.C((38347923 & i12) != 38347922, i12 & 1)) {
            oVarP.o();
            k1.n nVar5;
            u2 u2Var4;
            r1.v3 v3Var4;
            float f17;
            float f18;
            int i14;
            if ((i10 & 1) == 0 || oVarP.H()) {
                if (i17 != 0) {
                    nVar5 = k1.n.f13140a;
                } else {
                    nVar5 = nVar2;
                }
                if ((i11 & 16) != 0) {
                    u2Var4 = g(oVarP, (i12 >> 24) & 14);
                    i12 &= -57345;
                } else {
                    u2Var4 = u2Var2;
                }
                if ((i11 & 32) != 0) {
                    v3Var4 = f18470a.n(oVarP, 6);
                    i12 &= -458753;
                } else {
                    v3Var4 = v3Var2;
                }
                if ((i11 & 64) != 0) {
                    f17 = f18474e;
                    i12 &= -3670017;
                } else {
                    f17 = f12;
                }
                if ((i11 & 128) != 0) {
                    f18 = f18473d;
                    i12 &= -29360129;
                } else {
                    f18 = f13;
                }
                i14 = i12;
            } else {
                oVarP.z();
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                }
                if ((i11 & 128) != 0) {
                    i12 &= -29360129;
                }
                i14 = i12;
                nVar5 = nVar2;
                u2Var4 = u2Var2;
                v3Var4 = v3Var2;
                f17 = f12;
                f18 = f13;
            }
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(1035477640, i14, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
            }
            int i20 = i14 >> 6;
            boolean zBooleanValue = ((Boolean) x.f.a(jVar, oVarP, i20 & 14).getValue()).booleanValue();
            n5 n5VarY = u0.c0.y(z10, z11, zBooleanValue, u2Var4, f17, f18, oVarP,
                    (i20 & 458752) | ((i14 >> 3) & 7168) | (i14 & 126) | (57344 & i20));
            r1.v3 v3Var5 = v3Var4;
            long jB = u2Var4.b(z10, z11, zBooleanValue);
            i0 i0Var = b1.b(w0.m.FastEffects, oVarP, 6);
            n5 n5VarE = e.a(jB, i0Var, null, null, oVarP, 0, 12);
            Object n5Value = n5VarY.getValue();
            k1.n nVarG = k.g(nVar5, (r) n5Value, v3Var5);
            t0.v2.a v2a = new t0.v2.a(new a(n5VarE));
            k1.n nVarL = u0.c0.L(nVarG, v2a, v3Var5);
            z.j.b(nVarL, oVarP, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
            nVar3 = nVar5;
            u2Var3 = u2Var4;
            v3Var3 = v3Var5;
            f14 = f17;
            f15 = f18;
            oVar2 = oVarP;
        } else {
            oVar2 = oVarP;
            oVar2.z();
            nVar3 = nVar2;
            u2Var3 = u2Var2;
            v3Var3 = v3Var2;
            f14 = f12;
            f15 = f13;
        }
        g4 g4VarW = oVar2.w();
        if (g4VarW != null) {
            g4VarW.a(new c1(this, z10, z11, jVar, nVar3, u2Var3, v3Var3, f14, f15, i10, i11));
        }
    }

    public final void e(final String str, final l9.p pVar, final boolean z10, final boolean z11, final y2.h1 h1Var, final x.j jVar, final boolean z12, final l9.p pVar2, final l9.p pVar3, final l9.p pVar4, final l9.p pVar5, final l9.p pVar6, final l9.p pVar7, final l9.p pVar8, final u2 u2Var, final z.p0 p0Var, final l9.p pVar9, final x0.o oVar, final int i10, final int i11, final int i12) {
        x0.o oVarP = oVar.p(-1732281618);
        int mask1;
        if ((i12 & 1) != 0) {
            mask1 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            mask1 = i10 | (oVarP.U(str) ? 4 : 2);
        } else {
            mask1 = i10;
        }
        if ((i12 & 2) != 0) {
            mask1 |= 0x30;
        } else if ((i10 & 0x30) == 0) {
            mask1 |= oVarP.l(pVar) ? 0x20 : 0x10;
        }
        if ((i12 & 4) != 0) {
            mask1 |= 0x180;
        } else if ((i10 & 0x180) == 0) {
            mask1 |= oVarP.c(z10) ? 0x100 : 0x80;
        }
        if ((i12 & 8) != 0) {
            mask1 |= 0xc00;
        } else if ((i10 & 0xc00) == 0) {
            mask1 |= oVarP.c(z11) ? 0x800 : 0x400;
        }
        if ((i12 & 0x10) != 0) {
            mask1 |= 0x6000;
        } else if ((i10 & 0x6000) == 0) {
            mask1 |= oVarP.U(h1Var) ? 0x4000 : 0x2000;
        }
        if ((i12 & 0x20) != 0) {
            mask1 |= 0x30000;
        } else if ((i10 & 0x30000) == 0) {
            mask1 |= oVarP.U(jVar) ? 0x20000 : 0x10000;
        }
        if ((i12 & 0x40) != 0) {
            mask1 |= 0x180000;
        } else if ((i10 & 0x180000) == 0) {
            mask1 |= oVarP.c(z12) ? 0x100000 : 0x80000;
        }
        if ((i12 & 0x80) != 0) {
            mask1 |= 0xc00000;
        } else if ((i10 & 0xc00000) == 0) {
            mask1 |= oVarP.l(pVar2) ? 0x800000 : 0x400000;
        }
        if ((i12 & 0x100) != 0) {
            mask1 |= 0x6000000;
        } else if ((i10 & 0x6000000) == 0) {
            mask1 |= oVarP.l(pVar3) ? 0x4000000 : 0x2000000;
        }
        if ((i12 & 0x200) != 0) {
            mask1 |= 0x30000000;
        } else if ((i10 & 0x30000000) == 0) {
            mask1 |= oVarP.l(pVar4) ? 0x20000000 : 0x10000000;
        }

        int mask2;
        if ((i12 & 0x400) != 0) {
            mask2 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            mask2 = i11 | (oVarP.l(pVar5) ? 4 : 2);
        } else {
            mask2 = i11;
        }
        if ((i12 & 0x800) != 0) {
            mask2 |= 0x30;
        } else if ((i11 & 0x30) == 0) {
            mask2 |= oVarP.l(pVar6) ? 0x20 : 0x10;
        }
        if ((i12 & 0x1000) != 0) {
            mask2 |= 0x180;
        } else if ((i11 & 0x180) == 0) {
            mask2 |= oVarP.l(pVar7) ? 0x100 : 0x80;
        }
        if ((i12 & 0x2000) != 0) {
            mask2 |= 0xc00;
        } else if ((i11 & 0xc00) == 0) {
            mask2 |= oVarP.l(pVar8) ? 0x800 : 0x400;
        }
        if ((i11 & 0x6000) == 0) {
            mask2 |= ((i12 & 0x4000) == 0 && oVarP.U(u2Var)) ? 0x4000 : 0x2000;
        }
        if ((i11 & 0x30000) == 0) {
            mask2 |= ((i12 & 0x8000) == 0 && oVarP.U(p0Var)) ? 0x20000 : 0x10000;
        }
        if ((i12 & 0x10000) != 0) {
            mask2 |= 0x180000;
        } else if ((i11 & 0x180000) == 0) {
            mask2 |= oVarP.l(pVar9) ? 0x100000 : 0x80000;
        }
        if ((i12 & 0x20000) != 0) {
            mask2 |= 0xc00000;
        } else if ((i11 & 0xc00000) == 0) {
            mask2 |= oVarP.U(this) ? 0x800000 : 0x400000;
        }

        boolean changed = (mask1 & 0x12492493) != 0x12492492
                || (mask2 & 0x492493) != 0x492492;
        boolean z12Use;
        l9.p pVar2Use;
        l9.p pVar3Use;
        l9.p pVar4Use;
        l9.p pVar5Use;
        l9.p pVar6Use;
        l9.p pVar7Use;
        l9.p pVar8Use;
        u2 u2Use;
        z.p0 p0Use;
        l9.p pVar9Use;
        if (oVarP.C(changed, mask1 & 1)) {
            oVarP.o();
            if ((i10 & 1) != 0 && !oVarP.H()) {
                oVarP.z();
                if ((i12 & 0x4000) != 0) {
                    mask2 &= -57345;
                }
                if ((i12 & 0x8000) != 0) {
                    mask2 &= -458753;
                }
                z12Use = z12;
                pVar2Use = pVar2;
                pVar3Use = pVar3;
                pVar4Use = pVar4;
                pVar5Use = pVar5;
                pVar6Use = pVar6;
                pVar7Use = pVar7;
                pVar8Use = pVar8;
                u2Use = u2Var;
                p0Use = p0Var;
                pVar9Use = pVar9;
            } else {
                z12Use = (i12 & 0x40) != 0 ? false : z12;
                pVar2Use = (i12 & 0x80) != 0 ? null : pVar2;
                pVar3Use = (i12 & 0x100) != 0 ? null : pVar3;
                pVar4Use = (i12 & 0x200) != 0 ? null : pVar4;
                pVar5Use = (i12 & 0x400) != 0 ? null : pVar5;
                pVar6Use = (i12 & 0x800) != 0 ? null : pVar6;
                pVar7Use = (i12 & 0x1000) != 0 ? null : pVar7;
                pVar8Use = (i12 & 0x2000) != 0 ? null : pVar8;
                if ((i12 & 0x4000) != 0) {
                    u2Use = g(oVarP, (mask2 >> 21) & 14);
                    mask2 &= -57345;
                } else {
                    u2Use = u2Var;
                }
                if ((i12 & 0x8000) != 0) {
                    p0Use = i(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    mask2 &= -458753;
                } else {
                    p0Use = p0Var;
                }
                if ((i12 & 0x10000) != 0) {
                    pVar9Use = f1.g.e(-896270173, true,
                            new b(z10, z12Use, jVar, u2Use), oVarP, 54);
                } else {
                    pVar9Use = pVar9;
                }
            }
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(-1732281618, mask1, mask2,
                        "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
            }
            boolean z19 = (mask1 & 14) == 4;
            boolean z20 = z19 | ((mask1 & 0xe000) == 0x4000);
            Object objG = oVarP.g();
            if (!z20 || objG == x0.o.f22761a.a()) {
                objG = h1Var.a(new t2.e(str, null, 2, null));
                oVarP.L(objG);
            }
            String strH = ((y2.f1) objG).b().h();
            u0.l0 l0Var = u0.l0.Outlined;
            t0.z2.a aVar = new t0.z2.a(false, null, null, 7, null);
            f1.b bVarE;
            if (pVar2Use == null) {
                oVarP.V(1927058812);
                oVarP.K();
                bVarE = null;
            } else {
                oVarP.V(1927058813);
                bVarE = f1.g.e(-1459717586, true, new c(pVar2Use), oVarP, 54);
                oVarP.K();
            }
            int i47 = mask1 >> 9;
            int i48 = mask2 << 21;
            int i49 = ((mask1 << 3) & 0x380) | 6 | (0x70000 & i47)
                    | (0x380000 & i47) | (i48 & 0x1c00000)
                    | (i48 & 0xe000000) | (i48 & 0x70000000);
            int i50 = (mask1 & 0x380) | ((mask2 >> 9) & 14)
                    | ((mask1 >> 6) & 0x70) | (i47 & 0x1c00)
                    | ((mask1 >> 3) & 0xe000) | (mask2 & 0x70000)
                    | ((mask2 << 6) & 0x380000) | ((mask2 << 3) & 0x1c00000);
            u0.c0.l(l0Var, strH, pVar, aVar,
                    bVarE, pVar3Use, pVar4Use, pVar5Use, pVar6Use, pVar7Use,
                    pVar8Use, z11, z10, z12Use, jVar, p0Use, u2Use, pVar9Use,
                    oVarP, i49, i50);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
            z12Use = z12;
            pVar2Use = pVar2;
            pVar3Use = pVar3;
            pVar4Use = pVar4;
            pVar5Use = pVar5;
            pVar6Use = pVar6;
            pVar7Use = pVar7;
            pVar8Use = pVar8;
            u2Use = u2Var;
            p0Use = p0Var;
            pVar9Use = pVar9;
        }
        x0.g4 g4Var = oVarP.w();
        if (g4Var != null) {
            g4Var.a(new d1(this, str, pVar, z10, z11, h1Var, jVar, z12Use,
                    pVar2Use, pVar3Use, pVar4Use, pVar5Use, pVar6Use,
                    pVar7Use, pVar8Use, u2Use, p0Use, pVar9Use, i10, i11, i12));
        }
    }
    public final u2 g(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-471651810, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1215)");
        }
        u2 u2VarJ = j(__NativeAlias_s0_f503cc.f18934a.a(oVar, 6), oVar, (i10 << 3) & 112);
        if (x0.y.L()) {
            x0.y.T();
        }
        return u2VarJ;
    }

    public final z.p0 h(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.g.h(f10, f11, f12, f13);
    }

    public final u2 j(m mVar, x0.o oVar, int i10) {
        u2 u2Var;
        if (x0.y.L()) {
            x0.y.U(-292363577, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1365)");
        }
        u2 u2VarC = mVar.c();
        if (u2VarC == null) {
            oVar.V(390452338);
            oVar.K();
            u2Var = null;
        } else {
            oVar.V(390452339);
            p0.o3 o3Var = (p0.o3) oVar.A(p0.q3.c());
            if (!m9.t.a(u2VarC.g(), o3Var)) {
                u2VarC = u2VarC.withColorScheme(o3Var);
                mVar.a0(u2VarC);
            }
            oVar.K();
            u2Var = u2VarC;
        }
        if (u2Var == null) {
            oVar.V(-1788321191);
            w0.o oVar2 = w0.o.f21547a;
            long j10 = p.j(mVar, oVar2.p());
            long j11 = p.j(mVar, oVar2.v());
            long jK = r1.o1.k(p.j(mVar, oVar2.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long j12 = p.j(mVar, oVar2.j());
            r1.o1.a aVar = r1.o1.f17182b;
            u2 u2Var2 = new u2(j10, j11, jK, j12, aVar.d(), aVar.d(), aVar.d(), aVar.d(), p.j(mVar, oVar2.a()), p.j(mVar, oVar2.i()), (p0.o3) oVar.A(p0.q3.c()), p.j(mVar, oVar2.s()), p.j(mVar, oVar2.B()), r1.o1.k(p.j(mVar, oVar2.f()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.m()), p.j(mVar, oVar2.r()), p.j(mVar, oVar2.A()), r1.o1.k(p.j(mVar, oVar2.e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.l()), p.j(mVar, oVar2.u()), p.j(mVar, oVar2.D()), r1.o1.k(p.j(mVar, oVar2.h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.o()), p.j(mVar, oVar2.q()), p.j(mVar, oVar2.z()), r1.o1.k(p.j(mVar, oVar2.d()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.k()), p.j(mVar, oVar2.w()), p.j(mVar, oVar2.w()), r1.o1.k(p.j(mVar, oVar2.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.w()), p.j(mVar, oVar2.t()), p.j(mVar, oVar2.C()), r1.o1.k(p.j(mVar, oVar2.g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.n()), p.j(mVar, oVar2.x()), p.j(mVar, oVar2.x()), r1.o1.k(p.j(mVar, oVar2.x()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.x()), p.j(mVar, oVar2.y()), p.j(mVar, oVar2.y()), r1.o1.k(p.j(mVar, oVar2.y()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), p.j(mVar, oVar2.y()), null);
            mVar.a0(u2Var2);
            oVar.K();
            u2Var = u2Var2;
        } else {
            oVar.V(-1788515437);
            oVar.K();
        }
        if (x0.y.L()) {
            x0.y.T();
        }
        return u2Var;
    }

    public final float k() {
        return f18474e;
    }

    public final float l() {
        return f18471b;
    }

    public final float m() {
        return f18472c;
    }

    public final r1.v3 n(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1066756961, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:887)");
        }
        r1.v3 v3VarG = n2.g(w0.o.f21547a.b(), oVar, 6);
        if (x0.y.L()) {
            x0.y.T();
        }
        return v3VarG;
    }

    public final float o() {
        return f18473d;
    }
}
