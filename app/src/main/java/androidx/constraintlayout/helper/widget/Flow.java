package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.j;
import l3.e;
import l3.g;
import l3.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends j {
    private g A;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.j, androidx.constraintlayout.widget.b
    protected void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.A = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f3670n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.f3679o1) {
                    this.A.D2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.f3688p1) {
                    this.A.I1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f3778z1) {
                    this.A.N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.A1) {
                    this.A.K1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f3697q1) {
                    this.A.L1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f3706r1) {
                    this.A.O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f3715s1) {
                    this.A.M1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.f3724t1) {
                    this.A.J1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.Z1) {
                    this.A.I2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.P1) {
                    this.A.x2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.Y1) {
                    this.A.H2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.J1) {
                    this.A.r2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.R1) {
                    this.A.z2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.L1) {
                    this.A.t2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.T1) {
                    this.A.B2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.N1) {
                    this.A.v2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.I1) {
                    this.A.q2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.Q1) {
                    this.A.y2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.K1) {
                    this.A.s2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.S1) {
                    this.A.A2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.W1) {
                    this.A.F2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.M1) {
                    this.A.u2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == h.V1) {
                    this.A.E2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == h.O1) {
                    this.A.w2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.X1) {
                    this.A.G2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.U1) {
                    this.A.C2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f3422s = this.A;
        o();
    }

    @Override // androidx.constraintlayout.widget.b
    public void j(e eVar, boolean z10) {
        this.A.t1(z10);
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    protected void onMeasure(int i10, int i11) {
        p(this.A, i10, i11);
    }

    @Override // androidx.constraintlayout.widget.j
    public void p(l lVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (lVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            lVar.C1(mode, size, mode2, size2);
            setMeasuredDimension(lVar.x1(), lVar.w1());
        }
    }

    public void setFirstHorizontalBias(float f10) {
        this.A.q2(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.A.r2(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.A.s2(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.A.t2(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.A.u2(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.A.v2(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.A.w2(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.A.x2(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.A.y2(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.A.z2(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.A.A2(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.A.B2(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.A.C2(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.A.D2(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.A.I1(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.A.J1(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.A.L1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.A.M1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.A.O1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.A.E2(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.A.F2(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.A.G2(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.A.H2(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.A.I2(i10);
        requestLayout();
    }
}
