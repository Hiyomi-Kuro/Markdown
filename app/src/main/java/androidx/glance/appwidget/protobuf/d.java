package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f4683b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f4684c;

    static {
        f4684c = (f4682a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f4683b;
    }

    static boolean c() {
        if (f4682a) {
            return true;
        }
        return (f4683b == null || f4684c) ? false : true;
    }
}
