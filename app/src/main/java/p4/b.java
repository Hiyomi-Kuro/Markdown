package p4;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f15898a;

    public b(int i10) {
        this.f15898a = new AtomicInteger(i10);
    }

    public final int a() {
        return this.f15898a.decrementAndGet();
    }

    public final int b() {
        return this.f15898a.get();
    }

    public final int c() {
        return this.f15898a.getAndIncrement();
    }

    public final int d() {
        return this.f15898a.incrementAndGet();
    }
}
