package fa;

import ca.a1;
import ca.b1;
import ca.g1;
import ca.s1;
import ca.y0;
import ca.z0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import yb.d2;
import yb.f2;
import yb.m2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import yb.d2;
import yb.f2;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class k0 extends x0 implements y0 {
    private final y0 A;
    private final ca.b.a B;
    private final boolean C;
    private final boolean D;
    private final boolean E;
    private final boolean F;
    private final boolean G;
    private final boolean H;
    private List I;
    private b1 J;
    private b1 K;
    private List L;
    private l0 M;
    private a1 N;
    private boolean O;
    private ca.w P;
    private ca.w Q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ca.e0 f10390x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ca.u f10391y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Collection f10392z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ca.m f10393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ca.e0 f10394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ca.u f10395c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ca.b.a f10398f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b1 f10401i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private gb.f f10403k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private yb.r0 f10404l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private y0 f10396d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f10397e = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d2 f10399g = d2.f23883b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f10400h = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f10402j = null;

        public a() {
            this.f10393a = k0.this.b();
            this.f10394b = k0.this.q();
            this.f10395c = k0.this.h();
            this.f10398f = k0.this.k();
            this.f10401i = k0.this.J;
            this.f10403k = k0.this.getName();
            this.f10404l = k0.this.getType();
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public y0 n() {
            return k0.this.W0(this);
        }

        z0 o() {
            y0 y0Var = this.f10396d;
            if (y0Var == null) {
                return null;
            }
            return y0Var.d();
        }

        a1 p() {
            y0 y0Var = this.f10396d;
            if (y0Var == null) {
                return null;
            }
            return y0Var.j();
        }

        public a q(boolean z10) {
            this.f10400h = z10;
            return this;
        }

        public a r(ca.b.a aVar) {
            if (aVar == null) {
                a(10);
            }
            this.f10398f = aVar;
            return this;
        }

        public a s(ca.e0 e0Var) {
            if (e0Var == null) {
                a(6);
            }
            this.f10394b = e0Var;
            return this;
        }

        public a t(ca.b bVar) {
            this.f10396d = (y0) bVar;
            return this;
        }

        public a u(ca.m mVar) {
            if (mVar == null) {
                a(0);
            }
            this.f10393a = mVar;
            return this;
        }

        public a v(d2 d2Var) {
            if (d2Var == null) {
                a(15);
            }
            this.f10399g = d2Var;
            return this;
        }

        public a w(ca.u uVar) {
            if (uVar == null) {
                a(8);
            }
            this.f10395c = uVar;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected k0(ca.m mVar, y0 y0Var, da.h hVar, ca.e0 e0Var, ca.u uVar, boolean z10, gb.f fVar, ca.b.a aVar, g1 g1Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        super(mVar, hVar, fVar, null, z10, g1Var);
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (e0Var == null) {
            M(2);
        }
        if (uVar == null) {
            M(3);
        }
        if (fVar == null) {
            M(4);
        }
        if (aVar == null) {
            M(5);
        }
        if (g1Var == null) {
            M(6);
        }
        this.f10392z = null;
        this.I = Collections.EMPTY_LIST;
        this.f10390x = e0Var;
        this.f10391y = uVar;
        this.A = y0Var == null ? this : y0Var;
        this.B = aVar;
        this.C = z11;
        this.D = z12;
        this.E = z13;
        this.F = z14;
        this.G = z15;
        this.H = z16;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    private static /* synthetic */ void M(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "modality";
                break;
            case 3:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30 /* 30 */:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30 /* 30 */:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static k0 U0(ca.m mVar, da.h hVar, ca.e0 e0Var, ca.u uVar, boolean z10, gb.f fVar, ca.b.a aVar, g1 g1Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        if (mVar == null) {
            M(7);
        }
        if (hVar == null) {
            M(8);
        }
        if (e0Var == null) {
            M(9);
        }
        if (uVar == null) {
            M(10);
        }
        if (fVar == null) {
            M(11);
        }
        if (aVar == null) {
            M(12);
        }
        if (g1Var == null) {
            M(13);
        }
        return new k0(mVar, null, hVar, e0Var, uVar, z10, fVar, aVar, g1Var, z11, z12, z13, z14, z15, z16);
    }

    private g1 Y0(boolean z10, y0 y0Var) {
        g1 g1VarN;
        if (z10) {
            if (y0Var == null) {
                y0Var = a();
            }
            g1VarN = y0Var.n();
        } else {
            g1VarN = g1.f7161a;
        }
        if (g1VarN == null) {
            M(28);
        }
        return g1VarN;
    }

    private static ca.z Z0(f2 f2Var, ca.x0 x0Var) {
        if (f2Var == null) {
            M(30);
        }
        if (x0Var == null) {
            M(31);
        }
        if (x0Var.g0() != null) {
            return x0Var.g0().c(f2Var);
        }
        return null;
    }

    private static ca.u e1(ca.u uVar, ca.b.a aVar) {
        return (aVar == ca.b.a.FAKE_OVERRIDE && ca.t.g(uVar.f())) ? ca.t.f7192h : uVar;
    }

    private static b1 j1(f2 f2Var, y0 y0Var, b1 b1Var) {
        yb.r0 r0VarQ = f2Var.q(b1Var.getType(), m2.IN_VARIANCE);
        if (r0VarQ == null) {
            return null;
        }
        return new n0(y0Var, new sb.c(y0Var, r0VarQ, ((sb.f) b1Var.getValue()).a(), b1Var.getValue()), b1Var.getAnnotations());
    }

    private static b1 k1(f2 f2Var, y0 y0Var, b1 b1Var) {
        yb.r0 r0VarQ = f2Var.q(b1Var.getType(), m2.IN_VARIANCE);
        if (r0VarQ == null) {
            return null;
        }
        return new n0(y0Var, new sb.d(y0Var, r0VarQ, b1Var.getValue()), b1Var.getAnnotations());
    }

    @Override // ca.y0
    public List A() {
        ArrayList arrayList = new ArrayList(2);
        l0 l0Var = this.M;
        if (l0Var != null) {
            arrayList.add(l0Var);
        }
        a1 a1Var = this.N;
        if (a1Var != null) {
            arrayList.add(a1Var);
        }
        return arrayList;
    }

    @Override // ca.d0
    public boolean D() {
        return this.G;
    }

    @Override // ca.b
    public void D0(Collection collection) {
        if (collection == null) {
            M(40);
        }
        this.f10392z = collection;
    }

    @Override // ca.t1
    public boolean F() {
        return this.D;
    }

    @Override // ca.d0
    public boolean K0() {
        return this.F;
    }

    @Override // ca.d0
    public boolean O() {
        return this.E;
    }

    @Override // ca.u1
    public boolean Q() {
        return this.H;
    }

    @Override // ca.a
    public Object T(ca.a.InterfaceC0120a interfaceC0120a) {
        return null;
    }

    @Override // ca.b
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public y0 B(ca.m mVar, ca.e0 e0Var, ca.u uVar, ca.b.a aVar, boolean z10) {
        y0 y0VarN = d1().u(mVar).t(null).s(e0Var).w(uVar).r(aVar).q(z10).n();
        if (y0VarN == null) {
            M(42);
        }
        return y0VarN;
    }

    protected k0 V0(ca.m mVar, ca.e0 e0Var, ca.u uVar, y0 y0Var, ca.b.a aVar, gb.f fVar, g1 g1Var) {
        if (mVar == null) {
            M(32);
        }
        if (e0Var == null) {
            M(33);
        }
        if (uVar == null) {
            M(34);
        }
        if (aVar == null) {
            M(35);
        }
        if (fVar == null) {
            M(36);
        }
        if (g1Var == null) {
            M(37);
        }
        return new k0(mVar, y0Var, getAnnotations(), e0Var, uVar, l0(), fVar, aVar, g1Var, w0(), F(), O(), K0(), D(), Q());
    }

    protected y0 W0(a aVar) {
        b1 b1Var;
        l9.a aVar2;
        if (aVar == null) {
            M(29);
        }
        k0 k0VarV0 = V0(aVar.f10393a, aVar.f10394b, aVar.f10395c, aVar.f10396d, aVar.f10398f, aVar.f10403k, Y0(aVar.f10397e, aVar.f10396d));
        List typeParameters = aVar.f10402j == null ? getTypeParameters() : aVar.f10402j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        f2 f2VarB = yb.c0.b(typeParameters, aVar.f10399g, k0VarV0, arrayList);
        yb.r0 r0Var = aVar.f10404l;
        yb.r0 r0VarQ = f2VarB.q(r0Var, m2.OUT_VARIANCE);
        if (r0VarQ == null) {
            return null;
        }
        yb.r0 r0VarQ2 = f2VarB.q(r0Var, m2.IN_VARIANCE);
        if (r0VarQ2 != null) {
            k0VarV0.f1(r0VarQ2);
        }
        b1 b1Var2 = aVar.f10401i;
        if (b1Var2 != null) {
            b1 b1VarC = b1Var2.c(f2VarB);
            if (b1VarC == null) {
                return null;
            }
            b1Var = b1VarC;
        } else {
            b1Var = null;
        }
        b1 b1Var3 = this.K;
        b1 b1VarK1 = b1Var3 != null ? k1(f2VarB, k0VarV0, b1Var3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            b1 b1VarJ1 = j1(f2VarB, k0VarV0, (b1) it.next());
            if (b1VarJ1 != null) {
                arrayList2.add(b1VarJ1);
            }
        }
        k0VarV0.h1(r0VarQ, arrayList, b1Var, b1VarK1, arrayList2);
        l0 l0Var = this.M == null ? null : new l0(k0VarV0, this.M.getAnnotations(), aVar.f10394b, e1(this.M.h(), aVar.f10398f), this.M.Y(), this.M.D(), this.M.m(), aVar.f10398f, aVar.o(), g1.f7161a);
        if (l0Var != null) {
            yb.r0 r0VarG = this.M.g();
            l0Var.S0(Z0(f2VarB, this.M));
            l0Var.V0(r0VarG != null ? f2VarB.q(r0VarG, m2.OUT_VARIANCE) : null);
        }
        m0 m0Var = this.N == null ? null : new m0(k0VarV0, this.N.getAnnotations(), aVar.f10394b, e1(this.N.h(), aVar.f10398f), this.N.Y(), this.N.D(), this.N.m(), aVar.f10398f, aVar.p(), g1.f7161a);
        if (m0Var != null) {
            List listV0 = s.V0(m0Var, this.N.l(), f2VarB, false, false, null);
            if (listV0 == null) {
                k0VarV0.g1(true);
                listV0 = Collections.singletonList(m0.U0(m0Var, ob.e.m(aVar.f10393a).I(), ((s1) this.N.l().get(0)).getAnnotations()));
            }
            if (listV0.size() != 1) {
                throw new IllegalStateException();
            }
            m0Var.S0(Z0(f2VarB, this.N));
            m0Var.W0((s1) listV0.get(0));
        }
        ca.w wVar = this.P;
        r rVar = wVar == null ? null : new r(wVar.getAnnotations(), k0VarV0);
        ca.w wVar2 = this.Q;
        k0VarV0.b1(l0Var, m0Var, rVar, wVar2 == null ? null : new r(wVar2.getAnnotations(), k0VarV0));
        if (aVar.f10400h) {
            ic.k kVarH = ic.k.h();
            Iterator it2 = f().iterator();
            while (it2.hasNext()) {
                kVarH.add(((y0) it2.next()).c(f2VarB));
            }
            k0VarV0.D0(kVarH);
        }
        if (F() && (aVar2 = this.f10489w) != null) {
            k0VarV0.Q0(this.f10488v, aVar2);
        }
        return k0VarV0;
    }

    @Override // ca.y0
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public l0 d() {
        return this.M;
    }

    public void a1(l0 l0Var, a1 a1Var) {
        b1(l0Var, a1Var, null, null);
    }

    public void b1(l0 l0Var, a1 a1Var, ca.w wVar, ca.w wVar2) {
        this.M = l0Var;
        this.N = a1Var;
        this.P = wVar;
        this.Q = wVar2;
    }

    public boolean c1() {
        return this.O;
    }

    public a d1() {
        return new a();
    }

    @Override // ca.a
    public Collection f() {
        Collection collection = this.f10392z;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            M(41);
        }
        return collection;
    }

    public void f1(yb.r0 r0Var) {
        if (r0Var == null) {
            M(14);
        }
    }

    @Override // fa.w0, ca.a
    public yb.r0 g() {
        yb.r0 type = getType();
        if (type == null) {
            M(23);
        }
        return type;
    }

    public void g1(boolean z10) {
        this.O = z10;
    }

    @Override // fa.w0, ca.a
    public List getTypeParameters() {
        List list = this.L;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // ca.q
    public ca.u h() {
        ca.u uVar = this.f10391y;
        if (uVar == null) {
            M(25);
        }
        return uVar;
    }

    public void h1(yb.r0 r0Var, List list, b1 b1Var, b1 b1Var2, List list2) {
        if (r0Var == null) {
            M(17);
        }
        if (list == null) {
            M(18);
        }
        if (list2 == null) {
            M(19);
        }
        L0(r0Var);
        this.L = new ArrayList(list);
        this.K = b1Var2;
        this.J = b1Var;
        this.I = list2;
    }

    @Override // fa.w0, ca.a
    public b1 i0() {
        return this.J;
    }

    public void i1(ca.u uVar) {
        if (uVar == null) {
            M(20);
        }
        this.f10391y = uVar;
    }

    @Override // ca.y0
    public a1 j() {
        return this.N;
    }

    @Override // ca.b
    public ca.b.a k() {
        ca.b.a aVar = this.B;
        if (aVar == null) {
            M(39);
        }
        return aVar;
    }

    @Override // fa.w0, ca.a
    public b1 n0() {
        return this.K;
    }

    @Override // ca.y0
    public ca.w p0() {
        return this.Q;
    }

    @Override // ca.d0
    public ca.e0 q() {
        ca.e0 e0Var = this.f10390x;
        if (e0Var == null) {
            M(24);
        }
        return e0Var;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        try {
            return oVar.a(this, obj);
        } catch (java.io.IOException failure) {
            throw k0.<RuntimeException>nativeRethrow(failure);
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }

    @Override // ca.y0
    public ca.w t0() {
        return this.P;
    }

    @Override // ca.a
    public List v0() {
        List list = this.I;
        if (list == null) {
            M(22);
        }
        return list;
    }

    @Override // ca.t1
    public boolean w0() {
        return this.C;
    }

    @Override // ca.i1
    public y0 c(f2 f2Var) {
        if (f2Var == null) {
            M(27);
        }
        return f2Var.l() ? this : d1().v(f2Var.k()).t(a()).n();
    }

    @Override // fa.n, fa.m, ca.m
    public y0 a() {
        y0 y0Var = this.A;
        y0 y0VarA = y0Var == this ? this : y0Var.a();
        if (y0VarA == null) {
            M(38);
        }
        return y0VarA;
    }
}
