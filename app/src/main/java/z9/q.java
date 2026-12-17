package z9;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'r' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
/* R940: restored as a real java.lang.Enum (was a class extending the javac probe superclass). */
public enum q {
    UBYTEARRAY(gb.b.a.b(gb.b.f10911d, "kotlin/UByteArray", false, 2, null)),
    USHORTARRAY(gb.b.a.b(gb.b.f10911d, "kotlin/UShortArray", false, 2, null)),
    UINTARRAY(gb.b.a.b(gb.b.f10911d, "kotlin/UIntArray", false, 2, null)),
    ULONGARRAY(gb.b.a.b(gb.b.f10911d, "kotlin/ULongArray", false, 2, null));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final q f24487r = UBYTEARRAY;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final q f24488s = USHORTARRAY;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final q f24489t = UINTARRAY;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final q f24490u = ULONGARRAY;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ q[] f24491v = a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ f9.a f24492w = f9.b.a(f24491v);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final gb.b f24493p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final gb.f f24494q;

    private q(gb.b bVar) {
        this.f24493p = bVar;
        this.f24494q = bVar.h();
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{UBYTEARRAY, USHORTARRAY, UINTARRAY, ULONGARRAY};
    }

    public final gb.f f() {
        return this.f24494q;
    }
}
