package j8;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final PendingIntent f12897p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f12898q;

    e(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f12897p = pendingIntent;
        this.f12898q = z10;
    }

    @Override // j8.b
    final PendingIntent a() {
        return this.f12897p;
    }

    @Override // j8.b
    final boolean b() {
        return this.f12898q;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f12897p.equals(bVar.a()) && this.f12898q == bVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f12897p.hashCode() ^ 1000003) * 1000003) ^ (true != this.f12898q ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f12897p.toString() + ", isNoOp=" + this.f12898q + "}";
    }
}
