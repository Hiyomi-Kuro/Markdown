package d0;

import java.util.Spliterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f8561l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.e f8562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t2.__NativeAlias_x2_2a5bd0 f8563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f3.e f8568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x2.h.b f8569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f8570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private t2.q f8571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f3.v f8572k;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c2(t2.e eVar, t2.__NativeAlias_x2_2a5bd0 x2Var, int i10, int i11, boolean z10, int i12, f3.e eVar2, x2.h.b bVar, List list, m9.k kVar) {
        this(eVar, x2Var, i10, i11, z10, i12, eVar2, bVar, list);
    }

    private final t2.q f() {
        t2.q qVar = this.f8571j;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    private final t2.n n(long j10, f3.v vVar) {
        m(vVar);
        int iN = f3.b.n(j10);
        int iL = ((this.f8566e || e3.w.g(this.f8567f, e3.w.f9661a.b())) && f3.b.h(j10)) ? f3.b.l(j10) : IntCompanionObject.MAX_VALUE;
        int i10 = (this.f8566e || !e3.w.g(this.f8567f, e3.w.f9661a.b())) ? this.f8564c : 1;
        if (iN != iL) {
            iL = s9.g.l(c(), iN, iL);
        }
        return new t2.n(f(), f3.b.f9985b.b(0, iL, 0, f3.b.k(j10)), i10, this.f8567f, null);
    }

    public final f3.e a() {
        return this.f8568g;
    }

    public final x2.h.b b() {
        return this.f8569h;
    }

    public final int c() {
        return __NativeAlias_d2_98c4c2.a(f().d());
    }

    public final int d() {
        return this.f8564c;
    }

    public final int e() {
        return this.f8565d;
    }

    public final int g() {
        return this.f8567f;
    }

    public final List h() {
        return this.f8570i;
    }

    public final boolean i() {
        return this.f8566e;
    }

    public final t2.__NativeAlias_x2_2a5bd0 j() {
        return this.f8563b;
    }

    public final t2.e k() {
        return this.f8562a;
    }

    public final t2.s2 l(long j10, f3.v vVar, t2.s2 s2Var) {
        if (s2Var != null && q3.a(s2Var, this.f8562a, this.f8563b, this.f8570i, this.f8564c, this.f8566e, this.f8567f, this.f8568g, vVar, this.f8569h, j10)) {
            return s2Var.a(new t2.r2(s2Var.l().j(), this.f8563b, s2Var.l().g(), s2Var.l().e(), s2Var.l().h(), s2Var.l().f(), s2Var.l().b(), s2Var.l().d(), s2Var.l().c(), j10, (m9.k) null), f3.c.d(j10, f3.t.c((((long) __NativeAlias_d2_98c4c2.a(s2Var.w().k())) & 4294967295L) | (((long) __NativeAlias_d2_98c4c2.a(s2Var.w().H())) << 32))));
        }
        t2.n nVarN = n(j10, vVar);
        return new t2.s2(new t2.r2(this.f8562a, this.f8563b, this.f8570i, this.f8564c, this.f8566e, this.f8567f, this.f8568g, vVar, this.f8569h, j10, (m9.k) null), nVarN, f3.c.d(j10, f3.t.c((((long) __NativeAlias_d2_98c4c2.a(nVarN.k())) & 4294967295L) | (((long) __NativeAlias_d2_98c4c2.a(nVarN.H())) << 32))), null);
    }

    public final void m(f3.v vVar) {
        t2.q qVar = this.f8571j;
        if (qVar == null || vVar != this.f8572k || qVar.a()) {
            this.f8572k = vVar;
            qVar = new t2.q(this.f8562a, t2.y2.d(this.f8563b, vVar), this.f8570i, this.f8568g, this.f8569h);
        }
        this.f8571j = qVar;
    }

    private c2(t2.e eVar, t2.__NativeAlias_x2_2a5bd0 x2Var, int i10, int i11, boolean z10, int i12, f3.e eVar2, x2.h.b bVar, List list) {
        this.f8562a = eVar;
        this.f8563b = x2Var;
        this.f8564c = i10;
        this.f8565d = i11;
        this.f8566e = z10;
        this.f8567f = i12;
        this.f8568g = eVar2;
        this.f8569h = bVar;
        this.f8570i = list;
        if (!(i10 > 0)) {
            migration.probe.alias.__NativeAliasRootY.a("no maxLines");
        }
        if (!(i11 > 0)) {
            migration.probe.alias.__NativeAliasRootY.a("no minLines");
        }
        if (i11 <= i10) {
            return;
        }
        migration.probe.alias.__NativeAliasRootY.a("minLines greater than maxLines");
    }

    public /* synthetic */ c2(t2.e eVar, t2.__NativeAlias_x2_2a5bd0 x2Var, int i10, int i11, boolean z10, int i12, f3.e eVar2, x2.h.b bVar, List list, int i13, m9.k kVar) {
        this(eVar, x2Var, (i13 & 4) != 0 ? IntCompanionObject.MAX_VALUE : i10, (i13 & 8) != 0 ? 1 : i11, (i13 & 16) != 0 ? true : z10, (i13 & 32) != 0 ? e3.w.f9661a.a() : i12, eVar2, bVar, (i13 & Spliterator.NONNULL) != 0 ? z8.u.l() : list, null);
    }
}
