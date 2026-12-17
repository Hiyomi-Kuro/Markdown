package w1;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f21924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21925b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f21929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f21930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f21931h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f21932i;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            super(false, false, 3, null);
            this.f21926c = f10;
            this.f21927d = f11;
            this.f21928e = f12;
            this.f21929f = z10;
            this.f21930g = z11;
            this.f21931h = f13;
            this.f21932i = f14;
        }

        public final float c() {
            return this.f21931h;
        }

        public final float d() {
            return this.f21932i;
        }

        public final float e() {
            return this.f21926c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f21926c, aVar.f21926c) == 0 && Float.compare(this.f21927d, aVar.f21927d) == 0 && Float.compare(this.f21928e, aVar.f21928e) == 0 && this.f21929f == aVar.f21929f && this.f21930g == aVar.f21930g && Float.compare(this.f21931h, aVar.f21931h) == 0 && Float.compare(this.f21932i, aVar.f21932i) == 0;
        }

        public final float f() {
            return this.f21928e;
        }

        public final float g() {
            return this.f21927d;
        }

        public final boolean h() {
            return this.f21929f;
        }

        public int hashCode() {
            return (((((((((((Float.floatToIntBits(this.f21926c) * 31) + Float.floatToIntBits(this.f21927d)) * 31) + Float.floatToIntBits(this.f21928e)) * 31) + __NativeAlias_w_51e698.a(this.f21929f)) * 31) + __NativeAlias_w_51e698.a(this.f21930g)) * 31) + Float.floatToIntBits(this.f21931h)) * 31) + Float.floatToIntBits(this.f21932i);
        }

        public final boolean i() {
            return this.f21930g;
        }

        public String toString() {
            return "ArcTo(horizontalEllipseRadius=" + this.f21926c + ", verticalEllipseRadius=" + this.f21927d + ", theta=" + this.f21928e + ", isMoreThanHalf=" + this.f21929f + ", isPositiveArc=" + this.f21930g + ", arcStartX=" + this.f21931h + ", arcStartY=" + this.f21932i + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f21933c = new b();

        /* JADX WARN: Illegal instructions before constructor call */
        private b() {
            super(false, false, 3, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f21937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f21938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f21939h;

        public c(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.f21934c = f10;
            this.f21935d = f11;
            this.f21936e = f12;
            this.f21937f = f13;
            this.f21938g = f14;
            this.f21939h = f15;
        }

        public final float c() {
            return this.f21934c;
        }

        public final float d() {
            return this.f21936e;
        }

        public final float e() {
            return this.f21938g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f21934c, cVar.f21934c) == 0 && Float.compare(this.f21935d, cVar.f21935d) == 0 && Float.compare(this.f21936e, cVar.f21936e) == 0 && Float.compare(this.f21937f, cVar.f21937f) == 0 && Float.compare(this.f21938g, cVar.f21938g) == 0 && Float.compare(this.f21939h, cVar.f21939h) == 0;
        }

        public final float f() {
            return this.f21935d;
        }

        public final float g() {
            return this.f21937f;
        }

        public final float h() {
            return this.f21939h;
        }

        public int hashCode() {
            return (((((((((Float.floatToIntBits(this.f21934c) * 31) + Float.floatToIntBits(this.f21935d)) * 31) + Float.floatToIntBits(this.f21936e)) * 31) + Float.floatToIntBits(this.f21937f)) * 31) + Float.floatToIntBits(this.f21938g)) * 31) + Float.floatToIntBits(this.f21939h);
        }

        public String toString() {
            return "CurveTo(x1=" + this.f21934c + ", y1=" + this.f21935d + ", x2=" + this.f21936e + ", y2=" + this.f21937f + ", x3=" + this.f21938g + ", y3=" + this.f21939h + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21940c;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(float f10) {
            super(false, false, 3, null);
            this.f21940c = f10;
        }

        public final float c() {
            return this.f21940c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Float.compare(this.f21940c, ((d) obj).f21940c) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f21940c);
        }

        public String toString() {
            return "HorizontalTo(x=" + this.f21940c + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21942d;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(float f10, float f11) {
            super(false, false, 3, null);
            this.f21941c = f10;
            this.f21942d = f11;
        }

        public final float c() {
            return this.f21941c;
        }

        public final float d() {
            return this.f21942d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Float.compare(this.f21941c, eVar.f21941c) == 0 && Float.compare(this.f21942d, eVar.f21942d) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f21941c) * 31) + Float.floatToIntBits(this.f21942d);
        }

        public String toString() {
            return "LineTo(x=" + this.f21941c + ", y=" + this.f21942d + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21944d;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(float f10, float f11) {
            super(false, false, 3, null);
            this.f21943c = f10;
            this.f21944d = f11;
        }

        public final float c() {
            return this.f21943c;
        }

        public final float d() {
            return this.f21944d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Float.compare(this.f21943c, fVar.f21943c) == 0 && Float.compare(this.f21944d, fVar.f21944d) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f21943c) * 31) + Float.floatToIntBits(this.f21944d);
        }

        public String toString() {
            return "MoveTo(x=" + this.f21943c + ", y=" + this.f21944d + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class g extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f21948f;

        public g(float f10, float f11, float f12, float f13) {
            super(false, true, 1, null);
            this.f21945c = f10;
            this.f21946d = f11;
            this.f21947e = f12;
            this.f21948f = f13;
        }

        public final float c() {
            return this.f21945c;
        }

        public final float d() {
            return this.f21947e;
        }

        public final float e() {
            return this.f21946d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Float.compare(this.f21945c, gVar.f21945c) == 0 && Float.compare(this.f21946d, gVar.f21946d) == 0 && Float.compare(this.f21947e, gVar.f21947e) == 0 && Float.compare(this.f21948f, gVar.f21948f) == 0;
        }

        public final float f() {
            return this.f21948f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f21945c) * 31) + Float.floatToIntBits(this.f21946d)) * 31) + Float.floatToIntBits(this.f21947e)) * 31) + Float.floatToIntBits(this.f21948f);
        }

        public String toString() {
            return "QuadTo(x1=" + this.f21945c + ", y1=" + this.f21946d + ", x2=" + this.f21947e + ", y2=" + this.f21948f + ')';
        }
    }

    /* JADX INFO: renamed from: w1.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0376h extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f21952f;

        public C0376h(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.f21949c = f10;
            this.f21950d = f11;
            this.f21951e = f12;
            this.f21952f = f13;
        }

        public final float c() {
            return this.f21949c;
        }

        public final float d() {
            return this.f21951e;
        }

        public final float e() {
            return this.f21950d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0376h)) {
                return false;
            }
            C0376h c0376h = (C0376h) obj;
            return Float.compare(this.f21949c, c0376h.f21949c) == 0 && Float.compare(this.f21950d, c0376h.f21950d) == 0 && Float.compare(this.f21951e, c0376h.f21951e) == 0 && Float.compare(this.f21952f, c0376h.f21952f) == 0;
        }

        public final float f() {
            return this.f21952f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f21949c) * 31) + Float.floatToIntBits(this.f21950d)) * 31) + Float.floatToIntBits(this.f21951e)) * 31) + Float.floatToIntBits(this.f21952f);
        }

        public String toString() {
            return "ReflectiveCurveTo(x1=" + this.f21949c + ", y1=" + this.f21950d + ", x2=" + this.f21951e + ", y2=" + this.f21952f + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class i extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21954d;

        public i(float f10, float f11) {
            super(false, true, 1, null);
            this.f21953c = f10;
            this.f21954d = f11;
        }

        public final float c() {
            return this.f21953c;
        }

        public final float d() {
            return this.f21954d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Float.compare(this.f21953c, iVar.f21953c) == 0 && Float.compare(this.f21954d, iVar.f21954d) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f21953c) * 31) + Float.floatToIntBits(this.f21954d);
        }

        public String toString() {
            return "ReflectiveQuadTo(x=" + this.f21953c + ", y=" + this.f21954d + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class j extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f21958f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f21959g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f21960h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f21961i;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            super(false, false, 3, null);
            this.f21955c = f10;
            this.f21956d = f11;
            this.f21957e = f12;
            this.f21958f = z10;
            this.f21959g = z11;
            this.f21960h = f13;
            this.f21961i = f14;
        }

        public final float c() {
            return this.f21960h;
        }

        public final float d() {
            return this.f21961i;
        }

        public final float e() {
            return this.f21955c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Float.compare(this.f21955c, jVar.f21955c) == 0 && Float.compare(this.f21956d, jVar.f21956d) == 0 && Float.compare(this.f21957e, jVar.f21957e) == 0 && this.f21958f == jVar.f21958f && this.f21959g == jVar.f21959g && Float.compare(this.f21960h, jVar.f21960h) == 0 && Float.compare(this.f21961i, jVar.f21961i) == 0;
        }

        public final float f() {
            return this.f21957e;
        }

        public final float g() {
            return this.f21956d;
        }

        public final boolean h() {
            return this.f21958f;
        }

        public int hashCode() {
            return (((((((((((Float.floatToIntBits(this.f21955c) * 31) + Float.floatToIntBits(this.f21956d)) * 31) + Float.floatToIntBits(this.f21957e)) * 31) + __NativeAlias_w_51e698.a(this.f21958f)) * 31) + __NativeAlias_w_51e698.a(this.f21959g)) * 31) + Float.floatToIntBits(this.f21960h)) * 31) + Float.floatToIntBits(this.f21961i);
        }

        public final boolean i() {
            return this.f21959g;
        }

        public String toString() {
            return "RelativeArcTo(horizontalEllipseRadius=" + this.f21955c + ", verticalEllipseRadius=" + this.f21956d + ", theta=" + this.f21957e + ", isMoreThanHalf=" + this.f21958f + ", isPositiveArc=" + this.f21959g + ", arcStartDx=" + this.f21960h + ", arcStartDy=" + this.f21961i + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class k extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21964e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f21965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f21966g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f21967h;

        public k(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.f21962c = f10;
            this.f21963d = f11;
            this.f21964e = f12;
            this.f21965f = f13;
            this.f21966g = f14;
            this.f21967h = f15;
        }

        public final float c() {
            return this.f21962c;
        }

        public final float d() {
            return this.f21964e;
        }

        public final float e() {
            return this.f21966g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Float.compare(this.f21962c, kVar.f21962c) == 0 && Float.compare(this.f21963d, kVar.f21963d) == 0 && Float.compare(this.f21964e, kVar.f21964e) == 0 && Float.compare(this.f21965f, kVar.f21965f) == 0 && Float.compare(this.f21966g, kVar.f21966g) == 0 && Float.compare(this.f21967h, kVar.f21967h) == 0;
        }

        public final float f() {
            return this.f21963d;
        }

        public final float g() {
            return this.f21965f;
        }

        public final float h() {
            return this.f21967h;
        }

        public int hashCode() {
            return (((((((((Float.floatToIntBits(this.f21962c) * 31) + Float.floatToIntBits(this.f21963d)) * 31) + Float.floatToIntBits(this.f21964e)) * 31) + Float.floatToIntBits(this.f21965f)) * 31) + Float.floatToIntBits(this.f21966g)) * 31) + Float.floatToIntBits(this.f21967h);
        }

        public String toString() {
            return "RelativeCurveTo(dx1=" + this.f21962c + ", dy1=" + this.f21963d + ", dx2=" + this.f21964e + ", dy2=" + this.f21965f + ", dx3=" + this.f21966g + ", dy3=" + this.f21967h + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class l extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21968c;

        /* JADX WARN: Illegal instructions before constructor call */
        public l(float f10) {
            super(false, false, 3, null);
            this.f21968c = f10;
        }

        public final float c() {
            return this.f21968c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Float.compare(this.f21968c, ((l) obj).f21968c) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f21968c);
        }

        public String toString() {
            return "RelativeHorizontalTo(dx=" + this.f21968c + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class m extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21970d;

        /* JADX WARN: Illegal instructions before constructor call */
        public m(float f10, float f11) {
            super(false, false, 3, null);
            this.f21969c = f10;
            this.f21970d = f11;
        }

        public final float c() {
            return this.f21969c;
        }

        public final float d() {
            return this.f21970d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Float.compare(this.f21969c, mVar.f21969c) == 0 && Float.compare(this.f21970d, mVar.f21970d) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f21969c) * 31) + Float.floatToIntBits(this.f21970d);
        }

        public String toString() {
            return "RelativeLineTo(dx=" + this.f21969c + ", dy=" + this.f21970d + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class n extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21972d;

        /* JADX WARN: Illegal instructions before constructor call */
        public n(float f10, float f11) {
            super(false, false, 3, null);
            this.f21971c = f10;
            this.f21972d = f11;
        }

        public final float c() {
            return this.f21971c;
        }

        public final float d() {
            return this.f21972d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Float.compare(this.f21971c, nVar.f21971c) == 0 && Float.compare(this.f21972d, nVar.f21972d) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f21971c) * 31) + Float.floatToIntBits(this.f21972d);
        }

        public String toString() {
            return "RelativeMoveTo(dx=" + this.f21971c + ", dy=" + this.f21972d + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class o extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f21976f;

        public o(float f10, float f11, float f12, float f13) {
            super(false, true, 1, null);
            this.f21973c = f10;
            this.f21974d = f11;
            this.f21975e = f12;
            this.f21976f = f13;
        }

        public final float c() {
            return this.f21973c;
        }

        public final float d() {
            return this.f21975e;
        }

        public final float e() {
            return this.f21974d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Float.compare(this.f21973c, oVar.f21973c) == 0 && Float.compare(this.f21974d, oVar.f21974d) == 0 && Float.compare(this.f21975e, oVar.f21975e) == 0 && Float.compare(this.f21976f, oVar.f21976f) == 0;
        }

        public final float f() {
            return this.f21976f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f21973c) * 31) + Float.floatToIntBits(this.f21974d)) * 31) + Float.floatToIntBits(this.f21975e)) * 31) + Float.floatToIntBits(this.f21976f);
        }

        public String toString() {
            return "RelativeQuadTo(dx1=" + this.f21973c + ", dy1=" + this.f21974d + ", dx2=" + this.f21975e + ", dy2=" + this.f21976f + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class p extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21978d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f21979e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f21980f;

        public p(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.f21977c = f10;
            this.f21978d = f11;
            this.f21979e = f12;
            this.f21980f = f13;
        }

        public final float c() {
            return this.f21977c;
        }

        public final float d() {
            return this.f21979e;
        }

        public final float e() {
            return this.f21978d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Float.compare(this.f21977c, pVar.f21977c) == 0 && Float.compare(this.f21978d, pVar.f21978d) == 0 && Float.compare(this.f21979e, pVar.f21979e) == 0 && Float.compare(this.f21980f, pVar.f21980f) == 0;
        }

        public final float f() {
            return this.f21980f;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.f21977c) * 31) + Float.floatToIntBits(this.f21978d)) * 31) + Float.floatToIntBits(this.f21979e)) * 31) + Float.floatToIntBits(this.f21980f);
        }

        public String toString() {
            return "RelativeReflectiveCurveTo(dx1=" + this.f21977c + ", dy1=" + this.f21978d + ", dx2=" + this.f21979e + ", dy2=" + this.f21980f + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class q extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f21982d;

        public q(float f10, float f11) {
            super(false, true, 1, null);
            this.f21981c = f10;
            this.f21982d = f11;
        }

        public final float c() {
            return this.f21981c;
        }

        public final float d() {
            return this.f21982d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Float.compare(this.f21981c, qVar.f21981c) == 0 && Float.compare(this.f21982d, qVar.f21982d) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f21981c) * 31) + Float.floatToIntBits(this.f21982d);
        }

        public String toString() {
            return "RelativeReflectiveQuadTo(dx=" + this.f21981c + ", dy=" + this.f21982d + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class r extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21983c;

        /* JADX WARN: Illegal instructions before constructor call */
        public r(float f10) {
            super(false, false, 3, null);
            this.f21983c = f10;
        }

        public final float c() {
            return this.f21983c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && Float.compare(this.f21983c, ((r) obj).f21983c) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f21983c);
        }

        public String toString() {
            return "RelativeVerticalTo(dy=" + this.f21983c + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class s extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f21984c;

        /* JADX WARN: Illegal instructions before constructor call */
        public s(float f10) {
            super(false, false, 3, null);
            this.f21984c = f10;
        }

        public final float c() {
            return this.f21984c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && Float.compare(this.f21984c, ((s) obj).f21984c) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f21984c);
        }

        public String toString() {
            return "VerticalTo(y=" + this.f21984c + ')';
        }
    }

    public /* synthetic */ h(boolean z10, boolean z11, m9.k kVar) {
        this(z10, z11);
    }

    public final boolean a() {
        return this.f21924a;
    }

    public final boolean b() {
        return this.f21925b;
    }

    private h(boolean z10, boolean z11) {
        this.f21924a = z10;
        this.f21925b = z11;
    }

    public /* synthetic */ h(boolean z10, boolean z11, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, null);
    }
}
