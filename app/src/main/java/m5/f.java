package m5;

import android.content.Context;
import android.os.Build;
import r1.p1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14373a;

    public f(int i10) {
        this.f14373a = i10;
    }

    @Override // m5.a
    public long a(Context context) {
        return p1.b(Build.VERSION.SDK_INT >= 23 ? b.f14366a.a(context, this.f14373a) : context.getResources().getColor(this.f14373a));
    }

    public final int b() {
        return this.f14373a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f14373a == ((f) obj).f14373a;
    }

    public int hashCode() {
        return this.f14373a;
    }

    public String toString() {
        return "ResourceColorProvider(resId=" + this.f14373a + ')';
    }
}
