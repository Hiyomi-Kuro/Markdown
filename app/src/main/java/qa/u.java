package qa;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface u {
    Set a(gb.c cVar);

    xa.g b(a aVar);

    xa.u c(gb.c cVar, boolean z10);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gb.b f16992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f16993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final xa.g f16994c;

        public a(gb.b bVar, byte[] bArr, xa.g gVar) {
            m9.t.e(bVar, "classId");
            this.f16992a = bVar;
            this.f16993b = bArr;
            this.f16994c = gVar;
        }

        public final gb.b a() {
            return this.f16992a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m9.t.a(this.f16992a, aVar.f16992a) && m9.t.a(this.f16993b, aVar.f16993b) && m9.t.a(this.f16994c, aVar.f16994c);
        }

        public int hashCode() {
            int iHashCode = this.f16992a.hashCode() * 31;
            byte[] bArr = this.f16993b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            xa.g gVar = this.f16994c;
            return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f16992a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f16993b) + ", outerClass=" + this.f16994c + ')';
        }

        public /* synthetic */ a(gb.b bVar, byte[] bArr, xa.g gVar, int i10, m9.k kVar) {
            this(bVar, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : gVar);
        }
    }
}
