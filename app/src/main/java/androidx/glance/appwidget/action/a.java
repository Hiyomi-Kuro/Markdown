package androidx.glance.appwidget.action;

import a5.c1;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.RemoteViews;
import b5.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import l9.l;
import m9.v;
import y8.c0;
import y8.n0;
import z4.d;
import z4.f;
import z4.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.glance.appwidget.action.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0070a extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0070a f4665q = new C0070a();

        C0070a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d m(d dVar) {
            return dVar;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((d) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f4666q = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d m(d dVar) {
            return dVar;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((d) codexArg1);
        }
    }

    public static final void a(c1 c1Var, RemoteViews remoteViews, z4.a aVar, int i10) {
        Integer numH = c1Var.h();
        if (numH != null) {
            i10 = numH.intValue();
        }
        int i11 = i10;
        try {
            try {
                if (c1Var.q()) {
                    remoteViews.setOnClickFillInIntent(i11, c(aVar, c1Var, i11, null, 8, null));
                } else {
                    remoteViews.setOnClickPendingIntent(i11, e(aVar, c1Var, i11, null, 0, 24, null));
                }
            } catch (Throwable th) {
                th = th;
                Log.e("GlanceAppWidget", "Unrecognized Action: " + aVar, th);
            }
        } catch (Throwable th2) {
            Log.e("GlanceAppWidget", "Unrecognized Action: " + aVar, th2);
        }
    }

    private static final Intent b(z4.a aVar, c1 c1Var, int i10, l lVar) {
        if (aVar instanceof h) {
            h hVar = (h) aVar;
            Intent intentF = f(hVar, c1Var, (d) lVar.m(hVar.a()));
            if (intentF.getData() == null) {
                intentF.setData(b5.b.e(c1Var, i10, c.CALLBACK, null, 8, null));
            }
            return intentF;
        }
        if (aVar instanceof f) {
            if (c1Var.g() != null) {
                return b5.b.c(b5.d.f6243a.a(c1Var.g(), ((f) aVar).d(), c1Var.i()), c1Var, i10, c.BROADCAST, null, 8, null);
            }
            throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        }
        throw new IllegalStateException(("Cannot create fill-in Intent for action type: " + aVar).toString());
    }

    static /* synthetic */ Intent c(z4.a aVar, c1 c1Var, int i10, l lVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            lVar = C0070a.f4665q;
        }
        return b(aVar, c1Var, i10, lVar);
    }

    private static final PendingIntent d(z4.a aVar, c1 c1Var, int i10, l lVar, int i11) {
        if (aVar instanceof h) {
            h hVar = (h) aVar;
            d dVar = (d) lVar.m(hVar.a());
            Context contextJ = c1Var.j();
            Intent intentF = f(hVar, c1Var, dVar);
            if (intentF.getData() == null) {
                intentF.setData(b5.b.e(c1Var, i10, c.CALLBACK, null, 8, null));
            }
            n0 n0Var = n0.f23721a;
            return PendingIntent.getActivity(contextJ, 0, intentF, i11 | 134217728, hVar.b());
        }
        if (!(aVar instanceof f)) {
            throw new IllegalStateException(("Cannot create PendingIntent for action type: " + aVar).toString());
        }
        if (c1Var.g() == null) {
            throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        }
        Context contextJ2 = c1Var.j();
        f fVar = (f) aVar;
        Intent intentA = b5.d.f6243a.a(c1Var.g(), fVar.d(), c1Var.i());
        intentA.setData(b5.b.d(c1Var, i10, c.CALLBACK, fVar.d()));
        n0 n0Var2 = n0.f23721a;
        return PendingIntent.getBroadcast(contextJ2, 0, intentA, i11 | 134217728);
    }

    static /* synthetic */ PendingIntent e(z4.a aVar, c1 c1Var, int i10, l lVar, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            lVar = b.f4666q;
        }
        if ((i12 & 16) != 0) {
            i11 = 67108864;
        }
        return d(aVar, c1Var, i10, lVar, i11);
    }

    private static final Intent f(h hVar, c1 c1Var, d dVar) {
        if (!(hVar instanceof b5.f)) {
            throw new IllegalStateException(("Action type not defined in app widget package: " + hVar).toString());
        }
        Intent intentC = ((b5.f) hVar).c();
        Map mapA = dVar.a();
        ArrayList arrayList = new ArrayList(mapA.size());
        for (Object entryObject : mapA.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            arrayList.add(c0.a(((d.a) entry.getKey()).a(), entry.getValue()));
        }
        y8.v[] vVarArr = (y8.v[]) arrayList.toArray(new y8.v[0]);
        intentC.putExtras(z3.d.a((y8.v[]) Arrays.copyOf(vVarArr, vVarArr.length)));
        return intentC;
    }
}
