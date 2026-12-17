package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1 f1739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c1 f1740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c1 f1741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c1 f1742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c1 f1743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c1 f1744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c1 f1745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g0 f1746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1747j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1748k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1750m;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends t3.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1753c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f1751a = i10;
            this.f1752b = i11;
            this.f1753c = weakReference;
        }

        @Override // t3.h.e
        public void f(int i10) {
        }

        @Override // t3.h.e
        public void g(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1751a) != -1) {
                typeface = g.a(typeface, i10, (this.f1752b & 2) != 0);
            }
            e0.this.n(this.f1753c, typeface);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ TextView f1755p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Typeface f1756q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f1757r;

        b(TextView textView, Typeface typeface, int i10) {
            this.f1755p = textView;
            this.f1756q = typeface;
            this.f1757r = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1755p.setTypeface(this.f1756q, this.f1757r);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c {
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d {
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class e {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class f {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class g {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    e0(TextView textView) {
        this.f1738a = textView;
        this.f1746i = new g0(textView);
    }

    private void B(int i10, float f10) {
        this.f1746i.t(i10, f10);
    }

    private void C(Context context, e1 e1Var) {
        String strO;
        this.f1747j = e1Var.k(h.j.H2, this.f1747j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iK = e1Var.k(h.j.M2, -1);
            this.f1748k = iK;
            if (iK != -1) {
                this.f1747j &= 2;
            }
        }
        if (!e1Var.s(h.j.L2) && !e1Var.s(h.j.N2)) {
            if (e1Var.s(h.j.G2)) {
                this.f1750m = false;
                int iK2 = e1Var.k(h.j.G2, 1);
                if (iK2 == 1) {
                    this.f1749l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f1749l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f1749l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1749l = null;
        int i11 = e1Var.s(h.j.N2) ? h.j.N2 : h.j.L2;
        int i12 = this.f1748k;
        int i13 = this.f1747j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = e1Var.j(i11, this.f1747j, new a(i12, i13, new WeakReference(this.f1738a)));
                if (typefaceJ != null) {
                    if (i10 < 28 || this.f1748k == -1) {
                        this.f1749l = typefaceJ;
                    } else {
                        this.f1749l = g.a(Typeface.create(typefaceJ, 0), this.f1748k, (this.f1747j & 2) != 0);
                    }
                }
                this.f1750m = this.f1749l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1749l != null || (strO = e1Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1748k == -1) {
            this.f1749l = Typeface.create(strO, this.f1747j);
        } else {
            this.f1749l = g.a(Typeface.create(strO, 0), this.f1748k, (this.f1747j & 2) != 0);
        }
    }

    private void a(Drawable drawable, c1 c1Var) {
        if (drawable == null || c1Var == null) {
            return;
        }
        k.i(drawable, c1Var, this.f1738a.getDrawableState());
    }

    private static c1 d(Context context, k kVar, int i10) {
        ColorStateList colorStateListF = kVar.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        c1 c1Var = new c1();
        c1Var.f1724d = true;
        c1Var.f1721a = colorStateListF;
        return c1Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrA = c.a(this.f1738a);
            TextView textView = this.f1738a;
            if (drawable5 == null) {
                drawable5 = drawableArrA[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArrA[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArrA[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArrA[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] drawableArrA2 = c.a(this.f1738a);
        Drawable drawable7 = drawableArrA2[0];
        if (drawable7 != null || drawableArrA2[2] != null) {
            TextView textView2 = this.f1738a;
            if (drawable2 == null) {
                drawable2 = drawableArrA2[1];
            }
            Drawable drawable8 = drawableArrA2[2];
            if (drawable4 == null) {
                drawable4 = drawableArrA2[3];
            }
            c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1738a.getCompoundDrawables();
        TextView textView3 = this.f1738a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        c1 c1Var = this.f1745h;
        this.f1739b = c1Var;
        this.f1740c = c1Var;
        this.f1741d = c1Var;
        this.f1742e = c1Var;
        this.f1743f = c1Var;
        this.f1744g = c1Var;
    }

    void A(int i10, float f10) {
        if (p1.f1903b || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f1739b != null || this.f1740c != null || this.f1741d != null || this.f1742e != null) {
            Drawable[] compoundDrawables = this.f1738a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1739b);
            a(compoundDrawables[1], this.f1740c);
            a(compoundDrawables[2], this.f1741d);
            a(compoundDrawables[3], this.f1742e);
        }
        if (this.f1743f == null && this.f1744g == null) {
            return;
        }
        Drawable[] drawableArrA = c.a(this.f1738a);
        a(drawableArrA[0], this.f1743f);
        a(drawableArrA[2], this.f1744g);
    }

    void c() {
        this.f1746i.a();
    }

    int e() {
        return this.f1746i.f();
    }

    int f() {
        return this.f1746i.g();
    }

    int g() {
        return this.f1746i.h();
    }

    int[] h() {
        return this.f1746i.i();
    }

    int i() {
        return this.f1746i.j();
    }

    ColorStateList j() {
        c1 c1Var = this.f1745h;
        if (c1Var != null) {
            return c1Var.f1721a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        c1 c1Var = this.f1745h;
        if (c1Var != null) {
            return c1Var.f1722b;
        }
        return null;
    }

    boolean l() {
        return this.f1746i.n();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:104:0x0201  */
    /* JADX WARN: Code duplicated, block: B:106:0x0208  */
    /* JADX WARN: Code duplicated, block: B:108:0x020c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0216  */
    /* JADX WARN: Code duplicated, block: B:116:0x0243  */
    /* JADX WARN: Code duplicated, block: B:118:0x0250  */
    /* JADX WARN: Code duplicated, block: B:119:0x0269  */
    /* JADX WARN: Code duplicated, block: B:122:0x027e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0283  */
    /* JADX WARN: Code duplicated, block: B:126:0x028c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0291  */
    /* JADX WARN: Code duplicated, block: B:130:0x029a  */
    /* JADX WARN: Code duplicated, block: B:131:0x029f  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:139:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:146:0x02df  */
    /* JADX WARN: Code duplicated, block: B:149:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:150:0x0304  */
    /* JADX WARN: Code duplicated, block: B:153:0x031c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0323  */
    /* JADX WARN: Code duplicated, block: B:157:0x032a  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ed  */
    void m(AttributeSet attributeSet, int i10) {
        String strO;
        ColorStateList colorStateListC;
        String strO2;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        boolean zA;
        boolean z10;
        boolean z11;
        Typeface typeface;
        e1 e1VarU;
        int iN;
        Drawable drawableC;
        int iN2;
        Drawable drawableC2;
        int iN3;
        Drawable drawableC3;
        int iN4;
        Drawable drawableC4;
        int iN5;
        Drawable drawableC5;
        int iN6;
        Drawable drawable;
        Drawable drawableC6;
        int i11;
        int iF;
        int iF2;
        int iF3;
        int[] iArrI;
        Context context = this.f1738a.getContext();
        k kVarB = k.b();
        e1 e1VarV = e1.v(context, attributeSet, h.j.Y, i10, 0);
        TextView textView = this.f1738a;
        f4.u0.m0(textView, textView.getContext(), h.j.Y, attributeSet, e1VarV.r(), i10, 0);
        int iN7 = e1VarV.n(h.j.Z, -1);
        if (e1VarV.s(h.j.f11219c0)) {
            this.f1739b = d(context, kVarB, e1VarV.n(h.j.f11219c0, 0));
        }
        if (e1VarV.s(h.j.f11209a0)) {
            this.f1740c = d(context, kVarB, e1VarV.n(h.j.f11209a0, 0));
        }
        if (e1VarV.s(h.j.f11224d0)) {
            this.f1741d = d(context, kVarB, e1VarV.n(h.j.f11224d0, 0));
        }
        if (e1VarV.s(h.j.f11214b0)) {
            this.f1742e = d(context, kVarB, e1VarV.n(h.j.f11214b0, 0));
        }
        int i12 = Build.VERSION.SDK_INT;
        if (e1VarV.s(h.j.f11229e0)) {
            this.f1743f = d(context, kVarB, e1VarV.n(h.j.f11229e0, 0));
        }
        if (e1VarV.s(h.j.f11234f0)) {
            this.f1744g = d(context, kVarB, e1VarV.n(h.j.f11234f0, 0));
        }
        e1VarV.w();
        boolean z12 = this.f1738a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN7 != -1) {
            e1 e1VarT = e1.t(context, iN7, h.j.E2);
            if (z12 || !e1VarT.s(h.j.P2)) {
                zA = false;
                z10 = false;
            } else {
                zA = e1VarT.a(h.j.P2, false);
                z10 = true;
            }
            C(context, e1VarT);
            if (i12 < 23) {
                colorStateListC2 = e1VarT.s(h.j.I2) ? e1VarT.c(h.j.I2) : null;
                colorStateListC3 = e1VarT.s(h.j.J2) ? e1VarT.c(h.j.J2) : null;
                colorStateListC = e1VarT.s(h.j.K2) ? e1VarT.c(h.j.K2) : null;
            } else {
                colorStateListC = null;
                colorStateListC2 = null;
                colorStateListC3 = null;
            }
            strO2 = e1VarT.s(h.j.Q2) ? e1VarT.o(h.j.Q2) : null;
            strO = (i12 < 26 || !e1VarT.s(h.j.O2)) ? null : e1VarT.o(h.j.O2);
            e1VarT.w();
        } else {
            strO = null;
            colorStateListC = null;
            strO2 = null;
            colorStateListC2 = null;
            colorStateListC3 = null;
            zA = false;
            z10 = false;
        }
        e1 e1VarV2 = e1.v(context, attributeSet, h.j.E2, i10, 0);
        if (!z12 && e1VarV2.s(h.j.P2)) {
            zA = e1VarV2.a(h.j.P2, false);
            z10 = true;
        }
        if (i12 < 23) {
            if (e1VarV2.s(h.j.I2)) {
                colorStateListC2 = e1VarV2.c(h.j.I2);
            }
            if (e1VarV2.s(h.j.J2)) {
                colorStateListC3 = e1VarV2.c(h.j.J2);
            }
            if (e1VarV2.s(h.j.K2)) {
                colorStateListC = e1VarV2.c(h.j.K2);
            }
        }
        if (e1VarV2.s(h.j.Q2)) {
            strO2 = e1VarV2.o(h.j.Q2);
        }
        if (i12 >= 26 && e1VarV2.s(h.j.O2)) {
            strO = e1VarV2.o(h.j.O2);
        }
        if (i12 >= 28 && e1VarV2.s(h.j.F2)) {
            z11 = z12;
            if (e1VarV2.f(h.j.F2, -1) == 0) {
                this.f1738a.setTextSize(0, 0.0f);
            }
            C(context, e1VarV2);
            e1VarV2.w();
            if (colorStateListC2 != null) {
                this.f1738a.setTextColor(colorStateListC2);
            }
            if (colorStateListC3 != null) {
                this.f1738a.setHintTextColor(colorStateListC3);
            }
            if (colorStateListC != null) {
                this.f1738a.setLinkTextColor(colorStateListC);
            }
            if (!z11 && z10) {
                s(zA);
            }
            typeface = this.f1749l;
            if (typeface != null) {
                if (this.f1748k == -1) {
                    this.f1738a.setTypeface(typeface, this.f1747j);
                } else {
                    this.f1738a.setTypeface(typeface);
                }
            }
            if (strO != null) {
                f.d(this.f1738a, strO);
            }
            if (strO2 != null) {
                if (i12 >= 24) {
                    e.b(this.f1738a, e.a(strO2));
                } else {
                    c.c(this.f1738a, d.a(strO2.split(",")[0]));
                }
            }
            this.f1746i.o(attributeSet, i10);
            if (p1.f1903b && this.f1746i.j() != 0) {
                iArrI = this.f1746i.i();
                if (iArrI.length > 0) {
                    if (f.a(this.f1738a) != -1.0f) {
                        f.b(this.f1738a, this.f1746i.g(), this.f1746i.f(), this.f1746i.h(), 0);
                    } else {
                        f.c(this.f1738a, iArrI, 0);
                    }
                }
            }
            e1VarU = e1.u(context, attributeSet, h.j.f11239g0);
            iN = e1VarU.n(h.j.f11279o0, -1);
            if (iN != -1) {
                drawableC = kVarB.c(context, iN);
            } else {
                drawableC = null;
            }
            iN2 = e1VarU.n(h.j.f11304t0, -1);
            if (iN2 != -1) {
                drawableC2 = kVarB.c(context, iN2);
            } else {
                drawableC2 = null;
            }
            iN3 = e1VarU.n(h.j.f11284p0, -1);
            if (iN3 != -1) {
                drawableC3 = kVarB.c(context, iN3);
            } else {
                drawableC3 = null;
            }
            iN4 = e1VarU.n(h.j.f11269m0, -1);
            if (iN4 != -1) {
                drawableC4 = kVarB.c(context, iN4);
            } else {
                drawableC4 = null;
            }
            iN5 = e1VarU.n(h.j.f11289q0, -1);
            if (iN5 != -1) {
                drawableC5 = kVarB.c(context, iN5);
            } else {
                drawableC5 = null;
            }
            iN6 = e1VarU.n(h.j.f11274n0, -1);
            if (iN6 != -1) {
                Drawable drawable2 = drawableC5;
                drawableC6 = kVarB.c(context, iN6);
                drawable = drawable2;
            } else {
                drawable = drawableC5;
                drawableC6 = null;
            }
            y(drawableC, drawableC2, drawableC3, drawableC4, drawable, drawableC6);
            if (e1VarU.s(h.j.f11294r0)) {
                androidx.core.widget.j.g(this.f1738a, e1VarU.c(h.j.f11294r0));
            }
            if (e1VarU.s(h.j.f11299s0)) {
                i11 = -1;
                androidx.core.widget.j.h(this.f1738a, n0.d(e1VarU.k(h.j.f11299s0, -1), null));
            } else {
                i11 = -1;
            }
            iF = e1VarU.f(h.j.f11314v0, i11);
            iF2 = e1VarU.f(h.j.f11319w0, i11);
            iF3 = e1VarU.f(h.j.f11324x0, i11);
            e1VarU.w();
            if (iF != i11) {
                androidx.core.widget.j.j(this.f1738a, iF);
            }
            if (iF2 != i11) {
                androidx.core.widget.j.k(this.f1738a, iF2);
            }
            if (iF3 != i11) {
                androidx.core.widget.j.l(this.f1738a, iF3);
            }
        // The decompiler duplicated the shared tail inside this branch; the
        // original Smali runs it once and returns.
        return;
        }
        z11 = z12;
        C(context, e1VarV2);
        e1VarV2.w();
        if (colorStateListC2 != null) {
            this.f1738a.setTextColor(colorStateListC2);
        }
        if (colorStateListC3 != null) {
            this.f1738a.setHintTextColor(colorStateListC3);
        }
        if (colorStateListC != null) {
            this.f1738a.setLinkTextColor(colorStateListC);
        }
        if (!z11) {
            s(zA);
        }
        typeface = this.f1749l;
        if (typeface != null) {
            if (this.f1748k == -1) {
                this.f1738a.setTypeface(typeface, this.f1747j);
            } else {
                this.f1738a.setTypeface(typeface);
            }
        }
        if (strO != null) {
            f.d(this.f1738a, strO);
        }
        if (strO2 != null) {
            if (i12 >= 24) {
                e.b(this.f1738a, e.a(strO2));
            } else {
                c.c(this.f1738a, d.a(strO2.split(",")[0]));
            }
        }
        this.f1746i.o(attributeSet, i10);
        if (p1.f1903b) {
            iArrI = this.f1746i.i();
            if (iArrI.length > 0) {
                if (f.a(this.f1738a) != -1.0f) {
                    f.b(this.f1738a, this.f1746i.g(), this.f1746i.f(), this.f1746i.h(), 0);
                } else {
                    f.c(this.f1738a, iArrI, 0);
                }
            }
        }
        e1VarU = e1.u(context, attributeSet, h.j.f11239g0);
        iN = e1VarU.n(h.j.f11279o0, -1);
        if (iN != -1) {
            drawableC = kVarB.c(context, iN);
        } else {
            drawableC = null;
        }
        iN2 = e1VarU.n(h.j.f11304t0, -1);
        if (iN2 != -1) {
            drawableC2 = kVarB.c(context, iN2);
        } else {
            drawableC2 = null;
        }
        iN3 = e1VarU.n(h.j.f11284p0, -1);
        if (iN3 != -1) {
            drawableC3 = kVarB.c(context, iN3);
        } else {
            drawableC3 = null;
        }
        iN4 = e1VarU.n(h.j.f11269m0, -1);
        if (iN4 != -1) {
            drawableC4 = kVarB.c(context, iN4);
        } else {
            drawableC4 = null;
        }
        iN5 = e1VarU.n(h.j.f11289q0, -1);
        if (iN5 != -1) {
            drawableC5 = kVarB.c(context, iN5);
        } else {
            drawableC5 = null;
        }
        iN6 = e1VarU.n(h.j.f11274n0, -1);
        if (iN6 != -1) {
            Drawable drawable3 = drawableC5;
            drawableC6 = kVarB.c(context, iN6);
            drawable = drawable3;
        } else {
            drawable = drawableC5;
            drawableC6 = null;
        }
        y(drawableC, drawableC2, drawableC3, drawableC4, drawable, drawableC6);
        if (e1VarU.s(h.j.f11294r0)) {
            androidx.core.widget.j.g(this.f1738a, e1VarU.c(h.j.f11294r0));
        }
        if (e1VarU.s(h.j.f11299s0)) {
            i11 = -1;
            androidx.core.widget.j.h(this.f1738a, n0.d(e1VarU.k(h.j.f11299s0, -1), null));
        } else {
            i11 = -1;
        }
        iF = e1VarU.f(h.j.f11314v0, i11);
        iF2 = e1VarU.f(h.j.f11319w0, i11);
        iF3 = e1VarU.f(h.j.f11324x0, i11);
        e1VarU.w();
        if (iF != i11) {
            androidx.core.widget.j.j(this.f1738a, iF);
        }
        if (iF2 != i11) {
            androidx.core.widget.j.k(this.f1738a, iF2);
        }
        if (iF3 != i11) {
            androidx.core.widget.j.l(this.f1738a, iF3);
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f1750m) {
            this.f1749l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (f4.u0.S(textView)) {
                    textView.post(new b(textView, typeface, this.f1747j));
                } else {
                    textView.setTypeface(typeface, this.f1747j);
                }
            }
        }
    }

    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (p1.f1903b) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String strO;
        ColorStateList colorStateListC;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        e1 e1VarT = e1.t(context, i10, h.j.E2);
        if (e1VarT.s(h.j.P2)) {
            s(e1VarT.a(h.j.P2, false));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 23) {
            if (e1VarT.s(h.j.I2) && (colorStateListC3 = e1VarT.c(h.j.I2)) != null) {
                this.f1738a.setTextColor(colorStateListC3);
            }
            if (e1VarT.s(h.j.K2) && (colorStateListC2 = e1VarT.c(h.j.K2)) != null) {
                this.f1738a.setLinkTextColor(colorStateListC2);
            }
            if (e1VarT.s(h.j.J2) && (colorStateListC = e1VarT.c(h.j.J2)) != null) {
                this.f1738a.setHintTextColor(colorStateListC);
            }
        }
        if (e1VarT.s(h.j.F2) && e1VarT.f(h.j.F2, -1) == 0) {
            this.f1738a.setTextSize(0, 0.0f);
        }
        C(context, e1VarT);
        if (i11 >= 26 && e1VarT.s(h.j.O2) && (strO = e1VarT.o(h.j.O2)) != null) {
            f.d(this.f1738a, strO);
        }
        e1VarT.w();
        Typeface typeface = this.f1749l;
        if (typeface != null) {
            this.f1738a.setTypeface(typeface, this.f1747j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        i4.c.f(editorInfo, textView.getText());
    }

    void s(boolean z10) {
        this.f1738a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) {
        this.f1746i.p(i10, i11, i12, i13);
    }

    void u(int[] iArr, int i10) {
        this.f1746i.q(iArr, i10);
    }

    void v(int i10) {
        this.f1746i.r(i10);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1745h == null) {
            this.f1745h = new c1();
        }
        c1 c1Var = this.f1745h;
        c1Var.f1721a = colorStateList;
        c1Var.f1724d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1745h == null) {
            this.f1745h = new c1();
        }
        c1 c1Var = this.f1745h;
        c1Var.f1722b = mode;
        c1Var.f1723c = mode != null;
        z();
    }
}
