package fa;

import ca.b1;
import ca.g1;
import ca.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import yb.f2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 extends n {
    private ca.z A;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f10380t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f10381u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ca.e0 f10382v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final y0 f10383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f10384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ca.b.a f10385y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ca.u f10386z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(ca.e0 e0Var, ca.u uVar, y0 y0Var, da.h hVar, gb.f fVar, boolean z10, boolean z11, boolean z12, ca.b.a aVar, g1 g1Var) {
        super(y0Var.b(), hVar, fVar, g1Var);
        if (e0Var == null) {
            M(0);
        }
        if (uVar == null) {
            M(1);
        }
        if (y0Var == null) {
            M(2);
        }
        if (hVar == null) {
            M(3);
        }
        if (fVar == null) {
            M(4);
        }
        if (g1Var == null) {
            M(5);
        }
        this.A = null;
        this.f10382v = e0Var;
        this.f10386z = uVar;
        this.f10383w = y0Var;
        this.f10380t = z10;
        this.f10381u = z11;
        this.f10384x = z12;
        this.f10385y = aVar;
    }

    private static /* synthetic */ void M(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[1] = "getTypeParameters";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[1] = "getModality";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public boolean C0() {
        return false;
    }

    public boolean D() {
        return this.f10381u;
    }

    public void D0(Collection collection) {
        if (collection == null) {
            M(16);
        }
    }

    public y0 H0() {
        y0 y0Var = this.f10383w;
        if (y0Var == null) {
            M(13);
        }
        return y0Var;
    }

    public boolean I0() {
        return false;
    }

    public boolean K0() {
        return false;
    }

    public boolean L() {
        return false;
    }

    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public ca.x0 B(ca.m mVar, ca.e0 e0Var, ca.u uVar, ca.b.a aVar, boolean z10) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    public boolean N0() {
        return false;
    }

    public boolean O() {
        return false;
    }

    protected Collection Q0(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        for (y0 y0Var : (java.lang.Iterable<y0>) H0().f()) {
            ca.d0 d0VarD = z10 ? y0Var.d() : y0Var.j();
            if (d0VarD != null) {
                arrayList.add(d0VarD);
            }
        }
        return arrayList;
    }

    public boolean R() {
        return false;
    }

    public void R0(boolean z10) {
        this.f10380t = z10;
    }

    public boolean S() {
        return false;
    }

    public void S0(ca.z zVar) {
        this.A = zVar;
    }

    public Object T(ca.a.InterfaceC0120a interfaceC0120a) {
        return null;
    }

    public void T0(ca.u uVar) {
        this.f10386z = uVar;
    }

    public boolean Y() {
        return this.f10380t;
    }

    public ca.z c(f2 f2Var) {
        if (f2Var == null) {
            M(7);
        }
        return (ca.z) (Object) this;
    }

    public ca.z g0() {
        return this.A;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            M(9);
        }
        return list;
    }

    public ca.u h() {
        ca.u uVar = this.f10386z;
        if (uVar == null) {
            M(11);
        }
        return uVar;
    }

    public b1 i0() {
        return H0().i0();
    }

    public ca.b.a k() {
        ca.b.a aVar = this.f10385y;
        if (aVar == null) {
            M(6);
        }
        return aVar;
    }

    public boolean m() {
        return this.f10384x;
    }

    public b1 n0() {
        return H0().n0();
    }

    public ca.e0 q() {
        ca.e0 e0Var = this.f10382v;
        if (e0Var == null) {
            M(10);
        }
        return e0Var;
    }

    public List v0() {
        List listV0 = H0().v0();
        if (listV0 == null) {
            M(14);
        }
        return listV0;
    }

    public boolean x() {
        return false;
    }
}
