package s6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18217s = k6.k.f("WorkSpec");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final n.a f18218t = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k6.t.a f18220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.b f18223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.b f18224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k6.b f18228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k6.a f18230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f18232n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f18233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f18234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f18235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k6.o f18236r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements n.a {
        a() {
        }


        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((c) it.next()).a());
            }
            return arrayList;
        }

        @Override
        public Object apply(Object obj) {
            return a((List) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f18237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k6.t.a f18238b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f18238b != bVar.f18238b) {
                return false;
            }
            return this.f18237a.equals(bVar.f18237a);
        }

        public int hashCode() {
            return (this.f18237a.hashCode() * 31) + this.f18238b.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f18239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k6.t.a f18240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.work.b f18241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f18242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List f18243e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List f18244f;

        public k6.t a() {
            List list = this.f18244f;
            return new k6.t(UUID.fromString(this.f18239a), this.f18240b, this.f18241c, this.f18243e, (list == null || list.isEmpty()) ? androidx.work.b.f5829c : (androidx.work.b) this.f18244f.get(0), this.f18242d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f18242d != cVar.f18242d) {
                return false;
            }
            String str = this.f18239a;
            if (str == null ? cVar.f18239a != null : !str.equals(cVar.f18239a)) {
                return false;
            }
            if (this.f18240b != cVar.f18240b) {
                return false;
            }
            androidx.work.b bVar = this.f18241c;
            if (bVar == null ? cVar.f18241c != null : !bVar.equals(cVar.f18241c)) {
                return false;
            }
            List list = this.f18243e;
            if (list == null ? cVar.f18243e != null : !list.equals(cVar.f18243e)) {
                return false;
            }
            List list2 = this.f18244f;
            List list3 = cVar.f18244f;
            if (list2 != null) {
                return list2.equals(list3);
            }
            return list3 == null;
        }

        public int hashCode() {
            String str = this.f18239a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            k6.t.a aVar = this.f18240b;
            int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
            androidx.work.b bVar = this.f18241c;
            int iHashCode3 = (((iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.f18242d) * 31;
            List list = this.f18243e;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List list2 = this.f18244f;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }
    }

    public p(String str, String str2) {
        this.f18220b = k6.t.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f5829c;
        this.f18223e = bVar;
        this.f18224f = bVar;
        this.f18228j = k6.b.f13271i;
        this.f18230l = k6.a.EXPONENTIAL;
        this.f18231m = 30000L;
        this.f18234p = -1L;
        this.f18236r = k6.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f18219a = str;
        this.f18221c = str2;
    }

    public long a() {
        if (c()) {
            return this.f18232n + Math.min(18000000L, this.f18230l == k6.a.LINEAR ? this.f18231m * ((long) this.f18229k) : (long) Math.scalb(this.f18231m, this.f18229k - 1));
        }
        if (!d()) {
            long jCurrentTimeMillis = this.f18232n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f18225g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j10 = this.f18232n;
        long j11 = j10 == 0 ? jCurrentTimeMillis2 + this.f18225g : j10;
        long j12 = this.f18227i;
        long j13 = this.f18226h;
        if (j12 != j13) {
            return j11 + j13 + (j10 == 0 ? j12 * (-1) : 0L);
        }
        return j11 + (j10 != 0 ? j13 : 0L);
    }

    public boolean b() {
        return !k6.b.f13271i.equals(this.f18228j);
    }

    public boolean c() {
        return this.f18220b == k6.t.a.ENQUEUED && this.f18229k > 0;
    }

    public boolean d() {
        return this.f18226h != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (this.f18225g != pVar.f18225g || this.f18226h != pVar.f18226h || this.f18227i != pVar.f18227i || this.f18229k != pVar.f18229k || this.f18231m != pVar.f18231m || this.f18232n != pVar.f18232n || this.f18233o != pVar.f18233o || this.f18234p != pVar.f18234p || this.f18235q != pVar.f18235q || !this.f18219a.equals(pVar.f18219a) || this.f18220b != pVar.f18220b || !this.f18221c.equals(pVar.f18221c)) {
                return false;
            }
            String str = this.f18222d;
            if (str == null ? pVar.f18222d != null : !str.equals(pVar.f18222d)) {
                return false;
            }
            if (this.f18223e.equals(pVar.f18223e) && this.f18224f.equals(pVar.f18224f) && this.f18228j.equals(pVar.f18228j) && this.f18230l == pVar.f18230l && this.f18236r == pVar.f18236r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f18219a.hashCode() * 31) + this.f18220b.hashCode()) * 31) + this.f18221c.hashCode()) * 31;
        String str = this.f18222d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f18223e.hashCode()) * 31) + this.f18224f.hashCode()) * 31;
        long j10 = this.f18225g;
        int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f18226h;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f18227i;
        int iHashCode3 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f18228j.hashCode()) * 31) + this.f18229k) * 31) + this.f18230l.hashCode()) * 31;
        long j13 = this.f18231m;
        int i12 = (iHashCode3 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f18232n;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f18233o;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f18234p;
        return ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.f18235q ? 1 : 0)) * 31) + this.f18236r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f18219a + "}";
    }

    public p(p pVar) {
        this.f18220b = k6.t.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f5829c;
        this.f18223e = bVar;
        this.f18224f = bVar;
        this.f18228j = k6.b.f13271i;
        this.f18230l = k6.a.EXPONENTIAL;
        this.f18231m = 30000L;
        this.f18234p = -1L;
        this.f18236r = k6.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f18219a = pVar.f18219a;
        this.f18221c = pVar.f18221c;
        this.f18220b = pVar.f18220b;
        this.f18222d = pVar.f18222d;
        this.f18223e = new androidx.work.b(pVar.f18223e);
        this.f18224f = new androidx.work.b(pVar.f18224f);
        this.f18225g = pVar.f18225g;
        this.f18226h = pVar.f18226h;
        this.f18227i = pVar.f18227i;
        this.f18228j = new k6.b(pVar.f18228j);
        this.f18229k = pVar.f18229k;
        this.f18230l = pVar.f18230l;
        this.f18231m = pVar.f18231m;
        this.f18232n = pVar.f18232n;
        this.f18233o = pVar.f18233o;
        this.f18234p = pVar.f18234p;
        this.f18235q = pVar.f18235q;
        this.f18236r = pVar.f18236r;
    }
}
