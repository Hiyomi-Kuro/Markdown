package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f3951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f3952b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f3953c;

    static {
        f3953c = (f3951a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f3952b;
    }

    static boolean c() {
        if (f3951a) {
            return true;
        }
        return (f3952b == null || f3953c) ? false : true;
    }
}
