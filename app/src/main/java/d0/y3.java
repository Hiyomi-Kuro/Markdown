package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y2.m0 f9016a = new x3(y2.m0.f23489a.a(), 0, 0);

    public static final y2.f1 c(y2.h1 h1Var, t2.e eVar) {
        y2.f1 f1VarA = h1Var.a(eVar);
        f(f1VarA, eVar.length(), 0, 2, null);
        return new y2.f1(f1VarA.b(), new x3(f1VarA.a(), eVar.length(), f1VarA.b().length()));
    }

    public static final y2.m0 d() {
        return f9016a;
    }

    public static final void e(y2.f1 f1Var, int i10, int i11) {
        int length = f1Var.b().length();
        int iMin = Math.min(i10, i11);
        for (int i12 = 0; i12 < iMin; i12++) {
            g(f1Var.a().b(i12), length, i12);
        }
        g(f1Var.a().b(i10), length, i10);
        int iMin2 = Math.min(length, i11);
        for (int i13 = 0; i13 < iMin2; i13++) {
            h(f1Var.a().a(i13), i10, i13);
        }
        h(f1Var.a().a(length), i10, length);
    }

    public static /* synthetic */ void f(y2.f1 f1Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 100;
        }
        e(f1Var, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        migration.probe.alias.__NativeAliasRootY.c("OffsetMapping.originalToTransformed returned invalid mapping: " + i12 + " -> " + i10 + " is not in range of transformed text [0, " + i11 + ']');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        migration.probe.alias.__NativeAliasRootY.c("OffsetMapping.transformedToOriginal returned invalid mapping: " + i12 + " -> " + i10 + " is not in range of original text [0, " + i11 + ']');
    }
}
