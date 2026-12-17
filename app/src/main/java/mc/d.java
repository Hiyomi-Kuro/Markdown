package mc;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum d {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ f9.a f14512y = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final TimeUnit f14513p;

    d(TimeUnit timeUnit) {
        this.f14513p = timeUnit;
    }

    public final TimeUnit f() {
        return this.f14513p;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lmc/d; */
    private static final /* synthetic */ d[] a() {
        return new d[]{NANOSECONDS, MICROSECONDS, MILLISECONDS, SECONDS, MINUTES, HOURS, DAYS};
    }
}
