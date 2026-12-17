package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o0 f4831a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o0 f4832b = new p0();

    static o0 a() {
        return f4831a;
    }

    static o0 b() {
        return f4832b;
    }

    private static o0 c() {
        if (u0.f4897d) {
            return null;
        }
        try {
            return (o0) Class.forName("androidx.glance.appwidget.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
