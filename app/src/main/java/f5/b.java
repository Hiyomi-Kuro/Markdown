package f5;

import a5.c1;
import a5.d0;
import a5.h0;
import a5.i;
import a5.k0;
import a5.z0;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.widget.h;
import h5.k;
import h5.u;
import l9.p;
import m5.d;
import m9.v;
import r1.p1;
import y4.f;
import y4.j;
import y4.t;
import y4.w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f10198q = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, y4.p.b bVar) {
            return bVar instanceof u ? bVar : obj;
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u(codexArg1, (y4.p.b) codexArg2);
        }
    }

    /* JADX INFO: renamed from: f5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0176b extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0176b f10199q = new C0176b();

        public C0176b() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, y4.p.b bVar) {
            return bVar instanceof k ? bVar : obj;
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u(codexArg1, (y4.p.b) codexArg2);
        }
    }

    private static final void a(c1 c1Var, RemoteViews remoteViews, f fVar, d0 d0Var) {
        if (fVar instanceof w) {
            m5.a aVarA = ((w) fVar).a();
            if (Build.VERSION.SDK_INT >= 31) {
                f5.a.f10197a.a(c1Var, remoteViews, aVarA, d0Var.e());
                return;
            } else {
                h.c(remoteViews, d0Var.e(), p1.i(aVarA.a(c1Var.j())));
                return;
            }
        }
        if (!(fVar instanceof z0)) {
            throw new IllegalArgumentException("An unsupported ColorFilter was used.");
        }
        if (Build.VERSION.SDK_INT > 30) {
            Log.e("GlanceAppWidget", "There is no use case yet to support this colorFilter in S+ versions.", new Throwable());
            return;
        }
        int i10 = p1.i(((z0) fVar).a().a(c1Var.j()));
        h.c(remoteViews, d0Var.e(), i10);
        h.e(remoteViews, d0Var.e(), Color.alpha(i10));
    }

    private static final k0 b(j jVar) {
        boolean zC = t.c(jVar);
        int iE = jVar.e();
        h5.f.a aVar = h5.f.f11591b;
        if (h5.f.g(iE, aVar.a())) {
            return zC ? k0.ImageCropDecorative : k0.ImageCrop;
        }
        if (h5.f.g(iE, aVar.c())) {
            return zC ? k0.ImageFitDecorative : k0.ImageFit;
        }
        if (h5.f.g(iE, aVar.b())) {
            return zC ? k0.ImageFillBoundsDecorative : k0.ImageFillBounds;
        }
        Log.w("GlanceAppWidget", "Unsupported ContentScale user: " + ((Object) h5.f.i(jVar.e())));
        return k0.ImageFit;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    public static final void c(RemoteViews remoteViews, c1 c1Var, j jVar) {
        boolean z10;
        d0 d0VarD = h0.d(remoteViews, c1Var, b(jVar), jVar.a());
        y4.u uVarF = jVar.f();
        if (!(uVarF instanceof y4.a)) {
            throw new IllegalArgumentException("An unsupported ImageProvider type was used.");
        }
        remoteViews.setImageViewResource(d0VarD.e(), ((y4.a) uVarF).a());
        f fVarD = jVar.d();
        if (fVarD != null) {
            a(c1Var, remoteViews, fVarD, d0VarD);
        }
        i.d(c1Var, remoteViews, jVar.a(), d0VarD);
        if (h5.f.g(jVar.e(), h5.f.f11591b.c())) {
            u uVar = (u) jVar.a().b(null, a.f10198q);
            d dVarE = uVar != null ? uVar.e() : null;
            d.e eVar = d.e.f14371a;
            if (!m9.t.a(dVarE, eVar)) {
                k kVar = (k) jVar.a().b(null, C0176b.f10199q);
                if (!m9.t.a(kVar != null ? kVar.e() : null, eVar)) {
                    z10 = false;
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        h.b(remoteViews, d0VarD.e(), z10);
    }
}
