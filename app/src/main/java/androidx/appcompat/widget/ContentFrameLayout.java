package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TypedValue f1561p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TypedValue f1562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TypedValue f1563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TypedValue f1564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TypedValue f1565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TypedValue f1566u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Rect f1567v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f1568w;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void a(int i10, int i11, int i12, int i13) {
        this.f1567v.set(i10, i11, i12, i13);
        if (f4.u0.T(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1565t == null) {
            this.f1565t = new TypedValue();
        }
        return this.f1565t;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1566u == null) {
            this.f1566u = new TypedValue();
        }
        return this.f1566u;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1563r == null) {
            this.f1563r = new TypedValue();
        }
        return this.f1563r;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1564s == null) {
            this.f1564s = new TypedValue();
        }
        return this.f1564s;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1561p == null) {
            this.f1561p = new TypedValue();
        }
        return this.f1561p;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1562q == null) {
            this.f1562q = new TypedValue();
        }
        return this.f1562q;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f1568w;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f1568w;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    private static int resolveMeasureValue(TypedValue value, DisplayMetrics metrics, boolean width) {
        if (value == null) return 0;
        if (value.type == TypedValue.TYPE_DIMENSION) return (int) value.getDimension(metrics);
        if (value.type == TypedValue.TYPE_FRACTION) {
            int base = width ? metrics.widthPixels : metrics.heightPixels;
            return (int) value.getFraction(base, base);
        }
        return 0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthSpec, int heightSpec) {
        DisplayMetrics metrics = getContext().getResources().getDisplayMetrics();
        boolean portrait = metrics.widthPixels < metrics.heightPixels;
        int widthMode = View.MeasureSpec.getMode(widthSpec);
        boolean fixedWidth = false;
        if (widthMode == View.MeasureSpec.AT_MOST) {
            int width = resolveMeasureValue(portrait ? f1564s : f1563r, metrics, true);
            if (width > 0) {
                widthSpec = View.MeasureSpec.makeMeasureSpec(Math.min(
                        width - f1567v.left - f1567v.right, View.MeasureSpec.getSize(widthSpec)),
                        View.MeasureSpec.EXACTLY);
                fixedWidth = true;
            }
        }
        if (View.MeasureSpec.getMode(heightSpec) == View.MeasureSpec.AT_MOST) {
            int height = resolveMeasureValue(portrait ? f1565t : f1566u, metrics, false);
            if (height > 0) {
                heightSpec = View.MeasureSpec.makeMeasureSpec(Math.min(
                        height - f1567v.top - f1567v.bottom, View.MeasureSpec.getSize(heightSpec)),
                        View.MeasureSpec.EXACTLY);
            }
        }
        super.onMeasure(widthSpec, heightSpec);
        if (!fixedWidth && widthMode == View.MeasureSpec.AT_MOST) {
            int minWidth = resolveMeasureValue(portrait ? f1562q : f1561p, metrics, true);
            if (minWidth > 0) minWidth -= f1567v.left + f1567v.right;
            if (getMeasuredWidth() < minWidth) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(minWidth, View.MeasureSpec.EXACTLY), heightSpec);
            }
        }
    }

    public void setAttachListener(a aVar) {
        this.f1568w = aVar;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1567v = new Rect();
    }
}
