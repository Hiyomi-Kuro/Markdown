package y2;

import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f23482f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23483g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f23484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23488e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ m(t2.e eVar, long j10, m9.k kVar) {
        this(eVar, j10);
    }

    private final void q(int i10) {
        if (!(i10 >= 0)) {
            z2.a.a("Cannot set selectionEnd to a negative value: " + i10);
        }
        this.f23486c = i10;
    }

    private final void r(int i10) {
        if (!(i10 >= 0)) {
            z2.a.a("Cannot set selectionStart to a negative value: " + i10);
        }
        this.f23485b = i10;
    }

    public final void a() {
        this.f23487d = -1;
        this.f23488e = -1;
    }

    public final void b(int i10, int i11) {
        long jB = w2.b(i10, i11);
        this.f23484a.c(i10, i11, "");
        long jA = n.a(w2.b(this.f23485b, this.f23486c), jB);
        r(v2.l(jA));
        q(v2.k(jA));
        if (l()) {
            long jA2 = n.a(w2.b(this.f23487d, this.f23488e), jB);
            if (v2.h(jA2)) {
                a();
            } else {
                this.f23487d = v2.l(jA2);
                this.f23488e = v2.k(jA2);
            }
        }
    }

    public final char c(int i10) {
        return this.f23484a.a(i10);
    }

    public final v2 d() {
        if (l()) {
            return v2.b(w2.b(this.f23487d, this.f23488e));
        }
        return null;
    }

    public final int e() {
        return this.f23488e;
    }

    public final int f() {
        return this.f23487d;
    }

    public final int g() {
        int i10 = this.f23485b;
        int i11 = this.f23486c;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final int h() {
        return this.f23484a.b();
    }

    public final long i() {
        return w2.b(this.f23485b, this.f23486c);
    }

    public final int j() {
        return this.f23486c;
    }

    public final int k() {
        return this.f23485b;
    }

    public final boolean l() {
        return this.f23487d != -1;
    }

    public final void m(int i10, int i11, String str) {
        if (i10 < 0 || i10 > this.f23484a.b()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f23484a.b());
        }
        if (i11 < 0 || i11 > this.f23484a.b()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f23484a.b());
        }
        if (i10 <= i11) {
            this.f23484a.c(i10, i11, str);
            r(str.length() + i10);
            q(i10 + str.length());
            this.f23487d = -1;
            this.f23488e = -1;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i10 + " > " + i11);
    }

    public final void n(int i10, int i11) {
        if (i10 < 0 || i10 > this.f23484a.b()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f23484a.b());
        }
        if (i11 < 0 || i11 > this.f23484a.b()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f23484a.b());
        }
        if (i10 < i11) {
            this.f23487d = i10;
            this.f23488e = i11;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + i10 + " > " + i11);
    }

    public final void o(int i10) {
        p(i10, i10);
    }

    public final void p(int i10, int i11) {
        if (i10 < 0 || i10 > this.f23484a.b()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f23484a.b());
        }
        if (i11 < 0 || i11 > this.f23484a.b()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f23484a.b());
        }
        if (i10 <= i11) {
            r(i10);
            q(i11);
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i10 + " > " + i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t2.e s() {
        return new t2.e(toString(), null, 2, null);
    }

    public String toString() {
        return this.f23484a.toString();
    }

    private m(t2.e eVar, long j10) {
        this.f23484a = new n0(eVar.h());
        this.f23485b = v2.l(j10);
        this.f23486c = v2.k(j10);
        this.f23487d = -1;
        this.f23488e = -1;
        int iL = v2.l(j10);
        int iK = v2.k(j10);
        if (iL < 0 || iL > eVar.length()) {
            throw new IndexOutOfBoundsException("start (" + iL + ") offset is outside of text region " + eVar.length());
        }
        if (iK < 0 || iK > eVar.length()) {
            throw new IndexOutOfBoundsException("end (" + iK + ") offset is outside of text region " + eVar.length());
        }
        if (iL <= iK) {
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + iL + " > " + iK);
    }
}
