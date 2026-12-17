package b8;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.v;
import androidx.core.widget.c;
import com.google.android.material.internal.k;
import p7.i;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends v {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f6280v = i.f16308k;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int[][] f6281w = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f6282t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6283u;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p7.a.F);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f6282t == null) {
            int iD = u7.a.d(this, p7.a.f16166e);
            int iD2 = u7.a.d(this, p7.a.f16169h);
            int iD3 = u7.a.d(this, p7.a.f16172k);
            int[][] iArr = f6281w;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = u7.a.j(iD3, iD, 1.0f);
            iArr2[1] = u7.a.j(iD3, iD2, 0.54f);
            iArr2[2] = u7.a.j(iD3, iD2, 0.38f);
            iArr2[3] = u7.a.j(iD3, iD2, 0.38f);
            this.f6282t = new ColorStateList(iArr, iArr2);
        }
        return this.f6282t;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f6283u && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f6283u = z10;
        if (z10) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(i8.a.c(context, attributeSet, i10, f6280v), attributeSet, i10);
        int i11 = f6280v;
        Context context2 = getContext();
        TypedArray typedArrayI = k.i(context2, attributeSet, j.f16365g3, i10, i11, new int[0]);
        if (typedArrayI.hasValue(j.f16373h3)) {
            c.d(this, c8.c.a(context2, typedArrayI, j.f16373h3));
        }
        this.f6283u = typedArrayI.getBoolean(j.f16381i3, false);
        typedArrayI.recycle();
    }
}
