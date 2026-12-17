package tc;

import oc.n2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c9.i f19592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f19593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n2[] f19594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19595d;

    public n0(c9.i iVar, int i10) {
        this.f19592a = iVar;
        this.f19593b = new Object[i10];
        this.f19594c = new n2[i10];
    }

    public final void a(n2 n2Var, Object obj) {
        Object[] objArr = this.f19593b;
        int i10 = this.f19595d;
        objArr[i10] = obj;
        n2[] n2VarArr = this.f19594c;
        this.f19595d = i10 + 1;
        m9.t.c(n2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        n2VarArr[i10] = n2Var;
    }

    public final void b(c9.i iVar) {
        int length = this.f19594c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            n2 n2Var = this.f19594c[length];
            m9.t.b(n2Var);
            n2Var.L(iVar, this.f19593b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
