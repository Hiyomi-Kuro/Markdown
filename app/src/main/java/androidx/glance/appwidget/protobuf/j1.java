package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f4770a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f4771b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f4772c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f4773d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 't' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        /* JADX INFO: renamed from: r, reason: collision with root package name */
        DOUBLE(j1.c.DOUBLE, 1),
        /* JADX INFO: renamed from: s, reason: collision with root package name */
        FLOAT(j1.c.FLOAT, 5),
        /* JADX INFO: renamed from: t, reason: collision with root package name */
        INT64(j1.c.LONG, 0),
        /* JADX INFO: renamed from: u, reason: collision with root package name */
        UINT64(j1.c.LONG, 0),
        /* JADX INFO: renamed from: v, reason: collision with root package name */
        INT32(j1.c.INT, 0),
        /* JADX INFO: renamed from: w, reason: collision with root package name */
        FIXED64(j1.c.LONG, 1),
        /* JADX INFO: renamed from: x, reason: collision with root package name */
        FIXED32(j1.c.INT, 5),
        /* JADX INFO: renamed from: y, reason: collision with root package name */
        BOOL(j1.c.BOOLEAN, 0),
        /* JADX INFO: renamed from: z, reason: collision with root package name */
        STRING(j1.c.STRING, 2) {},
        GROUP(j1.c.MESSAGE, 3) {},
        MESSAGE(j1.c.MESSAGE, 2) {},
        BYTES(j1.c.BYTE_STRING, 2) {},
        UINT32(j1.c.INT, 0),
        ENUM(j1.c.ENUM, 0),
        SFIXED32(j1.c.INT, 5),
        SFIXED64(j1.c.LONG, 1),
        SINT32(j1.c.INT, 0),
        SINT64(j1.c.LONG, 0);

    public static final b f4774r = DOUBLE;
    public static final b f4775s = FLOAT;
    public static final b f4776t = INT64;
    public static final b f4777u = UINT64;
    public static final b f4778v = INT32;
    public static final b f4779w = FIXED64;
    public static final b f4780x = FIXED32;
    public static final b f4781y = BOOL;
    public static final b f4782z = STRING;
    public static final b A = GROUP;
    public static final b B = MESSAGE;
    public static final b C = BYTES;
    public static final b D = UINT32;
    public static final b E = ENUM;
    public static final b F = SFIXED32;
    public static final b G = SFIXED64;
    public static final b H = SINT32;
    public static final b I = SINT64;

        private static final /* synthetic */ b[] J;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final j1.c f4783p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f4784q;





        static {
            J = new b[]{DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL, STRING, GROUP, MESSAGE, BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64};
        }
        private b(j1.c cVar, int i11) {
            this.f4783p = cVar;
            this.f4784q = i11;
        }
        private b(j1.c cVar, int i11, Object marker) {
            this(cVar, i11);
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
        BYTE_STRING(f.f4689q),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Object f4795p;

        c(Object obj) {
            this.f4795p = obj;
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
