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
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements f4.w {
    private int A;
    private int B;
    int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private x0 I;
    private int J;
    private int K;
    private int L;
    private CharSequence M;
    private CharSequence N;
    private ColorStateList O;
    private ColorStateList P;
    private boolean Q;
    private boolean R;
    private final ArrayList S;
    private final ArrayList T;
    private final int[] U;
    final f4.x V;
    private ArrayList W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final ActionMenuView.e f1622a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private i1 f1623b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private androidx.appcompat.widget.c f1624c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private f f1625d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private androidx.appcompat.view.menu.m.a f1626e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    androidx.appcompat.view.menu.g.a f1627f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f1628g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private OnBackInvokedCallback f1629h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private OnBackInvokedDispatcher f1630i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f1631j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Runnable f1632k0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ActionMenuView f1633p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f1634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f1635r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageButton f1636s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f1637t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Drawable f1638u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CharSequence f1639v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ImageButton f1640w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View f1641x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Context f1642y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1643z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.V.d(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.R();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements androidx.appcompat.view.menu.g.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f1627f0;
            return aVar != null && aVar.a(gVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (!Toolbar.this.f1633p.H()) {
                Toolbar.this.V.e(gVar);
            }
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f1627f0;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.h1
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(DurationKt.NANOS_IN_MILLIS, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class f implements androidx.appcompat.view.menu.m {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        androidx.appcompat.view.menu.g f1648p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        androidx.appcompat.view.menu.i f1649q;

        f() {
        }

        @Override // androidx.appcompat.view.menu.m
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.m
        public void h(androidx.appcompat.view.menu.m.a callback) {
            // AppCompat 1.6.1's ExpandedActionViewMenuPresenter intentionally ignores this callback.
        }

        @Override // androidx.appcompat.view.menu.m
        public void d(boolean z10) {
            if (this.f1649q != null) {
                androidx.appcompat.view.menu.g gVar = this.f1648p;
                if (gVar != null) {
                    int size = gVar.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f1648p.getItem(i10) == this.f1649q) {
                            return;
                        }
                    }
                }
                f(this.f1648p, this.f1649q);
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean e() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean f(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            KeyEvent.Callback callback = Toolbar.this.f1641x;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1641x);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1640w);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1641x = null;
            toolbar3.a();
            this.f1649q = null;
            Toolbar.this.requestLayout();
            iVar.r(false);
            Toolbar.this.S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean g(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            Toolbar.this.h();
            ViewParent parent = Toolbar.this.f1640w.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1640w);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1640w);
            }
            Toolbar.this.f1641x = iVar.getActionView();
            this.f1649q = iVar;
            ViewParent parent2 = Toolbar.this.f1641x.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1641x);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f1109a = (toolbar4.C & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f1651b = 2;
                toolbar4.f1641x.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1641x);
            }
            Toolbar.this.K();
            Toolbar.this.requestLayout();
            iVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f1641x;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewExpanded();
            }
            Toolbar.this.S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public void i(Context context, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.i iVar;
            androidx.appcompat.view.menu.g gVar2 = this.f1648p;
            if (gVar2 != null && (iVar = this.f1649q) != null) {
                gVar2.f(iVar);
            }
            this.f1648p = gVar;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean k(androidx.appcompat.view.menu.r rVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface h {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.android.markdown.migration.ProbeResourceOwners.get_h_a_K());
    }

    private boolean B(View view) {
        return view.getParent() == this || this.T.contains(view);
    }

    private int E(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iR, iMax + measuredWidth, view.getMeasuredHeight() + iR);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int F(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iR, iMax, view.getMeasuredHeight() + iR);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int G(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void H(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void I() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.V.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.W = currentMenuItems2;
    }

    private void J() {
        removeCallbacks(this.f1632k0);
        post(this.f1632k0);
    }

    private boolean P() {
        if (!this.f1628g0) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (Q(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean Q(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i10) {
        boolean z10 = f4.u0.D(this) == 1;
        int childCount = getChildCount();
        int iB = f4.s.b(i10, f4.u0.D(this));
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f1651b == 0 && Q(childAt) && q(gVar.f1109a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f1651b == 0 && Q(childAt2) && q(gVar2.f1109a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void d(View view, boolean z10) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.f1651b = 1;
        if (!z10 || this.f1641x == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.T.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void i() {
        if (this.I == null) {
            this.I = new x0();
        }
    }

    private void j() {
        if (this.f1637t == null) {
            this.f1637t = new r(getContext());
        }
    }

    private void k() {
        l();
        if (this.f1633p.L() == null) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f1633p.getMenu();
            if (this.f1625d0 == null) {
                this.f1625d0 = new f();
            }
            this.f1633p.setExpandedActionViewsExclusive(true);
            gVar.c(this.f1625d0, this.f1642y);
            S();
        }
    }

    private void l() {
        if (this.f1633p == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1633p = actionMenuView;
            actionMenuView.setPopupTheme(this.f1643z);
            this.f1633p.setOnMenuItemClickListener(this.f1622a0);
            this.f1633p.M(this.f1626e0, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f1109a = (this.C & 112) | 8388613;
            this.f1633p.setLayoutParams(gVarGenerateDefaultLayoutParams);
            d(this.f1633p, false);
        }
    }

    private void m() {
        if (this.f1636s == null) {
            this.f1636s = new __NativeAlias_p_2dccf3(getContext(), null, com.android.markdown.migration.ProbeResourceOwners.get_h_a_J());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f1109a = (this.C & 112) | 8388611;
            this.f1636s.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int q(int i10) {
        int iD = f4.u0.D(this);
        int iB = f4.s.b(i10, iD) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return iD == 1 ? 5 : 3;
    }

    private int r(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iS = s(gVar.f1109a);
        if (iS == 48) {
            return getPaddingTop() - i11;
        }
        if (iS == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    private int s(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.L & 112;
    }

    private int u(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return f4.v.b(marginLayoutParams) + f4.v.a(marginLayoutParams);
    }

    private int v(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int w(List list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = (View) list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    public void A() {
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        I();
    }

    public boolean C() {
        ActionMenuView actionMenuView = this.f1633p;
        return actionMenuView != null && actionMenuView.G();
    }

    public boolean D() {
        ActionMenuView actionMenuView = this.f1633p;
        return actionMenuView != null && actionMenuView.H();
    }

    void K() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f1651b != 2 && childAt != this.f1633p) {
                removeViewAt(childCount);
                this.T.add(childAt);
            }
        }
    }

    public void L(int i10, int i11) {
        i();
        this.I.g(i10, i11);
    }

    public void M(androidx.appcompat.view.menu.g gVar, androidx.appcompat.widget.c cVar) {
        if (gVar == null && this.f1633p == null) {
            return;
        }
        l();
        androidx.appcompat.view.menu.g gVarL = this.f1633p.L();
        if (gVarL == gVar) {
            return;
        }
        if (gVarL != null) {
            gVarL.O(this.f1624c0);
            gVarL.O(this.f1625d0);
        }
        if (this.f1625d0 == null) {
            this.f1625d0 = new f();
        }
        cVar.G(true);
        if (gVar != null) {
            gVar.c(cVar, this.f1642y);
            gVar.c(this.f1625d0, this.f1642y);
        } else {
            cVar.i(this.f1642y, null);
            this.f1625d0.i(this.f1642y, null);
            cVar.d(true);
            this.f1625d0.d(true);
        }
        this.f1633p.setPopupTheme(this.f1643z);
        this.f1633p.setPresenter(cVar);
        this.f1624c0 = cVar;
        S();
    }

    public void N(Context context, int i10) {
        this.B = i10;
        TextView textView = this.f1635r;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void O(Context context, int i10) {
        this.A = i10;
        TextView textView = this.f1634q;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public boolean R() {
        ActionMenuView actionMenuView = this.f1633p;
        return actionMenuView != null && actionMenuView.N();
    }

    void S() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z10 = x() && onBackInvokedDispatcherA != null && f4.u0.S(this) && this.f1631j0;
            if (z10 && this.f1630i0 == null) {
                if (this.f1629h0 == null) {
                    this.f1629h0 = e.b(new Runnable() { // from class: androidx.appcompat.widget.f1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toolbar.this.f();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f1629h0);
                this.f1630i0 = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f1630i0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f1629h0);
            this.f1630i0 = null;
        }
    }

    void a() {
        for (int size = this.T.size() - 1; size >= 0; size--) {
            addView((View) this.T.get(size));
        }
        this.T.clear();
    }

    @Override // f4.w
    public void c(f4.z zVar) {
        this.V.f(zVar);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean e() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1633p) != null && actionMenuView.I();
    }

    public void f() {
        f fVar = this.f1625d0;
        androidx.appcompat.view.menu.i iVar = fVar == null ? null : fVar.f1649q;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public void g() {
        ActionMenuView actionMenuView = this.f1633p;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1640w;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1640w;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        x0 x0Var = this.I;
        if (x0Var != null) {
            return x0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.K;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        x0 x0Var = this.I;
        if (x0Var != null) {
            return x0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        x0 x0Var = this.I;
        if (x0Var != null) {
            return x0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        x0 x0Var = this.I;
        if (x0Var != null) {
            return x0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.J;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.g gVarL;
        ActionMenuView actionMenuView = this.f1633p;
        return (actionMenuView == null || (gVarL = actionMenuView.L()) == null || !gVarL.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.K, 0));
    }

    public int getCurrentContentInsetLeft() {
        return f4.u0.D(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return f4.u0.D(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.J, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1637t;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1637t;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        k();
        return this.f1633p.getMenu();
    }

    View getNavButtonView() {
        return this.f1636s;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1636s;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1636s;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.f1624c0;
    }

    public Drawable getOverflowIcon() {
        k();
        return this.f1633p.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1642y;
    }

    public int getPopupTheme() {
        return this.f1643z;
    }

    public CharSequence getSubtitle() {
        return this.N;
    }

    final TextView getSubtitleTextView() {
        return this.f1635r;
    }

    public CharSequence getTitle() {
        return this.M;
    }

    public int getTitleMarginBottom() {
        return this.H;
    }

    public int getTitleMarginEnd() {
        return this.F;
    }

    public int getTitleMarginStart() {
        return this.E;
    }

    public int getTitleMarginTop() {
        return this.G;
    }

    final TextView getTitleTextView() {
        return this.f1634q;
    }

    public m0 getWrapper() {
        if (this.f1623b0 == null) {
            this.f1623b0 = new i1(this, true);
        }
        return this.f1623b0;
    }

    void h() {
        if (this.f1640w == null) {
            __NativeAlias_p_2dccf3 pVar = new __NativeAlias_p_2dccf3(getContext(), null, com.android.markdown.migration.ProbeResourceOwners.get_h_a_J());
            this.f1640w = pVar;
            pVar.setImageDrawable(this.f1638u);
            this.f1640w.setContentDescription(this.f1639v);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f1109a = (this.C & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f1651b = 2;
            this.f1640w.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f1640w.setOnClickListener(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        S();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1632k0);
        S();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.R = false;
        }
        if (!this.R) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.R = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.R = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02de  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02eb A[LOOP:2: B:116:0x02e9->B:117:0x02eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    // Layout adapted from AndroidX Toolbar, revision f2e05c341382db64d127118a13451dcaa554b702.
    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        final boolean isRtl =  f4.u0.D(this) ==  1;
        final int width = getWidth();
        final int height = getHeight();
        final int paddingLeft = getPaddingLeft();
        final int paddingRight = getPaddingRight();
        final int paddingTop = getPaddingTop();
        final int paddingBottom = getPaddingBottom();
        int left = paddingLeft;
        int right = width - paddingRight;

        final int[] collapsingMargins = U;
        collapsingMargins[0] = collapsingMargins[1] = 0;

        final int minHeight = f4.u0.E(this);
        final int alignmentHeight = minHeight >= 0 ? Math.min(minHeight, b - t) : 0;

        if (Q(f1636s)) {
            if (isRtl) {
                right = F(f1636s, right, collapsingMargins,
                        alignmentHeight);
            } else {
                left = E(f1636s, left, collapsingMargins,
                        alignmentHeight);
            }
        }

        if (Q(f1640w)) {
            if (isRtl) {
                right = F(f1640w, right, collapsingMargins,
                        alignmentHeight);
            } else {
                left = E(f1640w, left, collapsingMargins,
                        alignmentHeight);
            }
        }

        if (Q(f1633p)) {
            if (isRtl) {
                left = E(f1633p, left, collapsingMargins,
                        alignmentHeight);
            } else {
                right = F(f1633p, right, collapsingMargins,
                        alignmentHeight);
            }
        }

        final int contentInsetLeft = getCurrentContentInsetLeft();
        final int contentInsetRight = getCurrentContentInsetRight();
        collapsingMargins[0] = Math.max(0, contentInsetLeft - left);
        collapsingMargins[1] = Math.max(0, contentInsetRight - (width - paddingRight - right));
        left = Math.max(left, contentInsetLeft);
        right = Math.min(right, width - paddingRight - contentInsetRight);

        if (Q(f1641x)) {
            if (isRtl) {
                right = F(f1641x, right, collapsingMargins,
                        alignmentHeight);
            } else {
                left = E(f1641x, left, collapsingMargins,
                        alignmentHeight);
            }
        }

        if (Q(f1637t)) {
            if (isRtl) {
                right = F(f1637t, right, collapsingMargins,
                        alignmentHeight);
            } else {
                left = E(f1637t, left, collapsingMargins,
                        alignmentHeight);
            }
        }

        final boolean layoutTitle = Q(f1634q);
        final boolean layoutSubtitle = Q(f1635r);
        int titleHeight = 0;
        if (layoutTitle) {
            final g lp = (g) f1634q.getLayoutParams();
            titleHeight += lp.topMargin + f1634q.getMeasuredHeight() + lp.bottomMargin;
        }
        if (layoutSubtitle) {
            final g lp = (g) f1635r.getLayoutParams();
            titleHeight += lp.topMargin + f1635r.getMeasuredHeight() + lp.bottomMargin;
        }

        if (layoutTitle || layoutSubtitle) {
            int titleTop;
            final View topChild = layoutTitle ? f1634q : f1635r;
            final View bottomChild = layoutSubtitle ? f1635r : f1634q;
            final g toplp = (g) topChild.getLayoutParams();
            final g bottomlp = (g) bottomChild.getLayoutParams();
            final boolean titleHasWidth = (layoutTitle && (f1634q.getMeasuredWidth() > 0))
                    || (layoutSubtitle && f1635r.getMeasuredWidth() > 0);

            switch (L & Gravity.VERTICAL_GRAVITY_MASK) {
                case Gravity.TOP:
                    titleTop = getPaddingTop() + toplp.topMargin + G;
                    break;
                default:
                case Gravity.CENTER_VERTICAL:
                    final int space = height - paddingTop - paddingBottom;
                    int spaceAbove = (space - titleHeight) / 2;
                    if (spaceAbove < toplp.topMargin + G) {
                        spaceAbove = toplp.topMargin + G;
                    } else {
                        final int spaceBelow = height - paddingBottom - titleHeight -
                                spaceAbove - paddingTop;
                        if (spaceBelow < toplp.bottomMargin + H) {
                            spaceAbove = Math.max(0, spaceAbove -
                                    (bottomlp.bottomMargin + H - spaceBelow));
                        }
                    }
                    titleTop = paddingTop + spaceAbove;
                    break;
                case Gravity.BOTTOM:
                    titleTop = height - paddingBottom - bottomlp.bottomMargin - H -
                            titleHeight;
                    break;
            }
            if (isRtl) {
                final int rd = (titleHasWidth ? E : 0) - collapsingMargins[1];
                right -= Math.max(0, rd);
                collapsingMargins[1] = Math.max(0, -rd);
                int titleRight = right;
                int subtitleRight = right;

                if (layoutTitle) {
                    final g lp = (g) f1634q.getLayoutParams();
                    final int titleLeft = titleRight - f1634q.getMeasuredWidth();
                    final int titleBottom = titleTop + f1634q.getMeasuredHeight();
                    f1634q.layout(titleLeft, titleTop, titleRight, titleBottom);
                    titleRight = titleLeft - F;
                    titleTop = titleBottom + lp.bottomMargin;
                }
                if (layoutSubtitle) {
                    final g lp = (g) f1635r.getLayoutParams();
                    titleTop += lp.topMargin;
                    final int subtitleLeft = subtitleRight - f1635r.getMeasuredWidth();
                    final int subtitleBottom = titleTop + f1635r.getMeasuredHeight();
                    f1635r.layout(subtitleLeft, titleTop, subtitleRight, subtitleBottom);
                    subtitleRight = subtitleRight - F;
                    titleTop = subtitleBottom + lp.bottomMargin;
                }
                if (titleHasWidth) {
                    right = Math.min(titleRight, subtitleRight);
                }
            } else {
                final int ld = (titleHasWidth ? E : 0) - collapsingMargins[0];
                left += Math.max(0, ld);
                collapsingMargins[0] = Math.max(0, -ld);
                int titleLeft = left;
                int subtitleLeft = left;

                if (layoutTitle) {
                    final g lp = (g) f1634q.getLayoutParams();
                    final int titleRight = titleLeft + f1634q.getMeasuredWidth();
                    final int titleBottom = titleTop + f1634q.getMeasuredHeight();
                    f1634q.layout(titleLeft, titleTop, titleRight, titleBottom);
                    titleLeft = titleRight + F;
                    titleTop = titleBottom + lp.bottomMargin;
                }
                if (layoutSubtitle) {
                    final g lp = (g) f1635r.getLayoutParams();
                    titleTop += lp.topMargin;
                    final int subtitleRight = subtitleLeft + f1635r.getMeasuredWidth();
                    final int subtitleBottom = titleTop + f1635r.getMeasuredHeight();
                    f1635r.layout(subtitleLeft, titleTop, subtitleRight, subtitleBottom);
                    subtitleLeft = subtitleRight + F;
                    titleTop = subtitleBottom + lp.bottomMargin;
                }
                if (titleHasWidth) {
                    left = Math.max(titleLeft, subtitleLeft);
                }
            }
        }

        b(S, Gravity.LEFT);
        final int leftViewsCount = S.size();
        for (int i = 0; i < leftViewsCount; i++) {
            left = E((View) S.get(i), left, collapsingMargins,
                    alignmentHeight);
        }

        b(S, Gravity.RIGHT);
        final int rightViewsCount = S.size();
        for (int i = 0; i < rightViewsCount; i++) {
            right = F((View) S.get(i), right, collapsingMargins,
                    alignmentHeight);
        }

        b(S, Gravity.CENTER_HORIZONTAL);
        final int centerViewsWidth = w(S, collapsingMargins);
        final int parentCenter = paddingLeft + (width - paddingLeft - paddingRight) / 2;
        final int halfCenterViewsWidth = centerViewsWidth / 2;
        int centerLeft = parentCenter - halfCenterViewsWidth;
        final int centerRight = centerLeft + centerViewsWidth;
        if (centerLeft < left) {
            centerLeft = left;
        } else if (centerRight > right) {
            centerLeft -= centerRight - right;
        }

        final int centerViewsCount = S.size();
        for (int i = 0; i < centerViewsCount; i++) {
            centerLeft = E((View) S.get(i), centerLeft, collapsingMargins,
                    alignmentHeight);
        }

        S.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr2 = this.U;
        boolean zB = p1.b(this);
        int i12 = !zB ? 1 : 0;
        if (Q(this.f1636s)) {
            H(this.f1636s, i10, 0, i11, 0, this.D);
            measuredWidth = this.f1636s.getMeasuredWidth() + u(this.f1636s);
            iMax = Math.max(0, this.f1636s.getMeasuredHeight() + v(this.f1636s));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1636s.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (Q(this.f1640w)) {
            H(this.f1640w, i10, 0, i11, 0, this.D);
            measuredWidth = this.f1640w.getMeasuredWidth() + u(this.f1640w);
            iMax = Math.max(iMax, this.f1640w.getMeasuredHeight() + v(this.f1640w));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1640w.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (Q(this.f1633p)) {
            H(this.f1633p, i10, iMax3, i11, 0, this.D);
            measuredWidth2 = this.f1633p.getMeasuredWidth() + u(this.f1633p);
            iMax = Math.max(iMax, this.f1633p.getMeasuredHeight() + v(this.f1633p));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1633p.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (Q(this.f1641x)) {
            iArr = iArr2;
            iMax4 += G(this.f1641x, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f1641x.getMeasuredHeight() + v(this.f1641x));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1641x.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (Q(this.f1637t)) {
            iMax4 += G(this.f1637t, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f1637t.getMeasuredHeight() + v(this.f1637t));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1637t.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((g) childAt.getLayoutParams()).f1651b == 0 && Q(childAt)) {
                iMax4 += G(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + v(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.G + this.H;
        int i16 = this.E + this.F;
        if (Q(this.f1634q)) {
            G(this.f1634q, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f1634q.getMeasuredWidth() + u(this.f1634q);
            int measuredHeight2 = this.f1634q.getMeasuredHeight() + v(this.f1634q);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1634q.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (Q(this.f1635r)) {
            iMax2 = Math.max(iMax2, G(this.f1635r, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f1635r.getMeasuredHeight() + v(this.f1635r);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1635r.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i14 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), P() ? 0 : View.resolveSizeAndState(Math.max(iMax6 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f1633p;
        androidx.appcompat.view.menu.g gVarL = actionMenuView != null ? actionMenuView.L() : null;
        int i10 = iVar.f1652r;
        if (i10 != 0 && this.f1625d0 != null && gVarL != null && (menuItemFindItem = gVarL.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f1653s) {
            J();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        i();
        this.I.f(i10 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.i iVar;
        i iVar2 = new i(super.onSaveInstanceState());
        f fVar = this.f1625d0;
        if (fVar != null && (iVar = fVar.f1649q) != null) {
            iVar2.f1652r = iVar.getItemId();
        }
        iVar2.f1653s = D();
        return iVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q = false;
        }
        if (!this.Q) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.Q = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.Q = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a.C0019a) {
            return new g((androidx.appcompat.app.a.C0019a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f1631j0 != z10) {
            this.f1631j0 = z10;
            S();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(SpinnerResourceBridge.load(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f1628g0 = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = IntCompanionObject.MIN_VALUE;
        }
        if (i10 != this.K) {
            this.K = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = IntCompanionObject.MIN_VALUE;
        }
        if (i10 != this.J) {
            this.J = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(SpinnerResourceBridge.load(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(SpinnerResourceBridge.load(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m();
        this.f1636s.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(__NativeAlias_h_2dccf3 hVar) {
    }

    public void setOverflowIcon(Drawable drawable) {
        k();
        this.f1633p.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f1643z != i10) {
            this.f1643z = i10;
            if (i10 == 0) {
                this.f1642y = getContext();
            } else {
                this.f1642y = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.H = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.F = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.E = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.G = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    @Override // f4.w
    public void t(f4.z zVar) {
        this.V.a(zVar);
    }

    public boolean x() {
        f fVar = this.f1625d0;
        return (fVar == null || fVar.f1649q == null) ? false : true;
    }

    public boolean y() {
        ActionMenuView actionMenuView = this.f1633p;
        return actionMenuView != null && actionMenuView.F();
    }

    public void z(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class g extends androidx.appcompat.app.a.C0019a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1651b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1651b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f1651b = 0;
            this.f1109a = 8388627;
        }

        public g(g gVar) {
            super((androidx.appcompat.app.a.C0019a) gVar);
            this.f1651b = 0;
            this.f1651b = gVar.f1651b;
        }

        public g(androidx.appcompat.app.a.C0019a c0019a) {
            super(c0019a);
            this.f1651b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1651b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1651b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.L = 8388627;
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new int[2];
        this.V = new f4.x(new Runnable() { // from class: androidx.appcompat.widget.g1
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.A();
            }
        });
        this.W = new ArrayList();
        this.f1622a0 = new a();
        this.f1632k0 = new b();
        e1 e1VarV = e1.v(getContext(), attributeSet, com.android.markdown.migration.ProbeResourceOwners.get_h_j_R2(), i10, 0);
        f4.u0.m0(this, context, com.android.markdown.migration.ProbeResourceOwners.get_h_j_R2(), attributeSet, e1VarV.r(), i10, 0);
        this.A = e1VarV.n(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11307t3(), 0);
        this.B = e1VarV.n(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11262k3(), 0);
        this.L = e1VarV.l(com.android.markdown.migration.ProbeResourceOwners.get_h_j_S2(), this.L);
        this.C = e1VarV.l(com.android.markdown.migration.ProbeResourceOwners.get_h_j_T2(), 48);
        int iE = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11277n3(), 0);
        iE = e1VarV.s(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11302s3()) ? e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11302s3(), iE) : iE;
        this.H = iE;
        this.G = iE;
        this.F = iE;
        this.E = iE;
        int iE2 = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11292q3(), -1);
        if (iE2 >= 0) {
            this.E = iE2;
        }
        int iE3 = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11287p3(), -1);
        if (iE3 >= 0) {
            this.F = iE3;
        }
        int iE4 = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11297r3(), -1);
        if (iE4 >= 0) {
            this.G = iE4;
        }
        int iE5 = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11282o3(), -1);
        if (iE5 >= 0) {
            this.H = iE5;
        }
        this.D = e1VarV.f(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11232e3(), -1);
        int iE6 = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11212a3(), IntCompanionObject.MIN_VALUE);
        int iE7 = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_W2(), IntCompanionObject.MIN_VALUE);
        int iF = e1VarV.f(com.android.markdown.migration.ProbeResourceOwners.get_h_j_Y2(), 0);
        int iF2 = e1VarV.f(com.android.markdown.migration.ProbeResourceOwners.get_h_j_Z2(), 0);
        i();
        this.I.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.I.g(iE6, iE7);
        }
        this.J = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11217b3(), IntCompanionObject.MIN_VALUE);
        this.K = e1VarV.e(com.android.markdown.migration.ProbeResourceOwners.get_h_j_X2(), IntCompanionObject.MIN_VALUE);
        this.f1638u = e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_V2());
        this.f1639v = e1VarV.p(com.android.markdown.migration.ProbeResourceOwners.get_h_j_U2());
        CharSequence charSequenceP = e1VarV.p(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11272m3());
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = e1VarV.p(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11257j3());
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f1642y = getContext();
        setPopupTheme(e1VarV.n(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11252i3(), 0));
        Drawable drawableG = e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11247h3());
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = e1VarV.p(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11242g3());
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = e1VarV.g(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11222c3());
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = e1VarV.p(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11227d3());
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        if (e1VarV.s(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11312u3())) {
            setTitleTextColor(e1VarV.c(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11312u3()));
        }
        if (e1VarV.s(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11267l3())) {
            setSubtitleTextColor(e1VarV.c(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11267l3()));
        }
        if (e1VarV.s(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11237f3())) {
            z(e1VarV.n(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11237f3(), 0));
        }
        e1VarV.w();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            h();
        }
        ImageButton imageButton = this.f1640w;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            h();
            this.f1640w.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f1640w;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f1638u);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            j();
            if (!B(this.f1637t)) {
                d(this.f1637t, true);
            }
        } else {
            ImageView imageView = this.f1637t;
            if (imageView != null && B(imageView)) {
                removeView(this.f1637t);
                this.T.remove(this.f1637t);
            }
        }
        ImageView imageView2 = this.f1637t;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            j();
        }
        ImageView imageView = this.f1637t;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m();
        }
        ImageButton imageButton = this.f1636s;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            j1.a(this.f1636s, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m();
            if (!B(this.f1636s)) {
                d(this.f1636s, true);
            }
        } else {
            ImageButton imageButton = this.f1636s;
            if (imageButton != null && B(imageButton)) {
                removeView(this.f1636s);
                this.T.remove(this.f1636s);
            }
        }
        ImageButton imageButton2 = this.f1636s;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1635r;
            if (textView != null && B(textView)) {
                removeView(this.f1635r);
                this.T.remove(this.f1635r);
            }
        } else {
            if (this.f1635r == null) {
                Context context = getContext();
                f0 f0Var = new f0(context);
                this.f1635r = f0Var;
                f0Var.setSingleLine();
                this.f1635r.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.B;
                if (i10 != 0) {
                    this.f1635r.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.P;
                if (colorStateList != null) {
                    this.f1635r.setTextColor(colorStateList);
                }
            }
            if (!B(this.f1635r)) {
                d(this.f1635r, true);
            }
        }
        TextView textView2 = this.f1635r;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.N = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.P = colorStateList;
        TextView textView = this.f1635r;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1634q;
            if (textView != null && B(textView)) {
                removeView(this.f1634q);
                this.T.remove(this.f1634q);
            }
        } else {
            if (this.f1634q == null) {
                Context context = getContext();
                f0 f0Var = new f0(context);
                this.f1634q = f0Var;
                f0Var.setSingleLine();
                this.f1634q.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.A;
                if (i10 != 0) {
                    this.f1634q.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.O;
                if (colorStateList != null) {
                    this.f1634q.setTextColor(colorStateList);
                }
            }
            if (!B(this.f1634q)) {
                d(this.f1634q, true);
            }
        }
        TextView textView2 = this.f1634q;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.M = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.O = colorStateList;
        TextView textView = this.f1634q;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class i extends m4.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f1652r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f1653s;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1652r = parcel.readInt();
            this.f1653s = parcel.readInt() != 0;
        }

        @Override // m4.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1652r);
            parcel.writeInt(this.f1653s ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
