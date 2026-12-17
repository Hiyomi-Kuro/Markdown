package fa;

import ca.g1;
import ca.q1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class g0 extends j {
    private ca.u A;
    private u1 B;
    private List C;
    private final Collection D;
    private final xb.n E;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ca.f f10354x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f10355y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ca.e0 f10356z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(ca.m mVar, ca.f fVar, boolean z10, boolean z11, gb.f fVar2, g1 g1Var, xb.n nVar) {
        super(nVar, mVar, fVar2, g1Var, z11);
        if (mVar == null) {
            G0(0);
        }
        if (fVar == null) {
            G0(1);
        }
        if (fVar2 == null) {
            G0(2);
        }
        if (g1Var == null) {
            G0(3);
        }
        if (nVar == null) {
            G0(4);
        }
        this.D = new ArrayList();
        this.E = nVar;
        this.f10354x = fVar;
        this.f10355y = z10;
    }

    private static /* synthetic */ void G0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 6:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[1] = "getVisibility";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ca.e
    public boolean E() {
        return false;
    }

    @Override // ca.e
    public q1 F0() {
        return null;
    }

    @Override // ca.e
    public boolean I() {
        return false;
    }

    @Override // ca.d0
    public boolean K0() {
        return false;
    }

    @Override // ca.d0
    public boolean O() {
        return false;
    }

    @Override // ca.e
    public boolean O0() {
        return false;
    }

    @Override // ca.i
    public boolean P() {
        return this.f10355y;
    }

    public void Q0() {
        this.B = new yb.u(this, this.C, this.D, this.E);
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((i) ((ca.z) it.next())).m1(w());
        }
    }

    @Override // ca.e
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public Set r() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            G0(13);
        }
        return set;
    }

    public void S0(ca.e0 e0Var) {
        if (e0Var == null) {
            G0(6);
        }
        this.f10356z = e0Var;
    }

    public void T0(List list) {
        if (list == null) {
            G0(14);
        }
        if (this.C == null) {
            this.C = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    @Override // ca.e
    public ca.d U() {
        return null;
    }

    public void U0(ca.u uVar) {
        if (uVar == null) {
            G0(9);
        }
        this.A = uVar;
    }

    @Override // ca.e
    public rb.k V() {
        rb.k.b bVar = rb.k.b.f17382b;
        if (bVar == null) {
            G0(18);
        }
        return bVar;
    }

    @Override // ca.e
    public ca.e X() {
        return null;
    }

    @Override // da.a
    public da.h getAnnotations() {
        da.h hVarB = da.h.f9348e.b();
        if (hVarB == null) {
            G0(5);
        }
        return hVarB;
    }

    @Override // ca.e, ca.d0, ca.q
    public ca.u h() {
        ca.u uVar = this.A;
        if (uVar == null) {
            G0(10);
        }
        return uVar;
    }

    @Override // fa.z
    public rb.k h0(zb.g gVar) {
        if (gVar == null) {
            G0(16);
        }
        rb.k.b bVar = rb.k.b.f17382b;
        if (bVar == null) {
            G0(17);
        }
        return bVar;
    }

    @Override // ca.e
    public ca.f k() {
        ca.f fVar = this.f10354x;
        if (fVar == null) {
            G0(8);
        }
        return fVar;
    }

    @Override // ca.e
    public boolean m() {
        return false;
    }

    @Override // ca.h
    public u1 o() {
        u1 u1Var = this.B;
        if (u1Var == null) {
            G0(11);
        }
        return u1Var;
    }

    @Override // ca.e, ca.d0
    public ca.e0 q() {
        ca.e0 e0Var = this.f10356z;
        if (e0Var == null) {
            G0(7);
        }
        return e0Var;
    }

    @Override // ca.e
    public boolean s() {
        return false;
    }

    public String toString() {
        return m.h0(this);
    }

    @Override // ca.e, ca.i
    public List z() {
        List list = this.C;
        if (list == null) {
            G0(15);
        }
        return list;
    }
}
