package q2;

import java.util.List;
import l1.b1;
import l1.z0;
import r1.v3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f16720a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a0 f16721b = new a0("ContentDescription", true, b.f16747q, null, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a0 f16722c = new a0("StateDescription", true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a0 f16723d = new a0("ProgressBarRangeInfo", true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a0 f16724e = new a0("PaneTitle", true, i.f16754q, null, 8, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a0 f16725f = new a0("SelectableGroup", true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a0 f16726g = new a0("CollectionInfo", true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a0 f16727h = new a0("CollectionItemInfo", true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a0 f16728i = new a0("Heading", true);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a0 f16729j = new a0("Disabled", true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a0 f16730k = new a0("LiveRegion", true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a0 f16731l = new a0("Focused", true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a0 f16732m = new a0("IsContainer", true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final a0 f16733n = new a0("IsTraversalGroup", (l9.p) null, 2, (m9.k) null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a0 f16734o = new a0("IsSensitiveData", (l9.p) null, 2, (m9.k) null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a0 f16735p = new a0("InvisibleToUser", e.f16750q);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final a0 f16736q = new a0("HideFromAccessibility", d.f16749q);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final a0 f16737r = new a0("ContentType", c.f16748q);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final a0 f16738s = new a0("ContentDataType", a.f16746q);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a0 f16739t = new a0("TraversalIndex", n.f16759q);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a0 f16740u = new a0("HorizontalScrollAxisRange", true);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final a0 f16741v = new a0("VerticalScrollAxisRange", true);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final a0 f16742w = new a0("IsPopup", true, g.f16752q, null, 8, null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final a0 f16743x = new a0("IsDialog", true, f.f16751q, null, 8, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final a0 f16744y = new a0("Role", true, j.f16755q, null, 8, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final a0 f16745z = new a0("TestTag", false, l.f16757q, null, 8, null);
    private static final a0 A = new a0("LinkTestMarker", false, h.f16753q, null, 8, null);
    private static final a0 B = new a0("Text", true, m.f16758q, null, 8, null);
    private static final a0 C = new a0("TextSubstitution", (l9.p) null, 2, (m9.k) null);
    private static final a0 D = new a0("IsShowingTextSubstitution", (l9.p) null, 2, (m9.k) null);
    private static final a0 E = new a0("InputText", true);
    private static final a0 F = new a0("EditableText", true);
    private static final a0 G = new a0("TextSelectionRange", true);
    private static final a0 H = new a0("ImeAction", true);
    private static final a0 I = new a0("Selected", true);
    private static final a0 J = new a0("ToggleableState", true);
    private static final a0 K = new a0("Password", true);
    private static final a0 L = new a0("Error", true);
    private static final a0 M = new a0("IndexForKey", (l9.p) null, 2, (m9.k) null);
    private static final a0 N = new a0("IsEditable", (l9.p) null, 2, (m9.k) null);
    private static final a0 O = new a0("MaxTextLength", (l9.p) null, 2, (m9.k) null);
    private static final a0 P = new a0("Shape", false, k.f16756q, null, 8, null);
    public static final int Q = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f16746q = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 a(z0 z0Var, z0 z0Var2) {
            return z0Var;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((z0) obj, (z0) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f16747q = new b();

        b() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List a(List list, List list2) {
            List listL0;
            if (list == null || (listL0 = z8.u.L0(list)) == null) {
                return list2;
            }
            listL0.addAll(list2);
            return listL0;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((List) obj, (List) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f16748q = new c();

        c() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b1 a(b1 b1Var, b1 b1Var2) {
            return b1Var;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((b1) obj, (b1) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f16749q = new d();

        d() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n0 a(n0 n0Var, n0 n0Var2) {
            return n0Var;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((n0) obj, (n0) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f16750q = new e();

        e() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n0 a(n0 n0Var, n0 n0Var2) {
            return n0Var;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((n0) obj, (n0) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f f16751q = new f();

        f() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n0 a(n0 n0Var, n0 n0Var2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((n0) obj, (n0) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f16752q = new g();

        g() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n0 a(n0 n0Var, n0 n0Var2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((n0) obj, (n0) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final h f16753q = new h();

        h() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n0 a(n0 n0Var, n0 n0Var2) {
            return n0Var;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((n0) obj, (n0) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final i f16754q = new i();

        i() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String a(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((String) obj, (String) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j f16755q = new j();

        j() {
            super(2);
        }

        public final q2.f a(q2.f fVar, int i10) {
            return fVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((q2.f) obj, ((q2.f) obj2).p());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class k extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final k f16756q = new k();

        k() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v3 a(v3 v3Var, v3 v3Var2) {
            return v3Var;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((v3) obj, (v3) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class l extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final l f16757q = new l();

        l() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String a(String str, String str2) {
            return str;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((String) obj, (String) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class m extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final m f16758q = new m();

        m() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List a(List list, List list2) {
            List listL0;
            if (list == null || (listL0 = z8.u.L0(list)) == null) {
                return list2;
            }
            listL0.addAll(list2);
            return listL0;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((List) obj, (List) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class n extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final n f16759q = new n();

        n() {
            super(2);
        }

        public final Float a(Float f10, float f11) {
            return f10;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((Float) obj, ((Number) obj2).floatValue());
        }
    }

    private w() {
    }

    public final a0 A() {
        return f16723d;
    }

    public final a0 B() {
        return f16744y;
    }

    public final a0 C() {
        return f16725f;
    }

    public final a0 D() {
        return I;
    }

    public final a0 E() {
        return P;
    }

    public final a0 F() {
        return f16722c;
    }

    public final a0 G() {
        return f16745z;
    }

    public final a0 H() {
        return B;
    }

    public final a0 I() {
        return G;
    }

    public final a0 J() {
        return C;
    }

    public final a0 K() {
        return J;
    }

    public final a0 L() {
        return f16739t;
    }

    public final a0 M() {
        return f16741v;
    }

    public final a0 a() {
        return f16726g;
    }

    public final a0 b() {
        return f16727h;
    }

    public final a0 c() {
        return f16738s;
    }

    public final a0 d() {
        return f16721b;
    }

    public final a0 e() {
        return f16737r;
    }

    public final a0 f() {
        return f16729j;
    }

    public final a0 g() {
        return F;
    }

    public final a0 h() {
        return L;
    }

    public final a0 i() {
        return f16731l;
    }

    public final a0 j() {
        return f16728i;
    }

    public final a0 k() {
        return f16736q;
    }

    public final a0 l() {
        return f16740u;
    }

    public final a0 m() {
        return H;
    }

    public final a0 n() {
        return E;
    }

    public final a0 o() {
        return f16735p;
    }

    public final a0 p() {
        return f16732m;
    }

    public final a0 q() {
        return N;
    }

    public final a0 r() {
        return f16742w;
    }

    public final a0 s() {
        return f16734o;
    }

    public final a0 t() {
        return D;
    }

    public final a0 u() {
        return f16733n;
    }

    public final a0 v() {
        return A;
    }

    public final a0 w() {
        return f16730k;
    }

    public final a0 x() {
        return O;
    }

    public final a0 y() {
        return f16724e;
    }

    public final a0 z() {
        return K;
    }
}
