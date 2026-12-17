package f4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap f10138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f10139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f10140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ThreadLocal f10141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f10142e = {p3.b.f15846b, p3.b.f15847c, p3.b.f15858n, p3.b.f15869y, p3.b.B, p3.b.C, p3.b.D, p3.b.E, p3.b.F, p3.b.G, p3.b.f15848d, p3.b.f15849e, p3.b.f15850f, p3.b.f15851g, p3.b.f15852h, p3.b.f15853i, p3.b.f15854j, p3.b.f15855k, p3.b.f15856l, p3.b.f15857m, p3.b.f15859o, p3.b.f15860p, p3.b.f15861q, p3.b.f15862r, p3.b.f15863s, p3.b.f15864t, p3.b.f15865u, p3.b.f15866v, p3.b.f15867w, p3.b.f15868x, p3.b.f15870z, p3.b.A};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h0 f10143f = new h0() { // from class: f4.t0
        @Override // f4.h0
        public final f4.d a(f4.d dVar) {
            return u0.a(dVar);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final e f10144g = new e();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends f {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // f4.u0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(View view, Boolean bool) {
            k.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean j(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }

        @Override // f4.u0.f
        public void d(View view, Object obj) {
            i(view, (Boolean) obj);
        }

        @Override // f4.u0.f
        public boolean g(Object obj, Object obj2) {
            return j((Boolean) obj, (Boolean) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends f {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // f4.u0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return k.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(View view, CharSequence charSequence) {
            k.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean j(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }

        @Override // f4.u0.f
        public void d(View view, Object obj) {
            i(view, (CharSequence) obj);
        }

        @Override // f4.u0.f
        public boolean g(Object obj, Object obj2) {
            return j((CharSequence) obj, (CharSequence) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c extends f {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // f4.u0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return m.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(View view, CharSequence charSequence) {
            m.b(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean j(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }

        @Override // f4.u0.f
        public void d(View view, Object obj) {
            i(view, (CharSequence) obj);
        }

        @Override // f4.u0.f
        public boolean g(Object obj, Object obj2) {
            return j((CharSequence) obj, (CharSequence) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d extends f {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // f4.u0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(View view, Boolean bool) {
            k.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean j(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }

        @Override // f4.u0.f
        public void d(View view, Object obj) {
            i(view, (Boolean) obj);
        }

        @Override // f4.u0.f
        public boolean g(Object obj, Object obj2) {
            return j((Boolean) obj, (Boolean) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final WeakHashMap f10145p = new WeakHashMap();

        e() {
        }

        private void b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z10 = view.isShown() && view.getWindowVisibility() == 0;
            if (zBooleanValue != z10) {
                u0.X(view, z10 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z10));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f10145p.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f10145p.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.f10145p.entrySet().iterator();
                while (it.hasNext()) {
                    b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f10147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10149d;

        f(int i10, Class cls, int i11) {
            this(i10, cls, 0, i11);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f10148c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract Object c(View view);

        abstract void d(View view, Object obj);

        Object e(View view) {
            if (b()) {
                return c(view);
            }
            Object tag = view.getTag(this.f10146a);
            if (this.f10147b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(View view, Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                u0.l(view);
                view.setTag(this.f10146a, obj);
                u0.X(view, this.f10149d);
            }
        }

        abstract boolean g(Object obj, Object obj2);

        f(int i10, Class cls, int i11, int i12) {
            this.f10146a = i10;
            this.f10147b = cls;
            this.f10149d = i11;
            this.f10148c = i12;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class h {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            u1 f10150a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f10151b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f0 f10152c;

            a(View view, f0 f0Var) {
                this.f10151b = view;
                this.f10152c = f0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                u1 u1VarY = u1.y(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.a(windowInsets, this.f10151b);
                    if (u1VarY.equals(this.f10150a)) {
                        return this.f10152c.a(view, u1VarY).w();
                    }
                }
                this.f10150a = u1VarY;
                u1 u1VarA = this.f10152c.a(view, u1VarY);
                if (i10 >= 30) {
                    return u1VarA.w();
                }
                u0.l0(view);
                return u1VarA.w();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(p3.b.S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static u1 b(View view, u1 u1Var, Rect rect) {
            WindowInsets windowInsetsW = u1Var.w();
            if (windowInsetsW != null) {
                return u1.y(view.computeSystemWindowInsets(windowInsetsW, rect), view);
            }
            rect.setEmpty();
            return u1Var;
        }

        static ColorStateList c(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode d(View view) {
            return view.getBackgroundTintMode();
        }

        static float e(View view) {
            return view.getElevation();
        }

        public static u1 f(View view) {
            return u1.a.a(view);
        }

        static String g(View view) {
            return view.getTransitionName();
        }

        static float h(View view) {
            return view.getZ();
        }

        static boolean i(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void j(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void k(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void l(View view, float f10) {
            view.setElevation(f10);
        }

        static void m(View view, f0 f0Var) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(p3.b.L, f0Var);
            }
            if (f0Var == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(p3.b.S));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, f0Var));
            }
        }

        static void n(View view, String str) {
            view.setTransitionName(str);
        }

        static void o(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class i {
        public static u1 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            u1 u1VarX = u1.x(rootWindowInsets);
            u1VarX.u(u1VarX);
            u1VarX.d(view.getRootView());
            return u1VarX;
        }

        static void b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class j {
        static int a(View view) {
            return view.getImportantForAutofill();
        }

        static void b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class k {
        static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class l {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class m {
        static CharSequence a(View view) {
            return view.getStateDescription();
        }

        static void b(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class n {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static f4.d b(View view, f4.d dVar) {
            ContentInfo contentInfoF = dVar.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? dVar : f4.d.g(contentInfoPerformReceiveContent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ArrayList f10153d = new ArrayList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap f10154a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray f10155b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference f10156c = null;

        o() {
        }

        static o a(View view) {
            o oVar = (o) view.getTag(p3.b.Q);
            if (oVar != null) {
                return oVar;
            }
            o oVar2 = new o();
            view.setTag(p3.b.Q, oVar2);
            return oVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f10154a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.f10155b == null) {
                this.f10155b = new SparseArray();
            }
            return this.f10155b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(p3.b.R);
            if (arrayList == null || (size = arrayList.size() - 1) < 0) {
                return false;
            }
            androidx.appcompat.app.g0.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            WeakHashMap weakHashMap = this.f10154a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f10153d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f10154a == null) {
                        this.f10154a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f10153d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f10154a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f10154a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(viewC));
                }
            }
            return viewC != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.f10156c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f10156c = new WeakReference(keyEvent);
            SparseArray sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static boolean A(View view) {
        return view.getFitsSystemWindows();
    }

    public static void A0(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            j.b(view, i10);
        }
    }

    public static int B(View view) {
        return view.getImportantForAccessibility();
    }

    public static void B0(View view, int i10) {
        view.setLabelFor(i10);
    }

    public static int C(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return j.a(view);
        }
        return 0;
    }

    public static void C0(View view, f0 f0Var) {
        h.m(view, f0Var);
    }

    public static int D(View view) {
        return view.getLayoutDirection();
    }

    public static void D0(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    public static int E(View view) {
        return view.getMinimumHeight();
    }

    public static void E0(View view, boolean z10) {
        n0().f(view, Boolean.valueOf(z10));
    }

    public static int F(View view) {
        return view.getMinimumWidth();
    }

    public static void F0(View view, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 23) {
            i.b(view, i10, i11);
        }
    }

    public static String[] G(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.a(view) : (String[]) view.getTag(p3.b.N);
    }

    public static void G0(View view, String str) {
        h.n(view, str);
    }

    public static int H(View view) {
        return view.getPaddingEnd();
    }

    public static void H0(View view, h1.b bVar) {
        h1.e(view, bVar);
    }

    public static int I(View view) {
        return view.getPaddingStart();
    }

    private static f I0() {
        return new c(p3.b.P, CharSequence.class, 64, 30);
    }

    public static u1 J(View view) {
        return Build.VERSION.SDK_INT >= 23 ? i.a(view) : h.f(view);
    }

    public static void J0(View view) {
        h.o(view);
    }

    public static CharSequence K(View view) {
        return (CharSequence) I0().e(view);
    }

    private static void K0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static String L(View view) {
        return h.g(view);
    }

    public static int M(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float N(View view) {
        return h.h(view);
    }

    public static boolean O(View view) {
        return view.hasOnClickListeners();
    }

    public static boolean P(View view) {
        return view.hasOverlappingRendering();
    }

    public static boolean Q(View view) {
        return view.hasTransientState();
    }

    public static boolean R(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean S(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean T(View view) {
        return view.isLaidOut();
    }

    public static boolean U(View view) {
        return h.i(view);
    }

    public static boolean V(View view) {
        return view.isPaddingRelative();
    }

    public static boolean W(View view) {
        Boolean bool = (Boolean) n0().e(view);
        return bool != null && bool.booleanValue();
    }

    static void X(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = q(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(q(view));
                    z0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i10);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(q(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    public static void Y(View view, int i10) {
        boolean z10;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i10);
            return;
        }
        Rect rectY = y();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectY.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z10 = !rectY.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z10 = false;
        }
        f(view, i10);
        if (z10 && rectY.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectY);
        }
    }

    public static void Z(View view, int i10) {
        boolean z10;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i10);
            return;
        }
        Rect rectY = y();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectY.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z10 = !rectY.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z10 = false;
        }
        g(view, i10);
        if (z10 && rectY.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectY);
        }
    }

    public static /* synthetic */ f4.d a(f4.d dVar) {
        return dVar;
    }

    public static u1 a0(View view, u1 u1Var) {
        WindowInsets windowInsetsW = u1Var.w();
        if (windowInsetsW != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsW);
            if (!windowInsetsB.equals(windowInsetsW)) {
                return u1.y(windowInsetsB, view);
            }
        }
        return u1Var;
    }

    private static f b() {
        return new d(p3.b.J, Boolean.class, 28);
    }

    public static void b0(View view, g4.k0 k0Var) {
        view.onInitializeAccessibilityNodeInfo(k0Var.Z0());
    }

    public static int c(View view, CharSequence charSequence, g4.n0 n0Var) {
        int iS = s(view, charSequence);
        if (iS != -1) {
            d(view, new g4.k0.a(iS, charSequence, n0Var));
        }
        return iS;
    }

    private static f c0() {
        return new b(p3.b.K, CharSequence.class, 8, 28);
    }

    private static void d(View view, g4.k0.a aVar) {
        l(view);
        j0(aVar.b(), view);
        r(view).add(aVar);
        X(view, 0);
    }

    public static boolean d0(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    public static c1 e(View view) {
        if (f10138a == null) {
            f10138a = new WeakHashMap();
        }
        c1 c1Var = (c1) f10138a.get(view);
        if (c1Var != null) {
            return c1Var;
        }
        c1 c1Var2 = new c1(view);
        f10138a.put(view, c1Var2);
        return c1Var2;
    }

    public static f4.d e0(View view, f4.d dVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + dVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.b(view, dVar);
        }
        g0 g0Var = (g0) view.getTag(p3.b.M);
        if (g0Var == null) {
            return z(view).a(dVar);
        }
        f4.d dVarA = g0Var.a(view, dVar);
        if (dVarA == null) {
            return null;
        }
        return z(view).a(dVarA);
    }

    private static void f(View view, int i10) {
        view.offsetLeftAndRight(i10);
        if (view.getVisibility() == 0) {
            K0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                K0((View) parent);
            }
        }
    }

    public static void f0(View view) {
        view.postInvalidateOnAnimation();
    }

    private static void g(View view, int i10) {
        view.offsetTopAndBottom(i10);
        if (view.getVisibility() == 0) {
            K0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                K0((View) parent);
            }
        }
    }

    public static void g0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static u1 h(View view, u1 u1Var, Rect rect) {
        return h.b(view, u1Var, rect);
    }

    public static void h0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    public static u1 i(View view, u1 u1Var) {
        WindowInsets windowInsetsW = u1Var.w();
        if (windowInsetsW != null) {
            WindowInsets windowInsetsA = g.a(view, windowInsetsW);
            if (!windowInsetsA.equals(windowInsetsW)) {
                return u1.y(windowInsetsA, view);
            }
        }
        return u1Var;
    }

    public static void i0(View view, int i10) {
        j0(i10, view);
        X(view, 0);
    }

    static boolean j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).b(view, keyEvent);
    }

    private static void j0(int i10, View view) {
        List listR = r(view);
        for (int i11 = 0; i11 < listR.size(); i11++) {
            if (((g4.k0.a) listR.get(i11)).b() == i10) {
                listR.remove(i11);
                return;
            }
        }
    }

    static boolean k(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).f(keyEvent);
    }

    public static void k0(View view, g4.k0.a aVar, CharSequence charSequence, g4.n0 n0Var) {
        if (n0Var == null && charSequence == null) {
            i0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, n0Var));
        }
    }

    static void l(View view) {
        f4.a aVarN = n(view);
        if (aVarN == null) {
            aVarN = new f4.a();
        }
        o0(view, aVarN);
    }

    public static void l0(View view) {
        g.c(view);
    }

    public static int m() {
        return View.generateViewId();
    }

    public static void m0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.b(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    public static f4.a n(View view) {
        View.AccessibilityDelegate accessibilityDelegateO = o(view);
        if (accessibilityDelegateO == null) {
            return null;
        }
        return accessibilityDelegateO instanceof f4.a.C0171a ? ((f4.a.C0171a) accessibilityDelegateO).f10035a : new f4.a(accessibilityDelegateO);
    }

    private static f n0() {
        return new a(p3.b.O, Boolean.class, 28);
    }

    private static View.AccessibilityDelegate o(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.a(view) : p(view);
    }

    public static void o0(View view, f4.a aVar) {
        if (aVar == null && (o(view) instanceof f4.a.C0171a)) {
            aVar = new f4.a();
        }
        z0(view);
        view.setAccessibilityDelegate(aVar == null ? null : aVar.d());
    }

    private static View.AccessibilityDelegate p(View view) {
        if (f10140c) {
            return null;
        }
        if (f10139b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f10139b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f10140c = true;
                return null;
            }
        }
        try {
            Object obj = f10139b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f10140c = true;
            return null;
        }
    }

    public static void p0(View view, boolean z10) {
        b().f(view, Boolean.valueOf(z10));
    }

    public static CharSequence q(View view) {
        return (CharSequence) c0().e(view);
    }

    public static void q0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    private static List r(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(p3.b.H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(p3.b.H, arrayList2);
        return arrayList2;
    }

    public static void r0(View view, CharSequence charSequence) {
        c0().f(view, charSequence);
        if (charSequence != null) {
            f10144g.a(view);
        } else {
            f10144g.d(view);
        }
    }

    private static int s(View view, CharSequence charSequence) {
        List listR = r(view);
        for (int i10 = 0; i10 < listR.size(); i10++) {
            if (TextUtils.equals(charSequence, ((g4.k0.a) listR.get(i10)).c())) {
                return ((g4.k0.a) listR.get(i10)).b();
            }
        }
        int i11 = 0;
        int i12 = -1;
        while (true) {
            int[] iArr = f10142e;
            if (i11 >= iArr.length || i12 != -1) {
                break;
            }
            int i13 = iArr[i11];
            boolean z10 = true;
            for (int i14 = 0; i14 < listR.size(); i14++) {
                z10 &= ((g4.k0.a) listR.get(i14)).b() != i13;
            }
            if (z10) {
                i12 = i13;
            }
            i11++;
        }
        return i12;
    }

    public static void s0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static ColorStateList t(View view) {
        return h.c(view);
    }

    public static void t0(View view, ColorStateList colorStateList) {
        h.j(view, colorStateList);
    }

    public static PorterDuff.Mode u(View view) {
        return h.d(view);
    }

    public static void u0(View view, PorterDuff.Mode mode) {
        h.k(view, mode);
    }

    public static Rect v(View view) {
        return view.getClipBounds();
    }

    public static void v0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static Display w(View view) {
        return view.getDisplay();
    }

    public static void w0(View view, float f10) {
        h.l(view, f10);
    }

    public static float x(View view) {
        return h.e(view);
    }

    public static void x0(View view, boolean z10) {
        view.setHasTransientState(z10);
    }

    private static Rect y() {
        if (f10141d == null) {
            f10141d = new ThreadLocal();
        }
        Rect rect = (Rect) f10141d.get();
        if (rect == null) {
            rect = new Rect();
            f10141d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void y0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static h0 z(View view) {
        return view instanceof h0 ? (h0) view : f10143f;
    }

    private static void z0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }
}
