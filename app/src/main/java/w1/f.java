package w1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f21901a = new ArrayList(32);

    public final f a() {
        this.f21901a.add(h.b.f21933c);
        return this;
    }

    public final List b() {
        return this.f21901a;
    }

    public final f c(float f10, float f11) {
        this.f21901a.add(new h.e(f10, f11));
        return this;
    }

    public final f d(float f10, float f11) {
        this.f21901a.add(new h.m(f10, f11));
        return this;
    }

    public final f e(float f10, float f11) {
        this.f21901a.add(new h.f(f10, f11));
        return this;
    }
}
