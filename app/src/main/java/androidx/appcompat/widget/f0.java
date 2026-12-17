package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f0 extends TextView implements androidx.core.widget.n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f1765p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e0 f1766q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d0 f1767r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private n f1768s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f1769t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f1770u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Future f1771v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface a {
        void a(int[] iArr, int i10);

        int[] b();

        TextClassifier c();

        int d();

        void e(TextClassifier textClassifier);

        void f(int i10);

        void g(int i10, int i11, int i12, int i13);

        int h();

        int i();

        void j(int i10);

        int k();

        void l(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.f0.a
        public void a(int[] iArr, int i10) {
            f0.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // androidx.appcompat.widget.f0.a
        public int[] b() {
            return f0.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.f0.a
        public TextClassifier c() {
            return f0.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.f0.a
        public int d() {
            return f0.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.f0.a
        public void e(TextClassifier textClassifier) {
            f0.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.f0.a
        public void f(int i10) {
        }

        @Override // androidx.appcompat.widget.f0.a
        public void g(int i10, int i11, int i12, int i13) {
            f0.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @Override // androidx.appcompat.widget.f0.a
        public int h() {
            return f0.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.f0.a
        public int i() {
            return f0.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.f0.a
        public void j(int i10) {
        }

        @Override // androidx.appcompat.widget.f0.a
        public int k() {
            return f0.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.f0.a
        public void l(int i10) {
            f0.super.setAutoSizeTextTypeWithDefaults(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.f0.b, androidx.appcompat.widget.f0.a
        public void f(int i10) {
            f0.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // androidx.appcompat.widget.f0.b, androidx.appcompat.widget.f0.a
        public void j(int i10) {
            f0.super.setFirstBaselineToTopHeight(i10);
        }
    }

    public f0(Context context) {
        this(context, null);
    }

    private n getEmojiTextViewHelper() {
        if (this.f1768s == null) {
            this.f1768s = new n(this);
        }
        return this.f1768s;
    }

    private void q() {
        Future future = this.f1771v;
        if (future != null) {
            try {
                this.f1771v = null;
                androidx.appcompat.app.g0.a(future.get());
                androidx.core.widget.j.m(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f1765p;
        if (eVar != null) {
            eVar.b();
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (p1.f1903b) {
            return getSuperCaller().d();
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            return e0Var.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (p1.f1903b) {
            return getSuperCaller().i();
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            return e0Var.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (p1.f1903b) {
            return getSuperCaller().k();
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            return e0Var.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (p1.f1903b) {
            return getSuperCaller().b();
        }
        e0 e0Var = this.f1766q;
        return e0Var != null ? e0Var.h() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (p1.f1903b) {
            return getSuperCaller().h() == 1 ? 1 : 0;
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            return e0Var.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.j.p(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return androidx.core.widget.j.b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return androidx.core.widget.j.c(this);
    }

    a getSuperCaller() {
        if (this.f1770u == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                this.f1770u = new c();
            } else if (i10 >= 26) {
                this.f1770u = new b();
            }
        }
        return this.f1770u;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f1765p;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f1765p;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1766q.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1766q.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        q();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        d0 d0Var;
        return (Build.VERSION.SDK_INT >= 28 || (d0Var = this.f1767r) == null) ? getSuperCaller().c() : d0Var.a();
    }

    public d4.m.a getTextMetricsParamsCompat() {
        return androidx.core.widget.j.f(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1766q.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        q();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        e0 e0Var = this.f1766q;
        if (e0Var == null || p1.f1903b || !e0Var.l()) {
            return;
        }
        this.f1766q.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (p1.f1903b) {
            getSuperCaller().g(i10, i11, i12, i13);
            return;
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
        if (p1.f1903b) {
            getSuperCaller().a(iArr, i10);
            return;
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (p1.f1903b) {
            getSuperCaller().l(i10);
            return;
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f1765p;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.f1765p;
        if (eVar != null) {
            eVar.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.j.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i10);
        } else {
            androidx.core.widget.j.j(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i10);
        } else {
            androidx.core.widget.j.k(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        androidx.core.widget.j.l(this, i10);
    }

    public void setPrecomputedText(d4.m mVar) {
        androidx.core.widget.j.m(this, mVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f1765p;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f1765p;
        if (eVar != null) {
            eVar.j(mode);
        }
    }

    @Override // androidx.core.widget.n
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1766q.w(colorStateList);
        this.f1766q.b();
    }

    @Override // androidx.core.widget.n
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1766q.x(mode);
        this.f1766q.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        d0 d0Var;
        if (Build.VERSION.SDK_INT >= 28 || (d0Var = this.f1767r) == null) {
            getSuperCaller().e(textClassifier);
        } else {
            d0Var.b(textClassifier);
        }
    }

    public void setTextFuture(Future<d4.m> future) {
        this.f1771v = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(d4.m.a aVar) {
        androidx.core.widget.j.o(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (p1.f1903b) {
            super.setTextSize(i10, f10);
            return;
        }
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.A(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i10) {
        if (this.f1769t) {
            return;
        }
        Typeface typefaceA = (typeface == null || i10 <= 0) ? null : u3.l.a(getContext(), typeface, i10);
        this.f1769t = true;
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.f1769t = false;
        }
    }

    public f0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public f0(Context context, AttributeSet attributeSet, int i10) {
        super(b1.b(context), attributeSet, i10);
        this.f1769t = false;
        this.f1770u = null;
        a1.a(this, getContext());
        e eVar = new e(this);
        this.f1765p = eVar;
        eVar.e(attributeSet, i10);
        e0 e0Var = new e0(this);
        this.f1766q = e0Var;
        e0Var.m(attributeSet, i10);
        e0Var.b();
        this.f1767r = new d0(this);
        getEmojiTextViewHelper().b(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? SpinnerResourceBridge.load(context, i10) : null, i11 != 0 ? SpinnerResourceBridge.load(context, i11) : null, i12 != 0 ? SpinnerResourceBridge.load(context, i12) : null, i13 != 0 ? SpinnerResourceBridge.load(context, i13) : null);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? SpinnerResourceBridge.load(context, i10) : null, i11 != 0 ? SpinnerResourceBridge.load(context, i11) : null, i12 != 0 ? SpinnerResourceBridge.load(context, i12) : null, i13 != 0 ? SpinnerResourceBridge.load(context, i13) : null);
        e0 e0Var = this.f1766q;
        if (e0Var != null) {
            e0Var.p();
        }
    }
}
