package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends IllegalStateException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f22703p;

    public l(String str) {
        this.f22703p = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f22703p;
    }
}
