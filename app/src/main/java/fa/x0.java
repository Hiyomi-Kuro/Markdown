package fa;

import ca.g1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x0 extends w0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f10487u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected xb.j f10488v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected l9.a f10489w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(ca.m mVar, da.h hVar, gb.f fVar, yb.r0 r0Var, boolean z10, g1 g1Var) {
        super(mVar, hVar, fVar, r0Var, g1Var);
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (fVar == null) {
            M(2);
        }
        if (g1Var == null) {
            M(3);
        }
        this.f10487u = z10;
    }

    private static /* synthetic */ void M(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public void Q0(xb.j jVar, l9.a aVar) {
        if (aVar == null) {
            M(5);
        }
        this.f10489w = aVar;
        if (jVar == null) {
            jVar = (xb.j) aVar.b();
        }
        this.f10488v = jVar;
    }

    public void R0(l9.a aVar) {
        if (aVar == null) {
            M(4);
        }
        Q0(null, aVar);
    }

    public mb.g a0() {
        xb.j jVar = this.f10488v;
        if (jVar != null) {
            return (mb.g) jVar.b();
        }
        return null;
    }

    public boolean l0() {
        return this.f10487u;
    }
}
