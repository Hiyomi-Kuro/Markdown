package j1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f12307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f12308b;

    public c(w wVar, Integer num) {
        this.f12307a = wVar;
        this.f12308b = num;
    }

    public static /* synthetic */ c b(c cVar, w wVar, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            wVar = cVar.f12307a;
        }
        if ((i10 & 2) != 0) {
            num = cVar.f12308b;
        }
        return cVar.a(wVar, num);
    }

    public final c a(w wVar, Integer num) {
        return new c(wVar, num);
    }

    public final Integer c() {
        return this.f12308b;
    }

    public final w d() {
        return this.f12307a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return m9.t.a(this.f12307a, cVar.f12307a) && m9.t.a(this.f12308b, cVar.f12308b);
    }

    public int hashCode() {
        int iHashCode = this.f12307a.hashCode() * 31;
        Integer num = this.f12308b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ComposeStackTraceFrame(sourceInfo=" + this.f12307a + ", groupOffset=" + this.f12308b + ')';
    }
}
