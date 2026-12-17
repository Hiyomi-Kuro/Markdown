package j1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class t extends Exception {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f12326p;

    public t(String str) {
        super(str);
        this.f12326p = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f12326p;
    }
}
