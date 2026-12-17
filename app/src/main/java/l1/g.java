package l1;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends x0 implements q2.o, p1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d1 f13582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q2.u f13583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f13584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r2.b f13585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f13586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f13587f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AutofillId f13588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p.g0 f13589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13590i;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.r {

        final g q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f13592r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g gVar, int i10) {
            super(4);
            this.q = gVar;
            this.f13592r = i10;
        }

        public final void a(int i10, int i11, int i12, int i13) {
            this.q.e().e(this.q.f13584c, this.f13592r, new Rect(i10, i11, i12, i13));
        }

        @Override // l9.r
        public /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.r {

        final g q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q2.m f13594r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, q2.m mVar) {
            super(4);
            this.q = gVar;
            this.f13594r = mVar;
        }

        public final void a(int i10, int i11, int i12, int i13) {
            this.q.f13587f.set(i10, i11, i12, i13);
            this.q.e().b(this.q.f13584c, this.f13594r.v(), this.q.f13587f);
        }

        @Override // l9.r
        public /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return y8.n0.f23721a;
        }
    }

    public g(d1 d1Var, q2.u uVar, View view, r2.b bVar, String str) {
        this.f13582a = d1Var;
        this.f13583b = uVar;
        this.f13584c = view;
        this.f13585d = bVar;
        this.f13586e = str;
        view.setImportantForAutofill(1);
        m2.b bVarA = m2.e.a(view);
        AutofillId autofillIdA = bVarA != null ? bVarA.a() : null;
        if (autofillIdA == null) {
            g2.a.c("Required value was null.");
            throw new y8.k();
        }
        this.f13588g = autofillIdA;
        this.f13589h = new p.g0(0, 1, null);
    }

    @Override // q2.o
    public void a(q2.m mVar, q2.k kVar) {
        t2.e eVar;
        t2.e eVar2;
        q2.k kVarC = mVar.c();
        int iV = mVar.v();
        String strH = null;
        String strH2 = (kVar == null || (eVar2 = (t2.e) q2.l.a(kVar, q2.w.f16720a.n())) == null) ? null : eVar2.h();
        if (kVarC != null && (eVar = (t2.e) q2.l.a(kVarC, q2.w.f16720a.n())) != null) {
            strH = eVar.h();
        }
        boolean z10 = false;
        if (strH2 != strH) {
            if (strH2 == null) {
                this.f13582a.c(this.f13584c, iV, true);
            } else if (strH == null) {
                this.f13582a.c(this.f13584c, iV, false);
            } else if (m9.t.a((z0) q2.l.a(kVarC, q2.w.f16720a.c()), z0.f13606a.a())) {
                this.f13582a.a(this.f13584c, iV, o0.f13600a.b(strH.toString()));
            }
        }
        boolean z11 = kVar != null && h.e(kVar);
        if (kVarC != null && h.e(kVarC)) {
            z10 = true;
        }
        if (z11 != z10) {
            if (z10) {
                this.f13589h.g(iV);
            } else {
                this.f13589h.r(iV);
            }
        }
    }

    @Override // p1.g
    public void b(androidx.compose.ui.focus.o oVar, androidx.compose.ui.focus.o oVar2) {
        q2.m mVarR;
        q2.k kVarC;
        q2.m mVarR2;
        q2.k kVarC2;
        if (oVar != null && (mVarR2 = j2.l.r(oVar)) != null && (kVarC2 = mVarR2.c()) != null && h.d(kVarC2)) {
            this.f13582a.d(this.f13584c, mVarR2.v());
        }
        if (oVar2 == null || (mVarR = j2.l.r(oVar2)) == null || (kVarC = mVarR.c()) == null || !h.d(kVarC)) {
            return;
        }
        int iV = mVarR.v();
        this.f13585d.e().l(iV, new a(this, iV));
    }

    public final d1 e() {
        return this.f13582a;
    }

    public final void f(q2.m mVar) {
        if (this.f13589h.r(mVar.v())) {
            this.f13582a.c(this.f13584c, mVar.v(), false);
        }
    }

    public final void g() {
        if (this.f13589h.c() && this.f13590i) {
            this.f13582a.commit();
            this.f13590i = false;
        }
        if (this.f13589h.d()) {
            this.f13590i = true;
        }
    }

    public final void h(q2.m mVar) {
        if (this.f13589h.r(mVar.v())) {
            this.f13582a.c(this.f13584c, mVar.v(), false);
        }
    }

    public final void i(q2.m mVar) {
        q2.k kVarC = mVar.c();
        if (kVarC == null || !h.e(kVarC)) {
            return;
        }
        this.f13589h.g(mVar.v());
        this.f13582a.c(this.f13584c, mVar.v(), true);
    }

    public final void j(q2.m mVar, int i10) {
        if (this.f13589h.r(i10)) {
            this.f13582a.c(this.f13584c, i10, false);
        }
        q2.k kVarC = mVar.c();
        if (kVarC == null || !h.e(kVarC)) {
            return;
        }
        this.f13589h.g(mVar.v());
        this.f13582a.c(this.f13584c, mVar.v(), true);
    }

    public final void k(SparseArray sparseArray) {
        q2.k kVarC;
        q2.a aVar;
        l9.l lVar;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            AutofillValue autofillValueA = e.a(sparseArray.get(iKeyAt));
            o0 o0Var = o0.f13600a;
            if (o0Var.e(autofillValueA)) {
                q2.m mVarA = this.f13583b.a(iKeyAt);
                if (mVarA != null && (kVarC = mVarA.c()) != null && (aVar = (q2.a) q2.l.a(kVarC, q2.j.f16671a.k())) != null && (lVar = (l9.l) aVar.a()) != null) {
                }
            } else if (o0Var.c(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling Date fields is not yet supported.");
            } else if (o0Var.d(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling dropdown lists is not yet supported.");
            } else if (o0Var.f(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling toggle fields are not yet supported.");
            }
        }
    }

    public final void l(ViewStructure viewStructure) {
        o0 o0Var = o0.f13600a;
        q2.m mVarC = this.f13583b.c();
        k1.a(viewStructure, mVarC, this.f13588g, this.f13586e, this.f13585d);
        p.l0 l0VarH = p.u0.h(mVarC, viewStructure);
        while (l0VarH.h()) {
            Object objB = l0VarH.B(l0VarH.f15389b - 1);
            m9.t.c(objB, "null cannot be cast to non-null type android.view.ViewStructure");
            ViewStructure viewStructureA = f.a(objB);
            Object objB2 = l0VarH.B(l0VarH.f15389b - 1);
            m9.t.c(objB2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
            List listK = ((q2.m) objB2).k();
            int size = listK.size();
            for (int i10 = 0; i10 < size; i10++) {
                q2.m mVar = (q2.m) listK.get(i10);
                if (!mVar.w() && mVar.f() && mVar.u()) {
                    q2.k kVarC = mVar.c();
                    if (kVarC == null || !h.f(kVarC)) {
                        l0VarH.n(mVar);
                        l0VarH.n(viewStructureA);
                    } else {
                        ViewStructure viewStructureG = o0Var.g(viewStructureA, o0Var.a(viewStructureA, 1));
                        k1.a(viewStructureG, mVar, this.f13588g, this.f13586e, this.f13585d);
                        l0VarH.n(mVar);
                        l0VarH.n(viewStructureG);
                    }
                }
            }
        }
    }

    public final void m(q2.m mVar) {
        this.f13585d.e().l(mVar.v(), new b(this, mVar));
    }
}
