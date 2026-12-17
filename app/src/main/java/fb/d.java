package fb;

import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10508b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(null);
            t.e(str, "name");
            t.e(str2, "desc");
            this.f10507a = str;
            this.f10508b = str2;
        }

        @Override // fb.d
        public String a() {
            return e() + ':' + d();
        }

        public final String b() {
            return this.f10507a;
        }

        public final String c() {
            return this.f10508b;
        }

        public String d() {
            return this.f10508b;
        }

        public String e() {
            return this.f10507a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t.a(this.f10507a, aVar.f10507a) && t.a(this.f10508b, aVar.f10508b);
        }

        public int hashCode() {
            return (this.f10507a.hashCode() * 31) + this.f10508b.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10510b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(null);
            t.e(str, "name");
            t.e(str2, "desc");
            this.f10509a = str;
            this.f10510b = str2;
        }

        public static /* synthetic */ b c(b bVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f10509a;
            }
            if ((i10 & 2) != 0) {
                str2 = bVar.f10510b;
            }
            return bVar.b(str, str2);
        }

        @Override // fb.d
        public String a() {
            return e() + d();
        }

        public final b b(String str, String str2) {
            t.e(str, "name");
            t.e(str2, "desc");
            return new b(str, str2);
        }

        public String d() {
            return this.f10510b;
        }

        public String e() {
            return this.f10509a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t.a(this.f10509a, bVar.f10509a) && t.a(this.f10510b, bVar.f10510b);
        }

        public int hashCode() {
            return (this.f10509a.hashCode() * 31) + this.f10510b.hashCode();
        }
    }

    public /* synthetic */ d(k kVar) {
        this();
    }

    public abstract String a();

    public final String toString() {
        return a();
    }

    private d() {
    }
}
