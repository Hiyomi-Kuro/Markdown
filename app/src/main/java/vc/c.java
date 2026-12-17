package vc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends f {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final vc.c f20927x = new vc.c();

    private c() {
        super(l.f20940c, l.f20941d, l.f20942e, l.f20938a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // oc.f0
    public String toString() {
        return "Dispatchers.Default";
    }
}
