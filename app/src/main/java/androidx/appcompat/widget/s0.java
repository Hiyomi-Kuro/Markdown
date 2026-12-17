package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import kotlin.jvm.internal.IntCompanionObject;
import migration.probe.alias.__NativeAliasRootH;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class s0 implements androidx.appcompat.view.menu.p {
    private static Method V;
    private static Method W;
    private static Method X;
    private int A;
    private boolean B;
    private boolean C;
    int D;
    private View E;
    private int F;
    private DataSetObserver G;
    private View H;
    private Drawable I;
    private AdapterView.OnItemClickListener J;
    private AdapterView.OnItemSelectedListener K;
    final i L;
    private final h M;
    private final g N;
    private final e O;
    private Runnable P;
    final Handler Q;
    private final Rect R;
    private Rect S;
    private boolean T;
    PopupWindow U;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f1938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ListAdapter f1939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    o0 f1940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1943u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1944v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1945w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1946x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1947y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1948z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewT = s0.this.t();
            if (viewT == null || viewT.getWindowToken() == null) {
                return;
            }
            s0.this.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            o0 o0Var;
            if (i10 == -1 || (o0Var = s0.this.f1940r) == null) {
                return;
            }
            o0Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s0.this.r();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (s0.this.a()) {
                s0.this.b();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            s0.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || s0.this.A() || s0.this.U.getContentView() == null) {
                return;
            }
            s0 s0Var = s0.this;
            s0Var.Q.removeCallbacks(s0Var.L);
            s0.this.L.run();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = s0.this.U) != null && popupWindow.isShowing() && x10 >= 0 && x10 < s0.this.U.getWidth() && y10 >= 0 && y10 < s0.this.U.getHeight()) {
                s0 s0Var = s0.this;
                s0Var.Q.postDelayed(s0Var.L, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            s0 s0Var2 = s0.this;
            s0Var2.Q.removeCallbacks(s0Var2.L);
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o0 o0Var = s0.this.f1940r;
            if (o0Var == null || !f4.u0.S(o0Var) || s0.this.f1940r.getCount() <= s0.this.f1940r.getChildCount()) {
                return;
            }
            int childCount = s0.this.f1940r.getChildCount();
            s0 s0Var = s0.this;
            if (childCount <= s0Var.D) {
                s0Var.U.setInputMethodMode(2);
                s0.this.b();
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i10 <= 28) {
            try {
                V = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                X = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                W = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public s0(Context context) {
        this(context, null, __NativeAliasRootH.listPopupWindowStyle());
    }

    private void C() {
        View view = this.E;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.E);
            }
        }
    }

    private void O(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.U, z10);
            return;
        }
        Method method = V;
        if (method != null) {
            try {
                method.invoke(this.U, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int q() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f1940r == null) {
            Context context = this.f1938p;
            this.P = new a();
            o0 o0VarS = s(context, !this.T);
            this.f1940r = o0VarS;
            Drawable drawable = this.I;
            if (drawable != null) {
                o0VarS.setSelector(drawable);
            }
            this.f1940r.setAdapter(this.f1939q);
            this.f1940r.setOnItemClickListener(this.J);
            this.f1940r.setFocusable(true);
            this.f1940r.setFocusableInTouchMode(true);
            this.f1940r.setOnItemSelectedListener(new b());
            this.f1940r.setOnScrollListener(this.N);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.K;
            if (onItemSelectedListener != null) {
                this.f1940r.setOnItemSelectedListener(onItemSelectedListener);
            }
            o0 o0Var = this.f1940r;
            View view2 = this.E;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.F;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(o0Var, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.F);
                } else {
                    linearLayout.addView(o0Var, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f1942t;
                if (i13 >= 0) {
                    i11 = IntCompanionObject.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = o0Var;
            }
            this.U.setContentView(view);
        } else {
            View view3 = this.E;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.U.getBackground();
        if (background != null) {
            background.getPadding(this.R);
            Rect rect = this.R;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f1946x) {
                this.f1944v = -i14;
            }
        } else {
            this.R.setEmpty();
            i10 = 0;
        }
        int iU = u(t(), this.f1944v, this.U.getInputMethodMode() == 2);
        if (this.B || this.f1941s == -1) {
            return iU + i10;
        }
        int i15 = this.f1942t;
        if (i15 == -2) {
            int i16 = this.f1938p.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.R;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), IntCompanionObject.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f1938p.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.R;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f1940r.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i10 + this.f1940r.getPaddingTop() + this.f1940r.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int u(View view, int i10, boolean z10) {
        if (Build.VERSION.SDK_INT > 23) {
            return c.a(this.U, view, i10, z10);
        }
        Method method = W;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.U, view, Integer.valueOf(i10), Boolean.valueOf(z10))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.U.getMaxAvailableHeight(view, i10);
    }

    public boolean A() {
        return this.U.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.T;
    }

    public void D(View view) {
        this.H = view;
    }

    public void E(int i10) {
        this.U.setAnimationStyle(i10);
    }

    public void F(int i10) {
        Drawable background = this.U.getBackground();
        if (background == null) {
            R(i10);
            return;
        }
        background.getPadding(this.R);
        Rect rect = this.R;
        this.f1942t = rect.left + rect.right + i10;
    }

    public void G(int i10) {
        this.A = i10;
    }

    public void H(Rect rect) {
        this.S = rect != null ? new Rect(rect) : null;
    }

    public void I(int i10) {
        this.U.setInputMethodMode(i10);
    }

    public void J(boolean z10) {
        this.T = z10;
        this.U.setFocusable(z10);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.U.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.J = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.K = onItemSelectedListener;
    }

    public void N(boolean z10) {
        this.f1948z = true;
        this.f1947y = z10;
    }

    public void P(int i10) {
        this.F = i10;
    }

    public void Q(int i10) {
        o0 o0Var = this.f1940r;
        if (!a() || o0Var == null) {
            return;
        }
        o0Var.setListSelectionHidden(false);
        o0Var.setSelection(i10);
        if (o0Var.getChoiceMode() != 0) {
            o0Var.setItemChecked(i10, true);
        }
    }

    public void R(int i10) {
        this.f1942t = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.U.isShowing();
    }

    @Override // androidx.appcompat.view.menu.p
    public void b() {
        int iQ = q();
        boolean zA = A();
        androidx.core.widget.g.b(this.U, this.f1945w);
        if (this.U.isShowing()) {
            if (f4.u0.S(t())) {
                int width = this.f1942t;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i10 = this.f1941s;
                if (i10 == -1) {
                    if (!zA) {
                        iQ = -1;
                    }
                    if (zA) {
                        this.U.setWidth(this.f1942t == -1 ? -1 : 0);
                        this.U.setHeight(0);
                    } else {
                        this.U.setWidth(this.f1942t == -1 ? -1 : 0);
                        this.U.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iQ = i10;
                }
                this.U.setOutsideTouchable((this.C || this.B) ? false : true);
                this.U.update(t(), this.f1943u, this.f1944v, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f1942t;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i11 = this.f1941s;
        if (i11 == -1) {
            iQ = -1;
        } else if (i11 != -2) {
            iQ = i11;
        }
        this.U.setWidth(width2);
        this.U.setHeight(iQ);
        O(true);
        this.U.setOutsideTouchable((this.C || this.B) ? false : true);
        this.U.setTouchInterceptor(this.M);
        if (this.f1948z) {
            androidx.core.widget.g.a(this.U, this.f1947y);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = X;
            if (method != null) {
                try {
                    method.invoke(this.U, this.S);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.a(this.U, this.S);
        }
        androidx.core.widget.g.c(this.U, t(), this.f1943u, this.f1944v, this.A);
        this.f1940r.setSelection(-1);
        if (!this.T || this.f1940r.isInTouchMode()) {
            r();
        }
        if (this.T) {
            return;
        }
        this.Q.post(this.O);
    }

    public int c() {
        return this.f1943u;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.U.dismiss();
        C();
        this.U.setContentView(null);
        this.f1940r = null;
        this.Q.removeCallbacks(this.L);
    }

    public void e(int i10) {
        this.f1943u = i10;
    }

    public Drawable h() {
        return this.U.getBackground();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        return this.f1940r;
    }

    public void k(Drawable drawable) {
        this.U.setBackgroundDrawable(drawable);
    }

    public void l(int i10) {
        this.f1944v = i10;
        this.f1946x = true;
    }

    public int o() {
        if (this.f1946x) {
            return this.f1944v;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.G;
        if (dataSetObserver == null) {
            this.G = new f();
        } else {
            ListAdapter listAdapter2 = this.f1939q;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1939q = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.G);
        }
        o0 o0Var = this.f1940r;
        if (o0Var != null) {
            o0Var.setAdapter(this.f1939q);
        }
    }

    public void r() {
        o0 o0Var = this.f1940r;
        if (o0Var != null) {
            o0Var.setListSelectionHidden(true);
            o0Var.requestLayout();
        }
    }

    o0 s(Context context, boolean z10) {
        return new o0(context, z10);
    }

    public View t() {
        return this.H;
    }

    public Object v() {
        if (a()) {
            return this.f1940r.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f1940r.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f1940r.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.f1940r.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f1942t;
    }

    public s0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public s0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f1941s = -2;
        this.f1942t = -2;
        this.f1945w = 1002;
        this.A = 0;
        this.B = false;
        this.C = false;
        this.D = IntCompanionObject.MAX_VALUE;
        this.F = 0;
        this.L = new i();
        this.M = new h();
        this.N = new g();
        this.O = new e();
        this.R = new Rect();
        this.f1938p = context;
        this.Q = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, __NativeAliasRootH.listPopupWindowStyleable(), i10, i11);
        this.f1943u = typedArrayObtainStyledAttributes.getDimensionPixelOffset(__NativeAliasRootH.dropDownHorizontalOffsetIndex(), 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(__NativeAliasRootH.dropDownVerticalOffsetIndex(), 0);
        this.f1944v = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1946x = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        t tVar = new t(context, attributeSet, i10, i11);
        this.U = tVar;
        tVar.setInputMethodMode(1);
    }
}
