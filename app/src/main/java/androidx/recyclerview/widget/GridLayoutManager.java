package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import g4.k0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    boolean I;
    int J;
    int[] K;
    View[] L;
    final SparseIntArray M;
    final SparseIntArray N;
    c O;
    final Rect P;
    private boolean Q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            return 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f5133a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f5134b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5135c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5136d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        int b(int i10, int i11) {
            if (!this.f5136d) {
                return d(i10, i11);
            }
            int i12 = this.f5134b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iD = d(i10, i11);
            this.f5134b.put(i10, iD);
            return iD;
        }

        int c(int i10, int i11) {
            if (!this.f5135c) {
                return e(i10, i11);
            }
            int i12 = this.f5133a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iE = e(i10, i11);
            this.f5133a.put(i10, iE);
            return iE;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0035  */
        /* JADX WARN: Code duplicated, block: B:16:0x0039 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x003b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0044  */
        /* JADX WARN: Code duplicated, block: B:26:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
        public int d(int position, int spanCount) {
            int group = 0;
            int span = 0;
            int start = 0;
            if (this.f5136d) {
                int previous = a(this.f5134b, position);
                if (previous != -1) {
                    group = this.f5134b.get(previous);
                    start = previous + 1;
                    span = c(previous, spanCount) + f(previous);
                    if (span == spanCount) {
                        group++;
                        span = 0;
                    }
                }
            }
            int size = f(position);
            for (int i = start; i < position; i++) {
                int itemSize = f(i);
                span += itemSize;
                if (span == spanCount) {
                    group++;
                    span = 0;
                } else if (span > spanCount) {
                    group++;
                    span = itemSize;
                }
            }
            return span + size > spanCount ? group + 1 : group;
        }

        public abstract int e(int i10, int i11);

        public abstract int f(int i10);

        public void g() {
            this.f5134b.clear();
        }

        public void h() {
            this.f5133a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        g3(RecyclerView.o.l0(context, attributeSet, i10, i11).f5272b);
    }

    private void Q2(RecyclerView.u uVar, RecyclerView.z zVar, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i12 = i10;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.L[i11];
            b bVar = (b) view.getLayoutParams();
            int iC3 = c3(uVar, zVar, k0(view));
            bVar.f5132f = iC3;
            bVar.f5131e = i14;
            i14 += iC3;
            i11 += i13;
        }
    }

    private void R2() {
        int iK = K();
        for (int i10 = 0; i10 < iK; i10++) {
            b bVar = (b) J(i10).getLayoutParams();
            int iA = bVar.a();
            this.M.put(iA, bVar.f());
            this.N.put(iA, bVar.e());
        }
    }

    private void S2(int i10) {
        this.K = T2(this.K, this.J, i10);
    }

    static int[] T2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void U2() {
        this.M.clear();
        this.N.clear();
    }

    private int V2(RecyclerView.z zVar) {
        if (K() != 0 && zVar.b() != 0) {
            W1();
            boolean zU2 = u2();
            View viewB2 = b2(!zU2, true);
            View viewA2 = a2(!zU2, true);
            if (viewB2 != null && viewA2 != null) {
                int iB = this.O.b(k0(viewB2), this.J);
                int iB2 = this.O.b(k0(viewA2), this.J);
                int iMax = this.f5142x ? Math.max(0, ((this.O.b(zVar.b() - 1, this.J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zU2) {
                    return Math.round((iMax * (Math.abs(this.f5139u.d(viewA2) - this.f5139u.g(viewB2)) / ((this.O.b(k0(viewA2), this.J) - this.O.b(k0(viewB2), this.J)) + 1))) + (this.f5139u.m() - this.f5139u.g(viewB2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int W2(RecyclerView.z zVar) {
        if (K() != 0 && zVar.b() != 0) {
            W1();
            View viewB2 = b2(!u2(), true);
            View viewA2 = a2(!u2(), true);
            if (viewB2 != null && viewA2 != null) {
                if (!u2()) {
                    return this.O.b(zVar.b() - 1, this.J) + 1;
                }
                return (int) (((this.f5139u.d(viewA2) - this.f5139u.g(viewB2)) / ((this.O.b(k0(viewA2), this.J) - this.O.b(k0(viewB2), this.J)) + 1)) * (this.O.b(zVar.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    private void X2(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.a aVar, int i10) {
        boolean z10 = i10 == 1;
        int iB3 = b3(uVar, zVar, aVar.f5146b);
        if (z10) {
            while (iB3 > 0) {
                int i11 = aVar.f5146b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                aVar.f5146b = i12;
                iB3 = b3(uVar, zVar, i12);
            }
            return;
        }
        int iB = zVar.b() - 1;
        int i13 = aVar.f5146b;
        while (i13 < iB) {
            int i14 = i13 + 1;
            int iB4 = b3(uVar, zVar, i14);
            if (iB4 <= iB3) {
                break;
            }
            i13 = i14;
            iB3 = iB4;
        }
        aVar.f5146b = i13;
    }

    private void Y2() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    private int a3(RecyclerView.u uVar, RecyclerView.z zVar, int i10) {
        if (!zVar.e()) {
            return this.O.b(i10, this.J);
        }
        int iF = uVar.f(i10);
        if (iF != -1) {
            return this.O.b(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    private int b3(RecyclerView.u uVar, RecyclerView.z zVar, int i10) {
        if (!zVar.e()) {
            return this.O.c(i10, this.J);
        }
        int i11 = this.N.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = uVar.f(i10);
        if (iF != -1) {
            return this.O.c(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    private int c3(RecyclerView.u uVar, RecyclerView.z zVar, int i10) {
        if (!zVar.e()) {
            return this.O.f(i10);
        }
        int i11 = this.M.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = uVar.f(i10);
        if (iF != -1) {
            return this.O.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    private void d3(float f10, int i10) {
        S2(Math.max(Math.round(f10 * this.J), i10));
    }

    private void e3(View view, int i10, boolean z10) {
        int iL;
        int iL2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f5276b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iZ2 = Z2(bVar.f5131e, bVar.f5132f);
        if (this.f5137s == 1) {
            iL2 = RecyclerView.o.L(iZ2, i10, i12, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iL = RecyclerView.o.L(this.f5139u.n(), Y(), i11, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iL3 = RecyclerView.o.L(iZ2, i10, i11, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iL4 = RecyclerView.o.L(this.f5139u.n(), s0(), i12, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iL = iL3;
            iL2 = iL4;
        }
        f3(view, iL2, iL, z10);
    }

    private void f3(View view, int i10, int i11, boolean z10) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z10 ? K1(view, i10, i11, pVar) : I1(view, i10, i11, pVar)) {
            view.measure(i10, i11);
        }
    }

    private void h3() {
        int iX;
        int iJ0;
        if (s2() == 1) {
            iX = r0() - h0();
            iJ0 = g0();
        } else {
            iX = X() - e0();
            iJ0 = j0();
        }
        S2(iX - iJ0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int B1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        h3();
        Y2();
        return super.B1(i10, uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return this.f5137s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void F1(Rect rect, int i10, int i11) {
        int iO;
        int iO2;
        if (this.K == null) {
            super.F1(rect, i10, i11);
        }
        int iG0 = g0() + h0();
        int iJ0 = j0() + e0();
        if (this.f5137s == 1) {
            iO2 = RecyclerView.o.o(i11, rect.height() + iJ0, c0());
            int[] iArr = this.K;
            iO = RecyclerView.o.o(i10, iArr[iArr.length - 1] + iG0, d0());
        } else {
            iO = RecyclerView.o.o(i10, rect.width() + iG0, d0());
            int[] iArr2 = this.K;
            iO2 = RecyclerView.o.o(i11, iArr2[iArr2.length - 1] + iJ0, c0());
        }
        E1(iO, iO2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p G(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void H2(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.H2(false);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View M0(View view, int direction, RecyclerView.u recycler, RecyclerView.z state) {
        View focused = C(view);
        if (focused == null) return null;
        b focusedParams = (b) focused.getLayoutParams();
        int start = focusedParams.f5131e;
        int end = start + focusedParams.f5132f;
        if (super.M0(view, direction, recycler, state) == null) return null;
        boolean reverse = (U1(direction) == 1) != this.f5142x;
        int index = reverse ? K() - 1 : 0;
        int limit = reverse ? -1 : K();
        int step = reverse ? -1 : 1;
        boolean rtl = this.f5137s == 1 && t2();
        int group = a3(recycler, state, index);
        View bestFocusable = null;
        View bestOther = null;
        int focusOverlap = 0, otherOverlap = 0;
        int focusStart = -1, otherStart = -1;
        for (; index != limit; index += step) {
            int candidateGroup = a3(recycler, state, index);
            View candidate = J(index);
            if (candidate == focused) break;
            if (candidate.hasFocusable() && candidateGroup != group) {
                if (bestFocusable != null) break;
                continue;
            }
            b params = (b) candidate.getLayoutParams();
            int candidateStart = params.f5131e;
            int candidateEnd = candidateStart + params.f5132f;
            boolean focusable = candidate.hasFocusable();
            if (focusable && candidateStart == start && candidateEnd == end) return candidate;
            int overlap = Math.min(candidateEnd, end) - Math.max(candidateStart, start);
            if (focusable) {
                if (overlap > focusOverlap
                        || (overlap == focusOverlap && rtl == (candidateStart > focusStart))) {
                    bestFocusable = candidate;
                    focusOverlap = overlap;
                    focusStart = candidateStart;
                }
            } else if (bestFocusable == null && B0(candidate, false, true)) {
                if (overlap > otherOverlap
                        || (overlap == otherOverlap && rtl == (candidateStart > otherStart))) {
                    bestOther = candidate;
                    otherOverlap = overlap;
                    otherStart = candidateStart;
                }
            }
        }
        return bestFocusable != null ? bestFocusable : bestOther;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int O(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f5137s == 1) {
            return this.J;
        }
        if (zVar.b() < 1) {
            return 0;
        }
        return a3(uVar, zVar, zVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean O1() {
        return this.D == null && !this.I;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void Q1(RecyclerView.z zVar, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int iF = this.J;
        for (int i10 = 0; i10 < this.J && cVar.c(zVar) && iF > 0; i10++) {
            int i11 = cVar.f5157d;
            cVar2.a(i11, Math.max(0, cVar.f5160g));
            iF -= this.O.f(i11);
            cVar.f5157d += cVar.f5158e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView.u uVar, RecyclerView.z zVar, View view, k0 k0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.R0(view, k0Var);
            return;
        }
        b bVar = (b) layoutParams;
        int iA3 = a3(uVar, zVar, bVar.a());
        if (this.f5137s == 0) {
            k0Var.p0(k0.f.a(bVar.e(), bVar.f(), iA3, 1, false, false));
        } else {
            k0Var.p0(k0.f.a(iA3, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i10, int i11) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i10, int i11) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.O.h();
        this.O.g();
    }

    int Z2(int i10, int i11) {
        if (this.f5137s != 1 || !t2()) {
            int[] iArr = this.K;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.K;
        int i12 = this.J;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (zVar.e()) {
            R2();
        }
        super.a1(uVar, zVar);
        U2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.z zVar) {
        super.b1(zVar);
        this.I = false;
    }

    public void g3(int i10) {
        if (i10 == this.J) {
            return;
        }
        this.I = true;
        if (i10 >= 1) {
            this.J = i10;
            this.O.h();
            w1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View k2(RecyclerView.u uVar, RecyclerView.z zVar, int i10, int i11, int i12) {
        W1();
        int iM = this.f5139u.m();
        int i13 = this.f5139u.i();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View viewJ = J(i10);
            int iK0 = k0(viewJ);
            if (iK0 >= 0 && iK0 < i12 && b3(uVar, zVar, iK0) == 0) {
                if (((RecyclerView.p) viewJ.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewJ;
                    }
                } else {
                    if (this.f5139u.g(viewJ) < i13 && this.f5139u.d(viewJ) >= iM) {
                        return viewJ;
                    }
                    if (view == null) {
                        view = viewJ;
                    }
                }
            }
            i10 += i14;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean n(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int n0(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f5137s == 0) {
            return this.J;
        }
        if (zVar.b() < 1) {
            return 0;
        }
        return a3(uVar, zVar, zVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.z zVar) {
        return this.Q ? V2(zVar) : super.s(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.z zVar) {
        return this.Q ? W2(zVar) : super.t(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.z zVar) {
        return this.Q ? V2(zVar) : super.v(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void v2(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int iG0;
        int iJ0;
        int iF;
        int iF2;
        int i12;
        int iL;
        int iL2;
        View viewD;
        int iL3 = this.f5139u.l();
        boolean z10 = iL3 != 1073741824;
        int i13 = K() > 0 ? this.K[this.J] : 0;
        if (z10) {
            h3();
        }
        boolean z11 = cVar.f5158e == 1;
        int iB3 = this.J;
        if (!z11) {
            iB3 = b3(uVar, zVar, cVar.f5157d) + c3(uVar, zVar, cVar.f5157d);
        }
        int i14 = 0;
        while (i14 < this.J && cVar.c(zVar) && iB3 > 0) {
            int i15 = cVar.f5157d;
            int iC3 = c3(uVar, zVar, i15);
            if (iC3 > this.J) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iC3 + " spans but GridLayoutManager has only " + this.J + " spans.");
            }
            iB3 -= iC3;
            if (iB3 < 0 || (viewD = cVar.d(uVar)) == null) {
                break;
            }
            this.L[i14] = viewD;
            i14++;
        }
        if (i14 == 0) {
            bVar.f5151b = true;
            return;
        }
        Q2(uVar, zVar, i14, z11);
        float f10 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view = this.L[i17];
            if (cVar.f5165l == null) {
                if (z11) {
                    e(view);
                } else {
                    f(view, 0);
                }
            } else if (z11) {
                c(view);
            } else {
                d(view, 0);
            }
            k(view, this.P);
            e3(view, iL3, false);
            int iE = this.f5139u.e(view);
            if (iE > i16) {
                i16 = iE;
            }
            float f11 = (this.f5139u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f5132f;
            if (f11 > f10) {
                f10 = f11;
            }
        }
        if (z10) {
            d3(f10, i13);
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view2 = this.L[i18];
                e3(view2, 1073741824, true);
                int iE2 = this.f5139u.e(view2);
                if (iE2 > i16) {
                    i16 = iE2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view3 = this.L[i19];
            if (this.f5139u.e(view3) != i16) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f5276b;
                int i20 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i21 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iZ2 = Z2(bVar2.f5131e, bVar2.f5132f);
                if (this.f5137s == 1) {
                    iL2 = RecyclerView.o.L(iZ2, 1073741824, i21, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iL = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iL = RecyclerView.o.L(iZ2, 1073741824, i20, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iL2 = iMakeMeasureSpec;
                }
                f3(view3, iL2, iL, true);
            }
        }
        bVar.f5150a = i16;
        if (this.f5137s == 1) {
            if (cVar.f5159f == -1) {
                iF2 = cVar.f5155b;
                i12 = iF2 - i16;
            } else {
                i12 = cVar.f5155b;
                iF2 = i12 + i16;
            }
            iJ0 = i12;
            iF = 0;
            iG0 = 0;
        } else {
            if (cVar.f5159f == -1) {
                i11 = cVar.f5155b;
                i10 = i11 - i16;
            } else {
                i10 = cVar.f5155b;
                i11 = i10 + i16;
            }
            iG0 = i10;
            iJ0 = 0;
            iF = i11;
            iF2 = 0;
        }
        for (int i22 = 0; i22 < i14; i22++) {
            View view4 = this.L[i22];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f5137s != 1) {
                iJ0 = this.K[bVar3.f5131e] + j0();
                iF2 = this.f5139u.f(view4) + iJ0;
            } else if (t2()) {
                iF = g0() + this.K[this.J - bVar3.f5131e];
                iG0 = iF - this.f5139u.f(view4);
            } else {
                iG0 = this.K[bVar3.f5131e] + g0();
                iF = this.f5139u.f(view4) + iG0;
            }
            int i23 = iF2;
            int i24 = iG0;
            int i25 = iF;
            C0(view4, i24, iJ0, i25, i23);
            iF2 = i23;
            iG0 = i24;
            iF = i25;
            if (bVar3.c() || bVar3.b()) {
                bVar.f5152c = true;
            }
            bVar.f5153d = view4.hasFocusable() | bVar.f5153d;
        }
        Arrays.fill(this.L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.z zVar) {
        return this.Q ? W2(zVar) : super.w(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void x2(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.a aVar, int i10) {
        super.x2(uVar, zVar, aVar, i10);
        h3();
        if (zVar.b() > 0 && !zVar.e()) {
            X2(uVar, zVar, aVar, i10);
        }
        Y2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int z1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        h3();
        Y2();
        return super.z1(i10, uVar, zVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5131e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5132f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5131e = -1;
            this.f5132f = 0;
        }

        public int e() {
            return this.f5131e;
        }

        public int f() {
            return this.f5132f;
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f5131e = -1;
            this.f5132f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5131e = -1;
            this.f5132f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5131e = -1;
            this.f5132f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        g3(i10);
    }
}
