package w1;

import java.util.Spliterator;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import m9.t;
import r1.d1;
import r1.o1;
import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f21867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f21868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f21869m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f21871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f21872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f21873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f21874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f21875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f21876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f21878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f21879j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f21881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f21885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f21886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f21887h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ArrayList f21888i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private C0375a f21889j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f21890k;

        public /* synthetic */ a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, m9.k kVar) {
            this(str, f10, f11, f12, f13, j10, i10, z10);
        }

        public static /* synthetic */ a b(a aVar, String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i10 & 4) != 0) {
                f11 = 0.0f;
            }
            if ((i10 & 8) != 0) {
                f12 = 0.0f;
            }
            if ((i10 & 16) != 0) {
                f13 = 1.0f;
            }
            if ((i10 & 32) != 0) {
                f14 = 1.0f;
            }
            if ((i10 & 64) != 0) {
                f15 = 0.0f;
            }
            if ((i10 & Uuid.SIZE_BITS) != 0) {
                f16 = 0.0f;
            }
            if ((i10 & Spliterator.NONNULL) != 0) {
                list = o.d();
            }
            float f17 = f16;
            List list2 = list;
            float f18 = f14;
            float f19 = f15;
            float f20 = f13;
            float f21 = f11;
            return aVar.a(str, f10, f21, f12, f20, f18, f19, f17, list2);
        }

        private final n e(C0375a c0375a) {
            return new n(c0375a.c(), c0375a.f(), c0375a.d(), c0375a.e(), c0375a.g(), c0375a.h(), c0375a.i(), c0375a.j(), c0375a.b(), c0375a.a());
        }

        private final void h() {
            if (this.f21890k) {
                g2.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
        }

        private final C0375a i() {
            return (C0375a) e.d(this.f21888i);
        }

        public final a a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list) {
            h();
            e.f(this.f21888i, new C0375a(str, f10, f11, f12, f13, f14, f15, f16, list, null, ConstantsKt.MINIMUM_BLOCK_SIZE, null));
            return this;
        }

        public final a c(List list, int i10, String str, d1 d1Var, float f10, d1 d1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
            h();
            i().a().add(new s(str, list, i10, d1Var, f10, d1Var2, f11, f12, i11, i12, f13, f14, f15, f16, null));
            return this;
        }

        public final d f() {
            h();
            while (this.f21888i.size() > 1) {
                g();
            }
            d dVar = new d(this.f21880a, this.f21881b, this.f21882c, this.f21883d, this.f21884e, e(this.f21889j), this.f21885f, this.f21886g, this.f21887h, 0, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
            this.f21890k = true;
            return dVar;
        }

        public final a g() {
            h();
            i().a().add(e((C0375a) e.e(this.f21888i)));
            return this;
        }

        private a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10) {
            this.f21880a = str;
            this.f21881b = f10;
            this.f21882c = f11;
            this.f21883d = f12;
            this.f21884e = f13;
            this.f21885f = j10;
            this.f21886g = i10;
            this.f21887h = z10;
            ArrayList arrayList = new ArrayList();
            this.f21888i = arrayList;
            C0375a c0375a = new C0375a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            this.f21889j = c0375a;
            e.f(arrayList, c0375a);
        }

        /* JADX INFO: renamed from: w1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0375a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f21891a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private float f21892b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private float f21893c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f21894d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f21895e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private float f21896f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private float f21897g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private float f21898h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private List f21899i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private List f21900j;

            public C0375a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2) {
                this.f21891a = str;
                this.f21892b = f10;
                this.f21893c = f11;
                this.f21894d = f12;
                this.f21895e = f13;
                this.f21896f = f14;
                this.f21897g = f15;
                this.f21898h = f16;
                this.f21899i = list;
                this.f21900j = list2;
            }

            public final List a() {
                return this.f21900j;
            }

            public final List b() {
                return this.f21899i;
            }

            public final String c() {
                return this.f21891a;
            }

            public final float d() {
                return this.f21893c;
            }

            public final float e() {
                return this.f21894d;
            }

            public final float f() {
                return this.f21892b;
            }

            public final float g() {
                return this.f21895e;
            }

            public final float h() {
                return this.f21896f;
            }

            public final float i() {
                return this.f21897g;
            }

            public final float j() {
                return this.f21898h;
            }

            public /* synthetic */ C0375a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2, int i10, m9.k kVar) {
                this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0f : f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & Uuid.SIZE_BITS) != 0 ? 0.0f : f16, (i10 & Spliterator.NONNULL) != 0 ? o.d() : list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new ArrayList() : list2);
            }
        }

        public /* synthetic */ a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, int i11, m9.k kVar) {
            this((i11 & 1) != 0 ? "" : str, f10, f11, f12, f13, (i11 & 32) != 0 ? o1.f17182b.e() : j10, (i11 & 64) != 0 ? androidx.compose.ui.graphics.c.f2426a.z() : i10, (i11 & Uuid.SIZE_BITS) != 0 ? false : z10, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final int a() {
            int i10;
            synchronized (d.f21869m) {
                i10 = d.f21868l;
                d.f21868l = i10 + 1;
            }
            return i10;
        }

        private b() {
        }
    }

    static {
        b bVar = new b(null);
        f21867k = bVar;
        f21869m = bVar;
    }

    public /* synthetic */ d(String str, float f10, float f11, float f12, float f13, n nVar, long j10, int i10, boolean z10, int i11, m9.k kVar) {
        this(str, f10, f11, f12, f13, nVar, j10, i10, z10, i11);
    }

    public final boolean d() {
        return this.f21878i;
    }

    public final float e() {
        return this.f21872c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return t.a(this.f21870a, dVar.f21870a) && f3.i.o(this.f21871b, dVar.f21871b) && f3.i.o(this.f21872c, dVar.f21872c) && this.f21873d == dVar.f21873d && this.f21874e == dVar.f21874e && t.a(this.f21875f, dVar.f21875f) && o1.m(this.f21876g, dVar.f21876g) && androidx.compose.ui.graphics.c.E(this.f21877h, dVar.f21877h) && this.f21878i == dVar.f21878i;
    }

    public final float f() {
        return this.f21871b;
    }

    public final int g() {
        return this.f21879j;
    }

    public final String h() {
        return this.f21870a;
    }

    public int hashCode() {
        return (((((((((((((((this.f21870a.hashCode() * 31) + f3.i.p(this.f21871b)) * 31) + f3.i.p(this.f21872c)) * 31) + Float.floatToIntBits(this.f21873d)) * 31) + Float.floatToIntBits(this.f21874e)) * 31) + this.f21875f.hashCode()) * 31) + o1.s(this.f21876g)) * 31) + androidx.compose.ui.graphics.c.F(this.f21877h)) * 31) + __NativeAlias_w_51e698.a(this.f21878i);
    }

    public final n i() {
        return this.f21875f;
    }

    public final int j() {
        return this.f21877h;
    }

    public final long k() {
        return this.f21876g;
    }

    public final float l() {
        return this.f21874e;
    }

    public final float m() {
        return this.f21873d;
    }

    private d(String str, float f10, float f11, float f12, float f13, n nVar, long j10, int i10, boolean z10, int i11) {
        this.f21870a = str;
        this.f21871b = f10;
        this.f21872c = f11;
        this.f21873d = f12;
        this.f21874e = f13;
        this.f21875f = nVar;
        this.f21876g = j10;
        this.f21877h = i10;
        this.f21878i = z10;
        this.f21879j = i11;
    }

    public /* synthetic */ d(String str, float f10, float f11, float f12, float f13, n nVar, long j10, int i10, boolean z10, int i11, int i12, m9.k kVar) {
        this(str, f10, f11, f12, f13, nVar, j10, i10, z10, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? f21867k.a() : i11, null);
    }
}
