package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f1760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f1761c;

    private e1(Context context, TypedArray typedArray) {
        this.f1759a = context;
        this.f1760b = typedArray;
    }

    public static e1 t(Context context, int i10, int[] iArr) {
        return new e1(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static e1 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new e1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static e1 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new e1(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f1760b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f1760b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f1760b.hasValue(i10) || (resourceId = this.f1760b.getResourceId(i10, 0)) == 0 || (colorStateListA = migration.probe.alias.__NativeAliasRootI.a(this.f1759a, resourceId)) == null) ? this.f1760b.getColorStateList(i10) : colorStateListA;
    }

    public float d(int i10, float f10) {
        return this.f1760b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f1760b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f1760b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        return (!this.f1760b.hasValue(i10) || (resourceId = this.f1760b.getResourceId(i10, 0)) == 0) ? this.f1760b.getDrawable(i10) : SpinnerResourceBridge.load(this.f1759a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f1760b.hasValue(i10) || (resourceId = this.f1760b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return k.b().d(this.f1759a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f1760b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, t3.h.e eVar) {
        int resourceId = this.f1760b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1761c == null) {
            this.f1761c = new TypedValue();
        }
        return t3.h.h(this.f1759a, resourceId, this.f1761c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f1760b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f1760b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f1760b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f1760b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f1760b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f1760b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f1760b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f1760b;
    }

    public boolean s(int i10) {
        return this.f1760b.hasValue(i10);
    }

    public void w() {
        this.f1760b.recycle();
    }
}
