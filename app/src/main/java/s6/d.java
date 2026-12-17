package s6;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f18194b;

    public d(String str, boolean z10) {
        this(str, z10 ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f18193a.equals(dVar.f18193a)) {
            return false;
        }
        Long l10 = this.f18194b;
        Long l11 = dVar.f18194b;
        if (l10 != null) {
            return l10.equals(l11);
        }
        return l11 == null;
    }

    public int hashCode() {
        int iHashCode = this.f18193a.hashCode() * 31;
        Long l10 = this.f18194b;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public d(String str, long j10) {
        this.f18193a = str;
        this.f18194b = Long.valueOf(j10);
    }
}
