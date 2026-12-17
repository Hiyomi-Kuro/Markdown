package o2;

import android.content.res.Resources;
import android.util.TypedValue;
import p.f0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f14871a = new f0(0, 1, null);

    public final void a() {
        synchronized (this) {
            this.f14871a.g();
            n0 n0Var = n0.f23721a;
        }
    }

    public final TypedValue b(Resources resources, int i10) {
        TypedValue typedValue;
        synchronized (this) {
            typedValue = (TypedValue) this.f14871a.b(i10);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i10, typedValue, true);
                this.f14871a.n(i10, typedValue);
            }
        }
        return typedValue;
    }
}
