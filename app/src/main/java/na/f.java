package na;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t9.c f14744a;

    public f(t9.c cVar) {
        t.e(cVar, "klass");
        this.f14744a = cVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && t.a(this.f14744a, ((f) obj).f14744a);
    }

    public int hashCode() {
        return this.f14744a.hashCode();
    }

    public String toString() {
        String name = k9.a.b(this.f14744a).getName();
        t.d(name, "getName(...)");
        return name;
    }
}
