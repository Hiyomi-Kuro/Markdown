package m5;

import android.content.Context;
import m9.k;
import r1.o1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14372a;

    public /* synthetic */ e(long j10, k kVar) {
        this(j10);
    }

    @Override // m5.a
    public long a(Context context) {
        return this.f14372a;
    }

    public final long b() {
        return this.f14372a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && o1.m(this.f14372a, ((e) obj).f14372a);
    }

    public int hashCode() {
        return o1.s(this.f14372a);
    }

    public String toString() {
        return "FixedColorProvider(color=" + ((Object) o1.t(this.f14372a)) + ')';
    }

    private e(long j10) {
        this.f14372a = j10;
    }
}
