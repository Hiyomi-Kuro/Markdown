package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f4004a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f4005b = new g0();

    static f0 a() {
        return f4004a;
    }

    static f0 b() {
        return f4005b;
    }

    private static f0 c() {
        if (v0.f4183d) {
            return null;
        }
        try {
            return (f0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
