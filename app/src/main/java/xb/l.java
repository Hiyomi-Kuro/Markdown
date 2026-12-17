package xb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f23226b = Thread.currentThread();

    l(Object obj) {
        this.f23225a = obj;
    }

    public Object a() {
        if (b()) {
            return this.f23225a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        return this.f23226b == Thread.currentThread();
    }
}
