package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_l2_7ca6ee {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f2971f = new b(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f2972g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f2973h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f2974a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f2975b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f2976c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f2977d = new c(new c.a() { // from class: androidx.compose.ui.platform.k2
        @Override // androidx.compose.ui.platform.l2.c.a
        public final View a(View view, View view2) {
            return __NativeAlias_l2_7ca6ee.p(__NativeAlias_l2_7ca6ee.this, view, view2);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f2978e = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public __NativeAlias_l2_7ca6ee initialValue() {
            return new __NativeAlias_l2_7ca6ee();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final __NativeAlias_l2_7ca6ee a() {
            Object obj = __NativeAlias_l2_7ca6ee.f2973h.get();
            m9.t.b(obj);
            return (__NativeAlias_l2_7ca6ee) obj;
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f2979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p.o0 f2980b = p.z0.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p.p0 f2981c = p.b1.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p.o0 f2982d = p.z0.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p.k0 f2983e = p.s0.b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f2984f;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public interface a {
            View a(View view, View view2);
        }

        public c(a aVar) {
            this.f2979a = aVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(View view, View view2) {
            if (view == view2) {
                return 0;
            }
            if (view == null) {
                return -1;
            }
            if (view2 == null) {
                return 1;
            }
            View view3 = (View) this.f2982d.e(view);
            View view4 = (View) this.f2982d.e(view2);
            if (view3 == view4 && view3 != null) {
                if (view == view3) {
                    return -1;
                }
                return (view2 == view3 || this.f2980b.e(view) == null) ? 1 : -1;
            }
            if (view3 != null) {
                view = view3;
            }
            if (view4 != null) {
                view2 = view4;
            }
            if (view3 == null && view4 == null) {
                return 0;
            }
            return this.f2983e.c(view) < this.f2983e.c(view2) ? -1 : 1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            return a((View) obj, (View) obj2);
        }

        public final void b() {
            this.f2984f = null;
            this.f2982d.k();
            this.f2981c.m();
            this.f2983e.j();
            this.f2980b.k();
        }

        public final void c(ArrayList arrayList, View view) {
            this.f2984f = view;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f2983e.u((View) arrayList.get(i10), i10);
            }
            int size2 = arrayList.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i11 = size2 - 1;
                    View view2 = (View) arrayList.get(size2);
                    View viewA = this.f2979a.a(view, view2);
                    if (viewA != null && this.f2983e.a(viewA)) {
                        this.f2980b.x(view2, viewA);
                        this.f2981c.h(viewA);
                    }
                    if (i11 < 0) {
                        break;
                    } else {
                        size2 = i11;
                    }
                }
            }
            int size3 = arrayList.size() - 1;
            if (size3 < 0) {
                return;
            }
            while (true) {
                int i12 = size3 - 1;
                View view3 = (View) arrayList.get(size3);
                if (((View) this.f2980b.e(view3)) != null && !this.f2981c.a(view3)) {
                    d(view3);
                }
                if (i12 < 0) {
                    return;
                } else {
                    size3 = i12;
                }
            }
        }

        public final void d(View view) {
            View view2 = view;
            while (view != null) {
                View view3 = (View) this.f2982d.e(view);
                if (view3 != null) {
                    if (view3 == view2) {
                        return;
                    }
                    view = view2;
                    view2 = view3;
                }
                this.f2982d.x(view, view2);
                view = (View) this.f2980b.e(view);
            }
        }
    }

    private final View c(ViewGroup viewGroup, Rect rect, int i10) {
        ViewGroup viewGroupJ = j(viewGroup, null);
        ArrayList arrayList = this.f2978e;
        try {
            arrayList.clear();
            __NativeAlias_m2_7ca6ee.d(viewGroupJ, arrayList, i10);
            if (arrayList.isEmpty()) {
                return null;
            }
            return e(viewGroupJ, null, rect, i10, arrayList);
        } finally {
            arrayList.clear();
        }
    }

    private final View e(ViewGroup viewGroup, View view, Rect rect, int i10, ArrayList arrayList) {
        Rect rect2 = this.f2974a;
        if (view != null) {
            view.getFocusedRect(rect2);
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        } else if (rect != null) {
            rect2.set(rect);
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 17 || i10 == 33) {
                    n(viewGroup, rect2);
                } else if (i10 == 66 || i10 == 130) {
                    o(viewGroup, rect2);
                }
            } else if (viewGroup.getLayoutDirection() == 1) {
                n(viewGroup, rect2);
            } else {
                o(viewGroup, rect2);
            }
        } else if (viewGroup.getLayoutDirection() == 1) {
            o(viewGroup, rect2);
        } else {
            n(viewGroup, rect2);
        }
        if (i10 == 1 || i10 == 2) {
            return h(arrayList, viewGroup, view, i10);
        }
        if (i10 == 17 || i10 == 33 || i10 == 66 || i10 == 130) {
            return g(viewGroup, view, rect2, arrayList, i10);
        }
        throw new IllegalArgumentException("Unknown direction: " + i10);
    }

    private final View g(ViewGroup viewGroup, View view, Rect rect, ArrayList arrayList, int i10) {
        this.f2975b.set(rect);
        if (i10 == 17) {
            this.f2975b.offset(rect.width() + 1, 0);
        } else if (i10 == 33) {
            this.f2975b.offset(0, rect.height() + 1);
        } else if (i10 == 66) {
            this.f2975b.offset((-rect.width()) - 1, 0);
        } else if (i10 == 130) {
            this.f2975b.offset(0, (-rect.height()) - 1);
        }
        int size = arrayList.size();
        View view2 = null;
        for (int i11 = 0; i11 < size; i11++) {
            View view3 = (View) arrayList.get(i11);
            if (!m9.t.a(view3, view) && !m9.t.a(view3, viewGroup)) {
                view3.getFocusedRect(this.f2976c);
                viewGroup.offsetDescendantRectToMyCoords(view3, this.f2976c);
                q1.g gVarE = r1.p3.e(this.f2976c);
                q1.g gVarE2 = r1.p3.e(this.f2975b);
                q1.g gVarE3 = r1.p3.e(rect);
                androidx.compose.ui.focus.d dVarD = androidx.compose.ui.focus.f.d(i10);
                if (androidx.compose.ui.focus.w.m(gVarE, gVarE2, gVarE3, dVarD != null ? dVarD.o() : androidx.compose.ui.focus.d.f2344b.e())) {
                    this.f2975b.set(this.f2976c);
                    view2 = view3;
                }
            }
        }
        return view2;
    }

    private final View h(ArrayList arrayList, ViewGroup viewGroup, View view, int i10) {
        ArrayList arrayList2;
        try {
            this.f2977d.c(arrayList, viewGroup);
            Collections.sort(arrayList, this.f2977d);
            this.f2977d.b();
            int size = arrayList.size();
            View viewL = null;
            if (size < 2) {
                return null;
            }
            if (i10 == 1) {
                arrayList2 = arrayList;
                viewL = l(view, arrayList2, size);
            } else if (i10 == 2) {
                arrayList2 = arrayList;
                viewL = k(view, arrayList2, size);
            } else if (i10 == 17 || i10 == 33 || i10 == 66 || i10 == 130) {
                arrayList2 = arrayList;
                viewL = g(viewGroup, view, this.f2974a, arrayList2, i10);
            } else {
                arrayList2 = arrayList;
            }
            return viewL == null ? (View) arrayList2.get(size - 1) : viewL;
        } catch (Throwable th) {
            this.f2977d.b();
            throw th;
        }
    }

    private final View i(ViewGroup viewGroup, View view, int i10) {
        View viewF = __NativeAlias_m2_7ca6ee.f(view, viewGroup, i10);
        View viewF2 = viewF;
        boolean z10 = true;
        while (viewF != null) {
            if (viewF.isFocusable() && viewF.getVisibility() == 0 && (!viewF.isInTouchMode() || viewF.isFocusableInTouchMode())) {
                return viewF;
            }
            viewF = __NativeAlias_m2_7ca6ee.f(viewF, viewGroup, i10);
            boolean z11 = !z10;
            if (!z10) {
                viewF2 = viewF2 != null ? __NativeAlias_m2_7ca6ee.f(viewF2, viewGroup, i10) : null;
                if (viewF2 == viewF) {
                    break;
                }
            }
            z10 = z11;
        }
        return null;
    }

    private final ViewGroup j(ViewGroup viewGroup, View view) {
        if (view != null && view != viewGroup) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = null;
            while (parent instanceof ViewGroup) {
                if (parent == viewGroup) {
                    if (viewGroup2 == null) {
                        break;
                    }
                    return viewGroup2;
                }
                ViewGroup viewGroup3 = (ViewGroup) parent;
                if (viewGroup3.getTouchscreenBlocksFocus() && view.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                    viewGroup2 = viewGroup3;
                }
                parent = viewGroup3.getParent();
            }
        }
        return viewGroup;
    }

    private final View k(View view, ArrayList arrayList, int i10) {
        int iLastIndexOf;
        int i11;
        if (i10 < 2) {
            return null;
        }
        return (view == null || (iLastIndexOf = arrayList.lastIndexOf(view)) < 0 || (i11 = iLastIndexOf + 1) >= i10) ? (View) arrayList.get(0) : (View) arrayList.get(i11);
    }

    private final View l(View view, ArrayList arrayList, int i10) {
        int iIndexOf;
        if (i10 < 2) {
            return null;
        }
        return (view == null || (iIndexOf = arrayList.indexOf(view)) <= 0) ? (View) arrayList.get(i10 - 1) : (View) arrayList.get(iIndexOf - 1);
    }

    private final boolean m(int i10) {
        return (i10 == 0 || i10 == -1) ? false : true;
    }

    private final void n(ViewGroup viewGroup, Rect rect) {
        int scrollY = viewGroup.getScrollY() + viewGroup.getHeight();
        int scrollX = viewGroup.getScrollX() + viewGroup.getWidth();
        rect.set(scrollX, scrollY, scrollX, scrollY);
    }

    private final void o(ViewGroup viewGroup, Rect rect) {
        int scrollY = viewGroup.getScrollY();
        int scrollX = viewGroup.getScrollX();
        rect.set(scrollX, scrollY, scrollX, scrollY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View p(__NativeAlias_l2_7ca6ee l2Var, View view, View view2) {
        if (l2Var.m(view2.getNextFocusForwardId())) {
            return __NativeAlias_m2_7ca6ee.f(view2, view, 2);
        }
        return null;
    }

    public final View d(ViewGroup viewGroup, View view, int i10) {
        ViewGroup viewGroupJ = j(viewGroup, view);
        View viewI = i(viewGroupJ, view, i10);
        if (viewI != null) {
            return viewI;
        }
        ArrayList arrayList = this.f2978e;
        try {
            arrayList.clear();
            __NativeAlias_m2_7ca6ee.d(viewGroupJ, arrayList, i10);
            if (!arrayList.isEmpty()) {
                viewI = e(viewGroupJ, view, null, i10, arrayList);
            }
            return viewI;
        } finally {
            arrayList.clear();
        }
    }

    public final View f(ViewGroup viewGroup, Rect rect, int i10) {
        this.f2974a.set(rect);
        return c(viewGroup, this.f2974a, i10);
    }
}
