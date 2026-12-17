package y8;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f23732q = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f23733p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final Throwable f23734p;

        public b(Throwable th) {
            m9.t.e(th, "exception");
            this.f23734p = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && m9.t.a(this.f23734p, ((b) obj).f23734p);
        }

        public int hashCode() {
            return this.f23734p.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f23734p + ')';
        }
    }

    private /* synthetic */ x(Object obj) {
        this.f23733p = obj;
    }

    public static final /* synthetic */ x a(Object obj) {
        return new x(obj);
    }

    public static Object b(Object obj) {
        return obj;
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof x) && m9.t.a(obj, ((x) obj2).j());
    }

    public static final boolean d(Object obj, Object obj2) {
        return m9.t.a(obj, obj2);
    }

    public static final Throwable e(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f23734p;
        }
        return null;
    }

    public static int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean g(Object obj) {
        return obj instanceof b;
    }

    public static final boolean h(Object obj) {
        return !(obj instanceof b);
    }

    public static String i(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f23733p, obj);
    }

    public int hashCode() {
        return f(this.f23733p);
    }

    public final /* synthetic */ Object j() {
        return this.f23733p;
    }

    public String toString() {
        return i(this.f23733p);
    }
}
