package ib;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y {

    /* Source-level stand-in for the compiler's private-access marker type. */
    static abstract class a {
    }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f12125a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f12126b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f12127c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f12128d = c(3, 2);

    public enum b {
        DOUBLE(y.c.DOUBLE, 1),
        FLOAT(y.c.FLOAT, 5),
        INT64(y.c.LONG, 0),
        UINT64(y.c.LONG, 0),
        INT32(y.c.INT, 0),
        FIXED64(y.c.LONG, 1),
        FIXED32(y.c.INT, 5),
        BOOL(y.c.BOOLEAN, 0),
        STRING(y.c.STRING, 2) {
            @Override
            public boolean g() { return false; }
        },
        GROUP(y.c.MESSAGE, 3) {
            @Override
            public boolean g() { return false; }
        },
        MESSAGE(y.c.MESSAGE, 2) {
            @Override
            public boolean g() { return false; }
        },
        BYTES(y.c.BYTE_STRING, 2) {
            @Override
            public boolean g() { return false; }
        },
        UINT32(y.c.INT, 0),
        ENUM(y.c.ENUM, 0),
        SFIXED32(y.c.INT, 5),
        SFIXED64(y.c.LONG, 1),
        SINT32(y.c.INT, 0),
        SINT64(y.c.LONG, 0);

        public static final b f12129r = DOUBLE;
        public static final b f12130s = FLOAT;
        public static final b f12131t = INT64;
        public static final b f12132u = UINT64;
        public static final b f12133v = INT32;
        public static final b f12134w = FIXED64;
        public static final b f12135x = FIXED32;
        public static final b f12136y = BOOL;
        public static final b f12137z = STRING;
        public static final b A = GROUP;
        public static final b B = MESSAGE;
        public static final b C = BYTES;
        public static final b D = UINT32;
        public static final b E = ENUM;
        public static final b F = SFIXED32;
        public static final b G = SFIXED64;
        public static final b H = SINT32;
        public static final b I = SINT64;

        private final y.c f12138p;
        private final int f12139q;

        b(y.c cVar, int i10) {
            this.f12138p = cVar;
            this.f12139q = i10;
        }

        b(y.c cVar, int i10, a marker) {
            this(cVar, i10);
        }

        public y.c a() { return this.f12138p; }

        public int f() { return this.f12139q; }

        public boolean g() { return true; }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(d.f12023p),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Object f12150p;

        c(Object obj) {
            this.f12150p = obj;
        }
    }

    public static int a(int i10) {
        return i10 >>> 3;
    }

    static int b(int i10) {
        return i10 & 7;
    }

    static int c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
