package a5;

import c.j0;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f699a;

    public static final void a(RemoteViews remoteViews, int i10, RemoteViews remoteViews2, int i11) {
        if (Build.VERSION.SDK_INT >= 31) {
            t0.f698a.a(remoteViews, i10, remoteViews2, i11);
        } else {
            remoteViews.addView(i10, remoteViews2);
        }
    }

    private static final void b(List list) {
        if (j0.a(list) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
        }
    }

    private static final RemoteViews c(List list) {
        int size = list.size();
        if (size == 1) {
            return (RemoteViews) list.get(0);
        }
        if (size == 2) {
            return new RemoteViews((RemoteViews) list.get(0), (RemoteViews) list.get(1));
        }
        throw new IllegalArgumentException("There must be between 1 and 2 views.");
    }

    private static final boolean d(Context context) {
        Boolean bool = f699a;
        if (bool != null) {
            return bool.booleanValue();
        }
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static final RemoteViews e(c1 c1Var, int i10) {
        return new RemoteViews(c1Var.j().getPackageName(), i10);
    }

    public static final void f(RemoteViews remoteViews, c1 c1Var, d0 d0Var, List list) {
        int i10 = 0;
        for (Object obj : z8.u.D0(list, 10)) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            j(remoteViews, c1Var.d(d0Var, i10), (y4.i) obj);
            i10 = i11;
        }
    }

    public static final int g(h5.a aVar) {
        return h(aVar.h()) | i(aVar.g());
    }

    public static final int h(int i10) {
        h5.a.c.C0203a c0203a = h5.a.c.f11567b;
        if (h5.a.c.g(i10, c0203a.c())) {
            return 48;
        }
        if (h5.a.c.g(i10, c0203a.a())) {
            return 80;
        }
        if (h5.a.c.g(i10, c0203a.b())) {
            return 16;
        }
        Log.w("GlanceAppWidget", "Unknown vertical alignment: " + ((Object) h5.a.c.i(i10)));
        return 48;
    }

    public static final int i(int i10) {
        h5.a.b.C0202a c0202a = h5.a.b.f11562b;
        if (h5.a.b.g(i10, c0202a.c())) {
            return 8388611;
        }
        if (h5.a.b.g(i10, c0202a.b())) {
            return 8388613;
        }
        if (h5.a.b.g(i10, c0202a.a())) {
            return 1;
        }
        Log.w("GlanceAppWidget", "Unknown horizontal alignment: " + ((Object) h5.a.b.i(i10)));
        return 8388611;
    }

    public static final void j(RemoteViews remoteViews, c1 c1Var, y4.i iVar) {
        if (iVar instanceof h5.g) {
            m(remoteViews, c1Var, (h5.g) iVar);
            return;
        }
        if (iVar instanceof h5.i) {
            o(remoteViews, c1Var, (h5.i) iVar);
            return;
        }
        if (iVar instanceof h5.h) {
            n(remoteViews, c1Var, (h5.h) iVar);
            return;
        }
        if (iVar instanceof l5.a) {
            f5.c.c(remoteViews, c1Var, (l5.a) iVar);
            return;
        }
        if (iVar instanceof h5.j) {
            q(remoteViews, c1Var, (h5.j) iVar);
            return;
        }
        if (iVar instanceof y4.j) {
            f5.b.c(remoteViews, c1Var, (y4.j) iVar);
        } else {
            if (iVar instanceof t) {
                p(remoteViews, c1Var, (t) iVar);
                return;
            }
            throw new IllegalArgumentException("Unknown element type " + iVar.getClass().getCanonicalName());
        }
    }

    public static final RemoteViews k(c1 c1Var, List list, int i10) {
        if (!j0.a(list) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(((y4.i) it.next()) instanceof t)) {
                    y4.i iVar = (y4.i) z8.u.x0(list);
                    r0 r0VarA = h0.a(c1Var, iVar.a(), i10);
                    RemoteViews remoteViewsA = r0VarA.a();
                    j(remoteViewsA, c1Var.e(r0VarA), iVar);
                    return remoteViewsA;
                }
            }
        }
        Object objB0 = z8.u.b0(list);
        m9.t.c(objB0, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
        __NativeAlias_x0_0e8c43 x0VarJ = ((t) objB0).j();
        ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            y4.i iVar2 = (y4.i) it2.next();
            m9.t.c(iVar2, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
            long jI = ((t) iVar2).i();
            r0 r0VarA2 = h0.a(c1Var, iVar2.a(), i10);
            RemoteViews remoteViewsA2 = r0VarA2.a();
            j(remoteViewsA2, c1Var.f(r0VarA2, jI), iVar2);
            arrayList.add(y8.c0.a(g.n(jI), remoteViewsA2));
        }
        if (x0VarJ instanceof __NativeAlias_x0_0e8c43.b) {
            return (RemoteViews) ((y8.v) z8.u.x0(arrayList)).d();
        }
        if (!m9.t.a(x0VarJ, __NativeAlias_x0_0e8c43.a.f730a)) {
            throw new y8.t();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return b.f103a.a(z8.p0.r(arrayList));
        }
        if (arrayList.size() != 1 && arrayList.size() != 2) {
            throw new IllegalArgumentException("unsupported views size");
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add((RemoteViews) ((y8.v) it3.next()).d());
        }
        return c(arrayList2);
    }

    public static final RemoteViews l(Context context, int i10, s0 s0Var, e0 e0Var, int i11, long j10, ComponentName componentName) {
        return k(new c1(context, i10, d(context), e0Var, -1, false, null, null, null, j10, 0, 0, false, null, componentName, 15840, null), s0Var.e(), i11);
    }

    private static final void m(RemoteViews remoteViews, c1 c1Var, h5.g gVar) {
        d0 d0VarC = h0.c(remoteViews, c1Var, k0.Box, gVar.e().size(), gVar.a(), h5.a.b.d(gVar.i().g()), h5.a.c.d(gVar.i().h()));
        i.d(c1Var, remoteViews, gVar.a(), d0VarC);
        for (y4.i iVar : (java.lang.Iterable<y4.i>) gVar.e()) {
            iVar.c(iVar.a().d(new a(gVar.i())));
        }
        f(remoteViews, c1Var, d0VarC, gVar.e());
    }

    private static final void n(RemoteViews remoteViews, c1 c1Var, h5.h hVar) {
        d0 d0VarC = h0.c(remoteViews, c1Var, (Build.VERSION.SDK_INT < 31 || !q0.a(hVar.a())) ? k0.Column : k0.RadioColumn, hVar.e().size(), hVar.a(), h5.a.b.d(hVar.i()), null);
        androidx.core.widget.h.f(remoteViews, d0VarC.e(), g(new h5.a(hVar.i(), hVar.j(), null)));
        i.d(c1Var.a(), remoteViews, hVar.a(), d0VarC);
        f(remoteViews, c1Var, d0VarC, hVar.e());
        if (q0.a(hVar.a())) {
            b(hVar.e());
        }
    }

    private static final void o(RemoteViews remoteViews, c1 c1Var, h5.i iVar) {
        d0 d0VarC = h0.c(remoteViews, c1Var, (Build.VERSION.SDK_INT < 31 || !q0.a(iVar.a())) ? k0.Row : k0.RadioRow, iVar.e().size(), iVar.a(), null, h5.a.c.d(iVar.j()));
        androidx.core.widget.h.f(remoteViews, d0VarC.e(), g(new h5.a(iVar.i(), iVar.j(), null)));
        i.d(c1Var.a(), remoteViews, iVar.a(), d0VarC);
        f(remoteViews, c1Var, d0VarC, iVar.e());
        if (q0.a(iVar.a())) {
            b(iVar.e());
        }
    }

    public static final void p(RemoteViews remoteViews, c1 c1Var, t tVar) {
        if (tVar.e().size() <= 1) {
            y4.i iVar = (y4.i) z8.u.d0(tVar.e());
            if (iVar != null) {
                j(remoteViews, c1Var, iVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Size boxes can only have at most one child " + tVar.e().size() + ". The normalization of the composition tree failed.").toString());
    }

    private static final void q(RemoteViews remoteViews, c1 c1Var, h5.j jVar) {
        i.d(c1Var, remoteViews, jVar.a(), h0.d(remoteViews, c1Var, k0.Frame, jVar.a()));
    }
}
