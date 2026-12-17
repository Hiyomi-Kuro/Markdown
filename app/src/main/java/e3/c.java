package e3;

import r1.d1;
import r1.o1;
import r1.s3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s3 f9562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f9563c;

    public c(s3 s3Var, float f10) {
        this.f9562b = s3Var;
        this.f9563c = f10;
    }

    @Override // e3.q
    public long a() {
        return o1.f17182b.e();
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
        return this.f9562b;
    }

    public final s3 e() {
        return this.f9562b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return m9.t.a(this.f9562b, cVar.f9562b) && Float.compare(this.f9563c, cVar.f9563c) == 0;
    }

    @Override // e3.q
    public float f() {
        return this.f9563c;
    }

    public int hashCode() {
        return (this.f9562b.hashCode() * 31) + Float.floatToIntBits(this.f9563c);
    }

    public String toString() {
        return "BrushStyle(value=" + this.f9562b + ", alpha=" + this.f9563c + ')';
    }
}
