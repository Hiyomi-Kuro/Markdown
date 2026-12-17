package e3;

import r1.d1;
import r1.o1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9564b;

    public /* synthetic */ d(long j10, m9.k kVar) {
        this(j10);
    }

    @Override // e3.q
    public long a() {
        return this.f9564b;
    }

    @Override // e3.q
    public /* synthetic */ q b(l9.a aVar) {
        return p.b(this, aVar);
    }

    @Override // e3.q
    public /* synthetic */ q c(q qVar) {
        return p.a(this, qVar);
    }

    @Override // e3.q
    public d1 d() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && o1.m(this.f9564b, ((d) obj).f9564b);
    }

    @Override // e3.q
    public float f() {
        return o1.n(a());
    }

    public int hashCode() {
        return o1.s(this.f9564b);
    }

    public String toString() {
        return "ColorStyle(value=" + ((Object) o1.t(this.f9564b)) + ')';
    }

    private d(long j10) {
        this.f9564b = j10;
        if (j10 != 16) {
            return;
        }
        z2.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }
}
