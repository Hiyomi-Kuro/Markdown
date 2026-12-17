package dd;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f9497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f9498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f9499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f9500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f9501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f9502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f9503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f9504n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f9505o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f9506p;

    public f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, w wVar, boolean z20, boolean z21, boolean z22, a aVar) {
        m9.t.e(str, "prettyPrintIndent");
        m9.t.e(str2, "classDiscriminator");
        m9.t.e(aVar, "classDiscriminatorMode");
        this.f9491a = z10;
        this.f9492b = z11;
        this.f9493c = z12;
        this.f9494d = z13;
        this.f9495e = z14;
        this.f9496f = z15;
        this.f9497g = str;
        this.f9498h = z16;
        this.f9499i = z17;
        this.f9500j = str2;
        this.f9501k = z18;
        this.f9502l = z19;
        this.f9503m = z20;
        this.f9504n = z21;
        this.f9505o = z22;
        this.f9506p = aVar;
    }

    public final boolean a() {
        return this.f9505o;
    }

    public final boolean b() {
        return this.f9501k;
    }

    public final boolean c() {
        return this.f9494d;
    }

    public final boolean d() {
        return this.f9504n;
    }

    public final String e() {
        return this.f9500j;
    }

    public final a f() {
        return this.f9506p;
    }

    public final boolean g() {
        return this.f9498h;
    }

    public final boolean h() {
        return this.f9503m;
    }

    public final boolean i() {
        return this.f9491a;
    }

    public final boolean j() {
        return this.f9496f;
    }

    public final boolean k() {
        return this.f9492b;
    }

    public final w l() {
        return null;
    }

    public final boolean m() {
        return this.f9495e;
    }

    public final String n() {
        return this.f9497g;
    }

    public final boolean o() {
        return this.f9502l;
    }

    public final boolean p() {
        return this.f9499i;
    }

    public final boolean q() {
        return this.f9493c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f9491a + ", ignoreUnknownKeys=" + this.f9492b + ", isLenient=" + this.f9493c + ", allowStructuredMapKeys=" + this.f9494d + ", prettyPrint=" + this.f9495e + ", explicitNulls=" + this.f9496f + ", prettyPrintIndent='" + this.f9497g + "', coerceInputValues=" + this.f9498h + ", useArrayPolymorphism=" + this.f9499i + ", classDiscriminator='" + this.f9500j + "', allowSpecialFloatingPointValues=" + this.f9501k + ", useAlternativeNames=" + this.f9502l + ", namingStrategy=" + ((Object) null) + ", decodeEnumsCaseInsensitive=" + this.f9503m + ", allowTrailingComma=" + this.f9504n + ", allowComments=" + this.f9505o + ", classDiscriminatorMode=" + this.f9506p + ')';
    }

    public /* synthetic */ f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, w wVar, boolean z20, boolean z21, boolean z22, a aVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & Uuid.SIZE_BITS) != 0 ? false : z16, (i10 & Spliterator.NONNULL) != 0 ? false : z17, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "type" : str2, (i10 & Spliterator.IMMUTABLE) != 0 ? false : z18, (i10 & 2048) == 0 ? z19 : true, (i10 & 4096) != 0 ? null : wVar, (i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? false : z20, (i10 & Spliterator.SUBSIZED) != 0 ? false : z21, (i10 & 32768) != 0 ? false : z22, (i10 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 0 ? a.POLYMORPHIC : aVar);
    }
}
