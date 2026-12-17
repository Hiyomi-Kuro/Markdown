package la;

import java.util.List;
import kotlin.text.Typography;
import y8.k0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final la.e f13980a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(la.e eVar) {
            super(null);
            m9.t.e(eVar, "annotation");
            this.f13980a = eVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && m9.t.a(this.f13980a, ((a) obj).f13980a);
        }

        public int hashCode() {
            return this.f13980a.hashCode();
        }

        public String toString() {
            return "AnnotationValue(" + this.f13980a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f13981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f13983c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, int i10) {
            super(null);
            m9.t.e(str, "className");
            this.f13981a = str;
            this.f13982b = i10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("ArrayKClassValue must have at least one dimension. For regular X::class argument, use KClassValue.");
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ArrayKClassValue(");
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("kotlin/Array<");
            }
            sb2.append(this.f13981a);
            int i12 = this.f13982b;
            for (int i13 = 0; i13 < i12; i13++) {
                sb2.append(">");
            }
            sb2.append(")");
            this.f13983c = sb2.toString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return m9.t.a(this.f13981a, bVar.f13981a) && this.f13982b == bVar.f13982b;
        }

        public int hashCode() {
            return (this.f13981a.hashCode() * 31) + this.f13982b;
        }

        public String toString() {
            return this.f13983c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f13984a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list) {
            super(null);
            m9.t.e(list, "elements");
            this.f13984a = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && m9.t.a(this.f13984a, ((c) obj).f13984a);
        }

        public int hashCode() {
            return this.f13984a.hashCode();
        }

        public String toString() {
            return "ArrayValue(" + this.f13984a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f13985a;

        public d(boolean z10) {
            super(null);
            this.f13985a = z10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a() {
            return Boolean.valueOf(this.f13985a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f13985a == ((d) obj).f13985a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f13985a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte f13986a;

        public e(byte b10) {
            super(null);
            this.f13986a = b10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte a() {
            return Byte.valueOf(this.f13986a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.f13986a == ((e) obj).f13986a;
        }

        public int hashCode() {
            return this.f13986a;
        }
    }

    /* JADX INFO: renamed from: la.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0261f extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f13987a;

        public C0261f(char c10) {
            super(null);
            this.f13987a = c10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Character a() {
            return Character.valueOf(this.f13987a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0261f) && this.f13987a == ((C0261f) obj).f13987a;
        }

        public int hashCode() {
            return this.f13987a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class g extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f13988a;

        public g(double d10) {
            super(null);
            this.f13988a = d10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double a() {
            return Double.valueOf(this.f13988a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Double.compare(this.f13988a, ((g) obj).f13988a) == 0;
        }

        public int hashCode() {
            return s1.g0.a(this.f13988a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class h extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f13989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f13990b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2) {
            super(null);
            m9.t.e(str, "enumClassName");
            m9.t.e(str2, "enumEntryName");
            this.f13989a = str;
            this.f13990b = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return m9.t.a(this.f13989a, hVar.f13989a) && m9.t.a(this.f13990b, hVar.f13990b);
        }

        public int hashCode() {
            return (this.f13989a.hashCode() * 31) + this.f13990b.hashCode();
        }

        public String toString() {
            return "EnumValue(" + this.f13989a + '.' + this.f13990b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class i extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f13991a;

        public i(float f10) {
            super(null);
            this.f13991a = f10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Float a() {
            return Float.valueOf(this.f13991a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Float.compare(this.f13991a, ((i) obj).f13991a) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f13991a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class j extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13992a;

        public j(int i10) {
            super(null);
            this.f13992a = i10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer a() {
            return Integer.valueOf(this.f13992a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.f13992a == ((j) obj).f13992a;
        }

        public int hashCode() {
            return this.f13992a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class k extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f13993a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(null);
            m9.t.e(str, "className");
            this.f13993a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && m9.t.a(this.f13993a, ((k) obj).f13993a);
        }

        public int hashCode() {
            return this.f13993a.hashCode();
        }

        public String toString() {
            return "KClassValue(" + this.f13993a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class l extends f {
        public /* synthetic */ l(m9.k kVar) {
            this();
        }

        public abstract Object a();

        public final String toString() {
            String string;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass().getSimpleName());
            sb2.append('(');
            if (this instanceof o) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Typography.quote);
                sb3.append((Object) ((o) this).a());
                sb3.append(Typography.quote);
                string = sb3.toString();
            } else {
                string = a().toString();
            }
            sb2.append(string);
            sb2.append(')');
            return sb2.toString();
        }

        private l() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class m extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f13994a;

        public m(long j10) {
            super(null);
            this.f13994a = j10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a() {
            return Long.valueOf(this.f13994a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && this.f13994a == ((m) obj).f13994a;
        }

        public int hashCode() {
            return Long.hashCode(this.f13994a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class n extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short f13995a;

        public n(short s10) {
            super(null);
            this.f13995a = s10;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Short a() {
            return Short.valueOf(this.f13995a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && this.f13995a == ((n) obj).f13995a;
        }

        public int hashCode() {
            return this.f13995a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class o extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f13996a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str) {
            super(null);
            m9.t.e(str, "value");
            this.f13996a = str;
        }

        @Override // la.f.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String a() {
            return this.f13996a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o) && m9.t.a(this.f13996a, ((o) obj).f13996a);
        }

        public int hashCode() {
            return this.f13996a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class p extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte f13997a;

        public /* synthetic */ p(byte b10, m9.k kVar) {
            this(b10);
        }

        @Override // la.f.l
        public /* bridge */ /* synthetic */ Object a() {
            return y8.d0.a(b());
        }

        public byte b() {
            return this.f13997a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof p) && this.f13997a == ((p) obj).f13997a;
        }

        public int hashCode() {
            return y8.d0.i(this.f13997a);
        }

        private p(byte b10) {
            super(null);
            this.f13997a = b10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class q extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13998a;

        public /* synthetic */ q(int i10, m9.k kVar) {
            this(i10);
        }

        @Override // la.f.l
        public /* bridge */ /* synthetic */ Object a() {
            return y8.f0.a(b());
        }

        public int b() {
            return this.f13998a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && this.f13998a == ((q) obj).f13998a;
        }

        public int hashCode() {
            return y8.f0.i(this.f13998a);
        }

        private q(int i10) {
            super(null);
            this.f13998a = i10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class r extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f13999a;

        public /* synthetic */ r(long j10, m9.k kVar) {
            this(j10);
        }

        @Override // la.f.l
        public /* bridge */ /* synthetic */ Object a() {
            return y8.h0.a(b());
        }

        public long b() {
            return this.f13999a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && this.f13999a == ((r) obj).f13999a;
        }

        public int hashCode() {
            return y8.h0.j(this.f13999a);
        }

        private r(long j10) {
            super(null);
            this.f13999a = j10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class s extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short f14000a;

        public /* synthetic */ s(short s10, m9.k kVar) {
            this(s10);
        }

        @Override // la.f.l
        public /* bridge */ /* synthetic */ Object a() {
            return k0.a(b());
        }

        public short b() {
            return this.f14000a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && this.f14000a == ((s) obj).f14000a;
        }

        public int hashCode() {
            return k0.i(this.f14000a);
        }

        private s(short s10) {
            super(null);
            this.f14000a = s10;
        }
    }

    public /* synthetic */ f(m9.k kVar) {
        this();
    }

    private f() {
    }
}
