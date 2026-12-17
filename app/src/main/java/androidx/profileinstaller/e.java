package androidx.profileinstaller;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
enum e {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);


    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f5104p;

    e(long j10) {
        this.f5104p = j10;
    }

    public long f() {
        return this.f5104p;
    }
}
