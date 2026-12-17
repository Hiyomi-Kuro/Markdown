package t2;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.t3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i2 implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e3.q f19203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x2.s f19205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x2.q f19206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x2.r f19207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x2.h f19208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f19209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f19210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e3.a f19211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final e3.r f19212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a3.i f19213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f19214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final e3.k f19215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final t3 f19216n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final g0 f19217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t1.h f19218p;

    public /* synthetic */ i2(long j10, long j11, x2.s sVar, x2.q qVar, x2.r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, a3.i iVar, long j13, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2, m9.k kVar2) {
        this(j10, j11, sVar, qVar, rVar, hVar, str, j12, aVar, rVar2, iVar, j13, kVar, t3Var, g0Var, hVar2);
    }

    public static /* synthetic */ i2 b(i2 i2Var, long j10, long j11, x2.s sVar, x2.q qVar, x2.r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, a3.i iVar, long j13, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2, int i10, Object obj) {
        long jG = (i10 & 1) != 0 ? i2Var.g() : j10;
        return i2Var.a(jG, (i10 & 2) != 0 ? i2Var.f19204b : j11, (i10 & 4) != 0 ? i2Var.f19205c : sVar, (i10 & 8) != 0 ? i2Var.f19206d : qVar, (i10 & 16) != 0 ? i2Var.f19207e : rVar, (i10 & 32) != 0 ? i2Var.f19208f : hVar, (i10 & 64) != 0 ? i2Var.f19209g : str, (i10 & Uuid.SIZE_BITS) != 0 ? i2Var.f19210h : j12, (i10 & Spliterator.NONNULL) != 0 ? i2Var.f19211i : aVar, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? i2Var.f19212j : rVar2, (i10 & Spliterator.IMMUTABLE) != 0 ? i2Var.f19213k : iVar, (i10 & 2048) != 0 ? i2Var.f19214l : j13, (i10 & 4096) != 0 ? i2Var.f19215m : kVar, (i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? i2Var.f19216n : t3Var, (i10 & Spliterator.SUBSIZED) != 0 ? i2Var.f19217o : g0Var, (i10 & 32768) != 0 ? i2Var.f19218p : hVar2);
    }

    public final i2 a(long j10, long j11, x2.s sVar, x2.q qVar, x2.r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, a3.i iVar, long j13, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2) {
        return new i2(r1.o1.m(j10, g()) ? this.f19203a : e3.q.f9640a.b(j10), j11, sVar, qVar, rVar, hVar, str, j12, aVar, rVar2, iVar, j13, kVar, t3Var, g0Var, hVar2, (m9.k) null);
    }

    public final float c() {
        return this.f19203a.f();
    }

    public final long d() {
        return this.f19214l;
    }

    public final e3.a e() {
        return this.f19211i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return v(i2Var) && w(i2Var);
    }

    public final r1.d1 f() {
        return this.f19203a.d();
    }

    public final long g() {
        return this.f19203a.a();
    }

    public final t1.h h() {
        return this.f19218p;
    }

    public int hashCode() {
        int iS = r1.o1.s(g()) * 31;
        r1.d1 d1VarF = f();
        int iHashCode = (((((iS + (d1VarF != null ? d1VarF.hashCode() : 0)) * 31) + Float.floatToIntBits(c())) * 31) + f3.x.i(this.f19204b)) * 31;
        x2.s sVar = this.f19205c;
        int iHashCode2 = (iHashCode + (sVar != null ? sVar.hashCode() : 0)) * 31;
        x2.q qVar = this.f19206d;
        int iG = (iHashCode2 + (qVar != null ? x2.q.g(qVar.i()) : 0)) * 31;
        x2.r rVar = this.f19207e;
        int i10 = (iG + (rVar != null ? x2.r.i(rVar.k()) : 0)) * 31;
        x2.h hVar = this.f19208f;
        int iHashCode3 = (i10 + (hVar != null ? hVar.hashCode() : 0)) * 31;
        String str = this.f19209g;
        int iHashCode4 = (((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + f3.x.i(this.f19210h)) * 31;
        e3.a aVar = this.f19211i;
        int iF = (iHashCode4 + (aVar != null ? e3.a.f(aVar.h()) : 0)) * 31;
        e3.r rVar2 = this.f19212j;
        int iHashCode5 = (iF + (rVar2 != null ? rVar2.hashCode() : 0)) * 31;
        a3.i iVar = this.f19213k;
        int iHashCode6 = (((iHashCode5 + (iVar != null ? iVar.hashCode() : 0)) * 31) + r1.o1.s(this.f19214l)) * 31;
        e3.k kVar = this.f19215m;
        int iHashCode7 = (iHashCode6 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        t3 t3Var = this.f19216n;
        int iHashCode8 = (iHashCode7 + (t3Var != null ? t3Var.hashCode() : 0)) * 31;
        g0 g0Var = this.f19217o;
        int iHashCode9 = (iHashCode8 + (g0Var != null ? g0Var.hashCode() : 0)) * 31;
        t1.h hVar2 = this.f19218p;
        return iHashCode9 + (hVar2 != null ? hVar2.hashCode() : 0);
    }

    public final x2.h i() {
        return this.f19208f;
    }

    public final String j() {
        return this.f19209g;
    }

    public final long k() {
        return this.f19204b;
    }

    public final x2.q l() {
        return this.f19206d;
    }

    public final x2.r m() {
        return this.f19207e;
    }

    public final x2.s n() {
        return this.f19205c;
    }

    public final long o() {
        return this.f19210h;
    }

    public final a3.i p() {
        return this.f19213k;
    }

    public final g0 q() {
        return this.f19217o;
    }

    public final t3 r() {
        return this.f19216n;
    }

    public final e3.k s() {
        return this.f19215m;
    }

    public final e3.q t() {
        return this.f19203a;
    }

    public String toString() {
        return "SpanStyle(color=" + ((Object) r1.o1.t(g())) + ", brush=" + f() + ", alpha=" + c() + ", fontSize=" + ((Object) f3.x.k(this.f19204b)) + ", fontWeight=" + this.f19205c + ", fontStyle=" + this.f19206d + ", fontSynthesis=" + this.f19207e + ", fontFamily=" + this.f19208f + ", fontFeatureSettings=" + this.f19209g + ", letterSpacing=" + ((Object) f3.x.k(this.f19210h)) + ", baselineShift=" + this.f19211i + ", textGeometricTransform=" + this.f19212j + ", localeList=" + this.f19213k + ", background=" + ((Object) r1.o1.t(this.f19214l)) + ", textDecoration=" + this.f19215m + ", shadow=" + this.f19216n + ", platformStyle=" + this.f19217o + ", drawStyle=" + this.f19218p + ')';
    }

    public final e3.r u() {
        return this.f19212j;
    }

    public final boolean v(i2 i2Var) {
        if (this == i2Var) {
            return true;
        }
        return f3.x.e(this.f19204b, i2Var.f19204b) && m9.t.a(this.f19205c, i2Var.f19205c) && m9.t.a(this.f19206d, i2Var.f19206d) && m9.t.a(this.f19207e, i2Var.f19207e) && m9.t.a(this.f19208f, i2Var.f19208f) && m9.t.a(this.f19209g, i2Var.f19209g) && f3.x.e(this.f19210h, i2Var.f19210h) && m9.t.a(this.f19211i, i2Var.f19211i) && m9.t.a(this.f19212j, i2Var.f19212j) && m9.t.a(this.f19213k, i2Var.f19213k) && r1.o1.m(this.f19214l, i2Var.f19214l) && m9.t.a(this.f19217o, i2Var.f19217o);
    }

    public final boolean w(i2 i2Var) {
        return m9.t.a(this.f19203a, i2Var.f19203a) && m9.t.a(this.f19215m, i2Var.f19215m) && m9.t.a(this.f19216n, i2Var.f19216n) && m9.t.a(this.f19218p, i2Var.f19218p);
    }

    public final i2 x(i2 i2Var) {
        return i2Var == null ? this : k2.b(this, i2Var.f19203a.a(), i2Var.f19203a.d(), i2Var.f19203a.f(), i2Var.f19204b, i2Var.f19205c, i2Var.f19206d, i2Var.f19207e, i2Var.f19208f, i2Var.f19209g, i2Var.f19210h, i2Var.f19211i, i2Var.f19212j, i2Var.f19213k, i2Var.f19214l, i2Var.f19215m, i2Var.f19216n, i2Var.f19217o, i2Var.f19218p);
    }

    public /* synthetic */ i2(e3.q qVar, long j10, x2.s sVar, x2.q qVar2, x2.r rVar, x2.h hVar, String str, long j11, e3.a aVar, e3.r rVar2, a3.i iVar, long j12, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2, m9.k kVar2) {
        this(qVar, j10, sVar, qVar2, rVar, hVar, str, j11, aVar, rVar2, iVar, j12, kVar, t3Var, g0Var, hVar2);
    }

    private i2(e3.q qVar, long j10, x2.s sVar, x2.q qVar2, x2.r rVar, x2.h hVar, String str, long j11, e3.a aVar, e3.r rVar2, a3.i iVar, long j12, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2) {
        this.f19203a = qVar;
        this.f19204b = j10;
        this.f19205c = sVar;
        this.f19206d = qVar2;
        this.f19207e = rVar;
        this.f19208f = hVar;
        this.f19209g = str;
        this.f19210h = j11;
        this.f19211i = aVar;
        this.f19212j = rVar2;
        this.f19213k = iVar;
        this.f19214l = j12;
        this.f19215m = kVar;
        this.f19216n = t3Var;
        this.f19217o = g0Var;
        this.f19218p = hVar2;
    }

    public /* synthetic */ i2(long j10, long j11, x2.s sVar, x2.q qVar, x2.r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, a3.i iVar, long j13, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2, int i10, m9.k kVar2) {
        this(
                (i10 & 1) != 0 ? r1.o1.f17182b.e() : j10,
                (i10 & 2) != 0 ? f3.x.f10023b.a() : j11,
                (i10 & 4) != 0 ? null : sVar,
                (i10 & 8) != 0 ? null : qVar,
                (i10 & 16) != 0 ? null : rVar,
                (i10 & 32) != 0 ? null : hVar,
                (i10 & 64) != 0 ? null : str,
                (i10 & Uuid.SIZE_BITS) != 0 ? f3.x.f10023b.a() : j12,
                (i10 & Spliterator.NONNULL) != 0 ? null : aVar,
                (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : rVar2,
                (i10 & Spliterator.IMMUTABLE) != 0 ? null : iVar,
                (i10 & 2048) != 0 ? r1.o1.f17182b.e() : j13,
                (i10 & 4096) != 0 ? null : kVar,
                (i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : t3Var,
                (i10 & Spliterator.SUBSIZED) != 0 ? null : g0Var,
                (i10 & 32768) != 0 ? null : hVar2,
                (m9.k) null);
    }

    private i2(long j10, long j11, x2.s sVar, x2.q qVar, x2.r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, a3.i iVar, long j13, e3.k kVar, t3 t3Var, g0 g0Var, t1.h hVar2) {
        this(e3.q.f9640a.b(j10), j11, sVar, qVar, rVar, hVar, str, j12, aVar, rVar2, iVar, j13, kVar, t3Var, g0Var, hVar2, (m9.k) null);
    }
}
