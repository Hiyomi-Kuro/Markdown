package yb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class u extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ca.e f24012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f24013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Collection f24014f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ca.e eVar, List list, Collection collection, xb.n nVar) {
        super(nVar);
        if (eVar == null) {
            I(0);
        }
        if (list == null) {
            I(1);
        }
        if (collection == null) {
            I(2);
        }
        if (nVar == null) {
            I(3);
        }
        this.f24012d = eVar;
        this.f24013e = Collections.unmodifiableList(new ArrayList(list));
        this.f24014f = Collections.unmodifiableCollection(collection);
    }

    private static /* synthetic */ void I(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // yb.v, yb.u1
    /* JADX INFO: renamed from: J */
    public ca.e d() {
        ca.e eVar = this.f24012d;
        if (eVar == null) {
            I(5);
        }
        return eVar;
    }

    @Override // yb.u1
    public List a() {
        List list = this.f24013e;
        if (list == null) {
            I(4);
        }
        return list;
    }

    @Override // yb.u1
    public boolean e() {
        return true;
    }

    @Override // yb.p
    protected Collection s() {
        Collection collection = this.f24014f;
        if (collection == null) {
            I(6);
        }
        return collection;
    }

    public String toString() {
        return kb.i.m(this.f24012d).a();
    }

    @Override // yb.p
    protected ca.j1 w() {
        ca.j1.a aVar = ca.j1.a.f7166a;
        if (aVar == null) {
            I(7);
        }
        return aVar;
    }
}
