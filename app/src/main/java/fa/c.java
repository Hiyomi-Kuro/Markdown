package fa;

import ca.b1;
import ca.g1;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import yb.f2;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends m implements b1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(da.h hVar) {
        super(hVar, gb.h.f10940i);
        if (hVar == null) {
            M(0);
        }
    }

    private static /* synthetic */ void M(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[1] = "getVisibility";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[1] = "getOriginal";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // fa.m, ca.m
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public ca.v0 a() {
        return this;
    }

    @Override // ca.a
    public boolean L() {
        return false;
    }

    @Override // ca.a
    public Collection f() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            M(8);
        }
        return set;
    }

    @Override // ca.a
    public yb.r0 g() {
        return getType();
    }

    @Override // ca.r1
    public yb.r0 getType() {
        yb.r0 type = getValue().getType();
        if (type == null) {
            M(6);
        }
        return type;
    }

    @Override // ca.a
    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            M(5);
        }
        return list;
    }

    @Override // ca.q
    public ca.u h() {
        ca.u uVar = ca.t.f7190f;
        if (uVar == null) {
            M(9);
        }
        return uVar;
    }

    @Override // ca.a
    public b1 i0() {
        return null;
    }

    @Override // ca.a
    public List l() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            M(7);
        }
        return list;
    }

    @Override // ca.p
    public g1 n() {
        g1 g1Var = g1.f7161a;
        if (g1Var == null) {
            M(11);
        }
        return g1Var;
    }

    @Override // ca.a
    public b1 n0() {
        return null;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        return oVar.k(this, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(da.h hVar, gb.f fVar) {
        super(hVar, fVar);
        if (hVar == null) {
            M(1);
        }
        if (fVar == null) {
            M(2);
        }
    }

    @Override // ca.i1
    public b1 c(f2 f2Var) {
        if (f2Var == null) {
            M(3);
        }
        if (!f2Var.l()) {
            yb.r0 r0VarQ = b() instanceof ca.e ? f2Var.q(getType(), m2.OUT_VARIANCE) : f2Var.q(getType(), m2.INVARIANT);
            if (r0VarQ == null) {
                return null;
            }
            if (r0VarQ != getType()) {
                return new n0(b(), new sb.i(r0VarQ), getAnnotations());
            }
        }
        return this;
    }
}
