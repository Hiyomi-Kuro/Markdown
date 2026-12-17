package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.g0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import f4.u0;
import f8.g;
import f8.k;
import g4.k0;
import g4.n0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;
import p7.h;
import p7.i;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f8239x = h.f16297w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f8240y = i.f16303f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.material.sidesheet.b f8241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f8243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f8244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f8245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f8246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f8247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n4.c f8251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8252l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f8253m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f8254n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8255o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WeakReference f8257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WeakReference f8258r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8259s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private VelocityTracker f8260t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8261u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Set f8262v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final n4.c.AbstractC0283c f8263w;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends n4.c.AbstractC0283c {
        a() {
        }

        @Override // n4.c.AbstractC0283c
        public int a(View view, int i10, int i11) {
            return x3.a.b(i10, SideSheetBehavior.this.Z(), SideSheetBehavior.this.f8255o);
        }

        @Override // n4.c.AbstractC0283c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // n4.c.AbstractC0283c
        public int d(View view) {
            return SideSheetBehavior.this.f8255o;
        }

        @Override // n4.c.AbstractC0283c
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f8248h) {
                SideSheetBehavior.this.r0(1);
            }
        }

        @Override // n4.c.AbstractC0283c
        public void k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewX = SideSheetBehavior.this.X();
            if (viewX != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewX.getLayoutParams()) != null) {
                SideSheetBehavior.this.f8241a.i(marginLayoutParams, view.getLeft(), view.getRight());
                viewX.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.T(view, i10);
        }

        @Override // n4.c.AbstractC0283c
        public void l(View view, float f10, float f11) {
            int iC = SideSheetBehavior.this.f8241a.c(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.v0(view, iC, sideSheetBehavior.u0());
        }

        @Override // n4.c.AbstractC0283c
        public boolean m(View view, int i10) {
            return (SideSheetBehavior.this.f8249i == 1 || SideSheetBehavior.this.f8257q == null || SideSheetBehavior.this.f8257q.get() != view) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SideSheetBehavior d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f8268c = new Runnable() { // from class: com.google.android.material.sidesheet.d
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.a(c.this);
            }
        };

        c(SideSheetBehavior sideSheetBehavior) {
            this.d = sideSheetBehavior;
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.f8267b = false;
            if (cVar.d.f8251k != null && cVar.d.f8251k.k(true)) {
                cVar.b(cVar.f8266a);
            } else if (cVar.d.f8249i == 2) {
                cVar.d.r0(cVar.f8266a);
            }
        }

        void b(int i10) {
            if (this.d.f8257q == null || this.d.f8257q.get() == null) {
                return;
            }
            this.f8266a = i10;
            if (this.f8267b) {
                return;
            }
            u0.g0((View) this.d.f8257q.get(), this.f8268c);
            this.f8267b = true;
        }
    }

    public SideSheetBehavior() {
        this.f8246f = new c(this);
        this.f8248h = true;
        this.f8249i = 5;
        this.f8250j = 5;
        this.f8253m = 0.1f;
        this.f8259s = -1;
        this.f8262v = new LinkedHashSet();
        this.f8263w = new a();
    }

    public static /* synthetic */ boolean E(SideSheetBehavior sideSheetBehavior, int i10, View view, n0.a aVar) {
        sideSheetBehavior.q0(i10);
        return true;
    }

    public static /* synthetic */ void F(SideSheetBehavior sideSheetBehavior, int i10) {
        View view = (View) sideSheetBehavior.f8257q.get();
        if (view != null) {
            sideSheetBehavior.v0(view, i10, false);
        }
    }

    private int O(int i10, View view) {
        int i11 = this.f8249i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f8241a.f(view);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f8241a.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f8249i);
    }

    private float P(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    private void Q() {
        WeakReference weakReference = this.f8258r;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f8258r = null;
    }

    private n0 R(final int i10) {
        return new n0() { // from class: g8.a
            @Override // g4.n0
            public final boolean a(View view, n0.a aVar) {
                return SideSheetBehavior.E(SideSheetBehavior.this, i10, view, aVar);
            }
        };
    }

    private void S(Context context) {
        if (this.f8245e == null) {
            return;
        }
        g gVar = new g(this.f8245e);
        this.f8243c = gVar;
        gVar.H(context);
        ColorStateList colorStateList = this.f8244d;
        if (colorStateList != null) {
            this.f8243c.R(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f8243c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(View view, int i10) {
        if (this.f8262v.isEmpty()) {
            return;
        }
        this.f8241a.b(i10);
        Iterator it = this.f8262v.iterator();
        if (it.hasNext()) {
            g0.a(it.next());
            throw null;
        }
    }

    private void U(View view) {
        if (u0.q(view) == null) {
            u0.r0(view, view.getResources().getString(f8239x));
        }
    }

    private int V(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, IntCompanionObject.MIN_VALUE);
    }

    private int Y() {
        return 0;
    }

    private boolean h0(MotionEvent motionEvent) {
        return s0() && P((float) this.f8261u, motionEvent.getX()) > ((float) this.f8251k.u());
    }

    private boolean i0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && u0.S(view);
    }

    private void j0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f8258r != null || (i10 = this.f8259s) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f8258r = new WeakReference(viewFindViewById);
    }

    private void k0(View view, k0.a aVar, int i10) {
        u0.k0(view, aVar, null, R(i10));
    }

    private void l0() {
        VelocityTracker velocityTracker = this.f8260t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8260t = null;
        }
    }

    private void m0(View view, Runnable runnable) {
        if (i0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void p0(int i10) {
        com.google.android.material.sidesheet.b bVar = this.f8241a;
        if (bVar == null || bVar.g() != i10) {
            if (i10 == 0) {
                this.f8241a = new com.google.android.material.sidesheet.a(this);
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0");
        }
    }

    private boolean s0() {
        if (this.f8251k != null) {
            return this.f8248h || this.f8249i == 1;
        }
        return false;
    }

    private boolean t0(View view) {
        return (view.isShown() || u0.q(view) != null) && this.f8248h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(View view, int i10, boolean z10) {
        if (!this.f8241a.h(view, i10, z10)) {
            r0(i10);
        } else {
            r0(2);
            this.f8246f.b(i10);
        }
    }

    private void w0() {
        View view;
        WeakReference weakReference = this.f8257q;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        u0.i0(view, 262144);
        u0.i0(view, 1048576);
        if (this.f8249i != 5) {
            k0(view, k0.a.f10704y, 5);
        }
        if (this.f8249i != 3) {
            k0(view, k0.a.f10702w, 3);
        }
    }

    private void x0(View view) {
        int i10 = this.f8249i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f8249i == 1 && actionMasked == 0) {
            return true;
        }
        if (s0()) {
            this.f8251k.z(motionEvent);
        }
        if (actionMasked == 0) {
            l0();
        }
        if (this.f8260t == null) {
            this.f8260t = VelocityTracker.obtain();
        }
        this.f8260t.addMovement(motionEvent);
        if (s0() && actionMasked == 2 && !this.f8252l && h0(motionEvent)) {
            this.f8251k.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f8252l;
    }

    int W() {
        return this.f8254n;
    }

    public View X() {
        WeakReference weakReference = this.f8258r;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public int Z() {
        return this.f8241a.d();
    }

    public float a0() {
        return this.f8253m;
    }

    float b0() {
        return 0.5f;
    }

    int c0() {
        return this.f8256p;
    }

    int d0(int i10) {
        if (i10 == 3) {
            return Z();
        }
        if (i10 == 5) {
            return this.f8241a.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    int e0() {
        return this.f8255o;
    }

    int f0() {
        return 500;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void g(CoordinatorLayout.e eVar) {
        super.g(eVar);
        this.f8257q = null;
        this.f8251k = null;
    }

    n4.c g0() {
        return this.f8251k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void j() {
        super.j();
        this.f8257q = null;
        this.f8251k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        n4.c cVar;
        if (!t0(view)) {
            this.f8252l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            l0();
        }
        if (this.f8260t == null) {
            this.f8260t = VelocityTracker.obtain();
        }
        this.f8260t.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f8261u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f8252l) {
            this.f8252l = false;
            return false;
        }
        return (this.f8252l || (cVar = this.f8251k) == null || !cVar.G(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (u0.A(coordinatorLayout) && !u0.A(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f8257q == null) {
            this.f8257q = new WeakReference(view);
            g gVar = this.f8243c;
            if (gVar != null) {
                u0.s0(view, gVar);
                g gVar2 = this.f8243c;
                float fX = this.f8247g;
                if (fX == -1.0f) {
                    fX = u0.x(view);
                }
                gVar2.Q(fX);
            } else {
                ColorStateList colorStateList = this.f8244d;
                if (colorStateList != null) {
                    u0.t0(view, colorStateList);
                }
            }
            x0(view);
            w0();
            if (u0.B(view) == 0) {
                u0.y0(view, 1);
            }
            U(view);
        }
        if (this.f8251k == null) {
            this.f8251k = n4.c.m(coordinatorLayout, this.f8263w);
        }
        int iF = this.f8241a.f(view);
        coordinatorLayout.I(view, i10);
        this.f8255o = coordinatorLayout.getWidth();
        this.f8254n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f8256p = marginLayoutParams != null ? this.f8241a.a(marginLayoutParams) : 0;
        u0.Y(view, O(iF, view));
        j0(coordinatorLayout);
        Iterator it = this.f8262v.iterator();
        while (it.hasNext()) {
            g0.a(it.next());
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(V(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), V(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    public void n0(int i10) {
        this.f8259s = i10;
        Q();
        WeakReference weakReference = this.f8257q;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i10 == -1 || !u0.T(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    public void o0(boolean z10) {
        this.f8248h = z10;
    }

    public void q0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference weakReference = this.f8257q;
        if (weakReference == null || weakReference.get() == null) {
            r0(i10);
        } else {
            m0((View) this.f8257q.get(), new Runnable() { // from class: g8.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.F(SideSheetBehavior.this, i10);
                }
            });
        }
    }

    void r0(int i10) {
        View view;
        if (this.f8249i == i10) {
            return;
        }
        this.f8249i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f8250j = i10;
        }
        WeakReference weakReference = this.f8257q;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        x0(view);
        Iterator it = this.f8262v.iterator();
        if (it.hasNext()) {
            g0.a(it.next());
            throw null;
        }
        w0();
    }

    public boolean u0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        b bVar = (b) parcelable;
        if (bVar.a() != null) {
            super.x(coordinatorLayout, view, bVar.a());
        }
        int i10 = bVar.f8265r;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f8249i = i10;
        this.f8250j = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new b(super.y(coordinatorLayout, view), this);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static class b extends m4.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final int f8265r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8265r = parcel.readInt();
        }

        @Override // m4.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f8265r);
        }

        public b(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f8265r = sideSheetBehavior.f8249i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8246f = new c(this);
        this.f8248h = true;
        this.f8249i = 5;
        this.f8250j = 5;
        this.f8253m = 0.1f;
        this.f8259s = -1;
        this.f8262v = new LinkedHashSet();
        this.f8263w = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f16446q4);
        if (typedArrayObtainStyledAttributes.hasValue(j.f16462s4)) {
            this.f8244d = c8.c.a(context, typedArrayObtainStyledAttributes, j.f16462s4);
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.f16486v4)) {
            this.f8245e = k.e(context, attributeSet, 0, f8240y).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.f16478u4)) {
            n0(typedArrayObtainStyledAttributes.getResourceId(j.f16478u4, -1));
        }
        S(context);
        this.f8247g = typedArrayObtainStyledAttributes.getDimension(j.f16454r4, -1.0f);
        o0(typedArrayObtainStyledAttributes.getBoolean(j.f16470t4, true));
        typedArrayObtainStyledAttributes.recycle();
        p0(Y());
        this.f8242b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
