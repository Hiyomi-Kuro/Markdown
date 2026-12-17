package y;

import a3.i;
import e3.k;
import f3.x;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.o1;
import r1.t3;
import t2.i2;
import x2.q;
import x2.r;
import x2.s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f23311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f23312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private s f23313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q f23314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f23315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x2.h f23316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f23317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f23318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e3.a f23319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e3.r f23320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f23321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f23322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f23323m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private t3 f23324n;

    public /* synthetic */ f(long j10, long j11, s sVar, q qVar, r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, i iVar, long j13, k kVar, t3 t3Var, m9.k kVar2) {
        this(j10, j11, sVar, qVar, rVar, hVar, str, j12, aVar, rVar2, iVar, j13, kVar, t3Var);
    }

    public final void a(long j10) {
        this.f23322l = j10;
    }

    public final void b(e3.a aVar) {
        this.f23319i = aVar;
    }

    public final void c(long j10) {
        this.f23311a = j10;
    }

    public final void d(String str) {
        this.f23317g = str;
    }

    public final void e(long j10) {
        this.f23312b = j10;
    }

    public final void f(q qVar) {
        this.f23314d = qVar;
    }

    public final void g(r rVar) {
        this.f23315e = rVar;
    }

    public final void h(s sVar) {
        this.f23313c = sVar;
    }

    public final void i(long j10) {
        this.f23318h = j10;
    }

    public final void j(t3 t3Var) {
        this.f23324n = t3Var;
    }

    public final void k(k kVar) {
        this.f23323m = kVar;
    }

    public final void l(e3.r rVar) {
        this.f23320j = rVar;
    }

    public final i2 m() {
        return new i2(this.f23311a, this.f23312b, this.f23313c, this.f23314d, this.f23315e, this.f23316f, this.f23317g, this.f23318h, this.f23319i, this.f23320j, this.f23321k, this.f23322l, this.f23323m, this.f23324n, null, null, 49152, null);
    }

    private f(long j10, long j11, s sVar, q qVar, r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, i iVar, long j13, k kVar, t3 t3Var) {
        this.f23311a = j10;
        this.f23312b = j11;
        this.f23313c = sVar;
        this.f23314d = qVar;
        this.f23315e = rVar;
        this.f23316f = hVar;
        this.f23317g = str;
        this.f23318h = j12;
        this.f23319i = aVar;
        this.f23320j = rVar2;
        this.f23321k = iVar;
        this.f23322l = j13;
        this.f23323m = kVar;
        this.f23324n = t3Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f(long j10, long j11, s sVar, q qVar, r rVar, x2.h hVar, String str, long j12, e3.a aVar, e3.r rVar2, i iVar, long j13, k kVar, t3 t3Var, int i10, m9.k kVar2) {
        this((i10 & 1) != 0 ? o1.f17182b.e() : j10,
                (i10 & 2) != 0 ? x.f10023b.a() : j11,
                (i10 & 4) != 0 ? null : sVar,
                (i10 & 8) != 0 ? null : qVar,
                (i10 & 16) != 0 ? null : rVar,
                (i10 & 32) != 0 ? null : hVar,
                (i10 & 64) != 0 ? null : str,
                (i10 & Uuid.SIZE_BITS) != 0 ? x.f10023b.a() : j12,
                (i10 & Spliterator.NONNULL) != 0 ? null : aVar,
                (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : rVar2,
                (i10 & Spliterator.IMMUTABLE) != 0 ? null : iVar,
                (i10 & 2048) != 0 ? o1.f17182b.e() : j13,
                (i10 & 4096) != 0 ? null : kVar,
                (i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? null : t3Var, null);
    }
}
