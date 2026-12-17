package md;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import gd.j;
import gd.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final int a(kd.b bVar) {
        t.e(bVar, "<this>");
        if (bVar instanceof kd.b.Daily) {
            return j.f11052a;
        }
        if (bVar instanceof kd.b.New) {
            return j.f11054c;
        }
        if (t.a(bVar, kd.b.d.INSTANCE)) {
            return j.f11055d;
        }
        if (bVar instanceof kd.b.OpenNote) {
            return j.f11053b;
        }
        if (bVar instanceof kd.b.Search) {
            return j.f11056e;
        }
        throw new y8.t();
    }

    public static final int b(kd.b bVar) {
        t.e(bVar, "<this>");
        if (bVar instanceof kd.b.Daily) {
            return k.f11059c;
        }
        if (bVar instanceof kd.b.New) {
            return k.f11066j;
        }
        if (t.a(bVar, kd.b.d.INSTANCE)) {
            return k.f11067k;
        }
        if (bVar instanceof kd.b.OpenNote) {
            return k.f11068l;
        }
        if (bVar instanceof kd.b.Search) {
            return k.f11069m;
        }
        throw new y8.t();
    }

    public static final Intent c(kd.b bVar, Context context) {
        t.e(bVar, "<this>");
        t.e(context, "context");
        if (bVar instanceof kd.b.Daily) {
            return new Intent("android.intent.action.VIEW", new Uri.Builder().scheme(context.getResources().getString(k.f11058b)).authority("daily").appendQueryParameter("vault", ((kd.b.Daily) bVar).getVaultName()).build());
        }
        if (bVar instanceof kd.b.New) {
            return new Intent("android.intent.action.VIEW", new Uri.Builder().scheme(context.getResources().getString(k.f11058b)).authority("new").appendQueryParameter("vault", ((kd.b.New) bVar).getVaultName()).build());
        }
        if (t.a(bVar, kd.b.d.INSTANCE)) {
            return new Intent("android.intent.action.VIEW", new Uri.Builder().scheme(context.getResources().getString(k.f11058b)).build());
        }
        if (bVar instanceof kd.b.OpenNote) {
            kd.b.OpenNote openNote = (kd.b.OpenNote) bVar;
            return new Intent("android.intent.action.VIEW", new Uri.Builder().scheme(context.getResources().getString(k.f11058b)).authority("open").appendQueryParameter("vault", openNote.getVaultName()).appendQueryParameter("file", openNote.getFileOrPath()).build());
        }
        if (!(bVar instanceof kd.b.Search)) {
            throw new y8.t();
        }
        kd.b.Search search = (kd.b.Search) bVar;
        return new Intent("android.intent.action.VIEW", new Uri.Builder().scheme(context.getResources().getString(k.f11058b)).authority("search").appendQueryParameter("vault", search.getVaultName()).appendQueryParameter("query", search.getQuery()).build());
    }
}
