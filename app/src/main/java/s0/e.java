package s0;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import k1.s;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f17973p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f17974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f17975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final g f17976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f17977t;

    public e(Context context) {
        super(context);
        this.f17973p = 5;
        ArrayList arrayList = new ArrayList();
        this.f17974q = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f17975r = arrayList2;
        this.f17976s = new g();
        setClipChildren(false);
        i iVar = new i(context);
        addView(iVar);
        arrayList.add(iVar);
        arrayList2.add(iVar);
        this.f17977t = 1;
        setTag(s.J, Boolean.TRUE);
    }

    public final void a(f fVar) {
        fVar.u0();
        i iVarB = this.f17976s.b(fVar);
        if (iVarB != null) {
            iVarB.d();
            this.f17976s.c(fVar);
            this.f17975r.add(iVarB);
        }
    }

    public final i b(f fVar) {
        i iVarB = this.f17976s.b(fVar);
        if (iVarB != null) {
            return iVarB;
        }
        i iVar = (i) u.F(this.f17975r);
        if (iVar == null) {
            if (this.f17977t > u.n(this.f17974q)) {
                iVar = new i(getContext());
                addView(iVar);
                this.f17974q.add(iVar);
            } else {
                iVar = (i) this.f17974q.get(this.f17977t);
                f fVarA = this.f17976s.a(iVar);
                if (fVarA != null) {
                    fVarA.u0();
                    this.f17976s.c(fVarA);
                    iVar.d();
                }
            }
            int i10 = this.f17977t;
            if (i10 < this.f17973p - 1) {
                this.f17977t = i10 + 1;
            } else {
                this.f17977t = 0;
            }
        }
        this.f17976s.d(fVar, iVar);
        return iVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }
}
