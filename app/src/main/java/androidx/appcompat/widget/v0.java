package androidx.appcompat.widget;

import j.__NativeAlias_JA;
import k.c;
import k.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p.z;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static v0 f1966i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap f1968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p.e1 f1969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p.f1 f1970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap f1971d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f1972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f1974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f1965h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final __NativeAlias_V0C f1967j = new __NativeAlias_V0C(6);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class __NativeAlias_V0A implements e {
        __NativeAlias_V0A() {
        }

        @Override // androidx.appcompat.widget.v0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return __NativeAlias_JA.l(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e10);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.v0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.e.b(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e10);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class __NativeAlias_V0C extends z {
        public __NativeAlias_V0C(int i10) {
            super(i10);
        }

        private static int i(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter j(int i10, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) c(Integer.valueOf(i(i10, mode)));
        }

        PorterDuffColorFilter k(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) d(Integer.valueOf(i(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class __NativeAlias_V0D implements e {
        __NativeAlias_V0D() {
        }

        @Override // androidx.appcompat.widget.v0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) __NativeAlias_V0D.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    c.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e10) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e10);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface f {
        boolean a(Context context, int i10, Drawable drawable);

        PorterDuff.Mode b(int i10);

        Drawable c(v0 v0Var, Context context, int i10);

        ColorStateList d(Context context, int i10);

        boolean e(Context context, int i10, Drawable drawable);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.v0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.j.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e10);
                return null;
            }
        }
    }

    private void a(String str, e eVar) {
        if (this.f1969b == null) {
            this.f1969b = new p.e1();
        }
        this.f1969b.put(str, eVar);
    }

    private synchronized boolean b(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            p.x xVar = (p.x) this.f1971d.get(context);
            if (xVar == null) {
                xVar = new p.x();
                this.f1971d.put(context, xVar);
            }
            xVar.l(j10, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c(Context context, int i10, ColorStateList colorStateList) {
        if (this.f1968a == null) {
            this.f1968a = new WeakHashMap();
        }
        p.f1 f1Var = (p.f1) this.f1968a.get(context);
        if (f1Var == null) {
            f1Var = new p.f1();
            this.f1968a.put(context, f1Var);
        }
        f1Var.a(i10, colorStateList);
    }

    private void d(Context context) {
        if (this.f1973f) {
            return;
        }
        this.f1973f = true;
        Drawable drawableJ = j(context, d.f13033a);
        if (drawableJ == null || !q(drawableJ)) {
            this.f1973f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable f(Context context, int i10) {
        if (this.f1972e == null) {
            this.f1972e = new TypedValue();
        }
        TypedValue typedValue = this.f1972e;
        context.getResources().getValue(i10, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        f fVar = this.f1974g;
        Drawable drawableC = fVar == null ? null : fVar.c(this, context, i10);
        if (drawableC != null) {
            drawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, jE, drawableC);
        }
        return drawableC;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized v0 h() {
        try {
            if (f1966i == null) {
                v0 v0Var = new v0();
                f1966i = v0Var;
                p(v0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1966i;
    }

    private synchronized Drawable i(Context context, long j10) {
        p.x xVar = (p.x) this.f1971d.get(context);
        if (xVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) xVar.f(j10);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            xVar.m(j10);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter l(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterJ;
        __NativeAlias_V0C cVar = f1967j;
        porterDuffColorFilterJ = cVar.j(i10, mode);
        if (porterDuffColorFilterJ == null) {
            porterDuffColorFilterJ = new PorterDuffColorFilter(i10, mode);
            cVar.k(i10, mode, porterDuffColorFilterJ);
        }
        return porterDuffColorFilterJ;
    }

    private ColorStateList n(Context context, int i10) {
        p.f1 f1Var;
        WeakHashMap weakHashMap = this.f1968a;
        if (weakHashMap == null || (f1Var = (p.f1) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) f1Var.f(i10);
    }

    private static void p(v0 v0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            v0Var.a("vector", new g());
            v0Var.a("animated-vector", new b());
            v0Var.a("animated-selector", new __NativeAlias_V0A());
            v0Var.a("drawable", new __NativeAlias_V0D());
        }
    }

    private static boolean q(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.j) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable r(Context context, int i10) {
        int next;
        p.e1 e1Var = this.f1969b;
        if (e1Var == null || e1Var.isEmpty()) {
            return null;
        }
        p.f1 f1Var = this.f1970c;
        if (f1Var != null) {
            String str = (String) f1Var.f(i10);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f1969b.get(str) == null)) {
                return null;
            }
        } else {
            this.f1970c = new p.f1();
        }
        if (this.f1972e == null) {
            this.f1972e = new TypedValue();
        }
        TypedValue typedValue = this.f1972e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f1970c.a(i10, name);
                e eVar = (e) this.f1969b.get(name);
                if (eVar != null) {
                    drawableI = eVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableI != null) {
                    drawableI.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, jE, drawableI);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableI == null) {
            this.f1970c.a(i10, "appcompat_skip_skip");
        }
        return drawableI;
    }

    private Drawable v(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListM = m(context, i10);
        if (colorStateListM == null) {
            f fVar = this.f1974g;
            if ((fVar == null || !fVar.e(context, i10, drawable)) && !x(context, i10, drawable) && z10) {
                return null;
            }
            return drawable;
        }
        if (n0.a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableR = v3.a.r(drawable);
        v3.a.o(drawableR, colorStateListM);
        PorterDuff.Mode modeO = o(i10);
        if (modeO != null) {
            v3.a.p(drawableR, modeO);
        }
        return drawableR;
    }

    static void w(Drawable drawable, c1 c1Var, int[] iArr) {
        int[] state = drawable.getState();
        if (n0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = c1Var.f1724d;
        if (z10 || c1Var.f1723c) {
            drawable.setColorFilter(g(z10 ? c1Var.f1721a : null, c1Var.f1723c ? c1Var.f1722b : f1965h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized Drawable j(Context context, int i10) {
        return k(context, i10, false);
    }

    synchronized Drawable k(Context context, int i10, boolean z10) {
        Drawable drawableR;
        try {
            d(context);
            drawableR = r(context, i10);
            if (drawableR == null) {
                drawableR = f(context, i10);
            }
            if (drawableR == null) {
                drawableR = r3.a.d(context, i10);
            }
            if (drawableR != null) {
                drawableR = v(context, i10, z10, drawableR);
            }
            if (drawableR != null) {
                n0.b(drawableR);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableR;
    }

    synchronized ColorStateList m(Context context, int i10) {
        ColorStateList colorStateListN;
        colorStateListN = n(context, i10);
        if (colorStateListN == null) {
            f fVar = this.f1974g;
            colorStateListN = fVar == null ? null : fVar.d(context, i10);
            if (colorStateListN != null) {
                c(context, i10, colorStateListN);
            }
        }
        return colorStateListN;
    }

    PorterDuff.Mode o(int i10) {
        f fVar = this.f1974g;
        if (fVar == null) {
            return null;
        }
        return fVar.b(i10);
    }

    public synchronized void s(Context context) {
        p.x xVar = (p.x) this.f1971d.get(context);
        if (xVar != null) {
            xVar.b();
        }
    }

    synchronized Drawable t(Context context, o1 o1Var, int i10) {
        try {
            Drawable drawableR = r(context, i10);
            if (drawableR == null) {
                drawableR = o1Var.a(i10);
            }
            if (drawableR == null) {
                return null;
            }
            return v(context, i10, false, drawableR);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void u(f fVar) {
        this.f1974g = fVar;
    }

    boolean x(Context context, int i10, Drawable drawable) {
        f fVar = this.f1974g;
        return fVar != null && fVar.a(context, i10, drawable);
    }
}
