package lc;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f14165d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f f14166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f14167f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f14169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f14170c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final C0262a f14171j = new C0262a(null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final a f14172k = new a(IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f14175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f14176d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f14177e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f14178f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f14179g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f14180h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f14181i;

        /* JADX INFO: renamed from: lc.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0262a {
            public /* synthetic */ C0262a(m9.k kVar) {
                this();
            }

            public final a a() {
                return a.f14172k;
            }

            private C0262a() {
            }
        }

        public a(int i10, int i11, String str, String str2, String str3, String str4) {
            m9.t.e(str, "groupSeparator");
            m9.t.e(str2, "byteSeparator");
            m9.t.e(str3, "bytePrefix");
            m9.t.e(str4, "byteSuffix");
            this.f14173a = i10;
            this.f14174b = i11;
            this.f14175c = str;
            this.f14176d = str2;
            this.f14177e = str3;
            this.f14178f = str4;
            this.f14179g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            this.f14180h = str3.length() == 0 && str4.length() == 0 && str2.length() <= 1;
            this.f14181i = g.b(str) || g.b(str2) || g.b(str3) || g.b(str4);
        }

        public final StringBuilder b(StringBuilder sb2, String str) {
            m9.t.e(sb2, "sb");
            m9.t.e(str, "indent");
            sb2.append(str);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f14173a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f14174b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f14175c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f14176d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f14177e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f14178f);
            sb2.append("\"");
            return sb2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(");
            sb2.append('\n');
            b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final f a() {
            return f.f14166e;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f14182h = new a(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final c f14183i = new c("", "", false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f14185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f14186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f14187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f14188e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f14189f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f14190g;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final c a() {
                return c.f14183i;
            }

            private a() {
            }
        }

        public c(String str, String str2, boolean z10, int i10) {
            m9.t.e(str, "prefix");
            m9.t.e(str2, "suffix");
            this.f14184a = str;
            this.f14185b = str2;
            this.f14186c = z10;
            this.f14187d = i10;
            boolean z11 = str.length() == 0 && str2.length() == 0;
            this.f14188e = z11;
            this.f14189f = z11 && i10 == 1;
            this.f14190g = g.b(str) || g.b(str2);
        }

        public final StringBuilder b(StringBuilder sb2, String str) {
            m9.t.e(sb2, "sb");
            m9.t.e(str, "indent");
            sb2.append(str);
            sb2.append("prefix = \"");
            sb2.append(this.f14184a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("suffix = \"");
            sb2.append(this.f14185b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f14186c);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(str);
            sb2.append("minLength = ");
            sb2.append(this.f14187d);
            return sb2;
        }

        public final boolean c() {
            return this.f14190g;
        }

        public final String d() {
            return this.f14184a;
        }

        public final String e() {
            return this.f14185b;
        }

        public final boolean f() {
            return this.f14188e;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(");
            sb2.append('\n');
            b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        a.C0262a c0262a = a.f14171j;
        a aVarA = c0262a.a();
        c.a aVar = c.f14182h;
        f14166e = new f(false, aVarA, aVar.a());
        f14167f = new f(true, c0262a.a(), aVar.a());
    }

    public f(boolean z10, a aVar, c cVar) {
        m9.t.e(aVar, "bytes");
        m9.t.e(cVar, "number");
        this.f14168a = z10;
        this.f14169b = aVar;
        this.f14170c = cVar;
    }

    public final c b() {
        return this.f14170c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HexFormat(");
        sb2.append('\n');
        sb2.append("    upperCase = ");
        sb2.append(this.f14168a);
        sb2.append(",");
        sb2.append('\n');
        sb2.append("    bytes = BytesHexFormat(");
        sb2.append('\n');
        this.f14169b.b(sb2, "        ").append('\n');
        sb2.append("    ),");
        sb2.append('\n');
        sb2.append("    number = NumberHexFormat(");
        sb2.append('\n');
        this.f14170c.b(sb2, "        ").append('\n');
        sb2.append("    )");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
