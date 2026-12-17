package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int[] f3419p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f3420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Context f3421r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected l3.i f3422s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f3423t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected String f3424u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected String f3425v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View[] f3426w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected HashMap f3427x;

    public b(Context context) {
        super(context);
        this.f3419p = new int[32];
        this.f3423t = false;
        this.f3426w = null;
        this.f3427x = new HashMap();
        this.f3421r = context;
        i(null);
    }

    private void a(String str) {
        if (str == null || str.length() == 0 || this.f3421r == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iH = h(strTrim);
        if (iH != 0) {
            this.f3427x.put(Integer.valueOf(iH), strTrim);
            b(iH);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f3420q + 1;
        int[] iArr = this.f3419p;
        if (i11 > iArr.length) {
            this.f3419p = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f3419p;
        int i12 = this.f3420q;
        iArr2[i12] = i10;
        this.f3420q = i12 + 1;
    }

    private void c(String str) {
        if (str == null || str.length() == 0 || this.f3421r == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).f3348c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    b(childAt.getId());
                }
            }
        }
    }

    private int g(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f3421r.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int h(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iG = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objG = constraintLayout.g(0, str);
            if (objG instanceof Integer) {
                iG = ((Integer) objG).intValue();
            }
        }
        if (iG == 0 && constraintLayout != null) {
            iG = g(constraintLayout, str);
        }
        if (iG == 0) {
            try {
                iG = g.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iG == 0 ? this.f3421r.getResources().getIdentifier(str, "id", this.f3421r.getPackageName()) : iG;
    }

    protected void d() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        e((ConstraintLayout) parent);
    }

    protected void e(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f3420q; i10++) {
            View viewI = constraintLayout.i(this.f3419p[i10]);
            if (viewI != null) {
                viewI.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewI.setTranslationZ(viewI.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void f(ConstraintLayout constraintLayout) {
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f3419p, this.f3420q);
    }

    protected void i(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f3670n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.G1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f3424u = string;
                    setIds(string);
                } else if (index == h.H1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f3425v = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public abstract void j(l3.e eVar, boolean z10);

    public void k(ConstraintLayout constraintLayout) {
    }

    public void l(ConstraintLayout constraintLayout) {
    }

    public void m(ConstraintLayout constraintLayout) {
    }

    public void n(ConstraintLayout constraintLayout) {
        String str;
        int iG;
        if (isInEditMode()) {
            setIds(this.f3424u);
        }
        l3.i iVar = this.f3422s;
        if (iVar == null) {
            return;
        }
        iVar.c();
        for (int i10 = 0; i10 < this.f3420q; i10++) {
            int i11 = this.f3419p[i10];
            View viewI = constraintLayout.i(i11);
            if (viewI == null && (iG = g(constraintLayout, (str = (String) this.f3427x.get(Integer.valueOf(i11))))) != 0) {
                this.f3419p[i10] = iG;
                this.f3427x.put(Integer.valueOf(iG), str);
                viewI = constraintLayout.i(iG);
            }
            if (viewI != null) {
                this.f3422s.a(constraintLayout.p(viewI));
            }
        }
        this.f3422s.b(constraintLayout.f3333r);
    }

    public void o() {
        if (this.f3422s == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f3386v0 = (l3.e) this.f3422s;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3424u;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f3425v;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f3423t) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f3424u = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f3420q = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                a(str.substring(i10));
                return;
            } else {
                a(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f3425v = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f3420q = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                c(str.substring(i10));
                return;
            } else {
                c(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f3424u = null;
        this.f3420q = 0;
        for (int i10 : iArr) {
            b(i10);
        }
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f3424u == null) {
            b(i10);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3419p = new int[32];
        this.f3423t = false;
        this.f3426w = null;
        this.f3427x = new HashMap();
        this.f3421r = context;
        i(attributeSet);
    }
}
