package yb;

import java.util.ArrayDeque;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final cc.s f23996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f23997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final r f23998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayDeque f24001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set f24002k;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {

        /* JADX INFO: renamed from: yb.t1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0406a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f24003a;

            @Override // yb.t1.a
            public void a(l9.a aVar) {
                m9.t.e(aVar, "block");
                if (this.f24003a) {
                    return;
                }
                this.f24003a = ((Boolean) aVar.b()).booleanValue();
            }

            public final boolean b() {
                return this.f24003a;
            }
        }

        void a(l9.a aVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;


        private static b[] a() {
            return values();
        }

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ f9.a f24008t = f9.b.a(a());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static abstract class a extends c {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f24009a = new b();

            private b() {
                super(null);
            }

            @Override // yb.t1.c
            public cc.j a(t1 t1Var, cc.i iVar) {
                m9.t.e(t1Var, "state");
                m9.t.e(iVar, "type");
                return t1Var.j().l0(iVar);
            }
        }

        /* JADX INFO: renamed from: yb.t1$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0407c extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0407c f24010a = new C0407c();

            private C0407c() {
                super(null);
            }

            @Override // yb.t1.c
            public /* bridge */ /* synthetic */ cc.j a(t1 t1Var, cc.i iVar) {
                return (cc.j) (Object) b(t1Var, iVar);
            }

            public Void b(t1 t1Var, cc.i iVar) {
                m9.t.e(t1Var, "state");
                m9.t.e(iVar, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class d extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f24011a = new d();

            private d() {
                super(null);
            }

            @Override // yb.t1.c
            public cc.j a(t1 t1Var, cc.i iVar) {
                m9.t.e(t1Var, "state");
                m9.t.e(iVar, "type");
                return t1Var.j().T(iVar);
            }
        }

        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        public abstract cc.j a(t1 t1Var, cc.i iVar);

        private c() {
        }
    }

    public t1(boolean z10, boolean z11, boolean z12, boolean z13, cc.s sVar, q qVar, r rVar) {
        m9.t.e(sVar, "typeSystemContext");
        m9.t.e(qVar, "kotlinTypePreparator");
        m9.t.e(rVar, "kotlinTypeRefiner");
        this.f23992a = z10;
        this.f23993b = z11;
        this.f23994c = z12;
        this.f23995d = z13;
        this.f23996e = sVar;
        this.f23997f = qVar;
        this.f23998g = rVar;
    }

    public static /* synthetic */ Boolean d(t1 t1Var, cc.i iVar, cc.i iVar2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return t1Var.c(iVar, iVar2, z10);
    }

    public Boolean c(cc.i iVar, cc.i iVar2, boolean z10) {
        m9.t.e(iVar, "subType");
        m9.t.e(iVar2, "superType");
        return null;
    }

    public final void e() {
        ArrayDeque arrayDeque = this.f24001j;
        m9.t.b(arrayDeque);
        arrayDeque.clear();
        Set set = this.f24002k;
        m9.t.b(set);
        set.clear();
        this.f24000i = false;
    }

    public boolean f(cc.i iVar, cc.i iVar2) {
        m9.t.e(iVar, "subType");
        m9.t.e(iVar2, "superType");
        return true;
    }

    public b g(cc.j jVar, cc.d dVar) {
        m9.t.e(jVar, "subType");
        m9.t.e(dVar, "superType");
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque h() {
        return this.f24001j;
    }

    public final Set i() {
        return this.f24002k;
    }

    public final cc.s j() {
        return this.f23996e;
    }

    public final void k() {
        this.f24000i = true;
        if (this.f24001j == null) {
            this.f24001j = new ArrayDeque(4);
        }
        if (this.f24002k == null) {
            this.f24002k = ic.k.f12172r.a();
        }
    }

    public final boolean l(cc.i iVar) {
        m9.t.e(iVar, "type");
        return this.f23995d && this.f23996e.R(iVar);
    }

    public final boolean m() {
        return this.f23994c;
    }

    public final boolean n() {
        return this.f23992a;
    }

    public final boolean o() {
        return this.f23993b;
    }

    public final cc.i p(cc.i iVar) {
        m9.t.e(iVar, "type");
        return this.f23997f.a(iVar);
    }

    public final cc.i q(cc.i iVar) {
        m9.t.e(iVar, "type");
        return this.f23998g.a(iVar);
    }

    public boolean r(l9.l lVar) {
        m9.t.e(lVar, "block");
        a.C0406a c0406a = new a.C0406a();
        lVar.m(c0406a);
        return c0406a.b();
    }

    public static final int a(t1 t1Var) {
        return t1Var.f23999h;
    }

    public static final void b(t1 t1Var, int i10) {
        t1Var.f23999h = i10;
    }

}
