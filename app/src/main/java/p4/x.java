package p4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f16147b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Throwable th, int i10) {
        super(i10, null);
        m9.t.e(th, "readException");
        this.f16147b = th;
    }

    public final Throwable b() {
        return this.f16147b;
    }
}
