package a5;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.RemoteViews;
import java.util.List;
import r1.p1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f258a;

        static {
            int[] iArr = new int[y4.x.values().length];
            try {
                iArr[y4.x.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y4.x.Invisible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y4.x.Gone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f258a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {
        final /* synthetic */ m9.o0 A;
        final /* synthetic */ m9.o0 B;
        final /* synthetic */ m9.o0 C;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.o0 f259q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m9.o0 f260r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m9.o0 f261s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Context f262t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ RemoteViews f263u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ d0 f264v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ m9.o0 f265w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ m9.o0 f266x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ m9.o0 f267y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ c1 f268z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m9.o0 o0Var, m9.o0 o0Var2, m9.o0 o0Var3, Context context, RemoteViews remoteViews, d0 d0Var, m9.o0 o0Var4, m9.o0 o0Var5, m9.o0 o0Var6, c1 c1Var, m9.o0 o0Var7, m9.o0 o0Var8, m9.o0 o0Var9) {
            super(2);
            this.f259q = o0Var;
            this.f260r = o0Var2;
            this.f261s = o0Var3;
            this.f262t = context;
            this.f263u = remoteViews;
            this.f264v = d0Var;
            this.f265w = o0Var4;
            this.f266x = o0Var5;
            this.f267y = o0Var6;
            this.f268z = c1Var;
            this.A = o0Var7;
            this.B = o0Var8;
            this.C = o0Var9;
        }

        public final void a(y8.n0 n0Var, y4.p.b bVar) {
            h5.o oVarE;
            if (bVar instanceof z4.c) {
                if (this.f259q.f14422p != null) {
                    Log.w("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
                }
                this.f259q.f14422p = bVar;
                return;
            }
            if (bVar instanceof h5.u) {
                this.f260r.f14422p = bVar;
                return;
            }
            if (bVar instanceof h5.k) {
                this.f261s.f14422p = bVar;
                return;
            }
            if (bVar instanceof y4.d) {
                i.b(this.f262t, this.f263u, (y4.d) bVar, this.f264v);
                return;
            }
            if (bVar instanceof h5.o) {
                m9.o0 o0Var = this.f265w;
                h5.o oVar = (h5.o) o0Var.f14422p;
                if (oVar == null || (oVarE = oVar.e((h5.o) bVar)) == null) {
                    oVarE = (h5.o) bVar;
                }
                o0Var.f14422p = oVarE;
                return;
            }
            if (bVar instanceof q) {
                this.f267y.f14422p = ((q) bVar).e();
                return;
            }
            if ((bVar instanceof d) || (bVar instanceof a5.a)) {
                return;
            }
            if (bVar instanceof u) {
                this.B.f14422p = bVar;
                return;
            }
            if (bVar instanceof i5.b) {
                this.C.f14422p = bVar;
                return;
            }
            Log.w("GlanceAppWidget", "Unknown modifier '" + bVar + "', nothing done.");
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((y8.n0) obj, (y4.p.b) obj2);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Context context, RemoteViews remoteViews, y4.d dVar, d0 d0Var) {
        int iE = d0Var.e();
        if (dVar instanceof y4.d.a) {
            c(remoteViews, iE, context, (y4.d.a) dVar);
        }
    }

    private static final void c(RemoteViews remoteViews, int i10, Context context, y4.d.a aVar) {
        m5.a aVarE = aVar.e();
        if (aVarE instanceof m5.e) {
            androidx.core.widget.h.k(remoteViews, i10, p1.i(((m5.e) aVarE).b()));
            return;
        }
        if (aVarE instanceof m5.f) {
            androidx.core.widget.h.l(remoteViews, i10, ((m5.f) aVarE).b());
            return;
        }
        Log.w("GlanceAppWidget", "Unexpected background color modifier: " + aVarE);
    }

    public static final void d(c1 c1Var, RemoteViews remoteViews, y4.p pVar, d0 d0Var) {
        List list;
        Context contextJ = c1Var.j();
        m9.o0 o0Var = new m9.o0();
        m9.o0 o0Var2 = new m9.o0();
        m9.o0 o0Var3 = new m9.o0();
        m9.o0 o0Var4 = new m9.o0();
        m9.o0 o0Var5 = new m9.o0();
        o0Var5.f14422p = y4.x.Visible;
        m9.o0 o0Var6 = new m9.o0();
        m9.o0 o0Var7 = new m9.o0();
        m9.o0 o0Var8 = new m9.o0();
        m9.o0 o0Var9 = new m9.o0();
        pVar.b(y8.n0.f23721a, new b(o0Var6, o0Var, o0Var2, contextJ, remoteViews, d0Var, o0Var3, o0Var5, o0Var4, c1Var, o0Var8, o0Var7, o0Var9));
        h(c1Var, remoteViews, (h5.u) o0Var.f14422p, (h5.k) o0Var2.f14422p, d0Var);
        z4.c cVar = (z4.c) o0Var6.f14422p;
        if (cVar != null) {
            androidx.glance.appwidget.action.a.a(c1Var, remoteViews, cVar.e(), d0Var.e());
        }
        m5.d dVar = (m5.d) o0Var4.f14422p;
        if (dVar != null) {
            e(remoteViews, d0Var.e(), dVar);
        }
        h5.o oVar = (h5.o) o0Var3.f14422p;
        if (oVar != null) {
            h5.m mVarE = oVar.f(contextJ.getResources()).e(c1Var.r());
            DisplayMetrics displayMetrics = contextJ.getResources().getDisplayMetrics();
            remoteViews.setViewPadding(d0Var.e(), d1.e(mVarE.b(), displayMetrics), d1.e(mVarE.d(), displayMetrics), d1.e(mVarE.c(), displayMetrics), d1.e(mVarE.a(), displayMetrics));
        }
        androidx.appcompat.app.g0.a(o0Var8.f14422p);
        i5.b bVar = (i5.b) o0Var9.f14422p;
        if (bVar != null && (list = (List) bVar.e().c(i5.d.f11925a.a())) != null) {
            remoteViews.setContentDescription(d0Var.e(), z8.u.k0(list, null, null, null, 0, null, null, 63, null));
        }
        remoteViews.setViewVisibility(d0Var.e(), l((y4.x) o0Var5.f14422p));
    }

    private static final void e(RemoteViews remoteViews, int i10, m5.d dVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            h.f244a.a(remoteViews, i10, dVar);
        } else {
            Log.w("GlanceAppWidget", "Cannot set the rounded corner of views before Api 31.");
        }
    }

    public static final void f(Context context, RemoteViews remoteViews, h5.k kVar, int i10) {
        m5.d dVarE = kVar.e();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            if (i11 >= 33 || !z8.u.o(m5.d.e.f14371a, m5.d.b.f14368a).contains(dVarE)) {
                h.f244a.b(remoteViews, i10, dVarE);
                return;
            }
            return;
        }
        if (z8.u.o(m5.d.e.f14371a, m5.d.c.f14369a, m5.d.b.f14368a).contains(h0.h(dVarE, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a height of " + dVarE + " requires a complex layout before API 31");
    }

    public static final void g(Context context, RemoteViews remoteViews, h5.u uVar, int i10) {
        m5.d dVarE = uVar.e();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            if (i11 >= 33 || !z8.u.o(m5.d.e.f14371a, m5.d.b.f14368a).contains(dVarE)) {
                h.f244a.c(remoteViews, i10, dVarE);
                return;
            }
            return;
        }
        if (z8.u.o(m5.d.e.f14371a, m5.d.c.f14369a, m5.d.b.f14368a).contains(h0.h(dVarE, context))) {
            return;
        }
        throw new IllegalArgumentException("Using a width of " + dVarE + " requires a complex layout before API 31");
    }

    private static final void h(c1 c1Var, RemoteViews remoteViews, h5.u uVar, h5.k kVar, d0 d0Var) {
        int i10;
        Context contextJ = c1Var.j();
        if (h0.f(d0Var)) {
            if (uVar != null) {
                g(contextJ, remoteViews, uVar, d0Var.e());
            }
            if (kVar != null) {
                f(contextJ, remoteViews, kVar, d0Var.e());
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            throw new IllegalStateException("There is currently no valid use case where a complex view is used on Android S");
        }
        m5.d dVarE = uVar != null ? uVar.e() : null;
        m5.d dVarE2 = kVar != null ? kVar.e() : null;
        if (k(dVarE) || k(dVarE2)) {
            boolean z10 = (dVarE instanceof m5.d.c) || (dVarE instanceof m5.d.b);
            boolean z11 = (dVarE2 instanceof m5.d.c) || (dVarE2 instanceof m5.d.b);
            if (z10 && z11) {
                i10 = o0.f656xa;
            } else if (z10) {
                i10 = o0.f668ya;
            } else {
                i10 = z11 ? o0.f680za : o0.Aa;
            }
            int iB = d1.b(remoteViews, c1Var, n0.G0, i10, null, 8, null);
            if (dVarE instanceof m5.d.a) {
                androidx.core.widget.h.j(remoteViews, iB, i((m5.d.a) dVarE, contextJ));
            } else if (dVarE instanceof m5.d.C0267d) {
                androidx.core.widget.h.j(remoteViews, iB, j((m5.d.C0267d) dVarE, contextJ));
            } else {
                if (!((m9.t.a(dVarE, m5.d.b.f14368a) ? true : m9.t.a(dVarE, m5.d.c.f14369a) ? true : m9.t.a(dVarE, m5.d.e.f14371a)) || dVarE == null)) {
                    throw new y8.t();
                }
            }
            y8.n0 n0Var = y8.n0.f23721a;
            if (dVarE2 instanceof m5.d.a) {
                androidx.core.widget.h.g(remoteViews, iB, i((m5.d.a) dVarE2, contextJ));
            } else if (dVarE2 instanceof m5.d.C0267d) {
                androidx.core.widget.h.g(remoteViews, iB, j((m5.d.C0267d) dVarE2, contextJ));
            } else {
                if (!((m9.t.a(dVarE2, m5.d.b.f14368a) ? true : m9.t.a(dVarE2, m5.d.c.f14369a) ? true : m9.t.a(dVarE2, m5.d.e.f14371a)) || dVarE2 == null)) {
                    throw new y8.t();
                }
            }
        }
    }

    private static final int i(m5.d.a aVar, Context context) {
        return d1.d(aVar.a(), context);
    }

    private static final int j(m5.d.C0267d c0267d, Context context) {
        return context.getResources().getDimensionPixelSize(c0267d.a());
    }

    private static final boolean k(m5.d dVar) {
        boolean z10 = true;
        if (dVar instanceof m5.d.a ? true : dVar instanceof m5.d.C0267d) {
            return true;
        }
        if (!(m9.t.a(dVar, m5.d.b.f14368a) ? true : m9.t.a(dVar, m5.d.c.f14369a) ? true : m9.t.a(dVar, m5.d.e.f14371a)) && dVar != null) {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        throw new y8.t();
    }

    private static final int l(y4.x xVar) {
        int i10 = a.f258a[xVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 == 3) {
            return 8;
        }
        throw new y8.t();
    }
}
