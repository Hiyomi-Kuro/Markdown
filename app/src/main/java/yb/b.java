package yb;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(xb.n nVar) {
        super(nVar);
        if (nVar == null) {
            I(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    private static /* synthetic */ void I(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: J */
    public abstract ca.e d();

    @Override // yb.u1
    public z9.i i() {
        z9.i iVarM = ob.e.m(d());
        if (iVarM == null) {
            I(1);
        }
        return iVarM;
    }

    @Override // yb.v
    protected boolean j(ca.h hVar) {
        if (hVar == null) {
            I(2);
        }
        return (hVar instanceof ca.e) && g(d(), hVar);
    }

    @Override // yb.p
    protected r0 t() {
        if (z9.i.v0(d())) {
            return null;
        }
        return i().i();
    }

    @Override // yb.p
    protected Collection u(boolean z10) {
        ca.m mVarB = d().b();
        if (!(mVarB instanceof ca.e)) {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                I(3);
            }
            return list;
        }
        ic.j jVar = new ic.j();
        ca.e eVar = (ca.e) mVarB;
        jVar.add(eVar.w());
        ca.e eVarX = eVar.X();
        if (z10 && eVarX != null) {
            jVar.add(eVarX.w());
        }
        return jVar;
    }
}
