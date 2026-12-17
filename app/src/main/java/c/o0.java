package c;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6920e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.l f6924d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: c.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0112a extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0112a f6925q = new C0112a();

            C0112a() {
                super(1);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean m(Resources resources) {
                m9.t.e(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }

            @Override
            public Object m(Object codexArg1) {
                return m((Resources) codexArg1);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public static /* synthetic */ o0 b(a aVar, int i10, int i11, l9.l lVar, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                lVar = C0112a.f6925q;
            }
            return aVar.a(i10, i11, lVar);
        }

        public final o0 a(int i10, int i11, l9.l lVar) {
            m9.t.e(lVar, "detectDarkMode");
            return new o0(i10, i11, 0, lVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ o0(int i10, int i11, int i12, l9.l lVar, m9.k kVar) {
        this(i10, i11, i12, lVar);
    }

    public final int a() {
        return this.f6922b;
    }

    public final l9.l b() {
        return this.f6924d;
    }

    public final int c() {
        return this.f6923c;
    }

    public final int d(boolean z10) {
        return z10 ? this.f6922b : this.f6921a;
    }

    public final int e(boolean z10) {
        if (this.f6923c == 0) {
            return 0;
        }
        return z10 ? this.f6922b : this.f6921a;
    }

    private o0(int i10, int i11, int i12, l9.l lVar) {
        this.f6921a = i10;
        this.f6922b = i11;
        this.f6923c = i12;
        this.f6924d = lVar;
    }
}
