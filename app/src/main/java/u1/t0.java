package u1;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import r1.g1;
import r1.h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends View {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final View f20110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h1 f20111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t1.a f20112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Outline f20114t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f20115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private f3.e f20116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private f3.v f20117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l9.l f20118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f20119y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f20109z = new b(null);
    private static final ViewOutlineProvider A = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (!(view instanceof t0) || (outline2 = ((t0) view).f20114t) == null) {
                return;
            }
            outline.set(outline2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    public t0(View view, h1 h1Var, t1.a aVar) {
        super(view.getContext());
        this.f20110p = view;
        this.f20111q = h1Var;
        this.f20112r = aVar;
        setOutlineProvider(A);
        this.f20115u = true;
        this.f20116v = t1.e.a();
        this.f20117w = f3.v.Ltr;
        this.f20118x = e.f20018a.a();
        setWillNotDraw(false);
        setClipBounds(null);
    }

    public final void b(f3.e eVar, f3.v vVar, c cVar, l9.l lVar) {
        this.f20116v = eVar;
        this.f20117w = vVar;
        this.f20118x = lVar;
        this.f20119y = cVar;
    }

    public final boolean c(Outline outline) {
        this.f20114t = outline;
        return k0.f20100a.a(this);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        h1 h1Var = this.f20111q;
        Canvas canvasA = h1Var.a().a();
        h1Var.a().v(canvas);
        r1.d0 d0VarA = h1Var.a();
        t1.a aVar = this.f20112r;
        f3.e eVar = this.f20116v;
        f3.v vVar = this.f20117w;
        float width = getWidth();
        long jD = q1.k.d((((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
        c cVar = this.f20119y;
        l9.l lVar = this.f20118x;
        f3.e density = aVar.U0().getDensity();
        f3.v layoutDirection = aVar.U0().getLayoutDirection();
        g1 g1VarI = aVar.U0().i();
        long jC = aVar.U0().c();
        c cVarH = aVar.U0().h();
        t1.d dVarU0 = aVar.U0();
        dVarU0.a(eVar);
        dVarU0.b(vVar);
        dVarU0.e(d0VarA);
        dVarU0.g(jD);
        dVarU0.d(cVar);
        d0VarA.i();
        try {
            lVar.m(aVar);
            d0VarA.q();
            t1.d dVarU1 = aVar.U0();
            dVarU1.a(density);
            dVarU1.b(layoutDirection);
            dVarU1.e(g1VarI);
            dVarU1.g(jC);
            dVarU1.d(cVarH);
            h1Var.a().v(canvasA);
            this.f20113s = false;
        } catch (Throwable th) {
            d0VarA.q();
            t1.d dVarU2 = aVar.U0();
            dVarU2.a(density);
            dVarU2.b(layoutDirection);
            dVarU2.e(g1VarI);
            dVarU2.g(jC);
            dVarU2.d(cVarH);
            throw th;
        }
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f20115u;
    }

    public final h1 getCanvasHolder() {
        return this.f20111q;
    }

    public final View getOwnerView() {
        return this.f20110p;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f20115u;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.f20113s) {
            return;
        }
        this.f20113s = true;
        super.invalidate();
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z10) {
        if (this.f20115u != z10) {
            this.f20115u = z10;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z10) {
        this.f20113s = z10;
    }
}
