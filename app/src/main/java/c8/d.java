package c8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f7089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f7090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f7091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f7097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f7098j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f7099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f7100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f7101m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f7102n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f7103o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7104p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Typeface f7105q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends t3.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f7106a;

        a(f fVar) {
            this.f7106a = fVar;
        }

        @Override // t3.h.e
        public void f(int i10) {
            d.this.f7104p = true;
            this.f7106a.a(i10);
        }

        @Override // t3.h.e
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f7105q = Typeface.create(typeface, dVar.f7093e);
            d.this.f7104p = true;
            this.f7106a.b(d.this.f7105q, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f7109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f7110c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f7108a = context;
            this.f7109b = textPaint;
            this.f7110c = fVar;
        }

        @Override // c8.f
        public void a(int i10) {
            this.f7110c.a(i10);
        }

        @Override // c8.f
        public void b(Typeface typeface, boolean z10) {
            d.this.p(this.f7108a, this.f7109b, typeface);
            this.f7110c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, j.S4);
        l(typedArrayObtainStyledAttributes.getDimension(j.T4, 0.0f));
        k(c.a(context, typedArrayObtainStyledAttributes, j.W4));
        this.f7089a = c.a(context, typedArrayObtainStyledAttributes, j.X4);
        this.f7090b = c.a(context, typedArrayObtainStyledAttributes, j.Y4);
        this.f7093e = typedArrayObtainStyledAttributes.getInt(j.V4, 0);
        this.f7094f = typedArrayObtainStyledAttributes.getInt(j.U4, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, j.f16351e5, j.f16343d5);
        this.f7103o = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f7092d = typedArrayObtainStyledAttributes.getString(iE);
        this.f7095g = typedArrayObtainStyledAttributes.getBoolean(j.f16359f5, false);
        this.f7091c = c.a(context, typedArrayObtainStyledAttributes, j.Z4);
        this.f7096h = typedArrayObtainStyledAttributes.getFloat(j.f16319a5, 0.0f);
        this.f7097i = typedArrayObtainStyledAttributes.getFloat(j.f16327b5, 0.0f);
        this.f7098j = typedArrayObtainStyledAttributes.getFloat(j.f16335c5, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, j.f16421n3);
        this.f7099k = typedArrayObtainStyledAttributes2.hasValue(j.f16429o3);
        this.f7100l = typedArrayObtainStyledAttributes2.getFloat(j.f16429o3, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f7105q == null && (str = this.f7092d) != null) {
            this.f7105q = Typeface.create(str, this.f7093e);
        }
        if (this.f7105q == null) {
            int i10 = this.f7094f;
            if (i10 == 1) {
                this.f7105q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f7105q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f7105q = Typeface.DEFAULT;
            } else {
                this.f7105q = Typeface.MONOSPACE;
            }
            this.f7105q = Typeface.create(this.f7105q, this.f7093e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i10 = this.f7103o;
        return (i10 != 0 ? t3.h.c(context, i10) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f7105q;
    }

    public Typeface f(Context context) {
        if (this.f7104p) {
            return this.f7105q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceG = t3.h.g(context, this.f7103o);
                this.f7105q = typefaceG;
                if (typefaceG != null) {
                    this.f7105q = Typeface.create(typefaceG, this.f7093e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f7092d, e10);
            }
        }
        d();
        this.f7104p = true;
        return this.f7105q;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f7103o;
        if (i10 == 0) {
            this.f7104p = true;
        }
        if (this.f7104p) {
            fVar.b(this.f7105q, true);
            return;
        }
        try {
            t3.h.i(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f7104p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f7092d, e10);
            this.f7104p = true;
            fVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f7101m;
    }

    public float j() {
        return this.f7102n;
    }

    public void k(ColorStateList colorStateList) {
        this.f7101m = colorStateList;
    }

    public void l(float f10) {
        this.f7102n = f10;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f7101m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f7098j;
        float f11 = this.f7096h;
        float f12 = this.f7097i;
        ColorStateList colorStateList2 = this.f7091c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = h.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f7093e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f7102n);
        if (this.f7099k) {
            textPaint.setLetterSpacing(this.f7100l);
        }
    }
}
