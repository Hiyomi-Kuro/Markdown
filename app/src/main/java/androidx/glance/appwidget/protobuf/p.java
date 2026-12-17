package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n f4829a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n f4830b = c();

    static n a() {
        n nVar = f4830b;
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static n b() {
        return f4829a;
    }

    private static n c() {
        if (u0.f4897d) {
            return null;
        }
        try {
            return (n) Class.forName("androidx.glance.appwidget.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
