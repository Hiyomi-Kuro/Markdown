package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final RecyclerView.o f5499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f5501c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends i {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.f5499a.U(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5499a.T(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5499a.S(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.f5499a.R(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f5499a.r0();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f5499a.r0() - this.f5499a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f5499a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f5499a.s0();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f5499a.Y();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f5499a.g0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f5499a.r0() - this.f5499a.g0()) - this.f5499a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.f5499a.q0(view, true, this.f5501c);
            return this.f5501c.right;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.f5499a.q0(view, true, this.f5501c);
            return this.f5501c.left;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i10) {
            this.f5499a.F0(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends i {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.f5499a.P(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5499a.S(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5499a.T(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.f5499a.V(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f5499a.X();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f5499a.X() - this.f5499a.e0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f5499a.e0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f5499a.Y();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f5499a.s0();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f5499a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f5499a.X() - this.f5499a.j0()) - this.f5499a.e0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.f5499a.q0(view, true, this.f5501c);
            return this.f5501c.bottom;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.f5499a.q0(view, true, this.f5501c);
            return this.f5501c.top;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i10) {
            this.f5499a.G0(i10);
        }
    }

    /* synthetic */ i(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }

    public static i a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static i b(RecyclerView.o oVar, int i10) {
        if (i10 == 0) {
            return a(oVar);
        }
        if (i10 == 1) {
            return c(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static i c(RecyclerView.o oVar) {
        return new b(oVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f5500b) {
            return 0;
        }
        return n() - this.f5500b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i10);

    public void s() {
        this.f5500b = n();
    }

    private i(RecyclerView.o oVar) {
        this.f5500b = IntCompanionObject.MIN_VALUE;
        this.f5501c = new Rect();
        this.f5499a = oVar;
    }
}
