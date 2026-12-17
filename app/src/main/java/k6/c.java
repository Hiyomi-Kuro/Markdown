package k6;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13288a = new HashSet();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f13289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f13290b;

        a(Uri uri, boolean z10) {
            this.f13289a = uri;
            this.f13290b = z10;
        }

        public Uri a() {
            return this.f13289a;
        }

        public boolean b() {
            return this.f13290b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f13290b == aVar.f13290b && this.f13289a.equals(aVar.f13289a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f13289a.hashCode() * 31) + (this.f13290b ? 1 : 0);
        }
    }

    public void a(Uri uri, boolean z10) {
        this.f13288a.add(new a(uri, z10));
    }

    public Set b() {
        return this.f13288a;
    }

    public int c() {
        return this.f13288a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f13288a.equals(((c) obj).f13288a);
    }

    public int hashCode() {
        return this.f13288a.hashCode();
    }
}
