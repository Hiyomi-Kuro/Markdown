package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f4049a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f4050b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f4051c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f4052d = c(3, 2);

    public enum b {
        DOUBLE(l1.c.DOUBLE, 1),
        FLOAT(l1.c.FLOAT, 5),
        INT64(l1.c.LONG, 0),
        UINT64(l1.c.LONG, 0),
        INT32(l1.c.INT, 0),
        FIXED64(l1.c.LONG, 1),
        FIXED32(l1.c.INT, 5),
        BOOL(l1.c.BOOLEAN, 0),
        STRING(l1.c.STRING, 2) {},
        GROUP(l1.c.MESSAGE, 3) {},
        MESSAGE(l1.c.MESSAGE, 2) {},
        BYTES(l1.c.BYTE_STRING, 2) {},
        UINT32(l1.c.INT, 0),
        ENUM(l1.c.ENUM, 0),
        SFIXED32(l1.c.INT, 5),
        SFIXED64(l1.c.LONG, 1),
        SINT32(l1.c.INT, 0),
        SINT64(l1.c.LONG, 0);

        private final l1.c p;
        private final int q;

        b(l1.c cVar, int i10) {
            this.p = cVar;
            this.q = i10;
        }

        public l1.c a() {
            return this.p;
        }

        public int f() {
            return this.q;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(f.f3964q),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Object f4074p;

        c(Object obj) {
            this.f4074p = obj;
        }
    }

    public static int a(int i10) {
        return i10 >>> 3;
    }

    public static int b(int i10) {
        return i10 & 7;
    }

    static int c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
