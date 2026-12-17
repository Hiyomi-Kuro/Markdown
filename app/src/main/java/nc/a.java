package nc;

import java.io.Serializable;
import lc.p;
import m9.k;
import m9.t;
import p.r;
import y8.h0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Comparable, Serializable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0285a f14755r = new C0285a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final a f14756s = new a(0, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f14757p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f14758q;

    /* JADX INFO: renamed from: nc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0285a {
        public /* synthetic */ C0285a(k kVar) {
            this();
        }

        public final a a(long j10, long j11) {
            return (j10 == 0 && j11 == 0) ? b() : new a(j10, j11, null);
        }

        public final a b() {
            return a.f14756s;
        }

        public final a c(String str) {
            t.e(str, "uuidString");
            int length = str.length();
            if (length == 32) {
                return b.b(str);
            }
            if (length == 36) {
                return b.c(str);
            }
            throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + c.g(str, 64) + "\" of length " + str.length());
        }

        private C0285a() {
        }
    }

    public /* synthetic */ a(long j10, long j11, k kVar) {
        this(j10, j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f14757p == aVar.f14757p && this.f14758q == aVar.f14758q;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int f(a aVar) {
        t.e(aVar, "other");
        long j10 = this.f14757p;
        return j10 != aVar.f14757p ? Long.compare(h0.f(j10) ^ Long.MIN_VALUE, h0.f(aVar.f14757p) ^ Long.MIN_VALUE) : Long.compare(h0.f(this.f14758q) ^ Long.MIN_VALUE, h0.f(aVar.f14758q) ^ Long.MIN_VALUE);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return f((a) obj);
    }

    public final String g() {
        byte[] bArr = new byte[36];
        b.a(this.f14757p, bArr, 0, 0, 4);
        bArr[8] = 45;
        b.a(this.f14757p, bArr, 9, 4, 6);
        bArr[13] = 45;
        b.a(this.f14757p, bArr, 14, 6, 8);
        bArr[18] = 45;
        b.a(this.f14758q, bArr, 19, 0, 2);
        bArr[23] = 45;
        b.a(this.f14758q, bArr, 24, 2, 8);
        return p.x(bArr);
    }

    public int hashCode() {
        return r.a(this.f14757p ^ this.f14758q);
    }

    public String toString() {
        return g();
    }

    private a(long j10, long j11) {
        this.f14757p = j10;
        this.f14758q = j11;
    }
}
