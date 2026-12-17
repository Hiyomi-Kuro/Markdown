package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import f4.c0;
import f4.d0;
import f4.e0;
import f4.f0;
import f4.s;
import f4.u0;
import f4.u1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements c0, d0 {
    static final String I;
    static final Class[] J;
    static final ThreadLocal K;
    static final Comparator L;
    private static final e4.e M;
    private f A;
    private boolean B;
    private u1 C;
    private boolean D;
    private Drawable E;
    ViewGroup.OnHierarchyChangeListener F;
    private f0 G;
    private final e0 H;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f3789p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a f3790q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f3791r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f3792s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f3793t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f3794u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3795v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3796w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f3797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f3798y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f3799z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements f0 {
        a() {
        }

        @Override // f4.f0
        public u1 a(View view, u1 u1Var) {
            return CoordinatorLayout.this.X(u1Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class b {
        public b() {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            if (i11 == 0) {
                return z(coordinatorLayout, view, view2, view3, i10);
            }
            return false;
        }

        public void B(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            if (i10 == 0) {
                B(coordinatorLayout, view, view2);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, View view) {
            return d(coordinatorLayout, view) > 0.0f;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public u1 f(CoordinatorLayout coordinatorLayout, View view, u1 u1Var) {
            return u1Var;
        }

        public void g(e eVar) {
        }

        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void j() {
        }

        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11, boolean z10) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
            return false;
        }

        public void p(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr) {
        }

        public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            if (i12 == 0) {
                p(coordinatorLayout, view, view2, i10, i11, iArr);
            }
        }

        public void r(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13) {
        }

        public void s(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                r(coordinatorLayout, view, view2, i10, i11, i12, i13);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            s(coordinatorLayout, view, view2, i10, i11, i12, i13, i14);
        }

        public void u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10) {
        }

        public void v(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            if (i11 == 0) {
                u(coordinatorLayout, view, view2, view3, i10);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            return false;
        }

        public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean z(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10) {
            return false;
        }

        public b(Context context, AttributeSet attributeSet) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface c {
        Class value();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class d implements ViewGroup.OnHierarchyChangeListener {
        d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.F;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.H(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.F;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.H(0);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class h implements Comparator {
        h() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(View view, View view2) {
            float fN = u0.N(view);
            float fN2 = u0.N(view2);
            if (fN > fN2) {
                return -1;
            }
            return fN < fN2 ? 1 : 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            return a((View) obj, (View) obj2);
        }
    }

    static {
        Package r10 = CoordinatorLayout.class.getPackage();
        I = r10 != null ? r10.getName() : null;
        L = new h();
        J = new Class[]{Context.class, AttributeSet.class};
        K = new ThreadLocal();
        M = new e4.g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, o3.a.f14872a);
    }

    private void B(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        Rect rectA = a();
        rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        if (this.C != null && u0.A(this) && !u0.A(view)) {
            rectA.left += this.C.j();
            rectA.top += this.C.l();
            rectA.right -= this.C.k();
            rectA.bottom -= this.C.i();
        }
        Rect rectA2 = a();
        s.a(T(eVar.f3804c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i10);
        view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        P(rectA);
        P(rectA2);
    }

    private void C(View view, View view2, int i10) {
        Rect rectA = a();
        Rect rectA2 = a();
        try {
            s(view2, rectA);
            t(view, i10, rectA, rectA2);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        } finally {
            P(rectA);
            P(rectA2);
        }
    }

    private void D(View view, int i10, int i11) {
        int i12;
        e eVar = (e) view.getLayoutParams();
        int iB = s.b(U(eVar.f3804c), i11);
        int i13 = iB & 7;
        int i14 = iB & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int iV = v(i10) - measuredWidth;
        if (i13 == 1) {
            iV += measuredWidth / 2;
        } else if (i13 == 5) {
            iV += measuredWidth;
        }
        if (i14 != 16) {
            i12 = i14 != 80 ? 0 : measuredHeight;
        } else {
            i12 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(iV, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    private MotionEvent E(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        return motionEventObtain;
    }

    private void F(View view, Rect rect, int i10) {
        boolean z10;
        boolean z11;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (u0.T(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            e eVar = (e) view.getLayoutParams();
            b bVarE = eVar.e();
            Rect rectA = a();
            Rect rectA2 = a();
            rectA2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (bVarE == null || !bVarE.b(this, view, rectA)) {
                rectA.set(rectA2);
            } else if (!rectA2.contains(rectA)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA.toShortString() + " | Bounds:" + rectA2.toShortString());
            }
            P(rectA2);
            if (rectA.isEmpty()) {
                P(rectA);
                return;
            }
            int iB = s.b(eVar.f3809h, i10);
            boolean z12 = true;
            if ((iB & 48) != 48 || (i15 = (rectA.top - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - eVar.f3811j) >= (i16 = rect.top)) {
                z10 = false;
            } else {
                W(view, i16 - i15);
                z10 = true;
            }
            if ((iB & 80) == 80 && (height = ((getHeight() - rectA.bottom) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) + eVar.f3811j) < (i14 = rect.bottom)) {
                W(view, height - i14);
                z10 = true;
            }
            if (!z10) {
                W(view, 0);
            }
            if ((iB & 3) != 3 || (i12 = (rectA.left - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - eVar.f3810i) >= (i13 = rect.left)) {
                z11 = false;
            } else {
                V(view, i13 - i12);
                z11 = true;
            }
            if ((iB & 5) != 5 || (width = ((getWidth() - rectA.right) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin) + eVar.f3810i) >= (i11 = rect.right)) {
                z12 = z11;
            } else {
                V(view, width - i11);
            }
            if (!z12) {
                V(view, 0);
            }
            P(rectA);
        }
    }

    static b K(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = I;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = K;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(J);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (b) constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e10);
        }
    }

    private boolean L(b bVar, View view, MotionEvent motionEvent, int i10) {
        if (i10 == 0) {
            return bVar.k(this, view, motionEvent);
        }
        if (i10 == 1) {
            return bVar.D(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    private boolean M(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f3791r;
        y(list);
        int size = list.size();
        MotionEvent motionEventE = null;
        boolean zL = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) list.get(i11);
            e eVar = (e) view.getLayoutParams();
            b bVarE = eVar.e();
            if (!(zL || z10) || actionMasked == 0) {
                if (!z10 && !zL && bVarE != null && (zL = L(bVarE, view, motionEvent, i10))) {
                    this.f3798y = view;
                    if (actionMasked != 3 && actionMasked != 1) {
                        for (int i12 = 0; i12 < i11; i12++) {
                            View view2 = (View) list.get(i12);
                            b bVarE2 = ((e) view2.getLayoutParams()).e();
                            if (bVarE2 != null) {
                                if (motionEventE == null) {
                                    motionEventE = E(motionEvent);
                                }
                                L(bVarE2, view2, motionEventE, i10);
                            }
                        }
                    }
                }
                boolean zC = eVar.c();
                boolean zH = eVar.h(this, view);
                z10 = zH && !zC;
                if (zH && !z10) {
                    break;
                }
            } else if (bVarE != null) {
                if (motionEventE == null) {
                    motionEventE = E(motionEvent);
                }
                L(bVarE, view, motionEventE, i10);
            }
        }
        list.clear();
        if (motionEventE != null) {
            motionEventE.recycle();
        }
        return zL;
    }

    private void N() {
        this.f3789p.clear();
        this.f3790q.c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            e eVarX = x(childAt);
            eVarX.d(this, childAt);
            this.f3790q.b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (eVarX.b(this, childAt, childAt2)) {
                        if (!this.f3790q.d(childAt2)) {
                            this.f3790q.b(childAt2);
                        }
                        this.f3790q.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f3789p.addAll(this.f3790q.h());
        Collections.reverse(this.f3789p);
    }

    private static void P(Rect rect) {
        rect.setEmpty();
        M.a(rect);
    }

    private void R() {
        View view = this.f3798y;
        if (view != null) {
            b bVarE = ((e) view.getLayoutParams()).e();
            if (bVarE != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                bVarE.D(this, this.f3798y, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f3798y = null;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((e) getChildAt(i10).getLayoutParams()).l();
        }
        this.f3795v = false;
    }

    private static int S(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    private static int T(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= 8388611;
        }
        return (i10 & 112) == 0 ? i10 | 48 : i10;
    }

    private static int U(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    private void V(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        int i11 = eVar.f3810i;
        if (i11 != i10) {
            u0.Y(view, i10 - i11);
            eVar.f3810i = i10;
        }
    }

    private void W(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        int i11 = eVar.f3811j;
        if (i11 != i10) {
            u0.Z(view, i10 - i11);
            eVar.f3811j = i10;
        }
    }

    private void Y() {
        if (!u0.A(this)) {
            u0.C0(this, null);
            return;
        }
        if (this.G == null) {
            this.G = new a();
        }
        u0.C0(this, this.G);
        setSystemUiVisibility(1280);
    }

    private static Rect a() {
        Rect rect = (Rect) M.b();
        return rect == null ? new Rect() : rect;
    }

    private void c() {
        int childCount = getChildCount();
        MotionEvent motionEventObtain = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            b bVarE = ((e) childAt.getLayoutParams()).e();
            if (bVarE != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                bVarE.k(this, childAt, motionEventObtain);
            }
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
    }

    private static int d(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    private void e(e eVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    private u1 f(u1 u1Var) {
        b bVarE;
        if (u1Var.p()) {
            return u1Var;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (u0.A(childAt) && (bVarE = ((e) childAt.getLayoutParams()).e()) != null) {
                u1Var = bVarE.f(this, childAt, u1Var);
                if (u1Var.p()) {
                    return u1Var;
                }
            }
        }
        return u1Var;
    }

    private void u(int i10, Rect rect, Rect rect2, e eVar, int i11, int i12) {
        int iWidth;
        int iHeight;
        int iB = s.b(S(eVar.f3804c), i10);
        int iB2 = s.b(T(eVar.f3805d), i10);
        int i13 = iB & 7;
        int i14 = iB & 112;
        int i15 = iB2 & 7;
        int i16 = iB2 & 112;
        if (i15 != 1) {
            iWidth = i15 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i16 != 16) {
            iHeight = i16 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i13 == 1) {
            iWidth -= i11 / 2;
        } else if (i13 != 5) {
            iWidth -= i11;
        }
        if (i14 == 16) {
            iHeight -= i12 / 2;
        } else if (i14 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    private int v(int i10) {
        int[] iArr = this.f3797x;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i10);
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i10 + " out of range for " + this);
        return 0;
    }

    private void y(List list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator comparator = L;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean z(View view) {
        return this.f3790q.i(view);
    }

    public boolean A(View view, int i10, int i11) {
        Rect rectA = a();
        s(view, rectA);
        try {
            return rectA.contains(i10, i11);
        } finally {
            P(rectA);
        }
    }

    void G(View view, int i10) {
        b bVarE;
        e eVar = (e) view.getLayoutParams();
        if (eVar.f3812k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            s(eVar.f3812k, rectA);
            q(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            u(i10, rectA, rectA3, eVar, measuredWidth, measuredHeight);
            boolean z10 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            e(eVar, rectA3, measuredWidth, measuredHeight);
            int i11 = rectA3.left - rectA2.left;
            int i12 = rectA3.top - rectA2.top;
            if (i11 != 0) {
                u0.Y(view, i11);
            }
            if (i12 != 0) {
                u0.Z(view, i12);
            }
            if (z10 && (bVarE = eVar.e()) != null) {
                bVarE.h(this, view, eVar.f3812k);
            }
            P(rectA);
            P(rectA2);
            P(rectA3);
        }
    }

    final void H(int type) {
        int direction = u0.D(this);
        int count = this.f3789p.size();
        Rect inset = a();
        Rect bounds = a();
        Rect previous = a();
        for (int i = 0; i < count; i++) {
            View child = (View) this.f3789p.get(i);
            e params = (e) child.getLayoutParams();
            if (type == 0 && child.getVisibility() == View.GONE) {
                continue;
            }
            for (int j = 0; j < i; j++) {
                if (params.f3813l == this.f3789p.get(j)) {
                    G(child, direction);
                }
            }
            q(child, true, bounds);
            if (params.f3808g != 0 && !bounds.isEmpty()) {
                int edge = s.b(params.f3808g, direction);
                int vertical = edge & 112;
                if (vertical == 48) {
                    inset.top = Math.max(inset.top, bounds.bottom);
                } else if (vertical == 80) {
                    inset.bottom = Math.max(inset.bottom, getHeight() - bounds.top);
                }
                int horizontal = edge & 7;
                if (horizontal == 3) {
                    inset.left = Math.max(inset.left, bounds.right);
                } else if (horizontal == 5) {
                    inset.right = Math.max(inset.right, getWidth() - bounds.left);
                }
            }
            if (params.f3809h != 0 && child.getVisibility() == View.VISIBLE) {
                F(child, inset, direction);
            }
            if (type != 2) {
                w(child, previous);
                if (previous.equals(bounds)) {
                    continue;
                }
                O(child, bounds);
            }
            for (int j = i + 1; j < count; j++) {
                View dependent = (View) this.f3789p.get(j);
                e dependentParams = (e) dependent.getLayoutParams();
                b behavior = dependentParams.e();
                if (behavior == null || !behavior.e(this, dependent, child)) {
                    continue;
                }
                if (type == 0 && dependentParams.f()) {
                    dependentParams.j();
                    continue;
                }
                boolean changed;
                if (type == 2) {
                    behavior.i(this, dependent, child);
                    changed = true;
                } else {
                    changed = behavior.h(this, dependent, child);
                }
                if (type == 1) {
                    dependentParams.o(changed);
                }
            }
        }
        P(inset);
        P(bounds);
        P(previous);
    }

    public void I(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        if (eVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = eVar.f3812k;
        if (view2 != null) {
            C(view, view2, i10);
            return;
        }
        int i11 = eVar.f3806e;
        if (i11 >= 0) {
            D(view, i11, i10);
        } else {
            B(view, i10);
        }
    }

    public void J(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    void O(View view, Rect rect) {
        ((e) view.getLayoutParams()).p(rect);
    }

    void Q() {
        if (this.f3796w && this.A != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.A);
        }
        this.B = false;
    }

    final u1 X(u1 u1Var) {
        if (e4.c.a(this.C, u1Var)) {
            return u1Var;
        }
        this.C = u1Var;
        boolean z10 = false;
        boolean z11 = u1Var != null && u1Var.l() > 0;
        this.D = z11;
        if (!z11 && getBackground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        u1 u1VarF = f(u1Var);
        requestLayout();
        return u1VarF;
    }

    void b() {
        if (this.f3796w) {
            if (this.A == null) {
                this.A = new f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.A);
        }
        this.B = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0090  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        e eVar = (e) view.getLayoutParams();
        b bVar = eVar.f3802a;
        if (bVar != null) {
            float fD = bVar.d(this, view);
            if (fD > 0.0f) {
                if (this.f3792s == null) {
                    this.f3792s = new Paint();
                }
                this.f3792s.setColor(eVar.f3802a.c(this, view));
                this.f3792s.setAlpha(d(Math.round(fD * 255.0f), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f3792s);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.E;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    void g() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (z(getChildAt(i10))) {
                z10 = true;
                break;
            }
        }
        if (z10 != this.B) {
            if (z10) {
                b();
            } else {
                Q();
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        N();
        return Collections.unmodifiableList(this.f3789p);
    }

    public final u1 getLastWindowInsets() {
        return this.C;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.H.a();
    }

    public Drawable getStatusBarBackground() {
        return this.E;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // f4.d0
    public void j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        b bVarE;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.i(i14) && (bVarE = eVar.e()) != null) {
                    int[] iArr2 = this.f3793t;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVarE.t(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    iMax = i12 > 0 ? Math.max(iMax, this.f3793t[0]) : Math.min(iMax, this.f3793t[0]);
                    iMax2 = i13 > 0 ? Math.max(iMax2, this.f3793t[1]) : Math.min(iMax2, this.f3793t[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            H(1);
        }
    }

    @Override // f4.c0
    public void k(View view, int i10, int i11, int i12, int i13, int i14) {
        j(view, i10, i11, i12, i13, 0, this.f3794u);
    }

    @Override // f4.c0
    public boolean l(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                b bVarE = eVar.e();
                if (bVarE != null) {
                    boolean zA = bVarE.A(this, childAt, view, view2, i10, i11);
                    z10 |= zA;
                    eVar.q(i11, zA);
                } else {
                    eVar.q(i11, false);
                }
            }
        }
        return z10;
    }

    @Override // f4.c0
    public void m(View view, View view2, int i10, int i11) {
        b bVarE;
        View view3;
        View view4;
        int i12;
        int i13;
        this.H.c(view, view2, i10, i11);
        this.f3799z = view2;
        int childCount = getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.i(i11) && (bVarE = eVar.e()) != null) {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
                bVarE.v(this, childAt, view3, view4, i12, i13);
            } else {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
            }
            i14++;
            view = view3;
            view2 = view4;
            i10 = i12;
            i11 = i13;
        }
    }

    @Override // f4.c0
    public void n(View view, int i10) {
        this.H.d(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.i(i10)) {
                b bVarE = eVar.e();
                if (bVarE != null) {
                    bVarE.C(this, childAt, view, i10);
                }
                eVar.k(i10);
                eVar.j();
            }
        }
        this.f3799z = null;
    }

    @Override // f4.c0
    public void o(View view, int i10, int i11, int[] iArr, int i12) {
        b bVarE;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.i(i12) && (bVarE = eVar.e()) != null) {
                    int[] iArr2 = this.f3793t;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVarE.q(this, childAt, view, i10, i11, iArr2, i12);
                    iMax = i10 > 0 ? Math.max(iMax, this.f3793t[0]) : Math.min(iMax, this.f3793t[0]);
                    iMax2 = i11 > 0 ? Math.max(iMax2, this.f3793t[1]) : Math.min(iMax2, this.f3793t[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            H(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
        if (this.B) {
            if (this.A == null) {
                this.A = new f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.A);
        }
        if (this.C == null && u0.A(this)) {
            u0.l0(this);
        }
        this.f3796w = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        R();
        if (this.B && this.A != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.A);
        }
        View view = this.f3799z;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f3796w = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.D || this.E == null) {
            return;
        }
        u1 u1Var = this.C;
        int iL = u1Var != null ? u1Var.l() : 0;
        if (iL > 0) {
            this.E.setBounds(0, 0, getWidth(), iL);
            this.E.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            R();
        }
        boolean zM = M(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM;
        }
        this.f3798y = null;
        R();
        return zM;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        b bVarE;
        int iD = u0.D(this);
        int size = this.f3789p.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) this.f3789p.get(i14);
            if (view.getVisibility() != 8 && ((bVarE = ((e) view.getLayoutParams()).e()) == null || !bVarE.l(this, view, iD))) {
                I(view, iD);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthSpec, int heightSpec) {
        N();
        g();
        int left = getPaddingLeft();
        int top = getPaddingTop();
        int right = getPaddingRight();
        int bottom = getPaddingBottom();
        int direction = u0.D(this);
        boolean rtl = direction == 1;
        int mode = View.MeasureSpec.getMode(widthSpec);
        int width = View.MeasureSpec.getSize(widthSpec);
        int mode2 = View.MeasureSpec.getMode(heightSpec);
        int height = View.MeasureSpec.getSize(heightSpec);
        int horizontalPadding = left + right;
        int verticalPadding = top + bottom;
        int maxWidth = getSuggestedMinimumWidth();
        int maxHeight = getSuggestedMinimumHeight();
        boolean applyInsets = this.C != null && u0.A(this);
        int count = this.f3789p.size();
        int state = 0;
        for (int i = 0; i < count; i++) {
            View child = (View) this.f3789p.get(i);
            if (child.getVisibility() == View.GONE) {
                continue;
            }
            e params = (e) child.getLayoutParams();
            int widthUsed = 0;
            int anchor = params.f3806e;
            if (anchor >= 0 && mode != View.MeasureSpec.UNSPECIFIED) {
                int key = v(anchor);
                int gravity = s.b(U(params.f3804c), direction) & 7;
                if ((gravity == 3 && !rtl) || (gravity == 5 && rtl)) {
                    widthUsed = Math.max(0, width - right - key);
                } else if ((gravity == 5 && !rtl) || (gravity == 3 && rtl)) {
                    widthUsed = Math.max(0, key - left);
                }
            }
            int childWidthSpec = widthSpec;
            int childHeightSpec = heightSpec;
            if (applyInsets && !u0.A(child)) {
                int horizontalInsets = this.C.j() + this.C.k();
                int verticalInsets = this.C.l() + this.C.i();
                childWidthSpec = View.MeasureSpec.makeMeasureSpec(width - horizontalInsets, mode);
                childHeightSpec = View.MeasureSpec.makeMeasureSpec(height - verticalInsets, mode2);
            }
            b behavior = params.e();
            if (behavior == null || !behavior.m(this, child, childWidthSpec, widthUsed, childHeightSpec, 0)) {
                J(child, childWidthSpec, widthUsed, childHeightSpec, 0);
            }
            maxWidth = Math.max(maxWidth, horizontalPadding + child.getMeasuredWidth() + params.leftMargin + params.rightMargin);
            maxHeight = Math.max(maxHeight, verticalPadding + child.getMeasuredHeight() + params.topMargin + params.bottomMargin);
            state = View.combineMeasuredStates(state, child.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(maxWidth, widthSpec, state & View.MEASURED_STATE_MASK),
                View.resolveSizeAndState(maxHeight, heightSpec, state << View.MEASURED_HEIGHT_STATE_SHIFT));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        b bVarE;
        View view2;
        float f12;
        float f13;
        boolean z11;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zN = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
                z11 = z10;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.i(0) && (bVarE = eVar.e()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                    zN |= bVarE.n(this, childAt, view2, f12, f13, z11);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
            z10 = z11;
        }
        if (zN) {
            H(1);
        }
        return zN;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        b bVarE;
        View view2;
        float f12;
        float f13;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zO = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.i(0) && (bVarE = eVar.e()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    zO |= bVarE.o(this, childAt, view2, f12, f13);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
        }
        return zO;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        o(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        k(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        m(view, view2, i10, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.a());
        SparseArray sparseArray = gVar.f3821r;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            b bVarE = x(childAt).e();
            if (id2 != -1 && bVarE != null && (parcelable2 = (Parcelable) sparseArray.get(id2)) != null) {
                bVarE.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableY;
        g gVar = new g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            b bVarE = ((e) childAt.getLayoutParams()).e();
            if (id2 != -1 && bVarE != null && (parcelableY = bVarE.y(this, childAt)) != null) {
                sparseArray.append(id2, parcelableY);
            }
        }
        gVar.f3821r = sparseArray;
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return l(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        n(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f3798y;
        boolean z10 = false;
        if (view != null) {
            b bVarE = ((e) view.getLayoutParams()).e();
            zM = bVarE != null ? bVarE.D(this, this.f3798y, motionEvent) : false;
        } else {
            zM = M(motionEvent, 1);
            if (actionMasked != 0 && zM) {
                z10 = true;
            }
        }
        if (this.f3798y == null || actionMasked == 3) {
            zM |= super.onTouchEvent(motionEvent);
        } else if (z10) {
            MotionEvent motionEventE = E(motionEvent);
            super.onTouchEvent(motionEventE);
            motionEventE.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zM;
        }
        this.f3798y = null;
        R();
        return zM;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    void q(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            s(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List r(View view) {
        List listG = this.f3790q.g(view);
        return listG == null ? Collections.EMPTY_LIST : listG;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        b bVarE = ((e) view.getLayoutParams()).e();
        if (bVarE == null || !bVarE.w(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f3795v) {
            return;
        }
        if (this.f3798y == null) {
            c();
        }
        R();
        this.f3795v = true;
    }

    void s(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        Y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.F = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.E;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.E = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.E.setState(getDrawableState());
                }
                v3.a.m(this.E, u0.D(this));
                this.E.setVisible(getVisibility() == 0, false);
                this.E.setCallback(this);
            }
            u0.f0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? r3.a.d(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.E;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.E.setVisible(z10, false);
    }

    void t(View view, int i10, Rect rect, Rect rect2) {
        e eVar = (e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        u(i10, rect, rect2, eVar, measuredWidth, measuredHeight);
        e(eVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.E;
    }

    void w(View view, Rect rect) {
        rect.set(((e) view.getLayoutParams()).g());
    }

    e x(View view) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.f3803b) {
            c cVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                cVar = (c) superclass.getAnnotation(c.class);
                if (cVar != null) {
                    break;
                }
            }
            if (cVar != null) {
                try {
                    eVar.n((b) cVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            eVar.f3803b = true;
        }
        return eVar;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Context context2;
        CoordinatorLayout coordinatorLayout;
        this.f3789p = new ArrayList();
        this.f3790q = new androidx.coordinatorlayout.widget.a();
        this.f3791r = new ArrayList();
        this.f3793t = new int[2];
        this.f3794u = new int[2];
        this.H = new e0(this);
        TypedArray typedArrayObtainStyledAttributes = i10 == 0 ? context.obtainStyledAttributes(attributeSet, o3.c.f14874a, 0, o3.b.f14873a) : context.obtainStyledAttributes(attributeSet, o3.c.f14874a, i10, 0);
        if (i10 == 0) {
            coordinatorLayout = this;
            context2 = context;
            u0.m0(coordinatorLayout, context2, o3.c.f14874a, attributeSet, typedArrayObtainStyledAttributes, 0, o3.b.f14873a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            u0.m0(coordinatorLayout, context2, o3.c.f14874a, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(o3.c.f14875b, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f3797x = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f3797x.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr = coordinatorLayout.f3797x;
                iArr[i11] = (int) (iArr[i11] * f10);
            }
        }
        coordinatorLayout.E = typedArrayObtainStyledAttributes.getDrawable(o3.c.f14876c);
        typedArrayObtainStyledAttributes.recycle();
        Y();
        super.setOnHierarchyChangeListener(new d());
        if (u0.B(this) == 0) {
            u0.y0(this, 1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static class g extends m4.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        SparseArray f3821r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f3821r = new SparseArray(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f3821r.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // m4.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray sparseArray = this.f3821r;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f3821r.keyAt(i11);
                parcelableArr[i11] = (Parcelable) this.f3821r.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b f3802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3806e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3807f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3808g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3809h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3810i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3811j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f3812k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f3813l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f3814m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f3815n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f3816o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f3817p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f3818q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f3819r;

        public e(int i10, int i11) {
            super(i10, i11);
            this.f3803b = false;
            this.f3804c = 0;
            this.f3805d = 0;
            this.f3806e = -1;
            this.f3807f = -1;
            this.f3808g = 0;
            this.f3809h = 0;
            this.f3818q = new Rect();
        }

        private void m(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f3807f);
            this.f3812k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f3813l = null;
                    this.f3812k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f3807f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f3813l = null;
                this.f3812k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f3813l = null;
                    this.f3812k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = (View) parent;
                }
            }
            this.f3813l = viewFindViewById;
        }

        private boolean r(View view, int i10) {
            int iB = s.b(((e) view.getLayoutParams()).f3808g, i10);
            return iB != 0 && (s.b(this.f3809h, i10) & iB) == iB;
        }

        private boolean s(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f3812k.getId() != this.f3807f) {
                return false;
            }
            View view2 = this.f3812k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f3813l = null;
                    this.f3812k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f3813l = view2;
            return true;
        }

        boolean a() {
            return this.f3812k == null && this.f3807f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f3813l || r(view2, u0.D(coordinatorLayout))) {
                return true;
            }
            b bVar = this.f3802a;
            return bVar != null && bVar.e(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f3802a == null) {
                this.f3814m = false;
            }
            return this.f3814m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f3807f == -1) {
                this.f3813l = null;
                this.f3812k = null;
                return null;
            }
            if (this.f3812k == null || !s(view, coordinatorLayout)) {
                m(view, coordinatorLayout);
            }
            return this.f3812k;
        }

        public b e() {
            return this.f3802a;
        }

        boolean f() {
            return this.f3817p;
        }

        Rect g() {
            return this.f3818q;
        }

        boolean h(CoordinatorLayout coordinatorLayout, View view) {
            boolean z10 = this.f3814m;
            if (z10) {
                return true;
            }
            b bVar = this.f3802a;
            boolean zA = (bVar != null ? bVar.a(coordinatorLayout, view) : false) | z10;
            this.f3814m = zA;
            return zA;
        }

        boolean i(int i10) {
            if (i10 == 0) {
                return this.f3815n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f3816o;
        }

        void j() {
            this.f3817p = false;
        }

        void k(int i10) {
            q(i10, false);
        }

        void l() {
            this.f3814m = false;
        }

        public void n(b bVar) {
            b bVar2 = this.f3802a;
            if (bVar2 != bVar) {
                if (bVar2 != null) {
                    bVar2.j();
                }
                this.f3802a = bVar;
                this.f3819r = null;
                this.f3803b = true;
                if (bVar != null) {
                    bVar.g(this);
                }
            }
        }

        void o(boolean z10) {
            this.f3817p = z10;
        }

        void p(Rect rect) {
            this.f3818q.set(rect);
        }

        void q(int i10, boolean z10) {
            if (i10 == 0) {
                this.f3815n = z10;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f3816o = z10;
            }
        }

        e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3803b = false;
            this.f3804c = 0;
            this.f3805d = 0;
            this.f3806e = -1;
            this.f3807f = -1;
            this.f3808g = 0;
            this.f3809h = 0;
            this.f3818q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o3.c.f14877d);
            this.f3804c = typedArrayObtainStyledAttributes.getInteger(o3.c.f14878e, 0);
            this.f3807f = typedArrayObtainStyledAttributes.getResourceId(o3.c.f14879f, -1);
            this.f3805d = typedArrayObtainStyledAttributes.getInteger(o3.c.f14880g, 0);
            this.f3806e = typedArrayObtainStyledAttributes.getInteger(o3.c.f14884k, -1);
            this.f3808g = typedArrayObtainStyledAttributes.getInt(o3.c.f14883j, 0);
            this.f3809h = typedArrayObtainStyledAttributes.getInt(o3.c.f14882i, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(o3.c.f14881h);
            this.f3803b = zHasValue;
            if (zHasValue) {
                this.f3802a = CoordinatorLayout.K(context, attributeSet, typedArrayObtainStyledAttributes.getString(o3.c.f14881h));
            }
            typedArrayObtainStyledAttributes.recycle();
            b bVar = this.f3802a;
            if (bVar != null) {
                bVar.g(this);
            }
        }

        public e(e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f3803b = false;
            this.f3804c = 0;
            this.f3805d = 0;
            this.f3806e = -1;
            this.f3807f = -1;
            this.f3808g = 0;
            this.f3809h = 0;
            this.f3818q = new Rect();
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3803b = false;
            this.f3804c = 0;
            this.f3805d = 0;
            this.f3806e = -1;
            this.f3807f = -1;
            this.f3808g = 0;
            this.f3809h = 0;
            this.f3818q = new Rect();
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3803b = false;
            this.f3804c = 0;
            this.f3805d = 0;
            this.f3806e = -1;
            this.f3807f = -1;
            this.f3808g = 0;
            this.f3809h = 0;
            this.f3818q = new Rect();
        }
    }
}
