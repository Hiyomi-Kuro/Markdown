package y8;

import kotlin.UByte;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Comparable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f23687q = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte f23688p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ d0(byte b10) {
        this.f23688p = b10;
    }

    public static final /* synthetic */ d0 a(byte b10) {
        return new d0(b10);
    }

    public static byte f(byte b10) {
        return b10;
    }

    public static boolean g(byte b10, Object obj) {
        return (obj instanceof d0) && b10 == ((d0) obj).l();
    }

    public static int i(byte b10) {
        return b10;
    }

    public static String j(byte b10) {
        return String.valueOf(b10 & UByte.MAX_VALUE);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m9.t.g(l() & UByte.MAX_VALUE, ((d0) obj).l() & UByte.MAX_VALUE);
    }

    public boolean equals(Object obj) {
        return g(this.f23688p, obj);
    }

    public int hashCode() {
        return i(this.f23688p);
    }

    public final /* synthetic */ byte l() {
        return this.f23688p;
    }

    public String toString() {
        return j(this.f23688p);
    }
}
