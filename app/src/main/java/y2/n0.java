package y2;

import kotlin.KotlinVersion;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23492e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f23493f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f23495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23496c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23497d = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public n0(String str) {
        this.f23494a = str;
    }

    public final char a(int i10) {
        p pVar = this.f23495b;
        if (pVar == null) {
            return this.f23494a.charAt(i10);
        }
        if (i10 < this.f23496c) {
            return this.f23494a.charAt(i10);
        }
        int iE = pVar.e();
        int i11 = this.f23496c;
        return i10 < iE + i11 ? pVar.d(i10 - i11) : this.f23494a.charAt(i10 - ((iE - this.f23497d) + i11));
    }

    public final int b() {
        p pVar = this.f23495b;
        return pVar == null ? this.f23494a.length() : (this.f23494a.length() - (this.f23497d - this.f23496c)) + pVar.e();
    }

    public final void c(int i10, int i11, String str) {
        if (!(i10 <= i11)) {
            z2.a.a("start index must be less than or equal to end index: " + i10 + " > " + i11);
        }
        if (!(i10 >= 0)) {
            z2.a.a("start must be non-negative, but was " + i10);
        }
        p pVar = this.f23495b;
        if (pVar != null) {
            int i12 = this.f23496c;
            int i13 = i10 - i12;
            int i14 = i11 - i12;
            if (i13 >= 0 && i14 <= pVar.e()) {
                pVar.g(i13, i14, str);
                return;
            }
            this.f23494a = toString();
            this.f23495b = null;
            this.f23496c = -1;
            this.f23497d = -1;
            c(i10, i11, str);
            return;
        }
        int iMax = Math.max(KotlinVersion.MAX_COMPONENT_VALUE, str.length() + Uuid.SIZE_BITS);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i10, 64);
        int iMin2 = Math.min(this.f23494a.length() - i11, 64);
        int i15 = i10 - iMin;
        r.a(this.f23494a, cArr, 0, i15, i10);
        int i16 = iMax - iMin2;
        int i17 = iMin2 + i11;
        r.a(this.f23494a, cArr, i16, i11, i17);
        q.b(str, cArr, iMin);
        this.f23495b = new p(cArr, iMin + str.length(), i16);
        this.f23496c = i15;
        this.f23497d = i17;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public String toString() {
        p pVar = this.f23495b;
        if (pVar == null) {
            return this.f23494a;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) this.f23494a, 0, this.f23496c);
        pVar.a(sb2);
        String str = this.f23494a;
        sb2.append((CharSequence) str, this.f23497d, str.length());
        return sb2.toString();
    }
}
