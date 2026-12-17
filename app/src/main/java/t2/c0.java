package t2;

import java.util.Spliterator;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e3.t f19149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0 f19150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e3.h f19151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f19152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f19153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e3.v f19154i;

    public /* synthetic */ c0(int i10, int i11, long j10, e3.t tVar, f0 f0Var, e3.h hVar, int i12, int i13, e3.v vVar, m9.k kVar) {
        this(i10, i11, j10, tVar, f0Var, hVar, i12, i13, vVar);
    }

    public static /* synthetic */ c0 b(c0 c0Var, int i10, int i11, long j10, e3.t tVar, f0 f0Var, e3.h hVar, int i12, int i13, e3.v vVar, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = c0Var.f19146a;
        }
        if ((i14 & 2) != 0) {
            i11 = c0Var.f19147b;
        }
        if ((i14 & 4) != 0) {
            j10 = c0Var.f19148c;
        }
        if ((i14 & 8) != 0) {
            tVar = c0Var.f19149d;
        }
        if ((i14 & 16) != 0) {
            f0Var = c0Var.f19150e;
        }
        if ((i14 & 32) != 0) {
            hVar = c0Var.f19151f;
        }
        if ((i14 & 64) != 0) {
            i12 = c0Var.f19152g;
        }
        if ((i14 & Uuid.SIZE_BITS) != 0) {
            i13 = c0Var.f19153h;
        }
        if ((i14 & Spliterator.NONNULL) != 0) {
            vVar = c0Var.f19154i;
        }
        int i15 = i13;
        e3.v vVar2 = vVar;
        long j11 = j10;
        return c0Var.a(i10, i11, j11, tVar, f0Var, hVar, i12, i15, vVar2);
    }

    public final c0 a(int i10, int i11, long j10, e3.t tVar, f0 f0Var, e3.h hVar, int i12, int i13, e3.v vVar) {
        return new c0(i10, i11, j10, tVar, f0Var, hVar, i12, i13, vVar, null);
    }

    public final int c() {
        return this.f19153h;
    }

    public final int d() {
        return this.f19152g;
    }

    public final long e() {
        return this.f19148c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return e3.j.k(this.f19146a, c0Var.f19146a) && e3.l.j(this.f19147b, c0Var.f19147b) && f3.x.e(this.f19148c, c0Var.f19148c) && m9.t.a(this.f19149d, c0Var.f19149d) && m9.t.a(this.f19150e, c0Var.f19150e) && m9.t.a(this.f19151f, c0Var.f19151f) && e3.f.f(this.f19152g, c0Var.f19152g) && e3.e.g(this.f19153h, c0Var.f19153h) && m9.t.a(this.f19154i, c0Var.f19154i);
    }

    public final e3.h f() {
        return this.f19151f;
    }

    public final f0 g() {
        return this.f19150e;
    }

    public final int h() {
        return this.f19146a;
    }

    public int hashCode() {
        int iL = ((((e3.j.l(this.f19146a) * 31) + e3.l.k(this.f19147b)) * 31) + f3.x.i(this.f19148c)) * 31;
        e3.t tVar = this.f19149d;
        int iHashCode = (iL + (tVar != null ? tVar.hashCode() : 0)) * 31;
        f0 f0Var = this.f19150e;
        int iHashCode2 = (iHashCode + (f0Var != null ? f0Var.hashCode() : 0)) * 31;
        e3.h hVar = this.f19151f;
        int iHashCode3 = (((((iHashCode2 + (hVar != null ? hVar.hashCode() : 0)) * 31) + e3.f.j(this.f19152g)) * 31) + e3.e.h(this.f19153h)) * 31;
        e3.v vVar = this.f19154i;
        return iHashCode3 + (vVar != null ? vVar.hashCode() : 0);
    }

    public final int i() {
        return this.f19147b;
    }

    public final e3.t j() {
        return this.f19149d;
    }

    public final e3.v k() {
        return this.f19154i;
    }

    public final c0 l(c0 c0Var) {
        return c0Var == null ? this : d0.a(this, c0Var.f19146a, c0Var.f19147b, c0Var.f19148c, c0Var.f19149d, c0Var.f19150e, c0Var.f19151f, c0Var.f19152g, c0Var.f19153h, c0Var.f19154i);
    }

    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) e3.j.m(this.f19146a)) + ", textDirection=" + ((Object) e3.l.l(this.f19147b)) + ", lineHeight=" + ((Object) f3.x.k(this.f19148c)) + ", textIndent=" + this.f19149d + ", platformStyle=" + this.f19150e + ", lineHeightStyle=" + this.f19151f + ", lineBreak=" + ((Object) e3.f.k(this.f19152g)) + ", hyphens=" + ((Object) e3.e.i(this.f19153h)) + ", textMotion=" + this.f19154i + ')';
    }

    private c0(int i10, int i11, long j10, e3.t tVar, f0 f0Var, e3.h hVar, int i12, int i13, e3.v vVar) {
        this.f19146a = i10;
        this.f19147b = i11;
        this.f19148c = j10;
        this.f19149d = tVar;
        this.f19150e = f0Var;
        this.f19151f = hVar;
        this.f19152g = i12;
        this.f19153h = i13;
        this.f19154i = vVar;
        if (f3.x.e(j10, f3.x.f10023b.a())) {
            return;
        }
        if (f3.x.h(j10) >= 0.0f) {
            return;
        }
        __nativeprobe.T2ErrorBridge.illegalState("lineHeight can't be negative (" + f3.x.h(j10) + ')');
    }
}
