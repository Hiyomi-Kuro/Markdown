package z4;

import java.util.Map;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f24302a;

        public a(String str) {
            this.f24302a = str;
        }

        public final String a() {
            return this.f24302a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && t.a(this.f24302a, ((a) obj).f24302a);
        }

        public int hashCode() {
            return this.f24302a.hashCode();
        }

        public String toString() {
            return this.f24302a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
    }

    public abstract Map a();
}
