package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p0 f4156a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p0 f4157b = new q0();

    static p0 a() {
        return f4156a;
    }

    static p0 b() {
        return f4157b;
    }

    private static p0 c() {
        if (v0.f4183d) {
            return null;
        }
        try {
            return (p0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
