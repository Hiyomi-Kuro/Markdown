package t2;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19177c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f0 f19178d = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19180b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final f0 a() {
            return f0.f19178d;
        }

        private a() {
        }
    }

    public /* synthetic */ f0(int i10, boolean z10, m9.k kVar) {
        this(i10, z10);
    }

    public final int b() {
        return this.f19180b;
    }

    public final boolean c() {
        return this.f19179a;
    }

    public final f0 d(f0 f0Var) {
        return f0Var == null ? this : f0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f19179a == f0Var.f19179a && i.g(this.f19180b, f0Var.f19180b);
    }

    public int hashCode() {
        return (__NativeAlias_w_51e698.a(this.f19179a) * 31) + i.h(this.f19180b);
    }

    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f19179a + ", emojiSupportMatch=" + ((Object) i.i(this.f19180b)) + ')';
    }

    public f0(boolean z10) {
        this.f19179a = z10;
        this.f19180b = i.f19198b.b();
    }

    private f0(int i10, boolean z10) {
        this.f19179a = z10;
        this.f19180b = i10;
    }

    public f0() {
        this(i.f19198b.b(), false, null);
    }
}
