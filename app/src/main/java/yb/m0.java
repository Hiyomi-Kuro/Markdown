package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends d2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ca.l1[] f23942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a2[] f23943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f23944e;

    public m0(ca.l1[] l1VarArr, a2[] a2VarArr, boolean z10) {
        m9.t.e(l1VarArr, "parameters");
        m9.t.e(a2VarArr, "arguments");
        this.f23942c = l1VarArr;
        this.f23943d = a2VarArr;
        this.f23944e = z10;
        int length = l1VarArr.length;
        int length2 = a2VarArr.length;
    }

    @Override // yb.d2
    public boolean b() {
        return this.f23944e;
    }

    @Override // yb.d2
    public a2 e(r0 r0Var) {
        m9.t.e(r0Var, "key");
        ca.h hVarD = r0Var.T0().d();
        ca.l1 l1Var = hVarD instanceof ca.l1 ? (ca.l1) hVarD : null;
        if (l1Var == null) {
            return null;
        }
        int index = l1Var.getIndex();
        ca.l1[] l1VarArr = this.f23942c;
        if (index >= l1VarArr.length || !m9.t.a(l1VarArr[index].o(), l1Var.o())) {
            return null;
        }
        return this.f23943d[index];
    }

    @Override // yb.d2
    public boolean f() {
        return this.f23943d.length == 0;
    }

    public final a2[] i() {
        return this.f23943d;
    }

    public final ca.l1[] j() {
        return this.f23942c;
    }

    public /* synthetic */ m0(ca.l1[] l1VarArr, a2[] a2VarArr, boolean z10, int i10, m9.k kVar) {
        this(l1VarArr, a2VarArr, (i10 & 4) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m0(List list, List list2) {
        this((ca.l1[]) list.toArray(new ca.l1[0]), (a2[]) list2.toArray(new a2[0]), false, 4, null);
        m9.t.e(list, "parameters");
        m9.t.e(list2, "argumentsList");
    }
}
