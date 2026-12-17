package p4;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f16142b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Throwable th) {
        super(IntCompanionObject.MAX_VALUE, null);
        m9.t.e(th, "finalException");
        this.f16142b = th;
    }

    public final Throwable b() {
        return this.f16142b;
    }
}
