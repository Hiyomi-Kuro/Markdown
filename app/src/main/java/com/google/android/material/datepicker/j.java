package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.appcompat.app.g0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import f4.u0;
import g4.k0;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j<S> extends q {
    static final Object E0 = "MONTHS_VIEW_GROUP_TAG";
    static final Object F0 = "NAVIGATION_PREV_TAG";
    static final Object G0 = "NAVIGATION_NEXT_TAG";
    static final Object H0 = "SELECTOR_TOGGLE_TAG";
    private View A0;
    private View B0;
    private View C0;
    private View D0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f8068t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f8069u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private com.google.android.material.datepicker.m f8070v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private l f8071w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private com.google.android.material.datepicker.c f8072x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private RecyclerView f8073y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private RecyclerView f8074z0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ o f8075p;

        a(o oVar) {
            this.f8075p = oVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iF2 = j.this.R1().f2() - 1;
            if (iF2 >= 0) {
                j.this.U1(this.f8075p.u(iF2));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f8077p;

        b(int i10) {
            this.f8077p = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.f8074z0.o1(this.f8077p);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends f4.a {
        c() {
        }

        @Override // f4.a
        public void g(View view, k0 k0Var) {
            super.g(view, k0Var);
            k0Var.o0(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d extends r {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void P1(RecyclerView.z zVar, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = j.this.f8074z0.getWidth();
                iArr[1] = j.this.f8074z0.getWidth();
            } else {
                iArr[0] = j.this.f8074z0.getHeight();
                iArr[1] = j.this.f8074z0.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.j.m
        public void a(long j10) {
            if (j.this.f8069u0.f().j(j10)) {
                j.G1(j.this);
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f extends f4.a {
        f() {
        }

        @Override // f4.a
        public void g(View view, k0 k0Var) {
            super.g(view, k0Var);
            k0Var.N0(false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class g extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f8082a = y.k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f8083b = y.k();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
            if ((recyclerView.getAdapter() instanceof z) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                j.G1(j.this);
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h extends f4.a {
        h() {
        }

        @Override // f4.a
        public void g(View view, k0 k0Var) {
            super.g(view, k0Var);
            k0Var.z0(j.this.D0.getVisibility() == 0 ? j.this.S(p7.h.f16295u) : j.this.S(p7.h.f16293s));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class i extends RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f8086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f8087b;

        i(o oVar, MaterialButton materialButton) {
            this.f8086a = oVar;
            this.f8087b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f8087b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int iC2 = i10 < 0 ? j.this.R1().c2() : j.this.R1().f2();
            j.this.f8070v0 = this.f8086a.u(iC2);
            this.f8087b.setText(this.f8086a.v(iC2));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class ViewOnClickListenerC0132j implements View.OnClickListener {
        ViewOnClickListenerC0132j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.this.X1();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ o f8090p;

        k(o oVar) {
            this.f8090p = oVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iC2 = j.this.R1().c2() + 1;
            if (iC2 < j.this.f8074z0.getAdapter().c()) {
                j.this.U1(this.f8090p.u(iC2));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface m {
        void a(long j10);
    }

    static /* synthetic */ com.google.android.material.datepicker.d G1(j jVar) {
        jVar.getClass();
        return null;
    }

    private void J1(View view, o oVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(p7.e.f16247r);
        materialButton.setTag(H0);
        u0.o0(materialButton, new h());
        View viewFindViewById = view.findViewById(p7.e.f16249t);
        this.A0 = viewFindViewById;
        viewFindViewById.setTag(F0);
        View viewFindViewById2 = view.findViewById(p7.e.f16248s);
        this.B0 = viewFindViewById2;
        viewFindViewById2.setTag(G0);
        this.C0 = view.findViewById(p7.e.A);
        this.D0 = view.findViewById(p7.e.f16251v);
        V1(l.DAY);
        materialButton.setText(this.f8070v0.p());
        this.f8074z0.k(new i(oVar, materialButton));
        materialButton.setOnClickListener(new ViewOnClickListenerC0132j());
        this.B0.setOnClickListener(new k(oVar));
        this.A0.setOnClickListener(new a(oVar));
    }

    private RecyclerView.n K1() {
        return new g();
    }

    static int P1(Context context) {
        return context.getResources().getDimensionPixelSize(p7.c.C);
    }

    private static int Q1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(p7.c.J) + resources.getDimensionPixelOffset(p7.c.K) + resources.getDimensionPixelOffset(p7.c.I);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(p7.c.E);
        int i10 = n.f8120t;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(p7.c.C) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(p7.c.H)) + resources.getDimensionPixelOffset(p7.c.A);
    }

    public static j S1(com.google.android.material.datepicker.d dVar, int i10, com.google.android.material.datepicker.a aVar, com.google.android.material.datepicker.h hVar) {
        j jVar = new j();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", hVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.k());
        jVar.v1(bundle);
        return jVar;
    }

    private void T1(int i10) {
        this.f8074z0.post(new b(i10));
    }

    private void W1() {
        u0.o0(this.f8074z0, new f());
    }

    @Override // com.google.android.material.datepicker.q
    public boolean C1(p pVar) {
        return super.C1(pVar);
    }

    @Override // androidx.fragment.app.i
    public void I0(Bundle bundle) {
        super.I0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f8068t0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f8069u0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f8070v0);
    }

    com.google.android.material.datepicker.a L1() {
        return this.f8069u0;
    }

    com.google.android.material.datepicker.c M1() {
        return this.f8072x0;
    }

    com.google.android.material.datepicker.m N1() {
        return this.f8070v0;
    }

    public com.google.android.material.datepicker.d O1() {
        return null;
    }

    LinearLayoutManager R1() {
        return (LinearLayoutManager) this.f8074z0.getLayoutManager();
    }

    void U1(com.google.android.material.datepicker.m mVar) {
        o oVar = (o) this.f8074z0.getAdapter();
        int iW = oVar.w(mVar);
        int iW2 = iW - oVar.w(this.f8070v0);
        boolean z10 = Math.abs(iW2) > 3;
        boolean z11 = iW2 > 0;
        this.f8070v0 = mVar;
        if (z10 && z11) {
            this.f8074z0.g1(iW - 3);
            T1(iW);
        } else if (!z10) {
            T1(iW);
        } else {
            this.f8074z0.g1(iW + 3);
            T1(iW);
        }
    }

    void V1(l lVar) {
        this.f8071w0 = lVar;
        if (lVar == l.YEAR) {
            this.f8073y0.getLayoutManager().A1(((z) this.f8073y0.getAdapter()).t(this.f8070v0.f8115r));
            this.C0.setVisibility(0);
            this.D0.setVisibility(8);
            this.A0.setVisibility(8);
            this.B0.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.C0.setVisibility(8);
            this.D0.setVisibility(0);
            this.A0.setVisibility(0);
            this.B0.setVisibility(0);
            U1(this.f8070v0);
        }
    }

    void X1() {
        l lVar = this.f8071w0;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            V1(l.DAY);
        } else if (lVar == l.DAY) {
            V1(lVar2);
        }
    }

    @Override // androidx.fragment.app.i
    public void m0(Bundle bundle) {
        super.m0(bundle);
        if (bundle == null) {
            bundle = p();
        }
        this.f8068t0 = bundle.getInt("THEME_RES_ID_KEY");
        g0.a(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.f8069u0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        g0.a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f8070v0 = (com.google.android.material.datepicker.m) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.i
    public View q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(s(), this.f8068t0);
        this.f8072x0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        com.google.android.material.datepicker.m mVarL = this.f8069u0.l();
        if (com.google.android.material.datepicker.k.Z1(contextThemeWrapper)) {
            i10 = p7.g.f16271o;
            i11 = 1;
        } else {
            i10 = p7.g.f16269m;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(Q1(p1()));
        GridView gridView = (GridView) viewInflate.findViewById(p7.e.f16252w);
        u0.o0(gridView, new c());
        int iH = this.f8069u0.h();
        gridView.setAdapter((ListAdapter) (iH > 0 ? new com.google.android.material.datepicker.i(iH) : new com.google.android.material.datepicker.i()));
        gridView.setNumColumns(mVarL.f8116s);
        gridView.setEnabled(false);
        this.f8074z0 = (RecyclerView) viewInflate.findViewById(p7.e.f16255z);
        this.f8074z0.setLayoutManager(new d(s(), i11, false, i11));
        this.f8074z0.setTag(E0);
        o oVar = new o(contextThemeWrapper, null, this.f8069u0, null, new e());
        this.f8074z0.setAdapter(oVar);
        int integer = contextThemeWrapper.getResources().getInteger(p7.f.f16256a);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(p7.e.A);
        this.f8073y0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f8073y0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f8073y0.setAdapter(new z(this));
            this.f8073y0.h(K1());
        }
        if (viewInflate.findViewById(p7.e.f16247r) != null) {
            J1(viewInflate, oVar);
        }
        if (!com.google.android.material.datepicker.k.Z1(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f8074z0);
        }
        this.f8074z0.g1(oVar.w(this.f8070v0));
        W1();
        return viewInflate;
    }
}
