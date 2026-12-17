package t9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        INSTANCE,
        CONTEXT,
        EXTENSION_RECEIVER,
        VALUE;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ f9.a f19463u = f9.b.a(a.values());
    }

    boolean a();

    boolean b();

    int getIndex();

    String getName();

    o getType();

    a k();
}
