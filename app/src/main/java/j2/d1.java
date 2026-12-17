package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12387c = z0.c.f24248s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.c f12388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.a f12389b;

    public d1(z0.c cVar, l9.a aVar) {
        this.f12388a = cVar;
        this.f12389b = aVar;
    }

    public final void a(int i10, Object obj) {
        this.f12388a.a(i10, obj);
        this.f12389b.b();
    }

    public final void b() {
        this.f12388a.k();
        this.f12389b.b();
    }

    public final z0.c c() {
        return this.f12388a;
    }

    public final Object d(int i10) {
        Object objT = this.f12388a.t(i10);
        this.f12389b.b();
        return objT;
    }
}
