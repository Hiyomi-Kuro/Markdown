package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {
    private l3.a A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3329y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f3330z;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void p(l3.e eVar, int i10, boolean z10) {
        this.f3330z = i10;
        if (z10) {
            int i11 = this.f3329y;
            if (i11 == 5) {
                this.f3330z = 1;
            } else if (i11 == 6) {
                this.f3330z = 0;
            }
        } else {
            int i12 = this.f3329y;
            if (i12 == 5) {
                this.f3330z = 0;
            } else if (i12 == 6) {
                this.f3330z = 1;
            }
        }
        if (eVar instanceof l3.a) {
            ((l3.a) eVar).A1(this.f3330z);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.A.u1();
    }

    public int getMargin() {
        return this.A.w1();
    }

    public int getType() {
        return this.f3329y;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.A = new l3.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f3670n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.D1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.C1) {
                    this.A.z1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == h.E1) {
                    this.A.B1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f3422s = this.A;
        o();
    }

    @Override // androidx.constraintlayout.widget.b
    public void j(l3.e eVar, boolean z10) {
        p(eVar, this.f3329y, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.A.z1(z10);
    }

    public void setDpMargin(int i10) {
        this.A.B1((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.A.B1(i10);
    }

    public void setType(int i10) {
        this.f3329y = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
