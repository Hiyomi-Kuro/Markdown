package s7;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.app.g0;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.g;
import androidx.vectordrawable.graphics.drawable.e;
import com.google.android.material.internal.k;
import com.google.android.material.internal.m;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p7.d;
import p7.h;
import p7.j;
import w7.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b extends g {
    private static final int N = p7.i.f16307j;
    private static final int[] O = {p7.a.I};
    private static final int[] P;
    private static final int[][] Q;
    private static final int R;
    private Drawable A;
    private Drawable B;
    private boolean C;
    ColorStateList D;
    ColorStateList E;
    private PorterDuff.Mode F;
    private int G;
    private int[] H;
    private boolean I;
    private CharSequence J;
    private CompoundButton.OnCheckedChangeListener K;
    private final e L;
    private final androidx.vectordrawable.graphics.drawable.b M;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final LinkedHashSet f18273t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final LinkedHashSet f18274u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f18275v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f18276w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f18277x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18278y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f18279z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends androidx.vectordrawable.graphics.drawable.b {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = b.this.D;
            if (colorStateList != null) {
                v3.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            b bVar = b.this;
            ColorStateList colorStateList = bVar.D;
            if (colorStateList != null) {
                v3.a.n(drawable, colorStateList.getColorForState(bVar.H, b.this.D.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: s7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class C0338b extends View.BaseSavedState {
        public static final Parcelable.Creator<C0338b> CREATOR = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f18281p;

        /* JADX INFO: renamed from: s7.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0338b createFromParcel(Parcel parcel) {
                return new C0338b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0338b[] newArray(int i10) {
                return new C0338b[i10];
            }
        }

        /* synthetic */ C0338b(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String a() {
            int i10 = this.f18281p;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f18281p));
        }

        C0338b(Parcelable parcelable) {
            super(parcelable);
        }

        private C0338b(Parcel parcel) {
            super(parcel);
            this.f18281p = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = p7.a.H;
        P = new int[]{i10};
        Q = new int[][]{new int[]{android.R.attr.state_enabled, i10}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
        R = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p7.a.f16164c);
    }

    private boolean c(e1 e1Var) {
        return e1Var.n(j.U2, 0) == R && e1Var.n(j.V2, 0) == 0;
    }

    private void e() {
        this.A = c.b(this.A, this.D, androidx.core.widget.c.c(this));
        this.B = c.b(this.B, this.E, this.F);
        g();
        h();
        super.setButtonDrawable(c.a(this.A, this.B));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.J != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        e eVar;
        if (this.C) {
            e eVar2 = this.L;
            if (eVar2 != null) {
                eVar2.g(this.M);
                this.L.c(this.M);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.A;
                if (!(drawable instanceof AnimatedStateListDrawable) || (eVar = this.L) == null) {
                    return;
                }
                ((AnimatedStateListDrawable) drawable).addTransition(p7.e.f16231b, p7.e.P, eVar, false);
                ((AnimatedStateListDrawable) this.A).addTransition(p7.e.f16237h, p7.e.P, this.L, false);
            }
        }
    }

    private String getButtonStateDescription() {
        int i10 = this.G;
        if (i10 == 1) {
            return getResources().getString(h.f16282h);
        }
        return i10 == 0 ? getResources().getString(h.f16284j) : getResources().getString(h.f16283i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f18275v == null) {
            int[][] iArr = Q;
            int[] iArr2 = new int[iArr.length];
            int iD = u7.a.d(this, p7.a.f16166e);
            int iD2 = u7.a.d(this, p7.a.f16168g);
            int iD3 = u7.a.d(this, p7.a.f16172k);
            int iD4 = u7.a.d(this, p7.a.f16169h);
            iArr2[0] = u7.a.j(iD3, iD2, 1.0f);
            iArr2[1] = u7.a.j(iD3, iD, 1.0f);
            iArr2[2] = u7.a.j(iD3, iD4, 0.54f);
            iArr2[3] = u7.a.j(iD3, iD4, 0.38f);
            iArr2[4] = u7.a.j(iD3, iD4, 0.38f);
            this.f18275v = new ColorStateList(iArr, iArr2);
        }
        return this.f18275v;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.D;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.A;
        if (drawable != null && (colorStateList2 = this.D) != null) {
            v3.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.B;
        if (drawable2 == null || (colorStateList = this.E) == null) {
            return;
        }
        v3.a.o(drawable2, colorStateList);
    }

    private void i() {
    }

    public boolean d() {
        return this.f18278y;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.A;
    }

    public Drawable getButtonIconDrawable() {
        return this.B;
    }

    public ColorStateList getButtonIconTintList() {
        return this.E;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.F;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.D;
    }

    public int getCheckedState() {
        return this.G;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f18279z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.G == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f18276w && this.D == null && this.E == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, O);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, P);
        }
        this.H = c.d(iArrOnCreateDrawableState);
        i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f18277x || !TextUtils.isEmpty(getText()) || (drawableA = androidx.core.widget.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (m.e(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            v3.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f18279z));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0338b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0338b c0338b = (C0338b) parcelable;
        super.onRestoreInstanceState(c0338b.getSuperState());
        setCheckedState(c0338b.f18281p);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C0338b c0338b = new C0338b(super.onSaveInstanceState());
        c0338b.f18281p = getCheckedState();
        return c0338b;
    }

    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(i.a.b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.B = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(i.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.E == colorStateList) {
            return;
        }
        this.E = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.F == mode) {
            return;
        }
        this.F = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.D == colorStateList) {
            return;
        }
        this.D = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f18277x = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        AutofillManager autofillManagerA;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.G != i10) {
            this.G = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            f();
            if (this.I) {
                return;
            }
            this.I = true;
            LinkedHashSet linkedHashSet = this.f18274u;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    g0.a(it.next());
                    throw null;
                }
            }
            if (this.G != 2 && (onCheckedChangeListener = this.K) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerA = l1.b.a(getContext().getSystemService(l1.a.a()))) != null) {
                autofillManagerA.notifyValueChanged(this);
            }
            this.I = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f18279z = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f18278y == z10) {
            return;
        }
        this.f18278y = z10;
        refreshDrawableState();
        Iterator it = this.f18273t.iterator();
        if (it.hasNext()) {
            g0.a(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.K = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.J = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f18276w = z10;
        if (z10) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i10) {
        super(i8.a.c(context, attributeSet, i10, N), attributeSet, i10);
        int i11 = N;
        this.f18273t = new LinkedHashSet();
        this.f18274u = new LinkedHashSet();
        this.L = e.a(getContext(), d.f16224e);
        this.M = new a();
        Context context2 = getContext();
        this.A = androidx.core.widget.c.a(this);
        this.D = getSuperButtonTintList();
        setSupportButtonTintList(null);
        e1 e1VarJ = k.j(context2, attributeSet, j.T2, i10, i11, new int[0]);
        this.B = e1VarJ.g(j.W2);
        if (this.A != null && k.g(context2) && c(e1VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.A = i.a.b(context2, d.f16223d);
            this.C = true;
            if (this.B == null) {
                this.B = i.a.b(context2, d.f16225f);
            }
        }
        this.E = c8.c.b(context2, e1VarJ, j.X2);
        this.F = m.f(e1VarJ.k(j.Y2, -1), PorterDuff.Mode.SRC_IN);
        this.f18276w = e1VarJ.a(j.f16341d3, false);
        this.f18277x = e1VarJ.a(j.Z2, true);
        this.f18278y = e1VarJ.a(j.f16333c3, false);
        this.f18279z = e1VarJ.p(j.f16325b3);
        if (e1VarJ.s(j.f16317a3)) {
            setCheckedState(e1VarJ.k(j.f16317a3, 0));
        }
        e1VarJ.w();
        e();
    }

    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.A = drawable;
        this.C = false;
        e();
    }
}
