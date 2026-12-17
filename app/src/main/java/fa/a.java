package fa;

import ca.b1;
import ca.k1;
import java.util.Collections;
import java.util.List;
import yb.c1;
import yb.d2;
import yb.f2;
import yb.i2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final gb.f f10321q;

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
        throw (E) failure;
    }

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final xb.i f10322r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final xb.i f10323s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final xb.i f10324t;

    /* JADX INFO: renamed from: fa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0177a implements l9.a {

        /* JADX INFO: renamed from: fa.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0178a implements l9.l {
            C0178a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c1 m(zb.g gVar) {
                ca.h hVarF = gVar.f(fa.a.this);
                if (hVarF == null) {
                    return (c1) fa.a.this.f10322r.b();
                }
                if (hVarF instanceof k1) {
                    return yb.u0.c((k1) hVarF, i2.g(hVarF.o().a()));
                }
                return hVarF instanceof z ? i2.v(hVarF.o().b(gVar), ((z) hVarF).h0(gVar), this) : hVarF.w();
            }

            @Override
            public Object m(Object codexArg1) {
                return m((zb.g) codexArg1);
            }
        }

        C0177a() {
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c1 b() {
            fa.a aVar = fa.a.this;
            return i2.u(aVar, aVar.J0(), new C0178a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements l9.a {
        b() {
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public rb.k b() {
            return new rb.g(fa.a.this.J0());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements l9.a {
        c() {
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b1 b() {
            return new t(fa.a.this);
        }
    }

    public a(xb.n nVar, gb.f fVar) {
        if (nVar == null) {
            G0(0);
        }
        if (fVar == null) {
            G0(1);
        }
        this.f10321q = fVar;
        this.f10322r = nVar.f(new C0177a());
        this.f10323s = nVar.f(new b());
        this.f10324t = nVar.f(new c());
    }

    private static /* synthetic */ void G0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ca.e
    public rb.k C(d2 d2Var) {
        if (d2Var == null) {
            G0(15);
        }
        rb.k kVarM = M(d2Var, ob.e.r(kb.i.g(this)));
        if (kVarM == null) {
            G0(16);
        }
        return kVarM;
    }

    @Override // ca.e
    public rb.k E0() {
        rb.k kVar = (rb.k) this.f10323s.b();
        if (kVar == null) {
            G0(4);
        }
        return kVar;
    }

    @Override // ca.e
    public rb.k J0() {
        rb.k kVarH0 = h0(ob.e.r(kb.i.g(this)));
        if (kVarH0 == null) {
            G0(17);
        }
        return kVarH0;
    }

    @Override // ca.i1
    /* JADX INFO: renamed from: L0 */
    public ca.e c(f2 f2Var) {
        if (f2Var == null) {
            G0(18);
        }
        return f2Var.l() ? this : new y(this, f2Var);
    }

    @Override // fa.z
    public rb.k M(d2 d2Var, zb.g gVar) {
        if (d2Var == null) {
            G0(10);
        }
        if (gVar == null) {
            G0(11);
        }
        if (!d2Var.f()) {
            return new rb.t(h0(gVar), f2.h(d2Var));
        }
        rb.k kVarH0 = h0(gVar);
        if (kVarH0 == null) {
            G0(12);
        }
        return kVarH0;
    }

    @Override // ca.e
    public List M0() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            G0(6);
        }
        return list;
    }

    @Override // ca.e
    public b1 P0() {
        b1 b1Var = (b1) this.f10324t.b();
        if (b1Var == null) {
            G0(5);
        }
        return b1Var;
    }

    @Override // ca.j0
    public gb.f getName() {
        gb.f fVar = this.f10321q;
        if (fVar == null) {
            G0(2);
        }
        return fVar;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        try {
            return oVar.g(this, obj);
        } catch (java.io.IOException failure) {
            throw __nativeRethrow$R967(failure);
        }
    }

    @Override // ca.e, ca.h
    public c1 w() {
        c1 c1Var = (c1) this.f10322r.b();
        if (c1Var == null) {
            G0(20);
        }
        return c1Var;
    }

    @Override // ca.m
    public ca.e a() {
        return this;
    }
}
