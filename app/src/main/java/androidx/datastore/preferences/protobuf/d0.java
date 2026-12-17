package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f3956c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l1.b f3957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f3958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final l1.b f3959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f3960d;

        public a(l1.b bVar, Object obj, l1.b bVar2, Object obj2) {
            this.f3957a = bVar;
            this.f3958b = obj;
            this.f3959c = bVar2;
            this.f3960d = obj2;
        }
    }

    private d0(l1.b bVar, Object obj, l1.b bVar2, Object obj2) {
        this.f3954a = new a(bVar, obj, bVar2, obj2);
        this.f3955b = obj;
        this.f3956c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return q.b(aVar.f3957a, 1, obj) + q.b(aVar.f3959c, 2, obj2);
    }

    public static d0 d(l1.b bVar, Object obj, l1.b bVar2, Object obj2) {
        return new d0(bVar, obj, bVar2, obj2);
    }

    static void e(i iVar, a aVar, Object obj, Object obj2) throws java.io.IOException {
        q.u(iVar, aVar.f3957a, 1, obj);
        q.u(iVar, aVar.f3959c, 2, obj2);
    }

    public int a(int i10, Object obj, Object obj2) {
        return i.O(i10) + i.y(b(this.f3954a, obj, obj2));
    }

    a c() {
        return this.f3954a;
    }
}
