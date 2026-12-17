package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f12376a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l9.l f12377b = b.f12379q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l9.l f12378c = c.f12380q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements i2.l {
        a() {
        }

        @Override // i2.l
        public Object X0(i2.c cVar) {
            return cVar.a().b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f12379q = new b();

        b() {
            super(1);
        }

        public final void a(j2.c cVar) {
            cVar.h2();
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((j2.c) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f12380q = new c();

        c() {
            super(1);
        }

        public final void a(j2.c cVar) {
            cVar.k2();
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((j2.c) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a a() {
        return f12376a;
    }

    public static final l9.l b() {
        return f12378c;
    }

    public static final boolean d(j2.c cVar) {
        k1.n.c cVarO = l.p(cVar).s0().o();
        m9.t.c(cVarO, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((__NativeAlias_j2_bf2635) cVarO).e2();
    }
}
