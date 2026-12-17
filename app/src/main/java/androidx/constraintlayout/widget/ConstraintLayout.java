package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Spliterator;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.IntCompanionObject;
import l3.k;
import l3.l;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.IntCompanionObject;
import l3.k;
import l3.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static i M;
    private int A;
    private HashMap B;
    private int C;
    private int D;
    int E;
    int F;
    int G;
    int H;
    private SparseArray I;
    c J;
    private int K;
    private int L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    SparseArray f3331p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList f3332q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected l3.f f3333r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3334s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f3335t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3336u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3337v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f3338w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3339x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f3340y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected androidx.constraintlayout.widget.c f3341z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3342a;

        static {
            int[] iArr = new int[l3.e.b.values().length];
            f3342a = iArr;
            try {
                iArr[l3.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3342a[l3.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3342a[l3.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3342a[l3.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements m3.b.InterfaceC0265b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f3393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3397e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3398f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f3399g;

        public c(ConstraintLayout constraintLayout) {
            this.f3393a = constraintLayout;
        }

        private boolean d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }

        @Override // m3.b.InterfaceC0265b
        public final void a() {
            int childCount = this.f3393a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f3393a.getChildAt(i10);
            }
            int size = this.f3393a.f3332q.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.b) this.f3393a.f3332q.get(i11)).l(this.f3393a);
                }
            }
        }

        @Override // m3.b.InterfaceC0265b
        public final void b(l3.e eVar, m3.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            if (eVar == null) {
                return;
            }
            if (eVar.V() == 8 && !eVar.j0()) {
                aVar.f14278e = 0;
                aVar.f14279f = 0;
                aVar.f14280g = 0;
                return;
            }
            if (eVar.K() == null) {
                return;
            }
            l3.e.b bVar = aVar.f14274a;
            l3.e.b bVar2 = aVar.f14275b;
            int i11 = aVar.f14276c;
            int i12 = aVar.f14277d;
            int i13 = this.f3394b + this.f3395c;
            int i14 = this.f3396d;
            View view = (View) eVar.s();
            int[] iArr = a.f3342a;
            int i15 = iArr[bVar.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3398f, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3398f, i14 + eVar.B(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3398f, i14, -2);
                boolean z10 = eVar.f13718w == 1;
                int i16 = aVar.f14283j;
                if (i16 == m3.b.a.f14272l || i16 == m3.b.a.f14273m) {
                    boolean z11 = view.getMeasuredHeight() == eVar.x();
                    if (aVar.f14283j == m3.b.a.f14273m || !z10 || ((z10 && z11) || eVar.n0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.W(), 1073741824);
                    }
                }
            }
            int i17 = iArr[bVar2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3399g, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3399g, i13 + eVar.U(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3399g, i13, -2);
                boolean z12 = eVar.f13720x == 1;
                int i18 = aVar.f14283j;
                if (i18 == m3.b.a.f14272l || i18 == m3.b.a.f14273m) {
                    boolean z13 = view.getMeasuredWidth() == eVar.W();
                    if (aVar.f14283j == m3.b.a.f14273m || !z12 || ((z12 && z13) || eVar.o0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.x(), 1073741824);
                    }
                }
            }
            l3.f fVar = (l3.f) eVar.K();
            if (fVar != null && k.b(ConstraintLayout.this.f3339x, Spliterator.NONNULL) && view.getMeasuredWidth() == eVar.W() && view.getMeasuredWidth() < fVar.W() && view.getMeasuredHeight() == eVar.x() && view.getMeasuredHeight() < fVar.x() && view.getBaseline() == eVar.p() && !eVar.m0() && d(eVar.C(), iMakeMeasureSpec, eVar.W()) && d(eVar.D(), iMakeMeasureSpec2, eVar.x())) {
                aVar.f14278e = eVar.W();
                aVar.f14279f = eVar.x();
                aVar.f14280g = eVar.p();
                return;
            }
            l3.e.b bVar3 = l3.e.b.MATCH_CONSTRAINT;
            boolean z14 = bVar == bVar3;
            boolean z15 = bVar2 == bVar3;
            l3.e.b bVar4 = l3.e.b.MATCH_PARENT;
            boolean z16 = bVar2 == bVar4 || bVar2 == l3.e.b.FIXED;
            boolean z17 = bVar == bVar4 || bVar == l3.e.b.FIXED;
            boolean z18 = z14 && eVar.f13681d0 > 0.0f;
            boolean z19 = z15 && eVar.f13681d0 > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i19 = aVar.f14283j;
            if (i19 != m3.b.a.f14272l && i19 != m3.b.a.f14273m && z14 && eVar.f13718w == 0 && z15 && eVar.f13720x == 0) {
                i10 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof j) && (eVar instanceof l)) {
                    ((j) view).p((l) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                eVar.V0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i20 = eVar.f13724z;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = eVar.A;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = eVar.C;
                iMax2 = i22 > 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                boolean z20 = z17;
                int i23 = eVar.D;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                if (!k.b(ConstraintLayout.this.f3339x, 1)) {
                    if (z18 && z16) {
                        iMax = (int) ((iMax2 * eVar.f13681d0) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / eVar.f13681d0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    eVar.V0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i10 = -1;
            }
            boolean z21 = baseline != i10;
            aVar.f14282i = (iMax == aVar.f14276c && iMax2 == aVar.f14277d) ? false : true;
            if (bVar5.f3356g0) {
                z21 = true;
            }
            if (z21 && baseline != -1 && eVar.p() != baseline) {
                aVar.f14282i = true;
            }
            aVar.f14278e = iMax;
            aVar.f14279f = iMax2;
            aVar.f14281h = z21;
            aVar.f14280g = baseline;
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f3394b = i12;
            this.f3395c = i13;
            this.f3396d = i14;
            this.f3397e = i15;
            this.f3398f = i10;
            this.f3399g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3331p = new SparseArray();
        this.f3332q = new ArrayList(4);
        this.f3333r = new l3.f();
        this.f3334s = 0;
        this.f3335t = 0;
        this.f3336u = IntCompanionObject.MAX_VALUE;
        this.f3337v = IntCompanionObject.MAX_VALUE;
        this.f3338w = true;
        this.f3339x = 257;
        this.f3340y = null;
        this.f3341z = null;
        this.A = -1;
        this.B = new HashMap();
        this.C = -1;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = 0;
        this.H = 0;
        this.I = new SparseArray();
        this.J = new c(this);
        this.K = 0;
        this.L = 0;
        q(attributeSet, 0, 0);
    }

    private boolean A() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            w();
        }
        return z10;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static i getSharedValues() {
        if (M == null) {
            M = new i();
        }
        return M;
    }

    private final l3.e h(int i10) {
        if (i10 == 0) {
            return this.f3333r;
        }
        View viewFindViewById = (View) this.f3331p.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f3333r;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f3386v0;
    }

    private void q(AttributeSet attributeSet, int i10, int i11) {
        this.f3333r.B0(this);
        this.f3333r.V1(this.J);
        this.f3331p.put(getId(), this);
        this.f3340y = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f3670n1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == h.f3760x1) {
                    this.f3334s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3334s);
                } else if (index == h.f3769y1) {
                    this.f3335t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3335t);
                } else if (index == h.f3742v1) {
                    this.f3336u = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3336u);
                } else if (index == h.f3751w1) {
                    this.f3337v = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3337v);
                } else if (index == h.f3609g3) {
                    this.f3339x = typedArrayObtainStyledAttributes.getInt(index, this.f3339x);
                } else if (index == h.f3563b2) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f3341z = null;
                        }
                    }
                } else if (index == h.F1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.f3340y = dVar;
                        dVar.k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f3340y = null;
                    }
                    this.A = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f3333r.W1(this.f3339x);
    }

    private void s() {
        this.f3338w = true;
        this.C = -1;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = 0;
        this.H = 0;
    }

    private void w() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            l3.e eVarP = p(getChildAt(i10));
            if (eVarP != null) {
                eVarP.t0();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    x(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    h(childAt.getId()).C0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.A != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).getId();
            }
        }
        d dVar = this.f3340y;
        if (dVar != null) {
            dVar.d(this, true);
        }
        this.f3333r.u1();
        int size = this.f3332q.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                ((androidx.constraintlayout.widget.b) this.f3332q.get(i13)).n(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14);
        }
        this.I.clear();
        this.I.put(0, this.f3333r);
        this.I.put(getId(), this.f3333r);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            this.I.put(childAt2.getId(), p(childAt2));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt3 = getChildAt(i16);
            l3.e eVarP2 = p(childAt3);
            if (eVarP2 != null) {
                b bVar = (b) childAt3.getLayoutParams();
                this.f3333r.a(eVarP2);
                d(zIsInEditMode, childAt3, eVarP2, bVar, this.I);
            }
        }
    }

    private void z(l3.e eVar, b bVar, SparseArray sparseArray, int i10, l3.d.b bVar2) {
        View view = (View) this.f3331p.get(i10);
        l3.e eVar2 = (l3.e) sparseArray.get(i10);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        bVar.f3356g0 = true;
        l3.d.b bVar3 = l3.d.b.BASELINE;
        if (bVar2 == bVar3) {
            b bVar4 = (b) view.getLayoutParams();
            bVar4.f3356g0 = true;
            bVar4.f3386v0.K0(true);
        }
        eVar.o(bVar3).b(eVar2.o(bVar2), bVar.D, bVar.C, true);
        eVar.K0(true);
        eVar.o(l3.d.b.TOP).q();
        eVar.o(l3.d.b.BOTTOM).q();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    protected void d(boolean z10, View view, l3.e eVar, b bVar, SparseArray sparseArray) {
        l3.e eVar2;
        l3.e eVar3;
        l3.e eVar4;
        l3.e eVar5;
        b bVar2;
        l3.e eVar6;
        float f10;
        int i10;
        bVar.a();
        bVar.f3388w0 = false;
        eVar.j1(view.getVisibility());
        if (bVar.f3362j0) {
            eVar.T0(true);
            eVar.j1(8);
        }
        eVar.B0(view);
        if (view instanceof androidx.constraintlayout.widget.b) {
            ((androidx.constraintlayout.widget.b) view).j(eVar, this.f3333r.P1());
        }
        if (bVar.f3358h0) {
            l3.h hVar = (l3.h) eVar;
            int i11 = bVar.f3380s0;
            int i12 = bVar.f3382t0;
            float f11 = bVar.f3384u0;
            if (f11 != -1.0f) {
                hVar.z1(f11);
                return;
            } else if (i11 != -1) {
                hVar.x1(i11);
                return;
            } else {
                if (i12 != -1) {
                    hVar.y1(i12);
                    return;
                }
                return;
            }
        }
        int i13 = bVar.f3366l0;
        int i14 = bVar.f3368m0;
        int i15 = bVar.f3370n0;
        int i16 = bVar.f3372o0;
        int i17 = bVar.f3374p0;
        int i18 = bVar.f3376q0;
        float f12 = bVar.f3378r0;
        int i19 = bVar.f3373p;
        if (i19 != -1) {
            l3.e eVar7 = (l3.e) sparseArray.get(i19);
            if (eVar7 != null) {
                eVar.l(eVar7, bVar.f3377r, bVar.f3375q);
            }
            eVar6 = eVar;
            bVar2 = bVar;
        } else {
            if (i13 != -1) {
                l3.e eVar8 = (l3.e) sparseArray.get(i13);
                if (eVar8 != null) {
                    l3.d.b bVar3 = l3.d.b.LEFT;
                    eVar.e0(bVar3, eVar8, bVar3, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                }
            } else if (i14 != -1 && (eVar2 = (l3.e) sparseArray.get(i14)) != null) {
                eVar.e0(l3.d.b.LEFT, eVar2, l3.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
            }
            if (i15 != -1) {
                l3.e eVar9 = (l3.e) sparseArray.get(i15);
                if (eVar9 != null) {
                    eVar.e0(l3.d.b.RIGHT, eVar9, l3.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
                }
            } else if (i16 != -1 && (eVar3 = (l3.e) sparseArray.get(i16)) != null) {
                l3.d.b bVar4 = l3.d.b.RIGHT;
                eVar.e0(bVar4, eVar3, bVar4, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
            }
            int i20 = bVar.f3359i;
            if (i20 != -1) {
                l3.e eVar10 = (l3.e) sparseArray.get(i20);
                if (eVar10 != null) {
                    l3.d.b bVar5 = l3.d.b.TOP;
                    eVar.e0(bVar5, eVar10, bVar5, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f3389x);
                }
            } else {
                int i21 = bVar.f3361j;
                if (i21 != -1 && (eVar4 = (l3.e) sparseArray.get(i21)) != null) {
                    eVar.e0(l3.d.b.TOP, eVar4, l3.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f3389x);
                }
            }
            int i22 = bVar.f3363k;
            if (i22 != -1) {
                l3.e eVar11 = (l3.e) sparseArray.get(i22);
                if (eVar11 != null) {
                    eVar.e0(l3.d.b.BOTTOM, eVar11, l3.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f3391z);
                }
            } else {
                int i23 = bVar.f3365l;
                if (i23 != -1 && (eVar5 = (l3.e) sparseArray.get(i23)) != null) {
                    l3.d.b bVar6 = l3.d.b.BOTTOM;
                    eVar.e0(bVar6, eVar5, bVar6, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f3391z);
                }
            }
            bVar2 = bVar;
            int i24 = bVar2.f3367m;
            if (i24 != -1) {
                z(eVar, bVar2, sparseArray, i24, l3.d.b.BASELINE);
            } else {
                int i25 = bVar2.f3369n;
                if (i25 != -1) {
                    z(eVar, bVar2, sparseArray, i25, l3.d.b.TOP);
                } else {
                    int i26 = bVar2.f3371o;
                    if (i26 != -1) {
                        z(eVar, bVar2, sparseArray, i26, l3.d.b.BOTTOM);
                    }
                }
            }
            eVar6 = eVar;
            if (f12 >= 0.0f) {
                eVar6.M0(f12);
            }
            f10 = bVar2.H;
            if (f10 >= 0.0f) {
                eVar6.d1(f10);
            }
        }
        if (z10 && ((i10 = bVar2.X) != -1 || bVar2.Y != -1)) {
            eVar6.b1(i10, bVar2.Y);
        }
        if (bVar2.f3352e0) {
            eVar6.P0(l3.e.b.FIXED);
            eVar6.k1(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                eVar6.P0(l3.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
            if (bVar2.f3344a0) {
                eVar6.P0(l3.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.P0(l3.e.b.MATCH_PARENT);
            }
            eVar6.o(l3.d.b.LEFT).f13660g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            eVar6.o(l3.d.b.RIGHT).f13660g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
        } else {
            eVar6.P0(l3.e.b.MATCH_CONSTRAINT);
            eVar6.k1(0);
        }
        if (bVar2.f3354f0) {
            eVar6.g1(l3.e.b.FIXED);
            eVar6.L0(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                eVar6.g1(l3.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
            if (bVar2.f3346b0) {
                eVar6.g1(l3.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.g1(l3.e.b.MATCH_PARENT);
            }
            eVar6.o(l3.d.b.TOP).f13660g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
            eVar6.o(l3.d.b.BOTTOM).f13660g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
        } else {
            eVar6.g1(l3.e.b.MATCH_CONSTRAINT);
            eVar6.L0(0);
        }
        eVar6.D0(bVar2.I);
        eVar6.R0(bVar2.L);
        eVar6.i1(bVar2.M);
        eVar6.N0(bVar2.N);
        eVar6.e1(bVar2.O);
        eVar6.l1(bVar2.f3350d0);
        eVar6.Q0(bVar2.P, bVar2.R, bVar2.T, bVar2.V);
        eVar6.h1(bVar2.Q, bVar2.S, bVar2.U, bVar2.W);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f3332q;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.constraintlayout.widget.b) this.f3332q.get(i10)).m(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void forceLayout() {
        s();
        super.forceLayout();
    }

    public Object g(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.B;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.B.get(str);
    }

    public int getMaxHeight() {
        return this.f3337v;
    }

    public int getMaxWidth() {
        return this.f3336u;
    }

    public int getMinHeight() {
        return this.f3335t;
    }

    public int getMinWidth() {
        return this.f3334s;
    }

    public int getOptimizationLevel() {
        return this.f3333r.J1();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.f3333r.f13702o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.f3333r.f13702o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.f3333r.f13702o = "parent";
            }
        }
        if (this.f3333r.t() == null) {
            l3.f fVar = this.f3333r;
            fVar.C0(fVar.f13702o);
            Log.v("ConstraintLayout", " setDebugName " + this.f3333r.t());
        }
        for (l3.e eVar : (java.lang.Iterable<l3.e>) this.f3333r.r1()) {
            View view = (View) eVar.s();
            if (view != null) {
                if (eVar.f13702o == null && (id2 = view.getId()) != -1) {
                    eVar.f13702o = getContext().getResources().getResourceEntryName(id2);
                }
                if (eVar.t() == null) {
                    eVar.C0(eVar.f13702o);
                    Log.v("ConstraintLayout", " setDebugName " + eVar.t());
                }
            }
        }
        this.f3333r.O(sb2);
        return sb2.toString();
    }

    public View i(int i10) {
        return (View) this.f3331p.get(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            l3.e eVar = bVar.f3386v0;
            if ((childAt.getVisibility() != 8 || bVar.f3358h0 || bVar.f3360i0 || bVar.f3364k0 || zIsInEditMode) && !bVar.f3362j0) {
                int iX = eVar.X();
                int iY = eVar.Y();
                childAt.layout(iX, iY, eVar.W() + iX, eVar.x() + iY);
            }
        }
        int size = this.f3332q.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                ((androidx.constraintlayout.widget.b) this.f3332q.get(i15)).k(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.K == i10) {
            int i12 = this.L;
        }
        if (!this.f3338w) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                if (getChildAt(i13).isLayoutRequested()) {
                    this.f3338w = true;
                    break;
                }
            }
        }
        this.K = i10;
        this.L = i11;
        this.f3333r.Y1(r());
        if (this.f3338w) {
            this.f3338w = false;
            if (A()) {
                this.f3333r.a2();
            }
        }
        v(this.f3333r, this.f3339x, i10, i11);
        u(i10, i11, this.f3333r.W(), this.f3333r.x(), this.f3333r.Q1(), this.f3333r.O1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        l3.e eVarP = p(view);
        if ((view instanceof f) && !(eVarP instanceof l3.h)) {
            b bVar = (b) view.getLayoutParams();
            l3.h hVar = new l3.h();
            bVar.f3386v0 = hVar;
            bVar.f3358h0 = true;
            hVar.A1(bVar.Z);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.o();
            ((b) view.getLayoutParams()).f3360i0 = true;
            if (!this.f3332q.contains(bVar2)) {
                this.f3332q.add(bVar2);
            }
        }
        this.f3331p.put(view.getId(), view);
        this.f3338w = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f3331p.remove(view.getId());
        this.f3333r.t1(p(view));
        this.f3332q.remove(view);
        this.f3338w = true;
    }

    public final l3.e p(View view) {
        if (view == this) {
            return this.f3333r;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f3386v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f3386v0;
        }
        return null;
    }

    protected boolean r() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        s();
        super.requestLayout();
    }

    public void setConstraintSet(d dVar) {
        this.f3340y = dVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f3331p.remove(getId());
        super.setId(i10);
        this.f3331p.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f3337v) {
            return;
        }
        this.f3337v = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f3336u) {
            return;
        }
        this.f3336u = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f3335t) {
            return;
        }
        this.f3335t = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f3334s) {
            return;
        }
        this.f3334s = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(e eVar) {
        androidx.constraintlayout.widget.c cVar = this.f3341z;
        if (cVar != null) {
            cVar.c(eVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f3339x = i10;
        this.f3333r.W1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected void t(int i10) {
        this.f3341z = new androidx.constraintlayout.widget.c(getContext(), this, i10);
    }

    protected void u(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.J;
        int i14 = cVar.f3397e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f3396d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f3336u, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f3337v, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.C = iMin;
        this.D = iMin2;
    }

    protected void v(l3.f fVar, int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int top = Math.max(0, getPaddingTop());
        int bottom = Math.max(0, getPaddingBottom());
        int vertical = top + bottom;
        int paddingWidth = getPaddingWidth();
        this.J.c(i11, i12, top, bottom, paddingWidth, vertical);
        int start = Math.max(0, getPaddingStart());
        int end = Math.max(0, getPaddingEnd());
        int leading;
        if (start > 0 || end > 0) {
            leading = r() ? end : start;
        } else {
            leading = Math.max(0, getPaddingLeft());
        }
        int width = size - paddingWidth;
        int height = size2 - vertical;
        y(fVar, mode, width, mode2, height);
        fVar.R1(i10, mode, width, mode2, height, this.C, this.D, leading, top);
    }

    public void x(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.B == null) {
                this.B = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.B.put(strSubstring, (Integer) obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 l3.e$b) = (r2v3 l3.e$b), (r2v0 l3.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void y(l3.f fVar, int i10, int i11, int i12, int i13) {
        l3.e.b bVar;
        c cVar = this.J;
        int i14 = cVar.f3397e;
        int i15 = cVar.f3396d;
        l3.e.b bVar2 = l3.e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = l3.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f3334s);
            }
        } else if (i10 == 0) {
            bVar = l3.e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f3334s) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.f3336u - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = l3.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f3335t);
            }
        } else if (i12 == 0) {
            bVar2 = l3.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f3335t);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f3337v - i14, i13);
        }
        if (i11 != fVar.W() || i13 != fVar.x()) {
            fVar.N1();
        }
        fVar.m1(0);
        fVar.n1(0);
        fVar.X0(this.f3336u - i15);
        fVar.W0(this.f3337v - i14);
        fVar.a1(0);
        fVar.Z0(0);
        fVar.P0(bVar);
        fVar.k1(i11);
        fVar.g1(bVar2);
        fVar.L0(i13);
        fVar.a1(this.f3334s - i15);
        fVar.Z0(this.f3335t - i14);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3331p = new SparseArray();
        this.f3332q = new ArrayList(4);
        this.f3333r = new l3.f();
        this.f3334s = 0;
        this.f3335t = 0;
        this.f3336u = IntCompanionObject.MAX_VALUE;
        this.f3337v = IntCompanionObject.MAX_VALUE;
        this.f3338w = true;
        this.f3339x = 257;
        this.f3340y = null;
        this.f3341z = null;
        this.A = -1;
        this.B = new HashMap();
        this.C = -1;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = 0;
        this.H = 0;
        this.I = new SparseArray();
        this.J = new c(this);
        this.K = 0;
        this.L = 0;
        q(attributeSet, i10, 0);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3343a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f3344a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3345b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f3346b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3347c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f3348c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3349d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f3350d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3351e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f3352e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3353f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f3354f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3355g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f3356g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3357h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f3358h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3359i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f3360i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3361j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f3362j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3363k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f3364k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f3365l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f3366l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3367m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f3368m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3369n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f3370n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f3371o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f3372o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f3373p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f3374p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3375q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f3376q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f3377r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f3378r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3379s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f3380s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f3381t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f3382t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f3383u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f3384u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f3385v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        l3.e f3386v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f3387w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f3388w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f3389x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f3390y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f3391z;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f3392a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f3392a = sparseIntArray;
                sparseIntArray.append(h.R2, 64);
                sparseIntArray.append(h.f3734u2, 65);
                sparseIntArray.append(h.D2, 8);
                sparseIntArray.append(h.E2, 9);
                sparseIntArray.append(h.G2, 10);
                sparseIntArray.append(h.H2, 11);
                sparseIntArray.append(h.N2, 12);
                sparseIntArray.append(h.M2, 13);
                sparseIntArray.append(h.f3644k2, 14);
                sparseIntArray.append(h.f3635j2, 15);
                sparseIntArray.append(h.f3599f2, 16);
                sparseIntArray.append(h.f3617h2, 52);
                sparseIntArray.append(h.f3608g2, 53);
                sparseIntArray.append(h.f3653l2, 2);
                sparseIntArray.append(h.f3671n2, 3);
                sparseIntArray.append(h.f3662m2, 4);
                sparseIntArray.append(h.W2, 49);
                sparseIntArray.append(h.X2, 50);
                sparseIntArray.append(h.f3707r2, 5);
                sparseIntArray.append(h.f3716s2, 6);
                sparseIntArray.append(h.f3725t2, 7);
                sparseIntArray.append(h.f3554a2, 67);
                sparseIntArray.append(h.f3679o1, 1);
                sparseIntArray.append(h.I2, 17);
                sparseIntArray.append(h.J2, 18);
                sparseIntArray.append(h.f3698q2, 19);
                sparseIntArray.append(h.f3689p2, 20);
                sparseIntArray.append(h.f3564b3, 21);
                sparseIntArray.append(h.f3591e3, 22);
                sparseIntArray.append(h.f3573c3, 23);
                sparseIntArray.append(h.Z2, 24);
                sparseIntArray.append(h.f3582d3, 25);
                sparseIntArray.append(h.f3555a3, 26);
                sparseIntArray.append(h.Y2, 55);
                sparseIntArray.append(h.f3600f3, 54);
                sparseIntArray.append(h.f3779z2, 29);
                sparseIntArray.append(h.O2, 30);
                sparseIntArray.append(h.f3680o2, 44);
                sparseIntArray.append(h.B2, 45);
                sparseIntArray.append(h.Q2, 46);
                sparseIntArray.append(h.A2, 47);
                sparseIntArray.append(h.P2, 48);
                sparseIntArray.append(h.f3581d2, 27);
                sparseIntArray.append(h.f3572c2, 28);
                sparseIntArray.append(h.S2, 31);
                sparseIntArray.append(h.f3743v2, 32);
                sparseIntArray.append(h.U2, 33);
                sparseIntArray.append(h.T2, 34);
                sparseIntArray.append(h.V2, 35);
                sparseIntArray.append(h.f3761x2, 36);
                sparseIntArray.append(h.f3752w2, 37);
                sparseIntArray.append(h.f3770y2, 38);
                sparseIntArray.append(h.C2, 39);
                sparseIntArray.append(h.L2, 40);
                sparseIntArray.append(h.F2, 41);
                sparseIntArray.append(h.f3626i2, 42);
                sparseIntArray.append(h.f3590e2, 43);
                sparseIntArray.append(h.K2, 51);
                sparseIntArray.append(h.f3618h3, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3343a = -1;
            this.f3345b = -1;
            this.f3347c = -1.0f;
            this.f3349d = true;
            this.f3351e = -1;
            this.f3353f = -1;
            this.f3355g = -1;
            this.f3357h = -1;
            this.f3359i = -1;
            this.f3361j = -1;
            this.f3363k = -1;
            this.f3365l = -1;
            this.f3367m = -1;
            this.f3369n = -1;
            this.f3371o = -1;
            this.f3373p = -1;
            this.f3375q = 0;
            this.f3377r = 0.0f;
            this.f3379s = -1;
            this.f3381t = -1;
            this.f3383u = -1;
            this.f3385v = -1;
            this.f3387w = IntCompanionObject.MIN_VALUE;
            this.f3389x = IntCompanionObject.MIN_VALUE;
            this.f3390y = IntCompanionObject.MIN_VALUE;
            this.f3391z = IntCompanionObject.MIN_VALUE;
            this.A = IntCompanionObject.MIN_VALUE;
            this.B = IntCompanionObject.MIN_VALUE;
            this.C = IntCompanionObject.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f3344a0 = false;
            this.f3346b0 = false;
            this.f3348c0 = null;
            this.f3350d0 = 0;
            this.f3352e0 = true;
            this.f3354f0 = true;
            this.f3356g0 = false;
            this.f3358h0 = false;
            this.f3360i0 = false;
            this.f3362j0 = false;
            this.f3364k0 = false;
            this.f3366l0 = -1;
            this.f3368m0 = -1;
            this.f3370n0 = -1;
            this.f3372o0 = -1;
            this.f3374p0 = IntCompanionObject.MIN_VALUE;
            this.f3376q0 = IntCompanionObject.MIN_VALUE;
            this.f3378r0 = 0.5f;
            this.f3386v0 = new l3.e();
            this.f3388w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f3670n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f3392a.get(index);
                switch (i11) {
                    case 1:
                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f3373p);
                        this.f3373p = resourceId;
                        if (resourceId == -1) {
                            this.f3373p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f3375q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3375q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f3377r) % 360.0f;
                        this.f3377r = f10;
                        if (f10 < 0.0f) {
                            this.f3377r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f3343a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3343a);
                        break;
                    case 6:
                        this.f3345b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3345b);
                        break;
                    case 7:
                        this.f3347c = typedArrayObtainStyledAttributes.getFloat(index, this.f3347c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3351e);
                        this.f3351e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f3351e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3353f);
                        this.f3353f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f3353f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3355g);
                        this.f3355g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f3355g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3357h);
                        this.f3357h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f3357h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3359i);
                        this.f3359i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f3359i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3361j);
                        this.f3361j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f3361j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3363k);
                        this.f3363k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f3363k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3365l);
                        this.f3365l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f3365l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3367m);
                        this.f3367m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f3367m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3379s);
                        this.f3379s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f3379s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3381t);
                        this.f3381t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f3381t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3383u);
                        this.f3383u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f3383u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3385v);
                        this.f3385v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f3385v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f3387w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3387w);
                        break;
                    case 22:
                        this.f3389x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3389x);
                        break;
                    case 23:
                        this.f3390y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3390y);
                        break;
                    case 24:
                        this.f3391z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3391z);
                        break;
                    case 25:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f3344a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3344a0);
                        break;
                    case 28:
                        this.f3346b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3346b0);
                        break;
                    case 29:
                        this.G = typedArrayObtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30 /* 30 */:
                        this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.P = i12;
                        if (i12 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.Q = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                d.p(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = typedArrayObtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = typedArrayObtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.f3348c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3369n);
                                this.f3369n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f3369n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3371o);
                                this.f3371o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f3371o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        d.n(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.E = true;
                                        break;
                                    case 65:
                                        d.n(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.F = true;
                                        break;
                                    case 66:
                                        this.f3350d0 = typedArrayObtainStyledAttributes.getInt(index, this.f3350d0);
                                        break;
                                    case 67:
                                        this.f3349d = typedArrayObtainStyledAttributes.getBoolean(index, this.f3349d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f3358h0 = false;
            this.f3352e0 = true;
            this.f3354f0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f3344a0) {
                this.f3352e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f3346b0) {
                this.f3354f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f3352e0 = false;
                if (i10 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f3344a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f3354f0 = false;
                if (i11 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f3346b0 = true;
                }
            }
            if (this.f3347c == -1.0f && this.f3343a == -1 && this.f3345b == -1) {
                return;
            }
            this.f3358h0 = true;
            this.f3352e0 = true;
            this.f3354f0 = true;
            if (!(this.f3386v0 instanceof l3.h)) {
                this.f3386v0 = new l3.h();
            }
            ((l3.h) this.f3386v0).A1(this.Z);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f3370n0 = -1;
            this.f3372o0 = -1;
            this.f3366l0 = -1;
            this.f3368m0 = -1;
            this.f3374p0 = this.f3387w;
            this.f3376q0 = this.f3390y;
            float f10 = this.G;
            this.f3378r0 = f10;
            int i17 = this.f3343a;
            this.f3380s0 = i17;
            int i18 = this.f3345b;
            this.f3382t0 = i18;
            float f11 = this.f3347c;
            this.f3384u0 = f11;
            if (z11) {
                int i19 = this.f3379s;
                if (i19 != -1) {
                    this.f3370n0 = i19;
                } else {
                    int i20 = this.f3381t;
                    if (i20 != -1) {
                        this.f3372o0 = i20;
                    } else {
                        i11 = this.f3383u;
                        if (i11 != -1) {
                            this.f3368m0 = i11;
                            z10 = true;
                        }
                        i12 = this.f3385v;
                        if (i12 != -1) {
                            this.f3366l0 = i12;
                            z10 = true;
                        }
                        i13 = this.A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f3376q0 = i13;
                        }
                        i14 = this.B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f3374p0 = i14;
                        }
                        if (z10) {
                            this.f3378r0 = 1.0f - f10;
                        }
                        if (this.f3358h0 && this.Z == 1 && this.f3349d) {
                            if (f11 != -1.0f) {
                                this.f3384u0 = 1.0f - f11;
                                this.f3380s0 = -1;
                                this.f3382t0 = -1;
                            } else if (i17 != -1) {
                                this.f3382t0 = i17;
                                this.f3380s0 = -1;
                                this.f3384u0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f3380s0 = i18;
                                this.f3382t0 = -1;
                                this.f3384u0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f3383u;
                if (i11 != -1) {
                    this.f3368m0 = i11;
                    z10 = true;
                }
                i12 = this.f3385v;
                if (i12 != -1) {
                    this.f3366l0 = i12;
                    z10 = true;
                }
                i13 = this.A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f3376q0 = i13;
                }
                i14 = this.B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f3374p0 = i14;
                }
                if (z10) {
                    this.f3378r0 = 1.0f - f10;
                }
                if (this.f3358h0) {
                    if (f11 != -1.0f) {
                        this.f3384u0 = 1.0f - f11;
                        this.f3380s0 = -1;
                        this.f3382t0 = -1;
                    } else if (i17 != -1) {
                        this.f3382t0 = i17;
                        this.f3380s0 = -1;
                        this.f3384u0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f3380s0 = i18;
                        this.f3382t0 = -1;
                        this.f3384u0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f3379s;
                if (i21 != -1) {
                    this.f3368m0 = i21;
                }
                int i22 = this.f3381t;
                if (i22 != -1) {
                    this.f3366l0 = i22;
                }
                int i23 = this.f3383u;
                if (i23 != -1) {
                    this.f3370n0 = i23;
                }
                int i24 = this.f3385v;
                if (i24 != -1) {
                    this.f3372o0 = i24;
                }
                int i25 = this.A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f3374p0 = i25;
                }
                int i26 = this.B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f3376q0 = i26;
                }
            }
            if (this.f3383u == -1 && this.f3385v == -1 && this.f3381t == -1 && this.f3379s == -1) {
                int i27 = this.f3355g;
                if (i27 != -1) {
                    this.f3370n0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f3357h;
                    if (i28 != -1) {
                        this.f3372o0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f3351e;
                if (i29 != -1) {
                    this.f3366l0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f3353f;
                if (i30 != -1) {
                    this.f3368m0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f3343a = -1;
            this.f3345b = -1;
            this.f3347c = -1.0f;
            this.f3349d = true;
            this.f3351e = -1;
            this.f3353f = -1;
            this.f3355g = -1;
            this.f3357h = -1;
            this.f3359i = -1;
            this.f3361j = -1;
            this.f3363k = -1;
            this.f3365l = -1;
            this.f3367m = -1;
            this.f3369n = -1;
            this.f3371o = -1;
            this.f3373p = -1;
            this.f3375q = 0;
            this.f3377r = 0.0f;
            this.f3379s = -1;
            this.f3381t = -1;
            this.f3383u = -1;
            this.f3385v = -1;
            this.f3387w = IntCompanionObject.MIN_VALUE;
            this.f3389x = IntCompanionObject.MIN_VALUE;
            this.f3390y = IntCompanionObject.MIN_VALUE;
            this.f3391z = IntCompanionObject.MIN_VALUE;
            this.A = IntCompanionObject.MIN_VALUE;
            this.B = IntCompanionObject.MIN_VALUE;
            this.C = IntCompanionObject.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f3344a0 = false;
            this.f3346b0 = false;
            this.f3348c0 = null;
            this.f3350d0 = 0;
            this.f3352e0 = true;
            this.f3354f0 = true;
            this.f3356g0 = false;
            this.f3358h0 = false;
            this.f3360i0 = false;
            this.f3362j0 = false;
            this.f3364k0 = false;
            this.f3366l0 = -1;
            this.f3368m0 = -1;
            this.f3370n0 = -1;
            this.f3372o0 = -1;
            this.f3374p0 = IntCompanionObject.MIN_VALUE;
            this.f3376q0 = IntCompanionObject.MIN_VALUE;
            this.f3378r0 = 0.5f;
            this.f3386v0 = new l3.e();
            this.f3388w0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3343a = -1;
            this.f3345b = -1;
            this.f3347c = -1.0f;
            this.f3349d = true;
            this.f3351e = -1;
            this.f3353f = -1;
            this.f3355g = -1;
            this.f3357h = -1;
            this.f3359i = -1;
            this.f3361j = -1;
            this.f3363k = -1;
            this.f3365l = -1;
            this.f3367m = -1;
            this.f3369n = -1;
            this.f3371o = -1;
            this.f3373p = -1;
            this.f3375q = 0;
            this.f3377r = 0.0f;
            this.f3379s = -1;
            this.f3381t = -1;
            this.f3383u = -1;
            this.f3385v = -1;
            this.f3387w = IntCompanionObject.MIN_VALUE;
            this.f3389x = IntCompanionObject.MIN_VALUE;
            this.f3390y = IntCompanionObject.MIN_VALUE;
            this.f3391z = IntCompanionObject.MIN_VALUE;
            this.A = IntCompanionObject.MIN_VALUE;
            this.B = IntCompanionObject.MIN_VALUE;
            this.C = IntCompanionObject.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f3344a0 = false;
            this.f3346b0 = false;
            this.f3348c0 = null;
            this.f3350d0 = 0;
            this.f3352e0 = true;
            this.f3354f0 = true;
            this.f3356g0 = false;
            this.f3358h0 = false;
            this.f3360i0 = false;
            this.f3362j0 = false;
            this.f3364k0 = false;
            this.f3366l0 = -1;
            this.f3368m0 = -1;
            this.f3370n0 = -1;
            this.f3372o0 = -1;
            this.f3374p0 = IntCompanionObject.MIN_VALUE;
            this.f3376q0 = IntCompanionObject.MIN_VALUE;
            this.f3378r0 = 0.5f;
            this.f3386v0 = new l3.e();
            this.f3388w0 = false;
        }
    }
}
