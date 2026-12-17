package fa;

import ca.g1;
import ca.q1;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class k extends j {
    private rb.k A;
    private Set B;
    private ca.d C;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ca.e0 f10387x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ca.f f10388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final u1 f10389z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ca.m mVar, gb.f fVar, ca.e0 e0Var, ca.f fVar2, Collection collection, g1 g1Var, boolean z10, xb.n nVar) {
        super(nVar, mVar, fVar, g1Var, z10);
        if (mVar == null) {
            G0(0);
        }
        if (fVar == null) {
            G0(1);
        }
        if (e0Var == null) {
            G0(2);
        }
        if (fVar2 == null) {
            G0(3);
        }
        if (collection == null) {
            G0(4);
        }
        if (g1Var == null) {
            G0(5);
        }
        if (nVar == null) {
            G0(6);
        }
        this.f10387x = e0Var;
        this.f10388y = fVar2;
        this.f10389z = new yb.u(this, Collections.EMPTY_LIST, collection, nVar);
    }

    private static /* synthetic */ void G0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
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
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[1] = "getAnnotations";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[1] = "getTypeConstructor";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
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
        return false;
    }

    public final void Q0(rb.k kVar, Set set, ca.d dVar) {
        if (kVar == null) {
            G0(7);
        }
        if (set == null) {
            G0(8);
        }
        this.A = kVar;
        this.B = set;
        this.C = dVar;
    }

    @Override // ca.e
    public ca.d U() {
        return this.C;
    }

    @Override // ca.e
    public rb.k V() {
        rb.k.b bVar = rb.k.b.f17382b;
        if (bVar == null) {
            G0(14);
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
            G0(9);
        }
        return hVarB;
    }

    @Override // ca.e, ca.d0, ca.q
    public ca.u h() {
        ca.u uVar = ca.t.f7189e;
        if (uVar == null) {
            G0(17);
        }
        return uVar;
    }

    @Override // fa.z
    public rb.k h0(zb.g gVar) {
        if (gVar == null) {
            G0(12);
        }
        rb.k kVar = this.A;
        if (kVar == null) {
            G0(13);
        }
        return kVar;
    }

    @Override // ca.e
    public ca.f k() {
        ca.f fVar = this.f10388y;
        if (fVar == null) {
            G0(15);
        }
        return fVar;
    }

    @Override // ca.e
    public boolean m() {
        return false;
    }

    @Override // ca.h
    public u1 o() {
        u1 u1Var = this.f10389z;
        if (u1Var == null) {
            G0(10);
        }
        return u1Var;
    }

    @Override // ca.e, ca.d0
    public ca.e0 q() {
        ca.e0 e0Var = this.f10387x;
        if (e0Var == null) {
            G0(16);
        }
        return e0Var;
    }

    @Override // ca.e
    public Collection r() {
        Set set = this.B;
        if (set == null) {
            G0(11);
        }
        return set;
    }

    @Override // ca.e
    public boolean s() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // ca.e, ca.i
    public List z() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            G0(18);
        }
        return list;
    }
}
