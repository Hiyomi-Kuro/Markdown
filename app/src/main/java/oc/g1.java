package oc;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final tc.f0 f14980a = new tc.f0("REMOVED_TASK");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final tc.f0 f14981b = new tc.f0("CLOSED_EMPTY");

    public static final tc.f0 a() {
        return f14981b;
    }

    public static final tc.f0 b() {
        return f14980a;
    }

    public static final long c(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        return j10 >= 9223372036854L ? LongCompanionObject.MAX_VALUE : j10 * 1000000;
    }
}
