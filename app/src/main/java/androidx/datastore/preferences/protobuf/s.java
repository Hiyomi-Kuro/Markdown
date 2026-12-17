package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class s implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f4158a = new s();

    private s() {
    }

    public static s c() {
        return f4158a;
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public i0 a(Class cls) {
        if (!t.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (i0) t.u(cls.asSubclass(t.class)).j();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public boolean b(Class cls) {
        return t.class.isAssignableFrom(cls);
    }
}
