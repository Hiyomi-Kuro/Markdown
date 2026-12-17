package d0;

import android.view.KeyEvent;
import java.util.Spliterator;

import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_y2_98c4c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final __NativeAlias_p1_98c4c2 f9003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.n2 f9004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y2.w0 f9005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p0.n3 f9008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y2.m0 f9009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u3 f9010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v0 f9011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f1 f9012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l9.l f9013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f9014l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9015a;

        static {
            int[] iArr = new int[d1.values().length];
            try {
                iArr[d1.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d1.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d1.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d1.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d1.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d1.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d1.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[d1.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[d1.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[d1.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[d1.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[d1.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[d1.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[d1.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[d1.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[d1.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[d1.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[d1.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[d1.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[d1.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[d1.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[d1.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[d1.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[d1.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[d1.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[d1.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[d1.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[d1.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[d1.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[d1.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[d1.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[d1.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[d1.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[d1.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[d1.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[d1.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[d1.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[d1.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[d1.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[d1.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[d1.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[d1.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[d1.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[d1.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[d1.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[d1.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[d1.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[d1.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[d1.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f9015a = iArr;
        }
    }

    public /* synthetic */ __NativeAlias_y2_98c4c2(__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, y2.w0 w0Var, boolean z10, boolean z11, p0.n3 n3Var, y2.m0 m0Var, u3 u3Var, v0 v0Var, f1 f1Var, l9.l lVar, int i10, m9.k kVar) {
        this(p1Var, n2Var, w0Var, z10, z11, n3Var, m0Var, u3Var, v0Var, f1Var, lVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(y2.w0 w0Var) {
        return y8.n0.f23721a;
    }

    private final void l(List list) {
        y2.l lVarS = this.f9003a.s();
        List listL0 = z8.u.L0(list);
        listL0.add(0, new y2.o());
        this.f9013k.m(lVarS.b(listL0));
    }

    private final void m(y2.i iVar) {
        l(z8.u.e(iVar));
    }

    private final void n(l9.l lVar) {
        p0.k2 k2Var = new p0.k2(this.f9005c, this.f9009g, this.f9003a.n(), this.f9008f);
        lVar.m(k2Var);
        if (t2.v2.g(k2Var.v(), this.f9005c.k()) && m9.t.a(k2Var.e(), this.f9005c.i())) {
            return;
        }
        this.f9013k.m(k2Var.a0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(d1 d1Var, __NativeAlias_y2_98c4c2 y2Var, m9.k0 k0Var, p0.k2 k2Var) {
        y2.w0 w0VarG;
        y2.w0 w0VarC;
        switch (d1Var == null ? -1 : a.f9015a[d1Var.ordinal()]) {
            case 1:
                y2Var.f9004b.A(false);
                return y8.n0.f23721a;
            case 2:
                y2Var.f9004b.s0();
                return y8.n0.f23721a;
            case 3:
                y2Var.f9004b.E();
                return y8.n0.f23721a;
            case 4:
                k2Var.b(new l9.l() { // from class: d0.q2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.t((p0.k2) obj);
                    }
                });
                return y8.n0.f23721a;
            case 5:
                k2Var.c(new l9.l() { // from class: d0.r2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.u((p0.k2) obj);
                    }
                });
                return y8.n0.f23721a;
            case 6:
                k2Var.C();
                return y8.n0.f23721a;
            case 7:
                k2Var.K();
                return y8.n0.f23721a;
            case 8:
                k2Var.H();
                return y8.n0.f23721a;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                k2Var.E();
                return y8.n0.f23721a;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                k2Var.R();
                return y8.n0.f23721a;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                k2Var.A();
                return y8.n0.f23721a;
            case 12:
                k2Var.d0();
                return y8.n0.f23721a;
            case 13:
                k2Var.c0();
                return y8.n0.f23721a;
            case 14:
                k2Var.Q();
                return y8.n0.f23721a;
            case 15:
                k2Var.N();
                return y8.n0.f23721a;
            case 16:
                k2Var.O();
                return y8.n0.f23721a;
            case 17:
                k2Var.P();
                return y8.n0.f23721a;
            case 18:
                k2Var.M();
                return y8.n0.f23721a;
            case 19:
                k2Var.L();
                return y8.n0.f23721a;
            case 20:
                List listZ = k2Var.Z(new l9.l() { // from class: d0.s2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.v((p0.k2) obj);
                    }
                });
                if (listZ != null) {
                    y2Var.l(listZ);
                    y8.n0 n0Var = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 21:
                List listZ2 = k2Var.Z(new l9.l() { // from class: d0.t2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.w((p0.k2) obj);
                    }
                });
                if (listZ2 != null) {
                    y2Var.l(listZ2);
                    y8.n0 n0Var2 = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 22:
                List listZ3 = k2Var.Z(new l9.l() { // from class: d0.u2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.x((p0.k2) obj);
                    }
                });
                if (listZ3 != null) {
                    y2Var.l(listZ3);
                    y8.n0 n0Var3 = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 23:
                List listZ4 = k2Var.Z(new l9.l() { // from class: d0.v2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.q((p0.k2) obj);
                    }
                });
                if (listZ4 != null) {
                    y2Var.l(listZ4);
                    y8.n0 n0Var4 = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 24:
                List listZ5 = k2Var.Z(new l9.l() { // from class: d0.w2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.r((p0.k2) obj);
                    }
                });
                if (listZ5 != null) {
                    y2Var.l(listZ5);
                    y8.n0 n0Var5 = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 25:
                List listZ6 = k2Var.Z(new l9.l() { // from class: d0.x2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_y2_98c4c2.s((p0.k2) obj);
                    }
                });
                if (listZ6 != null) {
                    y2Var.l(listZ6);
                    y8.n0 n0Var6 = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 26:
                if (y2Var.f9007e) {
                    k0Var.f14416p = ((Boolean) y2Var.f9003a.q().m(y2.s.j(y2Var.f9014l))).booleanValue();
                } else {
                    y2Var.m(new y2.a("\n", 1));
                }
                y8.n0 n0Var7 = y8.n0.f23721a;
                return y8.n0.f23721a;
            case 27:
                if (y2Var.f9007e) {
                    k0Var.f14416p = false;
                } else {
                    y2Var.m(new y2.a("\t", 1));
                }
                y8.n0 n0Var8 = y8.n0.f23721a;
                return y8.n0.f23721a;
            case 28:
                k2Var.S();
                return y8.n0.f23721a;
            case 29:
                ((p0.k2) k2Var.B()).T();
                return y8.n0.f23721a;
            case 30 /* 30 */:
                ((p0.k2) k2Var.J()).T();
                return y8.n0.f23721a;
            case 31:
                ((p0.k2) k2Var.C()).T();
                return y8.n0.f23721a;
            case 32:
                ((p0.k2) k2Var.K()).T();
                return y8.n0.f23721a;
            case 33:
                ((p0.k2) k2Var.H()).T();
                return y8.n0.f23721a;
            case 34:
                ((p0.k2) k2Var.E()).T();
                return y8.n0.f23721a;
            case 35:
                ((p0.k2) k2Var.Q()).T();
                return y8.n0.f23721a;
            case 36:
                ((p0.k2) k2Var.N()).T();
                return y8.n0.f23721a;
            case 37:
                ((p0.k2) k2Var.O()).T();
                return y8.n0.f23721a;
            case 38:
                ((p0.k2) k2Var.P()).T();
                return y8.n0.f23721a;
            case 39:
                ((p0.k2) k2Var.R()).T();
                return y8.n0.f23721a;
            case 40:
                ((p0.k2) k2Var.A()).T();
                return y8.n0.f23721a;
            case 41:
                k2Var.d0().T();
                return y8.n0.f23721a;
            case 42:
                k2Var.c0().T();
                return y8.n0.f23721a;
            case 43:
                ((p0.k2) k2Var.M()).T();
                return y8.n0.f23721a;
            case 44:
                ((p0.k2) k2Var.L()).T();
                return y8.n0.f23721a;
            case 45:
                k2Var.d();
                return y8.n0.f23721a;
            case 46:
                u3 u3Var = y2Var.f9010h;
                if (u3Var != null) {
                    u3Var.b(k2Var.a0());
                }
                u3 u3Var2 = y2Var.f9010h;
                if (u3Var2 != null && (w0VarG = u3Var2.g()) != null) {
                    y2Var.f9013k.m(w0VarG);
                    y8.n0 n0Var9 = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 47:
                u3 u3Var3 = y2Var.f9010h;
                if (u3Var3 != null && (w0VarC = u3Var3.c()) != null) {
                    y2Var.f9013k.m(w0VarC);
                    y8.n0 n0Var10 = y8.n0.f23721a;
                }
                return y8.n0.f23721a;
            case 48:
                e1.b();
            case 49:
                y8.n0 n0Var11 = y8.n0.f23721a;
                return y8.n0.f23721a;
            default:
                throw new y8.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.i q(p0.k2 k2Var) {
        Integer numM = k2Var.m();
        if (numM != null) {
            return new y2.g(0, numM.intValue() - t2.v2.i(k2Var.v()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.i r(p0.k2 k2Var) {
        Integer numI = k2Var.i();
        if (numI == null) {
            return null;
        }
        return new y2.g(t2.v2.i(k2Var.v()) - numI.intValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.i s(p0.k2 k2Var) {
        Integer numF = k2Var.f();
        if (numF != null) {
            return new y2.g(0, numF.intValue() - t2.v2.i(k2Var.v()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 t(p0.k2 k2Var) {
        k2Var.B();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 u(p0.k2 k2Var) {
        k2Var.J();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.i v(p0.k2 k2Var) {
        int iR = k2Var.r();
        if (iR == -1) {
            return null;
        }
        return new y2.g(t2.v2.i(k2Var.v()) - iR, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.i w(p0.k2 k2Var) {
        int iL = k2Var.l();
        if (iL != -1) {
            return new y2.g(0, iL - t2.v2.i(k2Var.v()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.i x(p0.k2 k2Var) {
        Integer numU = k2Var.u();
        if (numU == null) {
            return null;
        }
        return new y2.g(t2.v2.i(k2Var.v()) - numU.intValue(), 0);
    }

    private final y2.a y(KeyEvent keyEvent) {
        Integer numA;
        if (__NativeAlias_a3_98c4c2.a(keyEvent) && (numA = this.f9011i.a(keyEvent)) != null) {
            return new y2.a(z1.a(new StringBuilder(), numA.intValue()).toString(), 1);
        }
        return null;
    }

    public final boolean o(KeyEvent keyEvent) {
        final d1 d1VarA;
        y2.a aVarY = y(keyEvent);
        if (aVarY != null) {
            if (!this.f9006d) {
                return false;
            }
            m(aVarY);
            this.f9008f.b();
            return true;
        }
        if (!b2.c.e(b2.d.b(keyEvent), b2.c.f6185a.a()) || (d1VarA = this.f9012j.a(keyEvent)) == null || (d1VarA.f() && !this.f9006d)) {
            return false;
        }
        final m9.k0 k0Var = new m9.k0();
        k0Var.f14416p = true;
        n(new l9.l() { // from class: d0.o2
            @Override // l9.l
            public final Object m(Object obj) {
                return __NativeAlias_y2_98c4c2.p(d1VarA, __NativeAlias_y2_98c4c2.this, k0Var, (p0.k2) obj);
            }
        });
        u3 u3Var = this.f9010h;
        if (u3Var != null) {
            u3Var.a();
        }
        return k0Var.f14416p;
    }

    private __NativeAlias_y2_98c4c2(__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, y2.w0 w0Var, boolean z10, boolean z11, p0.n3 n3Var, y2.m0 m0Var, u3 u3Var, v0 v0Var, f1 f1Var, l9.l lVar, int i10) {
        this.f9003a = p1Var;
        this.f9004b = n2Var;
        this.f9005c = w0Var;
        this.f9006d = z10;
        this.f9007e = z11;
        this.f9008f = n3Var;
        this.f9009g = m0Var;
        this.f9010h = u3Var;
        this.f9011i = v0Var;
        this.f9012j = f1Var;
        this.f9013k = lVar;
        this.f9014l = i10;
    }

    public /* synthetic */ __NativeAlias_y2_98c4c2(__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var, y2.w0 w0Var, boolean z10, boolean z11, p0.n3 n3Var, y2.m0 m0Var, u3 u3Var, v0 v0Var, f1 f1Var, l9.l lVar, int i10, int i11, m9.k kVar) {
        this(p1Var, n2Var, (i11 & 4) != 0 ? new y2.w0((String) null, 0L, (t2.v2) null, 7, (m9.k) null) : w0Var, (i11 & 8) != 0 ? true : z10, (i11 & 16) != 0 ? false : z11, n3Var, (i11 & 64) != 0 ? y2.m0.f23489a.a() : m0Var, (i11 & Uuid.SIZE_BITS) != 0 ? null : u3Var, v0Var, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? __NativeAlias_h1_98c4c2.a() : f1Var, (i11 & Spliterator.IMMUTABLE) != 0 ? new l9.l() { // from class: d0.p2
            @Override // l9.l
            public final Object m(Object obj) {
                return __NativeAlias_y2_98c4c2.k((y2.w0) obj);
            }
        } : lVar, i10, null);
    }
}
