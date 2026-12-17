package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import kotlin.KotlinVersion;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import t3.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class j extends androidx.vectordrawable.graphics.drawable.i {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final PorterDuff.Mode f5690z = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h f5691q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private PorterDuffColorFilter f5692r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorFilter f5693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5694t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f5695u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable.ConstantState f5696v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float[] f5697w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Matrix f5698x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Rect f5699y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5726b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f5725a = u3.h.d(string2);
            }
            this.f5727c = k.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.j(xmlPullParser, "pathData")) {
                TypedArray typedArrayK = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5661d);
                f(typedArrayK, xmlPullParser);
                typedArrayK.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f5747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f5748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f5749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5750e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f5751f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f5752g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f5753h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f5754i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f5755j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f5756k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Paint f5757l;

        public h(h hVar) {
            this.f5748c = null;
            this.f5749d = j.f5690z;
            if (hVar != null) {
                this.f5746a = hVar.f5746a;
                g gVar = new g(hVar.f5747b);
                this.f5747b = gVar;
                if (hVar.f5747b.f5734e != null) {
                    gVar.f5734e = new Paint(hVar.f5747b.f5734e);
                }
                if (hVar.f5747b.f5733d != null) {
                    this.f5747b.f5733d = new Paint(hVar.f5747b.f5733d);
                }
                this.f5748c = hVar.f5748c;
                this.f5749d = hVar.f5749d;
                this.f5750e = hVar.f5750e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f5751f.getWidth() && i11 == this.f5751f.getHeight();
        }

        public boolean b() {
            return !this.f5756k && this.f5752g == this.f5748c && this.f5753h == this.f5749d && this.f5755j == this.f5750e && this.f5754i == this.f5747b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f5751f == null || !a(i10, i11)) {
                this.f5751f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f5756k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f5751f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f5757l == null) {
                Paint paint = new Paint();
                this.f5757l = paint;
                paint.setFilterBitmap(true);
            }
            this.f5757l.setAlpha(this.f5747b.getRootAlpha());
            this.f5757l.setColorFilter(colorFilter);
            return this.f5757l;
        }

        public boolean f() {
            return this.f5747b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f5747b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5746a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f5747b.g(iArr);
            this.f5756k |= zG;
            return zG;
        }

        public void i() {
            this.f5752g = this.f5748c;
            this.f5753h = this.f5749d;
            this.f5754i = this.f5747b.getRootAlpha();
            this.f5755j = this.f5750e;
            this.f5756k = false;
        }

        public void j(int i10, int i11) {
            this.f5751f.eraseColor(0);
            this.f5747b.b(new Canvas(this.f5751f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new j(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new j(this);
        }

        public h() {
            this.f5748c = null;
            this.f5749d = j.f5690z;
            this.f5747b = new g();
        }
    }

    j() {
        this.f5695u = true;
        this.f5697w = new float[9];
        this.f5698x = new Matrix();
        this.f5699y = new Rect();
        this.f5691q = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static j b(Resources resources, int i10, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            j jVar = new j();
            jVar.f5689p = t3.h.e(resources, i10, theme);
            jVar.f5696v = new i(jVar.f5689p.getConstantState());
            return jVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i10);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return c(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e10) {
            Log.e("VectorDrawableCompat", "parser error", e10);
            return null;
        } catch (XmlPullParserException e11) {
            Log.e("VectorDrawableCompat", "parser error", e11);
            return null;
        }
    }

    public static j c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        j jVar = new j();
        jVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return jVar;
    }

    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f5691q;
        g gVar = hVar.f5747b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f5737h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5713b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f5745p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f5746a = cVar.f5728d | hVar.f5746a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5713b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f5745p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f5746a = bVar.f5728d | hVar.f5746a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5713b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f5745p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f5746a = dVar2.f5722k | hVar.f5746a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return isAutoMirrored() && v3.a.f(this) == 1;
    }

    private static PorterDuff.Mode g(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f5691q;
        g gVar = hVar.f5747b;
        hVar.f5749d = g(k.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListC = k.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListC != null) {
            hVar.f5748c = colorStateListC;
        }
        hVar.f5750e = k.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f5750e);
        gVar.f5740k = k.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f5740k);
        float f10 = k.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f5741l);
        gVar.f5741l = f10;
        if (gVar.f5740k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f5738i = typedArray.getDimension(3, gVar.f5738i);
        float dimension = typedArray.getDimension(2, gVar.f5739j);
        gVar.f5739j = dimension;
        if (gVar.f5738i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f5743n = string;
            gVar.f5745p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5689p;
        if (drawable == null) {
            return false;
        }
        v3.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    Object d(String str) {
        return this.f5691q.f5747b.f5745p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f5699y);
        if (this.f5699y.width() <= 0 || this.f5699y.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5693s;
        if (colorFilter == null) {
            colorFilter = this.f5692r;
        }
        canvas.getMatrix(this.f5698x);
        this.f5698x.getValues(this.f5697w);
        float fAbs = Math.abs(this.f5697w[0]);
        float fAbs2 = Math.abs(this.f5697w[4]);
        float fAbs3 = Math.abs(this.f5697w[1]);
        float fAbs4 = Math.abs(this.f5697w[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f5699y.width() * fAbs);
        int iHeight = (int) (this.f5699y.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f5699y;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.f5699y.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f5699y.offsetTo(0, 0);
        this.f5691q.c(iMin, iMin2);
        if (!this.f5695u) {
            this.f5691q.j(iMin, iMin2);
        } else if (!this.f5691q.b()) {
            this.f5691q.j(iMin, iMin2);
            this.f5691q.i();
        }
        this.f5691q.d(canvas, colorFilter, this.f5699y);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5689p;
        return drawable != null ? v3.a.d(drawable) : this.f5691q.f5747b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5689p;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5691q.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5689p;
        return drawable != null ? v3.a.e(drawable) : this.f5693s;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5689p != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f5689p.getConstantState());
        }
        this.f5691q.f5746a = getChangingConfigurations();
        return this.f5691q;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5689p;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5691q.f5747b.f5739j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5689p;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5691q.f5747b.f5738i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    void h(boolean z10) {
        this.f5695u = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5689p;
        return drawable != null ? v3.a.h(drawable) : this.f5691q.f5750e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f5691q;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f5691q.f5748c;
        return colorStateList != null && colorStateList.isStateful();
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f5694t && super.mutate() == this) {
            this.f5691q = new h(this.f5691q);
            this.f5694t = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f5691q;
        ColorStateList colorStateList = hVar.f5748c;
        if (colorStateList == null || (mode = hVar.f5749d) == null) {
            z10 = false;
        } else {
            this.f5692r = j(this.f5692r, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f5691q.f5747b.getRootAlpha() != i10) {
            this.f5691q.f5747b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            v3.a.j(drawable, z10);
        } else {
            this.f5691q.f5750e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            v3.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            v3.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f5691q;
        if (hVar.f5748c != colorStateList) {
            hVar.f5748c = colorStateList;
            this.f5692r = j(this.f5692r, colorStateList, hVar.f5749d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            v3.a.p(drawable, mode);
            return;
        }
        h hVar = this.f5691q;
        if (hVar.f5749d != mode) {
            hVar.f5749d = mode;
            this.f5692r = j(this.f5692r, hVar.f5748c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f5689p;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f5758a;

        public i(Drawable.ConstantState constantState) {
            this.f5758a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5758a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5758a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            j jVar = new j();
            jVar.f5689p = (VectorDrawable) this.f5758a.newDrawable();
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            j jVar = new j();
            jVar.f5689p = (VectorDrawable) this.f5758a.newDrawable(resources);
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            j jVar = new j();
            jVar.f5689p = (VectorDrawable) this.f5758a.newDrawable(resources, theme);
            return jVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5693s = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected u3.h.b[] f5725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f5726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5728d;

        public f() {
            super();
            this.f5725a = null;
            this.f5727c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            u3.h.b[] bVarArr = this.f5725a;
            if (bVarArr != null) {
                u3.h.b.i(bVarArr, path);
            }
        }

        public u3.h.b[] getPathData() {
            return this.f5725a;
        }

        public String getPathName() {
            return this.f5726b;
        }

        public void setPathData(u3.h.b[] bVarArr) {
            if (u3.h.b(this.f5725a, bVarArr)) {
                u3.h.k(this.f5725a, bVarArr);
            } else {
                this.f5725a = u3.h.f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f5725a = null;
            this.f5727c = 0;
            this.f5726b = fVar.f5726b;
            this.f5728d = fVar.f5728d;
            this.f5725a = u3.h.f(fVar.f5725a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5689p;
        if (drawable != null) {
            v3.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f5691q;
        hVar.f5747b = new g();
        TypedArray typedArrayK = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5658a);
        i(typedArrayK, xmlPullParser, theme);
        typedArrayK.recycle();
        hVar.f5746a = getChangingConfigurations();
        hVar.f5756k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f5692r = j(this.f5692r, hVar.f5748c, hVar.f5749d);
    }

    j(h hVar) {
        this.f5695u = true;
        this.f5697w = new float[9];
        this.f5698x = new Matrix();
        this.f5699y = new Rect();
        this.f5691q = hVar;
        this.f5692r = j(this.f5692r, hVar.f5748c, hVar.f5749d);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f5700e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        t3.d f5701f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f5702g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        t3.d f5703h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f5704i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f5705j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f5706k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f5707l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f5708m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Paint.Cap f5709n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Join f5710o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f5711p;

        c() {
            this.f5702g = 0.0f;
            this.f5704i = 1.0f;
            this.f5705j = 1.0f;
            this.f5706k = 0.0f;
            this.f5707l = 1.0f;
            this.f5708m = 0.0f;
            this.f5709n = Paint.Cap.BUTT;
            this.f5710o = Paint.Join.MITER;
            this.f5711p = 4.0f;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f5700e = null;
            if (k.j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f5726b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f5725a = u3.h.d(string2);
                }
                this.f5703h = k.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f5705j = k.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f5705j);
                this.f5709n = e(k.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f5709n);
                this.f5710o = f(k.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f5710o);
                this.f5711p = k.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f5711p);
                this.f5701f = k.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f5704i = k.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f5704i);
                this.f5702g = k.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f5702g);
                this.f5707l = k.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f5707l);
                this.f5708m = k.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f5708m);
                this.f5706k = k.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f5706k);
                this.f5727c = k.g(typedArray, xmlPullParser, "fillType", 13, this.f5727c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            return this.f5703h.i() || this.f5701f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            return this.f5701f.j(iArr) | this.f5703h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayK = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5660c);
            h(typedArrayK, xmlPullParser, theme);
            typedArrayK.recycle();
        }

        float getFillAlpha() {
            return this.f5705j;
        }

        int getFillColor() {
            return this.f5703h.e();
        }

        float getStrokeAlpha() {
            return this.f5704i;
        }

        int getStrokeColor() {
            return this.f5701f.e();
        }

        float getStrokeWidth() {
            return this.f5702g;
        }

        float getTrimPathEnd() {
            return this.f5707l;
        }

        float getTrimPathOffset() {
            return this.f5708m;
        }

        float getTrimPathStart() {
            return this.f5706k;
        }

        void setFillAlpha(float f10) {
            this.f5705j = f10;
        }

        void setFillColor(int i10) {
            this.f5703h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f5704i = f10;
        }

        void setStrokeColor(int i10) {
            this.f5701f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f5702g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f5707l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f5708m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f5706k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f5702g = 0.0f;
            this.f5704i = 1.0f;
            this.f5705j = 1.0f;
            this.f5706k = 0.0f;
            this.f5707l = 1.0f;
            this.f5708m = 0.0f;
            this.f5709n = Paint.Cap.BUTT;
            this.f5710o = Paint.Join.MITER;
            this.f5711p = 4.0f;
            this.f5700e = cVar.f5700e;
            this.f5701f = cVar.f5701f;
            this.f5702g = cVar.f5702g;
            this.f5704i = cVar.f5704i;
            this.f5703h = cVar.f5703h;
            this.f5727c = cVar.f5727c;
            this.f5705j = cVar.f5705j;
            this.f5706k = cVar.f5706k;
            this.f5707l = cVar.f5707l;
            this.f5708m = cVar.f5708m;
            this.f5709n = cVar.f5709n;
            this.f5710o = cVar.f5710o;
            this.f5711p = cVar.f5711p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f5729q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f5730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f5731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f5732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f5733d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f5734e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f5735f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5736g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f5737h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f5738i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f5739j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f5740k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f5741l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f5742m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f5743n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f5744o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final p.a f5745p;

        public g() {
            this.f5732c = new Matrix();
            this.f5738i = 0.0f;
            this.f5739j = 0.0f;
            this.f5740k = 0.0f;
            this.f5741l = 0.0f;
            this.f5742m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f5743n = null;
            this.f5744o = null;
            this.f5745p = new p.a();
            this.f5737h = new d();
            this.f5730a = new Path();
            this.f5731b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f5712a.set(matrix);
            dVar2.f5712a.preConcat(dVar2.f5721j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f5713b.size()) {
                e eVar = (e) dVar2.f5713b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f5712a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f5740k;
            float f11 = i11 / this.f5741l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f5712a;
            this.f5732c.set(matrix);
            this.f5732c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            fVar.d(this.f5730a);
            Path path = this.f5730a;
            this.f5731b.reset();
            if (fVar.c()) {
                this.f5731b.setFillType(fVar.f5727c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f5731b.addPath(path, this.f5732c);
                canvas.clipPath(this.f5731b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f5706k;
            if (f12 != 0.0f || cVar.f5707l != 1.0f) {
                float f13 = cVar.f5708m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f5707l + f13) % 1.0f;
                if (this.f5735f == null) {
                    this.f5735f = new PathMeasure();
                }
                this.f5735f.setPath(this.f5730a, false);
                float length = this.f5735f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f5735f.getSegment(f16, length, path, true);
                    this.f5735f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f5735f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f5731b.addPath(path, this.f5732c);
            if (cVar.f5703h.l()) {
                t3.d dVar2 = cVar.f5703h;
                if (this.f5734e == null) {
                    Paint paint = new Paint(1);
                    this.f5734e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f5734e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f5732c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f5705j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                    paint2.setColor(j.a(dVar2.e(), cVar.f5705j));
                }
                paint2.setColorFilter(colorFilter);
                this.f5731b.setFillType(cVar.f5727c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f5731b, paint2);
            }
            if (cVar.f5701f.l()) {
                t3.d dVar3 = cVar.f5701f;
                if (this.f5733d == null) {
                    Paint paint3 = new Paint(1);
                    this.f5733d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f5733d;
                Paint.Join join = cVar.f5710o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f5709n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f5711p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f5732c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f5704i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                    paint4.setColor(j.a(dVar3.e(), cVar.f5704i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f5702g * fMin * fE);
                canvas.drawPath(this.f5731b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f5737h, f5729q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f5744o == null) {
                this.f5744o = Boolean.valueOf(this.f5737h.a());
            }
            return this.f5744o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f5737h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f5742m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f5742m = i10;
        }

        public g(g gVar) {
            this.f5732c = new Matrix();
            this.f5738i = 0.0f;
            this.f5739j = 0.0f;
            this.f5740k = 0.0f;
            this.f5741l = 0.0f;
            this.f5742m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f5743n = null;
            this.f5744o = null;
            p.a aVar = new p.a();
            this.f5745p = aVar;
            this.f5737h = new d(gVar.f5737h, aVar);
            this.f5730a = new Path(gVar.f5730a);
            this.f5731b = new Path(gVar.f5731b);
            this.f5738i = gVar.f5738i;
            this.f5739j = gVar.f5739j;
            this.f5740k = gVar.f5740k;
            this.f5741l = gVar.f5741l;
            this.f5736g = gVar.f5736g;
            this.f5742m = gVar.f5742m;
            this.f5743n = gVar.f5743n;
            String str = gVar.f5743n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f5744o = gVar.f5744o;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f5712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f5713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f5714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f5715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5716e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f5717f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f5718g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f5719h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f5720i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f5721j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f5722k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f5723l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f5724m;

        public d(d dVar, p.a aVar) {
            super();
            f bVar;
            this.f5712a = new Matrix();
            this.f5713b = new ArrayList();
            this.f5714c = 0.0f;
            this.f5715d = 0.0f;
            this.f5716e = 0.0f;
            this.f5717f = 1.0f;
            this.f5718g = 1.0f;
            this.f5719h = 0.0f;
            this.f5720i = 0.0f;
            Matrix matrix = new Matrix();
            this.f5721j = matrix;
            this.f5724m = null;
            this.f5714c = dVar.f5714c;
            this.f5715d = dVar.f5715d;
            this.f5716e = dVar.f5716e;
            this.f5717f = dVar.f5717f;
            this.f5718g = dVar.f5718g;
            this.f5719h = dVar.f5719h;
            this.f5720i = dVar.f5720i;
            this.f5723l = dVar.f5723l;
            String str = dVar.f5724m;
            this.f5724m = str;
            this.f5722k = dVar.f5722k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f5721j);
            ArrayList arrayList = dVar.f5713b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f5713b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f5713b.add(bVar);
                    Object obj2 = bVar.f5726b;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f5721j.reset();
            this.f5721j.postTranslate(-this.f5715d, -this.f5716e);
            this.f5721j.postScale(this.f5717f, this.f5718g);
            this.f5721j.postRotate(this.f5714c, 0.0f, 0.0f);
            this.f5721j.postTranslate(this.f5719h + this.f5715d, this.f5720i + this.f5716e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f5723l = null;
            this.f5714c = k.f(typedArray, xmlPullParser, "rotation", 5, this.f5714c);
            this.f5715d = typedArray.getFloat(1, this.f5715d);
            this.f5716e = typedArray.getFloat(2, this.f5716e);
            this.f5717f = k.f(typedArray, xmlPullParser, "scaleX", 3, this.f5717f);
            this.f5718g = k.f(typedArray, xmlPullParser, "scaleY", 4, this.f5718g);
            this.f5719h = k.f(typedArray, xmlPullParser, "translateX", 6, this.f5719h);
            this.f5720i = k.f(typedArray, xmlPullParser, "translateY", 7, this.f5720i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5724m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f5713b.size(); i10++) {
                if (((e) this.f5713b.get(i10)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.f5713b.size(); i10++) {
                zB |= ((e) this.f5713b.get(i10)).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayK = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5659b);
            e(typedArrayK, xmlPullParser);
            typedArrayK.recycle();
        }

        public String getGroupName() {
            return this.f5724m;
        }

        public Matrix getLocalMatrix() {
            return this.f5721j;
        }

        public float getPivotX() {
            return this.f5715d;
        }

        public float getPivotY() {
            return this.f5716e;
        }

        public float getRotation() {
            return this.f5714c;
        }

        public float getScaleX() {
            return this.f5717f;
        }

        public float getScaleY() {
            return this.f5718g;
        }

        public float getTranslateX() {
            return this.f5719h;
        }

        public float getTranslateY() {
            return this.f5720i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f5715d) {
                this.f5715d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f5716e) {
                this.f5716e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f5714c) {
                this.f5714c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f5717f) {
                this.f5717f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f5718g) {
                this.f5718g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f5719h) {
                this.f5719h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f5720i) {
                this.f5720i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f5712a = new Matrix();
            this.f5713b = new ArrayList();
            this.f5714c = 0.0f;
            this.f5715d = 0.0f;
            this.f5716e = 0.0f;
            this.f5717f = 1.0f;
            this.f5718g = 1.0f;
            this.f5719h = 0.0f;
            this.f5720i = 0.0f;
            this.f5721j = new Matrix();
            this.f5724m = null;
        }
    }
}
