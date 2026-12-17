package a5;

import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f244a = new h();

    private h() {
    }

    public final void a(RemoteViews remoteViews, int i10, m5.d dVar) {
        androidx.core.widget.h.m(remoteViews, i10, true);
        if (dVar instanceof m5.d.a) {
            remoteViews.setViewOutlinePreferredRadius(i10, ((m5.d.a) dVar).a(), 1);
        } else {
            if (dVar instanceof m5.d.C0267d) {
                remoteViews.setViewOutlinePreferredRadiusDimen(i10, ((m5.d.C0267d) dVar).a());
                return;
            }
            throw new IllegalStateException(("Rounded corners should not be " + dVar.getClass().getCanonicalName()).toString());
        }
    }

    public final void b(RemoteViews remoteViews, int i10, m5.d dVar) {
        if (dVar instanceof m5.d.e) {
            remoteViews.setViewLayoutHeight(i10, -2.0f, 0);
        } else if (dVar instanceof m5.d.b) {
            remoteViews.setViewLayoutHeight(i10, 0.0f, 0);
        } else if (dVar instanceof m5.d.a) {
            remoteViews.setViewLayoutHeight(i10, ((m5.d.a) dVar).a(), 1);
        } else if (dVar instanceof m5.d.C0267d) {
            remoteViews.setViewLayoutHeightDimen(i10, ((m5.d.C0267d) dVar).a());
        } else {
            if (!m9.t.a(dVar, m5.d.c.f14369a)) {
                throw new y8.t();
            }
            remoteViews.setViewLayoutHeight(i10, -1.0f, 0);
        }
        y8.n0 n0Var = y8.n0.f23721a;
    }

    public final void c(RemoteViews remoteViews, int i10, m5.d dVar) {
        if (dVar instanceof m5.d.e) {
            remoteViews.setViewLayoutWidth(i10, -2.0f, 0);
        } else if (dVar instanceof m5.d.b) {
            remoteViews.setViewLayoutWidth(i10, 0.0f, 0);
        } else if (dVar instanceof m5.d.a) {
            remoteViews.setViewLayoutWidth(i10, ((m5.d.a) dVar).a(), 1);
        } else if (dVar instanceof m5.d.C0267d) {
            remoteViews.setViewLayoutWidthDimen(i10, ((m5.d.C0267d) dVar).a());
        } else {
            if (!m9.t.a(dVar, m5.d.c.f14369a)) {
                throw new y8.t();
            }
            remoteViews.setViewLayoutWidth(i10, -1.0f, 0);
        }
        y8.n0 n0Var = y8.n0.f23721a;
    }
}
