package z9;

import m9.t;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 's' uses external variables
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
public enum r {
    UBYTE(gb.b.a.b(gb.b.f10911d, "kotlin/UByte", false, 2, null)),
    USHORT(gb.b.a.b(gb.b.f10911d, "kotlin/UShort", false, 2, null)),
    UINT(gb.b.a.b(gb.b.f10911d, "kotlin/UInt", false, 2, null)),
    ULONG(gb.b.a.b(gb.b.f10911d, "kotlin/ULong", false, 2, null));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final r f24495s = UBYTE;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final r f24496t = USHORT;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final r f24497u = UINT;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final r f24498v = ULONG;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ r[] f24499w = a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ f9.a f24500x = f9.b.a(f24499w);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final gb.b f24501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final gb.f f24502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final gb.b f24503r;

    private r(gb.b bVar) {
        this.f24501p = bVar;
        gb.f fVarH = bVar.h();
        this.f24502q = fVarH;
        gb.c cVarF = bVar.f();
        gb.f fVarL = gb.f.l(fVarH.f() + "Array");
        t.d(fVarL, "identifier(...)");
        this.f24503r = new gb.b(cVarF, fVarL);
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{UBYTE, USHORT, UINT, ULONG};
    }

    public final gb.b f() {
        return this.f24503r;
    }

    public final gb.b g() {
        return this.f24501p;
    }

    public final gb.f i() {
        return this.f24502q;
    }
}
