package ac;

import java.util.Arrays;
import java.util.List;
import m9.t;
import m9.u0;
import yb.c1;
import yb.q1;
import yb.u1;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends c1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u1 f936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final rb.k f937r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final k f938s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f939t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f940u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String[] f941v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f942w;

    public i(u1 u1Var, rb.k kVar, k kVar2, List list, boolean z10, String... strArr) {
        t.e(u1Var, "constructor");
        t.e(kVar, "memberScope");
        t.e(kVar2, "kind");
        t.e(list, "arguments");
        t.e(strArr, "formatParams");
        this.f936q = u1Var;
        this.f937r = kVar;
        this.f938s = kVar2;
        this.f939t = list;
        this.f940u = z10;
        this.f941v = strArr;
        u0 u0Var = u0.f14430a;
        String strF = kVar2.f();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        String str = String.format(strF, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        t.d(str, "format(...)");
        this.f942w = str;
    }

    @Override // yb.r0
    public List R0() {
        return this.f939t;
    }

    @Override // yb.r0
    public q1 S0() {
        return q1.f23977q.k();
    }

    @Override // yb.r0
    public u1 T0() {
        return this.f936q;
    }

    @Override // yb.r0
    public boolean U0() {
        return this.f940u;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: a1 */
    public c1 X0(boolean z10) {
        u1 u1VarT0 = T0();
        rb.k kVarU = u();
        k kVar = this.f938s;
        List listR0 = R0();
        String[] strArr = this.f941v;
        return new i(u1VarT0, kVarU, kVar, listR0, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        t.e(q1Var, "newAttributes");
        return this;
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    public final String c1() {
        return this.f942w;
    }

    public final k d1() {
        return this.f938s;
    }


    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public i d1(zb.g gVar) {
        t.e(gVar, "kotlinTypeRefiner");
        return this;
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

    public final i f1(List list) {
        t.e(list, "newArguments");
        u1 u1VarT0 = T0();
        rb.k kVarU = u();
        k kVar = this.f938s;
        boolean zU0 = U0();
        String[] strArr = this.f941v;
        return new i(u1VarT0, kVarU, kVar, list, zU0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // yb.r0
    public rb.k u() {
        return this.f937r;
    }

    public /* synthetic */ i(u1 u1Var, rb.k kVar, k kVar2, List list, boolean z10, String[] strArr, int i10, m9.k kVar3) {
        this(u1Var, kVar, kVar2, (i10 & 8) != 0 ? u.l() : list, (i10 & 16) != 0 ? false : z10, strArr);
    }
}
