package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class g0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f1779l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f1780m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static ConcurrentHashMap f1781n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1782a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1783b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1784c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1785d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1786e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f1787f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1788g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f1789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f1790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f1791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f1792k;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, TextView textView, TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i10, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        static int b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {
        static boolean a(View view) {
            return view.isInLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, f fVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = IntCompanionObject.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                fVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends f {
        d() {
        }

        @Override // androidx.appcompat.widget.g0.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) g0.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e extends d {
        e() {
        }

        @Override // androidx.appcompat.widget.g0.d, androidx.appcompat.widget.g0.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.g0.f
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class f {
        f() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
        }

        boolean b(TextView textView) {
            return ((Boolean) g0.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    g0(TextView textView) {
        this.f1790i = textView;
        this.f1791j = textView.getContext();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            this.f1792k = new e();
        } else if (i10 >= 23) {
            this.f1792k = new d();
        } else {
            this.f1792k = new f();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f1782a = 0;
        this.f1785d = -1.0f;
        this.f1786e = -1.0f;
        this.f1784c = -1.0f;
        this.f1787f = new int[0];
        this.f1783b = false;
    }

    private int e(RectF rectF) {
        int length = this.f1787f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (x(this.f1787f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f1787f[i12];
    }

    private static Method k(String str) {
        try {
            Method declaredMethod = (Method) f1780m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f1780m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj2;
        }
    }

    private void s(float f10) {
        if (f10 != this.f1790i.getPaint().getTextSize()) {
            this.f1790i.getPaint().setTextSize(f10);
            boolean zA = b.a(this.f1790i);
            if (this.f1790i.getLayout() != null) {
                this.f1783b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f1790i, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zA) {
                    this.f1790i.forceLayout();
                } else {
                    this.f1790i.requestLayout();
                }
                this.f1790i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f1782a == 1) {
            if (!this.f1788g || this.f1787f.length == 0) {
                int iFloor = ((int) Math.floor((this.f1786e - this.f1785d) / this.f1784c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f1785d + (i10 * this.f1784c));
                }
                this.f1787f = b(iArr);
            }
            this.f1783b = true;
        } else {
            this.f1783b = false;
        }
        return this.f1783b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f1787f = b(iArr);
            w();
        }
    }

    private boolean w() {
        int[] iArr = this.f1787f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f1788g = z10;
        if (z10) {
            this.f1782a = 1;
            this.f1785d = iArr[0];
            this.f1786e = iArr[length - 1];
            this.f1784c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1790i.getText();
        TransformationMethod transformationMethod = this.f1790i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1790i)) != null) {
            text = transformation;
        }
        int iB = a.b(this.f1790i);
        l(i10);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f1790i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), iB);
        return (iB == -1 || (staticLayoutD.getLineCount() <= iB && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f1790i instanceof l);
    }

    private void z(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f1782a = 1;
        this.f1785d = f10;
        this.f1786e = f11;
        this.f1784c = f12;
        this.f1788g = false;
    }

    void a() {
        if (n()) {
            if (this.f1783b) {
                if (this.f1790i.getMeasuredHeight() <= 0 || this.f1790i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1792k.b(this.f1790i) ? 1048576 : (this.f1790i.getMeasuredWidth() - this.f1790i.getTotalPaddingLeft()) - this.f1790i.getTotalPaddingRight();
                int height = (this.f1790i.getHeight() - this.f1790i.getCompoundPaddingBottom()) - this.f1790i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1779l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f1790i.getTextSize()) {
                            t(0, fE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f1783b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return Build.VERSION.SDK_INT >= 23 ? c.a(charSequence, alignment, i10, i11, this.f1790i, this.f1789h, this.f1792k) : a.a(charSequence, alignment, i10, this.f1790i, this.f1789h);
    }

    int f() {
        return Math.round(this.f1786e);
    }

    int g() {
        return Math.round(this.f1785d);
    }

    int h() {
        return Math.round(this.f1784c);
    }

    int[] i() {
        return this.f1787f;
    }

    int j() {
        return this.f1782a;
    }

    void l(int i10) {
        TextPaint textPaint = this.f1789h;
        if (textPaint == null) {
            this.f1789h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1789h.set(this.f1790i.getPaint());
        this.f1789h.setTextSize(i10);
    }

    boolean n() {
        return y() && this.f1782a != 0;
    }

    void o(AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f1791j.obtainStyledAttributes(attributeSet, h.j.f11239g0, i10, 0);
        TextView textView = this.f1790i;
        f4.u0.m0(textView, textView.getContext(), h.j.f11239g0, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(h.j.f11264l0)) {
            this.f1782a = typedArrayObtainStyledAttributes.getInt(h.j.f11264l0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(h.j.f11259k0) ? typedArrayObtainStyledAttributes.getDimension(h.j.f11259k0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(h.j.f11249i0) ? typedArrayObtainStyledAttributes.getDimension(h.j.f11249i0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(h.j.f11244h0) ? typedArrayObtainStyledAttributes.getDimension(h.j.f11244h0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(h.j.f11254j0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(h.j.f11254j0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f1782a = 0;
            return;
        }
        if (this.f1782a == 1) {
            if (!this.f1788g) {
                DisplayMetrics displayMetrics = this.f1791j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i10, int i11, int i12, int i13) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f1791j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i10) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1791j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f1787f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1788g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i10) {
        if (y()) {
            if (i10 == 0) {
                c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.f1791j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i10, float f10) {
        Context context = this.f1791j;
        s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
