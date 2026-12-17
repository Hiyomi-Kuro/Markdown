package e3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9625b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k f9626c = new k(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f9627d = new k(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k f9628e = new k(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9629a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final k a(List list) {
            Integer numValueOf = 0;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                numValueOf = Integer.valueOf(numValueOf.intValue() | ((k) list.get(i10)).e());
            }
            return new k(numValueOf.intValue());
        }

        public final k b() {
            return k.f9628e;
        }

        public final k c() {
            return k.f9626c;
        }

        public final k d() {
            return k.f9627d;
        }

        private a() {
        }
    }

    public k(int i10) {
        this.f9629a = i10;
    }

    public final boolean d(k kVar) {
        int i10 = this.f9629a;
        return (kVar.f9629a | i10) == i10;
    }

    public final int e() {
        return this.f9629a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f9629a == ((k) obj).f9629a;
    }

    public int hashCode() {
        return this.f9629a;
    }

    public String toString() {
        if (this.f9629a == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.f9629a & f9627d.f9629a) != 0) {
            arrayList.add("Underline");
        }
        if ((this.f9629a & f9628e.f9629a) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + h3.a.d(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
