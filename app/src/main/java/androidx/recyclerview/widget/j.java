package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class j extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f5502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f5503e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.y
        protected void o(View view, RecyclerView.z zVar, RecyclerView.y.a aVar) {
            j jVar = j.this;
            int[] iArrC = jVar.c(jVar.f5510a.getLayoutManager(), view);
            int i10 = iArrC[0];
            int i11 = iArrC[1];
            int iW = w(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iW > 0) {
                aVar.d(i10, i11, iW, this.f5491j);
            }
        }

        @Override // androidx.recyclerview.widget.g
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.g
        protected int x(int i10) {
            return Math.min(100, super.x(i10));
        }
    }

    private int l(RecyclerView.o oVar, View view, i iVar) {
        return (iVar.g(view) + (iVar.e(view) / 2)) - (iVar.m() + (iVar.n() / 2));
    }

    private View m(RecyclerView.o oVar, i iVar) {
        int iK = oVar.K();
        View view = null;
        if (iK == 0) {
            return null;
        }
        int iM = iVar.m() + (iVar.n() / 2);
        int i10 = IntCompanionObject.MAX_VALUE;
        for (int i11 = 0; i11 < iK; i11++) {
            View viewJ = oVar.J(i11);
            int iAbs = Math.abs((iVar.g(viewJ) + (iVar.e(viewJ) / 2)) - iM);
            if (iAbs < i10) {
                view = viewJ;
                i10 = iAbs;
            }
        }
        return view;
    }

    private i n(RecyclerView.o oVar) {
        i iVar = this.f5503e;
        if (iVar == null || iVar.f5499a != oVar) {
            this.f5503e = i.a(oVar);
        }
        return this.f5503e;
    }

    private i o(RecyclerView.o oVar) {
        if (oVar.m()) {
            return p(oVar);
        }
        if (oVar.l()) {
            return n(oVar);
        }
        return null;
    }

    private i p(RecyclerView.o oVar) {
        i iVar = this.f5502d;
        if (iVar == null || iVar.f5499a != oVar) {
            this.f5502d = i.c(oVar);
        }
        return this.f5502d;
    }

    private boolean q(RecyclerView.o oVar, int i10, int i11) {
        if (oVar.l()) {
            return i10 > 0;
        }
        return i11 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean r(RecyclerView.o oVar) {
        PointF pointFB;
        int iZ = oVar.Z();
        if (!(oVar instanceof RecyclerView.y.b) || (pointFB = ((RecyclerView.y.b) oVar).b(iZ - 1)) == null) {
            return false;
        }
        return pointFB.x < 0.0f || pointFB.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.o
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.l()) {
            iArr[0] = l(oVar, view, n(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.m()) {
            iArr[1] = l(oVar, view, p(oVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.o
    protected g e(RecyclerView.o oVar) {
        if (oVar instanceof RecyclerView.y.b) {
            return new a(this.f5510a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public View g(RecyclerView.o oVar) {
        if (oVar.m()) {
            return m(oVar, p(oVar));
        }
        if (oVar.l()) {
            return m(oVar, n(oVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.o
    public int h(RecyclerView.o oVar, int i10, int i11) {
        i iVarO;
        int iZ = oVar.Z();
        if (iZ == 0 || (iVarO = o(oVar)) == null) {
            return -1;
        }
        int iK = oVar.K();
        View view = null;
        View view2 = null;
        int i12 = IntCompanionObject.MIN_VALUE;
        int i13 = IntCompanionObject.MAX_VALUE;
        for (int i14 = 0; i14 < iK; i14++) {
            View viewJ = oVar.J(i14);
            if (viewJ != null) {
                int iL = l(oVar, viewJ, iVarO);
                if (iL <= 0 && iL > i12) {
                    view2 = viewJ;
                    i12 = iL;
                }
                if (iL >= 0 && iL < i13) {
                    view = viewJ;
                    i13 = iL;
                }
            }
        }
        boolean zQ = q(oVar, i10, i11);
        if (zQ && view != null) {
            return oVar.k0(view);
        }
        if (!zQ && view2 != null) {
            return oVar.k0(view2);
        }
        if (zQ) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iK0 = oVar.k0(view) + (r(oVar) == zQ ? -1 : 1);
        if (iK0 < 0 || iK0 >= iZ) {
            return -1;
        }
        return iK0;
    }
}
