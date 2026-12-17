package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e0 f4728a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e0 f4729b = new f0();

    static e0 a() {
        return f4728a;
    }

    static e0 b() {
        return f4729b;
    }

    private static e0 c() {
        if (u0.f4897d) {
            return null;
        }
        try {
            return (e0) Class.forName("androidx.glance.appwidget.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
