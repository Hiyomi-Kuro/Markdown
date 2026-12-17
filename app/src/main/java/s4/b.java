package s4;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f18167a;

    public b(boolean z10) {
        this.f18167a = new AtomicBoolean(z10);
    }

    public final boolean a() {
        return this.f18167a.get();
    }

    public final void b(boolean z10) {
        this.f18167a.set(z10);
    }
}
