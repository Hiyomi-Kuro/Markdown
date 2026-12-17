package r3;

import android.content.LocusId;
import android.os.Build;
import e4.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocusId f17271b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {
        static LocusId a(String str) {
            return new LocusId(str);
        }

        static String b(LocusId locusId) {
            return locusId.getId();
        }
    }

    public b(String str) {
        this.f17270a = (String) h.j(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f17271b = a.a(str);
        } else {
            this.f17271b = null;
        }
    }

    private String b() {
        return this.f17270a.length() + "_chars";
    }

    public static b d(LocusId locusId) {
        h.h(locusId, "locusId cannot be null");
        return new b((String) h.j(a.b(locusId), "id cannot be empty"));
    }

    public String a() {
        return this.f17270a;
    }

    public LocusId c() {
        return this.f17271b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.f17270a;
        if (str == null) {
            return bVar.f17270a == null;
        }
        return str.equals(bVar.f17270a);
    }

    public int hashCode() {
        String str = this.f17270a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + b() + "]";
    }
}
