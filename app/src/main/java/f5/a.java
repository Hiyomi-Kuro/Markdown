package f5;

import a5.c1;
import android.widget.RemoteViews;
import androidx.core.widget.h;
import m5.f;
import r1.p1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10197a = new a();

    private a() {
    }

    public final void a(c1 c1Var, RemoteViews remoteViews, m5.a aVar, int i10) {
        if (aVar instanceof f) {
            h.d(remoteViews, i10, ((f) aVar).b());
        } else {
            h.c(remoteViews, i10, p1.i(aVar.a(c1Var.j())));
        }
    }
}
