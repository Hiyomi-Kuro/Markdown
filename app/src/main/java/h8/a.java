package h8;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.f0;
import c8.b;
import c8.c;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends f0 {
    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private void r(Resources.Theme theme, int i10) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i10, j.f16421n3);
        int iV = v(getContext(), typedArrayObtainStyledAttributes, j.f16437p3, j.f16445q3);
        typedArrayObtainStyledAttributes.recycle();
        if (iV >= 0) {
            setLineHeight(iV);
        }
    }

    private static boolean s(Context context) {
        return b.b(context, p7.a.J, true);
    }

    private static int t(Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, j.f16453r3, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(j.f16461s3, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private void u(AttributeSet attributeSet, int i10, int i11) {
        int iT;
        Context context = getContext();
        if (s(context)) {
            Resources.Theme theme = context.getTheme();
            if (w(context, theme, attributeSet, i10, i11) || (iT = t(theme, attributeSet, i10, i11)) == -1) {
                return;
            }
            r(theme, iT);
        }
    }

    private static int v(Context context, TypedArray typedArray, int... iArr) {
        int iC = -1;
        for (int i10 = 0; i10 < iArr.length && iC < 0; i10++) {
            iC = c.c(context, typedArray, iArr[i10], -1);
        }
        return iC;
    }

    private static boolean w(Context context, Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, j.f16453r3, i10, i11);
        int iV = v(context, typedArrayObtainStyledAttributes, j.f16469t3, j.f16477u3);
        typedArrayObtainStyledAttributes.recycle();
        return iV != -1;
    }

    @Override // androidx.appcompat.widget.f0, android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (s(context)) {
            r(context.getTheme(), i10);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(i8.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        u(attributeSet, i10, 0);
    }
}
