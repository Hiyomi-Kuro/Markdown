package d1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9037b;

    public a(Object obj, Object obj2) {
        this.f9036a = obj;
        this.f9037b = obj2;
    }

    public final boolean a() {
        return this.f9037b != e1.c.f9531a;
    }

    public final boolean b() {
        return this.f9036a != e1.c.f9531a;
    }

    public final Object c() {
        return this.f9037b;
    }

    public final Object d() {
        return this.f9036a;
    }

    public final a e(Object obj) {
        return new a(this.f9036a, obj);
    }

    public final a f(Object obj) {
        return new a(obj, this.f9037b);
    }

    public a() {
        this(e1.c.f9531a, e1.c.f9531a);
    }

    public a(Object obj) {
        this(obj, e1.c.f9531a);
    }
}
