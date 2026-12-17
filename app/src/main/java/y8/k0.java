package y8;

import kotlin.UShort;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Comparable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f23709q = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final short f23710p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ k0(short s10) {
        this.f23710p = s10;
    }

    public static final /* synthetic */ k0 a(short s10) {
        return new k0(s10);
    }

    public static short f(short s10) {
        return s10;
    }

    public static boolean g(short s10, Object obj) {
        return (obj instanceof k0) && s10 == ((k0) obj).l();
    }

    public static int i(short s10) {
        return s10;
    }

    public static String j(short s10) {
        return String.valueOf(s10 & UShort.MAX_VALUE);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m9.t.g(l() & UShort.MAX_VALUE, ((k0) obj).l() & UShort.MAX_VALUE);
    }

    public boolean equals(Object obj) {
        return g(this.f23710p, obj);
    }

    public int hashCode() {
        return i(this.f23710p);
    }

    public final /* synthetic */ short l() {
        return this.f23710p;
    }

    public String toString() {
        return j(this.f23710p);
    }
}
