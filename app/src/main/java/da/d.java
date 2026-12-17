package da;

import ca.g1;
import java.util.Map;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f9328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f9329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g1 f9330c;

    public d(r0 r0Var, Map map, g1 g1Var) {
        if (r0Var == null) {
            b(0);
        }
        if (map == null) {
            b(1);
        }
        if (g1Var == null) {
            b(2);
        }
        this.f9328a = r0Var;
        this.f9329b = map;
        this.f9330c = g1Var;
    }

    private static /* synthetic */ void b(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // da.c
    public Map a() {
        Map map = this.f9329b;
        if (map == null) {
            b(4);
        }
        return map;
    }

    @Override // da.c
    public gb.c e() {
        return c.a.a(this);
    }

    @Override // da.c
    public r0 getType() {
        r0 r0Var = this.f9328a;
        if (r0Var == null) {
            b(3);
        }
        return r0Var;
    }

    @Override // da.c
    public g1 n() {
        g1 g1Var = this.f9330c;
        if (g1Var == null) {
            b(5);
        }
        return g1Var;
    }

    public String toString() {
        return jb.n.f12994h.N(this, null);
    }
}
