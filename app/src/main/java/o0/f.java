package o0;

import d0.a2;
import d0.__NativeAlias_d2_98c4c2;
import f3.v;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import t2.r2;
import t2.s2;
import t2.__NativeAlias_x2_2a5bd0;
import t2.y2;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t2.e f14805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x2.h.b f14806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f14811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f14812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f14813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f3.e f14814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private __NativeAlias_x2_2a5bd0 f14815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private t2.q f14816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private v f14817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private s2 f14818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f14819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f14820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f14821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f14822r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private abstract class a implements f3.e {
    }

    public /* synthetic */ f(t2.e eVar, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12, List list, a2 a2Var, m9.k kVar) {
        this(eVar, x2Var, bVar, i10, z10, i11, i12, list, a2Var);
    }

    private final t2.n e(long j10, v vVar) {
        t2.q qVarN = n(vVar);
        return new t2.n(qVarN, c.a(j10, this.f14808d, this.f14807c, qVarN.d()), c.b(this.f14808d, this.f14807c, this.f14809e), this.f14807c, null);
    }

    private final void g() {
        this.f14816l = null;
        this.f14818n = null;
        this.f14820p = -1;
        this.f14819o = -1;
        this.f14821q = null;
    }

    private final void h() {
        l(b.f14788a.d());
        this.f14816l = null;
        this.f14818n = null;
        this.f14820p = -1;
        this.f14819o = -1;
    }

    private final boolean k(s2 s2Var, long j10, v vVar) {
        if (s2Var == null || s2Var.w().m().a() || vVar != s2Var.l().d()) {
            return true;
        }
        if (f3.b.f(j10, s2Var.l().a())) {
            return false;
        }
        return f3.b.l(j10) != f3.b.l(s2Var.l().a()) || f3.b.n(j10) != f3.b.n(s2Var.l().a()) || ((float) f3.b.k(j10)) < s2Var.w().k() || s2Var.w().i();
    }

    private final void l(long j10) {
        this.f14822r = j10 | (this.f14822r << 2);
    }

    private final t2.q n(v vVar) {
        t2.q qVar = this.f14816l;
        if (qVar == null || vVar != this.f14817m || qVar.a()) {
            this.f14817m = vVar;
            t2.e eVar = this.f14805a;
            __NativeAlias_x2_2a5bd0 x2VarD = y2.d(this.f14815k, vVar);
            f3.e eVar2 = this.f14814j;
            m9.t.b(eVar2);
            x2.h.b bVar = this.f14806b;
            List listL = this.f14811g;
            if (listL == null) {
                listL = u.l();
            }
            qVar = new t2.q(eVar, x2VarD, listL, eVar2, bVar);
        }
        this.f14816l = qVar;
        return qVar;
    }

    private final void o(__NativeAlias_x2_2a5bd0 x2Var) {
        boolean zG = x2Var.G(this.f14815k);
        this.f14815k = x2Var;
        if (zG) {
            return;
        }
        h();
    }

    private final s2 p(v vVar, long j10, t2.n nVar) {
        float fMin = Math.min(nVar.m().d(), nVar.H());
        t2.e eVar = this.f14805a;
        __NativeAlias_x2_2a5bd0 x2Var = this.f14815k;
        List listL = this.f14811g;
        if (listL == null) {
            listL = u.l();
        }
        int i10 = this.f14809e;
        boolean z10 = this.f14808d;
        int i11 = this.f14807c;
        f3.e eVar2 = this.f14814j;
        m9.t.b(eVar2);
        return new s2(new r2(eVar, x2Var, listL, i10, z10, i11, eVar2, vVar, this.f14806b, j10, (m9.k) null), nVar, f3.c.d(j10, f3.t.c((((long) __NativeAlias_d2_98c4c2.a(fMin)) << 32) | (((long) __NativeAlias_d2_98c4c2.a(nVar.k())) & 4294967295L))), null);
    }

    private final long r(long j10, v vVar) {
        d.a aVar = d.f14793h;
        d dVar = this.f14812h;
        __NativeAlias_x2_2a5bd0 x2Var = this.f14815k;
        f3.e eVar = this.f14814j;
        m9.t.b(eVar);
        d dVarA = aVar.a(dVar, vVar, x2Var, eVar, this.f14806b);
        this.f14812h = dVarA;
        return dVarA.c(j10, this.f14810f);
    }

    public final f3.e a() {
        return this.f14814j;
    }

    public final s2 b() {
        return this.f14818n;
    }

    public final s2 c() {
        s2 s2Var = this.f14818n;
        if (s2Var != null) {
            return s2Var;
        }
        throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + this);
    }

    public final int d(int i10, v vVar) {
        int i11 = this.f14819o;
        int i12 = this.f14820p;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jA = f3.c.a(0, i10, 0, IntCompanionObject.MAX_VALUE);
        if (this.f14810f > 1) {
            jA = r(jA, vVar);
        }
        int iE = s9.g.e(__NativeAlias_d2_98c4c2.a(e(jA, vVar).k()), f3.b.m(jA));
        this.f14819o = i10;
        this.f14820p = iE;
        return iE;
    }

    public final boolean f(long j10, v vVar) {
        l(b.f14788a.a());
        if (this.f14810f > 1) {
            j10 = r(j10, vVar);
        }
        if (k(this.f14818n, j10, vVar)) {
            this.f14818n = p(vVar, j10, e(j10, vVar));
            return true;
        }
        s2 s2Var = this.f14818n;
        m9.t.b(s2Var);
        if (f3.b.f(j10, s2Var.l().a())) {
            return false;
        }
        s2 s2Var2 = this.f14818n;
        m9.t.b(s2Var2);
        this.f14818n = p(vVar, j10, s2Var2.w());
        return true;
    }

    public final int i(v vVar) {
        return __NativeAlias_d2_98c4c2.a(n(vVar).d());
    }

    public final int j(v vVar) {
        return __NativeAlias_d2_98c4c2.a(n(vVar).b());
    }

    public final void m(f3.e eVar) {
        f3.e eVar2 = this.f14814j;
        long jD = eVar != null ? o0.a.d(eVar) : o0.a.f14786a.a();
        if (eVar2 == null) {
            this.f14814j = eVar;
            this.f14813i = jD;
        } else if (eVar == null || !o0.a.e(this.f14813i, jD)) {
            this.f14814j = eVar;
            this.f14813i = jD;
            l(b.f14788a.b());
            g();
        }
    }

    public final void q(t2.e eVar, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12, List list, a2 a2Var) {
        this.f14805a = eVar;
        o(x2Var);
        this.f14806b = bVar;
        this.f14807c = i10;
        this.f14808d = z10;
        this.f14809e = i11;
        this.f14810f = i12;
        this.f14811g = list;
        l(b.f14788a.c());
        g();
    }

    public String toString() {
        r2 r2VarL;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MultiParagraphLayoutCache(textLayoutResult=");
        Object objA = "null";
        sb2.append(this.f14818n != null ? "<TextLayoutResult>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) o0.a.h(this.f14813i));
        sb2.append(", history=");
        sb2.append(this.f14822r);
        sb2.append(", constraints=");
        s2 s2Var = this.f14818n;
        if (s2Var != null && (r2VarL = s2Var.l()) != null) {
            objA = f3.b.a(r2VarL.a());
        }
        sb2.append(objA);
        sb2.append(')');
        return sb2.toString();
    }

    private f(t2.e eVar, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12, List list, a2 a2Var) {
        this.f14805a = eVar;
        this.f14806b = bVar;
        this.f14807c = i10;
        this.f14808d = z10;
        this.f14809e = i11;
        this.f14810f = i12;
        this.f14811g = list;
        this.f14813i = o0.a.f14786a.a();
        this.f14815k = x2Var;
        this.f14819o = -1;
        this.f14820p = -1;
    }
}
