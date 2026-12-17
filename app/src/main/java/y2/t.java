package y2;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f23525g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final t f23526h = new t(false, 0, false, 0, 0, null, null, 127, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a3.i f23532f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final t a() {
            return t.f23526h;
        }

        private a() {
        }
    }

    public /* synthetic */ t(boolean z10, int i10, boolean z11, int i11, int i12, o0 o0Var, a3.i iVar, m9.k kVar) {
        this(z10, i10, z11, i11, i12, o0Var, iVar);
    }

    public final boolean b() {
        return this.f23529c;
    }

    public final int c() {
        return this.f23528b;
    }

    public final a3.i d() {
        return this.f23532f;
    }

    public final int e() {
        return this.f23531e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f23527a == tVar.f23527a && y.i(this.f23528b, tVar.f23528b) && this.f23529c == tVar.f23529c && z.n(this.f23530d, tVar.f23530d) && s.m(this.f23531e, tVar.f23531e) && m9.t.a(null, null) && m9.t.a(this.f23532f, tVar.f23532f);
    }

    public final int f() {
        return this.f23530d;
    }

    public final o0 g() {
        return null;
    }

    public final boolean h() {
        return this.f23527a;
    }

    public int hashCode() {
        return (((((((((__NativeAlias_w_51e698.a(this.f23527a) * 31) + y.j(this.f23528b)) * 31) + __NativeAlias_w_51e698.a(this.f23529c)) * 31) + z.o(this.f23530d)) * 31) + s.n(this.f23531e)) * 961) + this.f23532f.hashCode();
    }

    public String toString() {
        return "ImeOptions(singleLine=" + this.f23527a + ", capitalization=" + ((Object) y.k(this.f23528b)) + ", autoCorrect=" + this.f23529c + ", keyboardType=" + ((Object) z.p(this.f23530d)) + ", imeAction=" + ((Object) s.o(this.f23531e)) + ", platformImeOptions=" + ((Object) null) + ", hintLocales=" + this.f23532f + ')';
    }

    private t(boolean z10, int i10, boolean z11, int i11, int i12, o0 o0Var, a3.i iVar) {
        this.f23527a = z10;
        this.f23528b = i10;
        this.f23529c = z11;
        this.f23530d = i11;
        this.f23531e = i12;
        this.f23532f = iVar;
    }

    public /* synthetic */ t(boolean z10, int i10, boolean z11, int i11, int i12, o0 o0Var, a3.i iVar, int i13, m9.k kVar) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? y.f23544b.b() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? z.f23553b.h() : i11, (i13 & 16) != 0 ? s.f23512b.a() : i12, (i13 & 32) != 0 ? null : o0Var, (i13 & 64) != 0 ? a3.i.f23r.b() : iVar, null);
    }
}
