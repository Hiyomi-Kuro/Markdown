package w2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends ReplacementSpan {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f22058p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22059q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f22060r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f22061s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f22062t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f22063u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint.FontMetricsInt f22064v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22065w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f22066x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22067y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f22057z = new a(null);
    public static final int A = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* Removed from PROJECT DEX: the pinned Smali owner has no instance constructor. */
    private j() {
        this.f22058p = 0.0f;
        this.f22059q = 0;
        this.f22060r = 0.0f;
        this.f22061s = 0;
        this.f22062t = 0.0f;
        this.f22063u = 0;
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f22064v;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        t.r("fontMetrics");
        return null;
    }

    public final int b() {
        if (!this.f22067y) {
            z2.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f22066x;
    }

    public final int c() {
        return this.f22063u;
    }

    public final int d() {
        if (!this.f22067y) {
            z2.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f22065w;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        float f10;
        int iA;
        this.f22067y = true;
        float textSize = paint.getTextSize();
        this.f22064v = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            z2.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i12 = this.f22059q;
        if (i12 == 0) {
            f10 = this.f22058p * this.f22062t;
        } else {
            if (i12 != 1) {
                z2.a.b("Unsupported unit.");
                throw new y8.k();
            }
            f10 = this.f22058p * textSize;
        }
        this.f22065w = k.a(f10);
        int i13 = this.f22061s;
        if (i13 == 0) {
            iA = k.a(this.f22060r * this.f22062t);
        } else {
            if (i13 != 1) {
                z2.a.b("Unsupported unit.");
                throw new y8.k();
            }
            iA = k.a(this.f22060r * textSize);
        }
        this.f22066x = iA;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.f22063u) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                    }
                    break;
                case 1:
                case 4:
                    if (fontMetricsInt.ascent + b() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = fontMetricsInt.ascent + b();
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = iB + b();
                    }
                    break;
                default:
                    z2.a.a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return d();
    }
}
