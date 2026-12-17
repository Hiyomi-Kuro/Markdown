package fa;

import ca.g1;
import ca.j1;
import ca.l1;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import yb.c1;
import yb.m2;
import yb.q1;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends n implements l1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final m2 f10357t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f10358u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f10359v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final xb.i f10360w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final xb.i f10361x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final xb.n f10362y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements l9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ xb.n f10363p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j1 f10364q;

        a(xb.n nVar, j1 j1Var) {
            this.f10363p = nVar;
            this.f10364q = j1Var;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u1 b() {
            return new c(h.this, this.f10363p, this.f10364q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements l9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ gb.f f10366p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements l9.a {
            a() {
            }

            @Override // l9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public rb.k b() {
                return rb.x.m("Scope for type parameter " + b.this.f10366p.f(), h.this.getUpperBounds());
            }
        }

        b(gb.f fVar) {
            this.f10366p = fVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c1 b() {
            return yb.u0.m(q1.f23977q.k(), h.this.o(), Collections.EMPTY_LIST, false, new rb.i(new a()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c extends yb.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j1 f10369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h f10370e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h hVar, xb.n nVar, j1 j1Var) {
            super(nVar);
            if (nVar == null) {
                I(0);
            }
            this.f10370e = hVar;
            this.f10369d = j1Var;
        }

        private static /* synthetic */ void I(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // yb.p
        protected void A(yb.r0 r0Var) {
            if (r0Var == null) {
                I(6);
            }
            this.f10370e.Q0(r0Var);
        }

        @Override // yb.u1
        public List a() {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                I(2);
            }
            return list;
        }

        @Override // yb.v, yb.u1
        public ca.h d() {
            h hVar = this.f10370e;
            if (hVar == null) {
                I(3);
            }
            return hVar;
        }

        @Override // yb.u1
        public boolean e() {
            return true;
        }

        @Override // yb.u1
        public z9.i i() {
            z9.i iVarM = ob.e.m(this.f10370e);
            if (iVarM == null) {
                I(4);
            }
            return iVarM;
        }

        @Override // yb.v
        protected boolean j(ca.h hVar) {
            if (hVar == null) {
                I(9);
            }
            return (hVar instanceof l1) && kb.g.f13394a.m(this.f10370e, (l1) hVar, true);
        }

        @Override // yb.p
        protected Collection s() {
            List listR0 = this.f10370e.R0();
            if (listR0 == null) {
                I(1);
            }
            return listR0;
        }

        @Override // yb.p
        protected yb.r0 t() {
            return ac.l.d(ac.k.J, new String[0]);
        }

        public String toString() {
            return this.f10370e.getName().toString();
        }

        @Override // yb.p
        protected j1 w() {
            j1 j1Var = this.f10369d;
            if (j1Var == null) {
                I(5);
            }
            return j1Var;
        }

        @Override // yb.p
        protected List y(List list) {
            if (list == null) {
                I(7);
            }
            List listL0 = this.f10370e.L0(list);
            if (listL0 == null) {
                I(8);
            }
            return listL0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected h(xb.n nVar, ca.m mVar, da.h hVar, gb.f fVar, m2 m2Var, boolean z10, int i10, g1 g1Var, j1 j1Var) {
        super(mVar, hVar, fVar, g1Var);
        if (nVar == null) {
            M(0);
        }
        if (mVar == null) {
            M(1);
        }
        if (hVar == null) {
            M(2);
        }
        if (fVar == null) {
            M(3);
        }
        if (m2Var == null) {
            M(4);
        }
        if (g1Var == null) {
            M(5);
        }
        if (j1Var == null) {
            M(6);
        }
        this.f10357t = m2Var;
        this.f10358u = z10;
        this.f10359v = i10;
        this.f10360w = nVar.f(new a(nVar, j1Var));
        this.f10361x = nVar.f(new b(fVar));
        this.f10362y = nVar;
    }

    private static /* synthetic */ void M(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[1] = "getTypeConstructor";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[1] = "getDefaultType";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ca.l1
    public boolean K() {
        return this.f10358u;
    }

    protected List L0(List list) {
        if (list == null) {
            M(12);
        }
        if (list == null) {
            M(13);
        }
        return list;
    }

    protected abstract void Q0(yb.r0 r0Var);

    protected abstract List R0();

    @Override // ca.l1
    public int getIndex() {
        return this.f10359v;
    }

    @Override // ca.l1
    public List getUpperBounds() {
        List listC = ((c) o()).c();
        if (listC == null) {
            M(8);
        }
        return listC;
    }

    @Override // ca.l1
    public xb.n k0() {
        xb.n nVar = this.f10362y;
        if (nVar == null) {
            M(14);
        }
        return nVar;
    }

    @Override // ca.l1, ca.h
    public final u1 o() {
        u1 u1Var = (u1) this.f10360w.b();
        if (u1Var == null) {
            M(9);
        }
        return u1Var;
    }

    @Override // ca.l1
    public boolean q0() {
        return false;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        return oVar.b(this, obj);
    }

    @Override // ca.l1
    public m2 t() {
        m2 m2Var = this.f10357t;
        if (m2Var == null) {
            M(7);
        }
        return m2Var;
    }

    @Override // ca.h
    public c1 w() {
        c1 c1Var = (c1) this.f10361x.b();
        if (c1Var == null) {
            M(10);
        }
        return c1Var;
    }

    @Override // fa.n, fa.m, ca.m
    public l1 a() {
        l1 l1Var = (l1) super.a();
        if (l1Var == null) {
            M(11);
        }
        return l1Var;
    }
}
