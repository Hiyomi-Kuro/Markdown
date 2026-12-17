package gb;

import lc.p;
import m9.t;
import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10911d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10914c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public static /* synthetic */ b b(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.a(str, z10);
        }

        public final b a(String str, boolean z10) {
            String strI;
            String str2;
            t.e(str, "string");
            int iD0 = p.d0(str, '`', 0, false, 6, null);
            if (iD0 == -1) {
                iD0 = str.length();
            }
            int iK0 = p.k0(str, "/", iD0, false, 4, null);
            if (iK0 == -1) {
                strI = p.I(str, "`", "", false, 4, null);
                str2 = "";
            } else {
                String strSubstring = str.substring(0, iK0);
                t.d(strSubstring, "substring(...)");
                String strH = p.H(strSubstring, '/', '.', false, 4, null);
                String strSubstring2 = str.substring(iK0 + 1);
                t.d(strSubstring2, "substring(...)");
                strI = p.I(strSubstring2, "`", "", false, 4, null);
                str2 = strH;
            }
            return new b(new c(str2), new c(strI), z10);
        }

        public final b c(c cVar) {
            t.e(cVar, "topLevelFqName");
            return new b(cVar.d(), cVar.f());
        }

        private a() {
        }
    }

    public b(c cVar, c cVar2, boolean z10) {
        t.e(cVar, "packageFqName");
        t.e(cVar2, "relativeClassName");
        this.f10912a = cVar;
        this.f10913b = cVar2;
        this.f10914c = z10;
        cVar2.c();
    }

    private static final String c(c cVar) {
        String strA = cVar.a();
        if (!p.R(strA, '/', false, 2, null)) {
            return strA;
        }
        return '`' + strA + '`';
    }

    public static final b k(c cVar) {
        return f10911d.c(cVar);
    }

    public final c a() {
        if (this.f10912a.c()) {
            return this.f10913b;
        }
        return new c(this.f10912a.a() + '.' + this.f10913b.a());
    }

    public final String b() {
        if (this.f10912a.c()) {
            return c(this.f10913b);
        }
        return p.H(this.f10912a.a(), '.', '/', false, 4, null) + "/" + c(this.f10913b);
    }

    public final b d(f fVar) {
        t.e(fVar, "name");
        return new b(this.f10912a, this.f10913b.b(fVar), this.f10914c);
    }

    public final b e() {
        c cVarD = this.f10913b.d();
        if (cVarD.c()) {
            return null;
        }
        return new b(this.f10912a, cVarD, this.f10914c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return t.a(this.f10912a, bVar.f10912a) && t.a(this.f10913b, bVar.f10913b) && this.f10914c == bVar.f10914c;
    }

    public final c f() {
        return this.f10912a;
    }

    public final c g() {
        return this.f10913b;
    }

    public final f h() {
        return this.f10913b.f();
    }

    public int hashCode() {
        return (((this.f10912a.hashCode() * 31) + this.f10913b.hashCode()) * 31) + __NativeAlias_w_51e698.a(this.f10914c);
    }

    public final boolean i() {
        return this.f10914c;
    }

    public final boolean j() {
        return !this.f10913b.d().c();
    }

    public String toString() {
        if (!this.f10912a.c()) {
            return b();
        }
        return '/' + b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(c cVar, f fVar) {
        this(cVar, c.f10915c.a(fVar), false);
        t.e(cVar, "packageFqName");
        t.e(fVar, "topLevelName");
    }
}
