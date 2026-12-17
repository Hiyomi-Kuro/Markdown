package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f3923a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z f3924b = new a0();

    static z a() {
        return f3923a;
    }

    static z b() {
        return f3924b;
    }

    private static z c() {
        if (v0.f4183d) {
            return null;
        }
        try {
            return (z) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
