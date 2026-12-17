package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f4670a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y f4671b = new z();

    static y a() {
        return f4670a;
    }

    static y b() {
        return f4671b;
    }

    private static y c() {
        if (u0.f4897d) {
            return null;
        }
        try {
            return (y) Class.forName("androidx.glance.appwidget.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
