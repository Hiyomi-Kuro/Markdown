/*
 * Copyright (C) 2014 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 extends ViewGroup {
    private int A;
    private int B;
    private int C;
    private int D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1923p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1924q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1925r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1926s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1927t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1928u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1929v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1930w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f1931x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int[] f1932y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f1933z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i10, int i11) {
            super(i10, i11);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public r0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void i(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i13 = 0;
        while (i13 < i10) {
            View viewQ = q(i13);
            if (viewQ.getVisibility() != 8) {
                a aVar = (a) viewQ.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i14 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = viewQ.getMeasuredWidth();
                    i12 = i11;
                    measureChildWithMargins(viewQ, i12, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i14;
                } else {
                    i12 = i11;
                }
            } else {
                i12 = i11;
            }
            i13++;
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void j(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i13 = 0;
        while (i13 < i10) {
            View viewQ = q(i13);
            if (viewQ.getVisibility() != 8) {
                a aVar = (a) viewQ.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i14 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = viewQ.getMeasuredHeight();
                    i12 = i11;
                    measureChildWithMargins(viewQ, iMakeMeasureSpec, 0, i12, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i14;
                } else {
                    i12 = i11;
                }
            } else {
                i12 = i11;
            }
            i13++;
            i11 = i12;
        }
    }

    private void y(View view, int i10, int i11, int i12, int i13) {
        view.layout(i10, i11, i12 + i10, i13 + i11);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void e(Canvas canvas) {
        int right;
        int left;
        int i10;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = p1.b(this);
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View viewQ = q(i11);
            if (viewQ != null && viewQ.getVisibility() != 8 && r(i11)) {
                a aVar = (a) viewQ.getLayoutParams();
                h(canvas, zB ? viewQ.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (viewQ.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.A);
            }
        }
        if (r(virtualChildCount)) {
            View viewQ2 = q(virtualChildCount - 1);
            if (viewQ2 != null) {
                a aVar2 = (a) viewQ2.getLayoutParams();
                if (zB) {
                    left = viewQ2.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i10 = this.A;
                    right = left - i10;
                } else {
                    right = viewQ2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i10 = this.A;
                right = left - i10;
            }
            h(canvas, right);
        }
    }

    void f(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i10 = 0; i10 < virtualChildCount; i10++) {
            View viewQ = q(i10);
            if (viewQ != null && viewQ.getVisibility() != 8 && r(i10)) {
                g(canvas, (viewQ.getTop() - ((LinearLayout.LayoutParams) ((a) viewQ.getLayoutParams())).topMargin) - this.B);
            }
        }
        if (r(virtualChildCount)) {
            View viewQ2 = q(virtualChildCount - 1);
            g(canvas, viewQ2 == null ? (getHeight() - getPaddingBottom()) - this.B : viewQ2.getBottom() + ((LinearLayout.LayoutParams) ((a) viewQ2.getLayoutParams())).bottomMargin);
        }
    }

    void g(Canvas canvas, int i10) {
        this.f1933z.setBounds(getPaddingLeft() + this.D, i10, (getWidth() - getPaddingRight()) - this.D, this.B + i10);
        this.f1933z.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f1924q < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f1924q;
        if (childCount <= i11) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f1924q == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f1925r;
        if (this.f1926s == 1 && (i10 = this.f1927t & 112) != 48) {
            if (i10 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f1928u) / 2;
            } else if (i10 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1928u;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1924q;
    }

    public Drawable getDividerDrawable() {
        return this.f1933z;
    }

    public int getDividerPadding() {
        return this.D;
    }

    public int getDividerWidth() {
        return this.A;
    }

    public int getGravity() {
        return this.f1927t;
    }

    public int getOrientation() {
        return this.f1926s;
    }

    public int getShowDividers() {
        return this.C;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1929v;
    }

    void h(Canvas canvas, int i10) {
        this.f1933z.setBounds(i10, getPaddingTop() + this.D, this.A + i10, (getHeight() - getPaddingBottom()) - this.D);
        this.f1933z.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i10 = this.f1926s;
        if (i10 == 0) {
            return new a(-2, -2);
        }
        if (i10 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    int n(View view, int i10) {
        return 0;
    }

    int o(View view) {
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f1933z == null) {
            return;
        }
        if (this.f1926s == 1) {
            f(canvas);
        } else {
            e(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f1926s == 1) {
            t(i10, i11, i12, i13);
        } else {
            s(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f1926s == 1) {
            x(i10, i11);
        } else {
            v(i10, i11);
        }
    }

    int p(View view) {
        return 0;
    }

    View q(int i10) {
        return getChildAt(i10);
    }

    protected boolean r(int i10) {
        if (i10 == 0) {
            return (this.C & 1) != 0;
        }
        if (i10 == getChildCount()) {
            return (this.C & 4) != 0;
        }
        if ((this.C & 2) != 0) {
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    void s(int left, int top, int right, int bottom) {
        boolean rtl = p1.b(this);
        int topPadding = getPaddingTop();
        int height = bottom - top;
        int bottomEdge = height - getPaddingBottom();
        int availableHeight = height - topPadding - getPaddingBottom();
        int count = getVirtualChildCount();
        int gravity = this.f1927t;
        int vertical = gravity & 112;
        int horizontal = f4.s.b(gravity & 8388615, f4.u0.D(this));
        int x = getPaddingLeft();
        if (horizontal == 5) {
            x += right - left - this.f1928u;
        } else if (horizontal == 1) {
            x += ((right - left) - this.f1928u) / 2;
        }
        for (int step = 0; step < count; step++) {
            int index = rtl ? count - 1 - step : step;
            View child = q(index);
            if (child == null) {
                x += w(index);
                continue;
            }
            if (child.getVisibility() == View.GONE) continue;
            int width = child.getMeasuredWidth();
            int childHeight = child.getMeasuredHeight();
            a lp = (a) child.getLayoutParams();
            int baseline = this.f1923p && ((LinearLayout.LayoutParams) lp).height != -1 ? child.getBaseline() : -1;
            int childGravity = ((LinearLayout.LayoutParams) lp).gravity;
            int y = topPadding;
            switch ((childGravity < 0 ? vertical : childGravity) & 112) {
                case 16:
                    y += (availableHeight - childHeight) / 2 + ((LinearLayout.LayoutParams) lp).topMargin;
                    y -= ((LinearLayout.LayoutParams) lp).bottomMargin;
                    break;
                case 48:
                    y += ((LinearLayout.LayoutParams) lp).topMargin;
                    if (baseline != -1) y += this.f1931x[1] - baseline;
                    break;
                case 80:
                    y = bottomEdge - childHeight - ((LinearLayout.LayoutParams) lp).bottomMargin;
                    if (baseline != -1) y -= this.f1932y[2] - (childHeight - baseline);
                    break;
            }
            if (r(index)) x += this.A;
            int childLeft = x + ((LinearLayout.LayoutParams) lp).leftMargin;
            y(child, o(child) + childLeft, y, width, childHeight);
            x = childLeft + ((LinearLayout.LayoutParams) lp).rightMargin + width + p(child);
            step += n(child, index);
        }
    }

    void t(int left, int top, int right, int bottom) {
        int leftPadding = getPaddingLeft();
        int width = right - left;
        int rightEdge = width - getPaddingRight();
        int availableWidth = width - leftPadding - getPaddingRight();
        int count = getVirtualChildCount();
        int gravity = this.f1927t;
        int vertical = gravity & 112;
        int horizontal = gravity & 8388615;
        int y = getPaddingTop();
        if (vertical == 80) {
            y += bottom - top - this.f1928u;
        } else if (vertical == 16) {
            y += ((bottom - top) - this.f1928u) / 2;
        }
        for (int index = 0; index < count; index++) {
            View child = q(index);
            if (child == null) {
                y += w(index);
                continue;
            }
            if (child.getVisibility() == View.GONE) continue;
            int childWidth = child.getMeasuredWidth();
            int childHeight = child.getMeasuredHeight();
            a lp = (a) child.getLayoutParams();
            int childGravity = ((LinearLayout.LayoutParams) lp).gravity;
            int x;
            switch (f4.s.b(childGravity < 0 ? horizontal : childGravity, f4.u0.D(this)) & 7) {
                case 1:
                    x = leftPadding + (availableWidth - childWidth) / 2
                            + ((LinearLayout.LayoutParams) lp).leftMargin - ((LinearLayout.LayoutParams) lp).rightMargin;
                    break;
                case 5:
                    x = rightEdge - childWidth - ((LinearLayout.LayoutParams) lp).rightMargin;
                    break;
                default:
                    x = leftPadding + ((LinearLayout.LayoutParams) lp).leftMargin;
            }
            if (r(index)) y += this.B;
            y += ((LinearLayout.LayoutParams) lp).topMargin;
            y(child, x, y + o(child), childWidth, childHeight);
            y += childHeight + ((LinearLayout.LayoutParams) lp).bottomMargin + p(child);
            index += n(child, index);
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.f1923p = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.f1924q = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f1933z) {
            return;
        }
        this.f1933z = drawable;
        if (drawable != null) {
            this.A = drawable.getIntrinsicWidth();
            this.B = drawable.getIntrinsicHeight();
        } else {
            this.A = 0;
            this.B = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.D = i10;
    }

    public void setGravity(int i10) {
        if (this.f1927t != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f1927t = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.f1927t;
        if ((8388615 & i12) != i11) {
            this.f1927t = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.f1930w = z10;
    }

    public void setOrientation(int i10) {
        if (this.f1926s != i10) {
            this.f1926s = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.C) {
            requestLayout();
        }
        this.C = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.f1927t;
        if ((i12 & 112) != i11) {
            this.f1927t = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.f1929v = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    void u(View view, int i10, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    /* JADX WARN: Code duplicated, block: B:203:0x0460  */
    // Measurement adapted from AndroidX LinearLayoutCompat, revision f2e05c341382db64d127118a13451dcaa554b702.
    void v(int widthMeasureSpec, int heightMeasureSpec) {
        f1928u = 0;
        int maxHeight = 0;
        int childState = 0;
        int alternativeMaxHeight = 0;
        int weightedMaxHeight = 0;
        boolean allFillParent = true;
        float totalWeight = 0;

        final int count = getVirtualChildCount();

        final int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        final int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);

        boolean matchHeight = false;
        boolean skippedMeasure = false;

        if (f1931x == null || f1932y == null) {
            f1931x = new int[4];
            f1932y = new int[4];
        }

        final int[] maxAscent = f1931x;
        final int[] maxDescent = f1932y;

        maxAscent[0] = maxAscent[1] = maxAscent[2] = maxAscent[3] = -1;
        maxDescent[0] = maxDescent[1] = maxDescent[2] = maxDescent[3] = -1;

        final boolean baselineAligned = f1923p;
        final boolean useLargestChild = f1930w;

        final boolean isExactly = widthMode == View.MeasureSpec.EXACTLY;

        int largestChildWidth = 0;

        for (int i = 0; i < count; ++i) {
            final View child = q(i);

            if (child == null) {
                f1928u += w(i);
                continue;
            }

            if (child.getVisibility() == GONE) {
                i += n(child, i);
                continue;
            }

            if (r(i)) {
                f1928u += A;
            }

            final a lp = (a)
                    child.getLayoutParams();

            totalWeight += lp.weight;

            if (widthMode == View.MeasureSpec.EXACTLY && lp.width == 0 && lp.weight > 0) {

                if (isExactly) {
                    f1928u += lp.leftMargin + lp.rightMargin;
                } else {
                    final int totalLength = f1928u;
                    f1928u = Math.max(totalLength, totalLength +
                            lp.leftMargin + lp.rightMargin);
                }

                if (baselineAligned) {
                    final int freeSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
                    child.measure(freeSpec, freeSpec);
                } else {
                    skippedMeasure = true;
                }
            } else {
                int oldWidth = Integer.MIN_VALUE;

                if (lp.width == 0 && lp.weight > 0) {

                    oldWidth = 0;
                    lp.width = LinearLayout.LayoutParams.WRAP_CONTENT;
                }

                u(child, i, widthMeasureSpec,
                        totalWeight == 0 ? f1928u : 0,
                        heightMeasureSpec, 0);

                if (oldWidth != Integer.MIN_VALUE) {
                    lp.width = oldWidth;
                }

                final int childWidth = child.getMeasuredWidth();
                if (isExactly) {
                    f1928u += childWidth + lp.leftMargin + lp.rightMargin +
                            p(child);
                } else {
                    final int totalLength = f1928u;
                    f1928u = Math.max(totalLength, totalLength + childWidth + lp.leftMargin +
                            lp.rightMargin + p(child));
                }

                if (useLargestChild) {
                    largestChildWidth = Math.max(childWidth, largestChildWidth);
                }
            }

            boolean matchHeightLocally = false;
            if (heightMode != View.MeasureSpec.EXACTLY && lp.height == LinearLayout.LayoutParams.MATCH_PARENT) {

                matchHeight = true;
                matchHeightLocally = true;
            }

            final int margin = lp.topMargin + lp.bottomMargin;
            final int childHeight = child.getMeasuredHeight() + margin;
            childState = View.combineMeasuredStates(childState, child.getMeasuredState());

            if (baselineAligned) {
                final int childBaseline = child.getBaseline();
                if (childBaseline != -1) {

                    final int gravity = (lp.gravity < 0 ? f1927t : lp.gravity)
                            & Gravity.VERTICAL_GRAVITY_MASK;
                    final int index = ((gravity >> Gravity.AXIS_Y_SHIFT)
                            & ~Gravity.AXIS_SPECIFIED) >> 1;

                    maxAscent[index] = Math.max(maxAscent[index], childBaseline);
                    maxDescent[index] = Math.max(maxDescent[index], childHeight - childBaseline);
                }
            }

            maxHeight = Math.max(maxHeight, childHeight);

            allFillParent = allFillParent && lp.height == LinearLayout.LayoutParams.MATCH_PARENT;
            if (lp.weight > 0) {

                weightedMaxHeight = Math.max(weightedMaxHeight,
                        matchHeightLocally ? margin : childHeight);
            } else {
                alternativeMaxHeight = Math.max(alternativeMaxHeight,
                        matchHeightLocally ? margin : childHeight);
            }

            i += n(child, i);
        }

        if (f1928u > 0 && r(count)) {
            f1928u += A;
        }

        if (maxAscent[1] != -1 ||
                maxAscent[0] != -1 ||
                maxAscent[2] != -1 ||
                maxAscent[3] != -1) {
            final int ascent = Math.max(maxAscent[3],
                    Math.max(maxAscent[0],
                            Math.max(maxAscent[1], maxAscent[2])));
            final int descent = Math.max(maxDescent[3],
                    Math.max(maxDescent[0],
                            Math.max(maxDescent[1], maxDescent[2])));
            maxHeight = Math.max(maxHeight, ascent + descent);
        }

        if (useLargestChild &&
                (widthMode == View.MeasureSpec.AT_MOST || widthMode == View.MeasureSpec.UNSPECIFIED)) {
            f1928u = 0;

            for (int i = 0; i < count; ++i) {
                final View child = q(i);

                if (child == null) {
                    f1928u += w(i);
                    continue;
                }

                if (child.getVisibility() == GONE) {
                    i += n(child, i);
                    continue;
                }

                final a lp = (a)
                        child.getLayoutParams();
                if (isExactly) {
                    f1928u += largestChildWidth + lp.leftMargin + lp.rightMargin +
                            p(child);
                } else {
                    final int totalLength = f1928u;
                    f1928u = Math.max(totalLength, totalLength + largestChildWidth +
                            lp.leftMargin + lp.rightMargin + p(child));
                }
            }
        }

        f1928u += getPaddingLeft() + getPaddingRight();

        int widthSize = f1928u;

        widthSize = Math.max(widthSize, getSuggestedMinimumWidth());

        int widthSizeAndState = View.resolveSizeAndState(widthSize, widthMeasureSpec, 0);
        widthSize = widthSizeAndState & View.MEASURED_SIZE_MASK;

        int delta = widthSize - f1928u;
        if (skippedMeasure || (delta != 0 && totalWeight > 0.0f)) {
            float weightSum = f1929v > 0.0f ? f1929v : totalWeight;

            maxAscent[0] = maxAscent[1] = maxAscent[2] = maxAscent[3] = -1;
            maxDescent[0] = maxDescent[1] = maxDescent[2] = maxDescent[3] = -1;
            maxHeight = -1;

            f1928u = 0;

            for (int i = 0; i < count; ++i) {
                final View child = q(i);

                if (child == null || child.getVisibility() == View.GONE) {
                    continue;
                }

                final a lp =
                        (a) child.getLayoutParams();

                float childExtra = lp.weight;
                if (childExtra > 0) {

                    int share = (int) (childExtra * delta / weightSum);
                    weightSum -= childExtra;
                    delta -= share;

                    final int childHeightMeasureSpec = getChildMeasureSpec(
                            heightMeasureSpec,
                            getPaddingTop() + getPaddingBottom() + lp.topMargin + lp.bottomMargin,
                            lp.height);

                    if ((lp.width != 0) || (widthMode != View.MeasureSpec.EXACTLY)) {

                        int childWidth = child.getMeasuredWidth() + share;
                        if (childWidth < 0) {
                            childWidth = 0;
                        }

                        child.measure(
                                View.MeasureSpec.makeMeasureSpec(childWidth, View.MeasureSpec.EXACTLY),
                                childHeightMeasureSpec);
                    } else {

                        child.measure(View.MeasureSpec.makeMeasureSpec(
                                        share > 0 ? share : 0, View.MeasureSpec.EXACTLY),
                                childHeightMeasureSpec);
                    }

                    childState = View.combineMeasuredStates(childState,
                            child.getMeasuredState() & View.MEASURED_STATE_MASK);
                }

                if (isExactly) {
                    f1928u += child.getMeasuredWidth() + lp.leftMargin + lp.rightMargin +
                            p(child);
                } else {
                    final int totalLength = f1928u;
                    f1928u = Math.max(totalLength, totalLength + child.getMeasuredWidth() +
                            lp.leftMargin + lp.rightMargin + p(child));
                }

                boolean matchHeightLocally = heightMode != View.MeasureSpec.EXACTLY &&
                        lp.height == LinearLayout.LayoutParams.MATCH_PARENT;

                final int margin = lp.topMargin + lp .bottomMargin;
                int childHeight = child.getMeasuredHeight() + margin;
                maxHeight = Math.max(maxHeight, childHeight);
                alternativeMaxHeight = Math.max(alternativeMaxHeight,
                        matchHeightLocally ? margin : childHeight);

                allFillParent = allFillParent && lp.height == LinearLayout.LayoutParams.MATCH_PARENT;

                if (baselineAligned) {
                    final int childBaseline = child.getBaseline();
                    if (childBaseline != -1) {

                        final int gravity = (lp.gravity < 0 ? f1927t : lp.gravity)
                                & Gravity.VERTICAL_GRAVITY_MASK;
                        final int index = ((gravity >> Gravity.AXIS_Y_SHIFT)
                                & ~Gravity.AXIS_SPECIFIED) >> 1;

                        maxAscent[index] = Math.max(maxAscent[index], childBaseline);
                        maxDescent[index] = Math.max(maxDescent[index],
                                childHeight - childBaseline);
                    }
                }
            }

            f1928u += getPaddingLeft() + getPaddingRight();

            if (maxAscent[1] != -1 ||
                    maxAscent[0] != -1 ||
                    maxAscent[2] != -1 ||
                    maxAscent[3] != -1) {
                final int ascent = Math.max(maxAscent[3],
                        Math.max(maxAscent[0],
                                Math.max(maxAscent[1], maxAscent[2])));
                final int descent = Math.max(maxDescent[3],
                        Math.max(maxDescent[0],
                                Math.max(maxDescent[1], maxDescent[2])));
                maxHeight = Math.max(maxHeight, ascent + descent);
            }
        } else {
            alternativeMaxHeight = Math.max(alternativeMaxHeight, weightedMaxHeight);

            if (useLargestChild && widthMode != View.MeasureSpec.EXACTLY) {
                for (int i = 0; i < count; i++) {
                    final View child = q(i);

                    if (child == null || child.getVisibility() == View.GONE) {
                        continue;
                    }

                    final a lp =
                            (a) child.getLayoutParams();

                    float childExtra = lp.weight;
                    if (childExtra > 0) {
                        child.measure(
                                View.MeasureSpec.makeMeasureSpec(largestChildWidth, View.MeasureSpec.EXACTLY),
                                View.MeasureSpec.makeMeasureSpec(child.getMeasuredHeight(),
                                        View.MeasureSpec.EXACTLY));
                    }
                }
            }
        }

        if (!allFillParent && heightMode != View.MeasureSpec.EXACTLY) {
            maxHeight = alternativeMaxHeight;
        }

        maxHeight += getPaddingTop() + getPaddingBottom();

        maxHeight = Math.max(maxHeight, getSuggestedMinimumHeight());

        setMeasuredDimension(widthSizeAndState | (childState & View.MEASURED_STATE_MASK),
                View.resolveSizeAndState(maxHeight, heightMeasureSpec,
                        (childState << View.MEASURED_HEIGHT_STATE_SHIFT)));

        if (matchHeight) {
            i(count, widthMeasureSpec);
        }
    }

    int w(int i10) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0158  */
    /* JADX WARN: Code duplicated, block: B:68:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    void x(int widthMeasureSpec, int heightMeasureSpec) {
        f1928u = 0;
        int maxWidth = 0;
        int childState = 0;
        int alternativeMaxWidth = 0;
        int weightedMaxWidth = 0;
        boolean allFillParent = true;
        float totalWeight = 0;

        final int count = getVirtualChildCount();

        final int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        final int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);

        boolean matchWidth = false;
        boolean skippedMeasure = false;

        final int baselineChildIndex = f1924q;
        final boolean useLargestChild = f1930w;

        int largestChildHeight = 0;

        for (int i = 0; i < count; ++i) {
            final View child = q(i);

            if (child == null) {
                f1928u += w(i);
                continue;
            }

            if (child.getVisibility() == View.GONE) {
                i += n(child, i);
                continue;
            }

            if (r(i)) {
                f1928u += B;
            }

            a lp = (a) child.getLayoutParams();

            totalWeight += lp.weight;

            if (heightMode == View.MeasureSpec.EXACTLY && lp.height == 0 && lp.weight > 0) {

                final int totalLength = f1928u;
                f1928u = Math.max(totalLength, totalLength + lp.topMargin + lp.bottomMargin);
                skippedMeasure = true;
            } else {
                int oldHeight = Integer.MIN_VALUE;

                if (lp.height == 0 && lp.weight > 0) {

                    oldHeight = 0;
                    lp.height = LinearLayout.LayoutParams.WRAP_CONTENT;
                }

                u(
                        child, i, widthMeasureSpec, 0, heightMeasureSpec,
                        totalWeight == 0 ? f1928u : 0);

                if (oldHeight != Integer.MIN_VALUE) {
                    lp.height = oldHeight;
                }

                final int childHeight = child.getMeasuredHeight();
                final int totalLength = f1928u;
                f1928u = Math.max(totalLength, totalLength + childHeight + lp.topMargin +
                        lp.bottomMargin + p(child));

                if (useLargestChild) {
                    largestChildHeight = Math.max(childHeight, largestChildHeight);
                }
            }

            if ((baselineChildIndex >= 0) && (baselineChildIndex == i + 1)) {
                f1925r = f1928u;
            }

            if (i < baselineChildIndex && lp.weight > 0) {
                throw new RuntimeException("A child of LinearLayout with index "
                        + "less than f1924q has weight > 0, which "
                        + "won't work.  Either remove the weight, or don't set "
                        + "f1924q.");
            }

            boolean matchWidthLocally = false;
            if (widthMode != View.MeasureSpec.EXACTLY && lp.width == LinearLayout.LayoutParams.MATCH_PARENT) {

                matchWidth = true;
                matchWidthLocally = true;
            }

            final int margin = lp.leftMargin + lp.rightMargin;
            final int measuredWidth = child.getMeasuredWidth() + margin;
            maxWidth = Math.max(maxWidth, measuredWidth);
            childState = View.combineMeasuredStates(childState,
                    child.getMeasuredState());

            allFillParent = allFillParent && lp.width == LinearLayout.LayoutParams.MATCH_PARENT;
            if (lp.weight > 0) {

                weightedMaxWidth = Math.max(weightedMaxWidth,
                        matchWidthLocally ? margin : measuredWidth);
            } else {
                alternativeMaxWidth = Math.max(alternativeMaxWidth,
                        matchWidthLocally ? margin : measuredWidth);
            }

            i += n(child, i);
        }

        if (f1928u > 0 && r(count)) {
            f1928u += B;
        }

        if (useLargestChild &&
                (heightMode == View.MeasureSpec.AT_MOST || heightMode == View.MeasureSpec.UNSPECIFIED)) {
            f1928u = 0;

            for (int i = 0; i < count; ++i) {
                final View child = q(i);

                if (child == null) {
                    f1928u += w(i);
                    continue;
                }

                if (child.getVisibility() == GONE) {
                    i += n(child, i);
                    continue;
                }

                final a lp = (a)
                        child.getLayoutParams();

                final int totalLength = f1928u;
                f1928u = Math.max(totalLength, totalLength + largestChildHeight +
                        lp.topMargin + lp.bottomMargin + p(child));
            }
        }

        f1928u += getPaddingTop() + getPaddingBottom();

        int heightSize = f1928u;

        heightSize = Math.max(heightSize, getSuggestedMinimumHeight());

        int heightSizeAndState = View.resolveSizeAndState(heightSize, heightMeasureSpec, 0);
        heightSize = heightSizeAndState & View.MEASURED_SIZE_MASK;

        int delta = heightSize - f1928u;
        if (skippedMeasure || (delta != 0 && totalWeight > 0.0f)) {
            float weightSum = f1929v > 0.0f ? f1929v : totalWeight;

            f1928u = 0;

            for (int i = 0; i < count; ++i) {
                final View child = q(i);

                if (child.getVisibility() == View.GONE) {
                    continue;
                }

                a lp = (a) child.getLayoutParams();

                float childExtra = lp.weight;
                if (childExtra > 0) {

                    int share = (int) (childExtra * delta / weightSum);
                    weightSum -= childExtra;
                    delta -= share;

                    final int childWidthMeasureSpec = getChildMeasureSpec(widthMeasureSpec,
                            getPaddingLeft() + getPaddingRight() +
                                    lp.leftMargin + lp.rightMargin, lp.width);

                    if ((lp.height != 0) || (heightMode != View.MeasureSpec.EXACTLY)) {

                        int childHeight = child.getMeasuredHeight() + share;
                        if (childHeight < 0) {
                            childHeight = 0;
                        }

                        child.measure(childWidthMeasureSpec,
                                View.MeasureSpec.makeMeasureSpec(childHeight, View.MeasureSpec.EXACTLY));
                    } else {

                        child.measure(childWidthMeasureSpec,
                                View.MeasureSpec.makeMeasureSpec(share > 0 ? share : 0,
                                        View.MeasureSpec.EXACTLY));
                    }

                    childState = View.combineMeasuredStates(childState,
                            child.getMeasuredState() & (View.MEASURED_STATE_MASK
                                    >> View.MEASURED_HEIGHT_STATE_SHIFT));
                }

                final int margin =  lp.leftMargin + lp.rightMargin;
                final int measuredWidth = child.getMeasuredWidth() + margin;
                maxWidth = Math.max(maxWidth, measuredWidth);

                boolean matchWidthLocally = widthMode != View.MeasureSpec.EXACTLY &&
                        lp.width == LinearLayout.LayoutParams.MATCH_PARENT;

                alternativeMaxWidth = Math.max(alternativeMaxWidth,
                        matchWidthLocally ? margin : measuredWidth);

                allFillParent = allFillParent && lp.width == LinearLayout.LayoutParams.MATCH_PARENT;

                final int totalLength = f1928u;
                f1928u = Math.max(totalLength, totalLength + child.getMeasuredHeight() +
                        lp.topMargin + lp.bottomMargin + p(child));
            }

            f1928u += getPaddingTop() + getPaddingBottom();

        } else {
            alternativeMaxWidth = Math.max(alternativeMaxWidth,
                    weightedMaxWidth);

            if (useLargestChild && heightMode != View.MeasureSpec.EXACTLY) {
                for (int i = 0; i < count; i++) {
                    final View child = q(i);

                    if (child == null || child.getVisibility() == View.GONE) {
                        continue;
                    }

                    final a lp =
                            (a) child.getLayoutParams();

                    float childExtra = lp.weight;
                    if (childExtra > 0) {
                        child.measure(
                                View.MeasureSpec.makeMeasureSpec(child.getMeasuredWidth(),
                                        View.MeasureSpec.EXACTLY),
                                View.MeasureSpec.makeMeasureSpec(largestChildHeight,
                                        View.MeasureSpec.EXACTLY));
                    }
                }
            }
        }

        if (!allFillParent && widthMode != View.MeasureSpec.EXACTLY) {
            maxWidth = alternativeMaxWidth;
        }

        maxWidth += getPaddingLeft() + getPaddingRight();

        maxWidth = Math.max(maxWidth, getSuggestedMinimumWidth());

        setMeasuredDimension(View.resolveSizeAndState(maxWidth, widthMeasureSpec, childState),
                heightSizeAndState);

        if (matchWidth) {
            j(count, heightMeasureSpec);
        }
    }

    public r0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1923p = true;
        this.f1924q = -1;
        this.f1925r = 0;
        this.f1927t = 8388659;
        e1 e1VarV = e1.v(context, attributeSet, h.j.f11210a1, i10, 0);
        f4.u0.m0(this, context, h.j.f11210a1, attributeSet, e1VarV.r(), i10, 0);
        int iK = e1VarV.k(h.j.f11220c1, -1);
        if (iK >= 0) {
            setOrientation(iK);
        }
        int iK2 = e1VarV.k(h.j.f11215b1, -1);
        if (iK2 >= 0) {
            setGravity(iK2);
        }
        boolean zA = e1VarV.a(h.j.f11225d1, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.f1929v = e1VarV.i(h.j.f11235f1, -1.0f);
        this.f1924q = e1VarV.k(h.j.f11230e1, -1);
        this.f1930w = e1VarV.a(h.j.f11250i1, false);
        setDividerDrawable(e1VarV.g(h.j.f11240g1));
        this.C = e1VarV.k(h.j.f11255j1, 0);
        this.D = e1VarV.f(h.j.f11245h1, 0);
        e1VarV.w();
    }
}
