package androidx.glance.appwidget;

import android.widget.RemoteViews;
import java.util.ArrayList;
import m9.k;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0069a f4654e = new C0069a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4655f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f4656g = new a(new long[0], new RemoteViews[0], false, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f4657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RemoteViews[] f4658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4660d;

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0069a {
        public /* synthetic */ C0069a(k kVar) {
            this();
        }

        public final a a() {
            return a.f4656g;
        }

        private C0069a() {
        }
    }

    private a(long[] jArr, RemoteViews[] remoteViewsArr, boolean z10, int i10) {
        this.f4657a = jArr;
        this.f4658b = remoteViewsArr;
        this.f4659c = z10;
        this.f4660d = i10;
        if (jArr.length != remoteViewsArr.length) {
            throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("View type count must be >= 1");
        }
        ArrayList arrayList = new ArrayList(remoteViewsArr.length);
        for (RemoteViews remoteViews : remoteViewsArr) {
            arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
        }
        int size = u.W(arrayList).size();
        if (size <= this.f4660d) {
            return;
        }
        throw new IllegalArgumentException(("View type count is set to " + this.f4660d + ", but the collection contains " + size + " different layout ids").toString());
    }

    public final int b() {
        return this.f4657a.length;
    }

    public final long c(int i10) {
        return this.f4657a[i10];
    }

    public final RemoteViews d(int i10) {
        return this.f4658b[i10];
    }

    public final int e() {
        return this.f4660d;
    }

    public final boolean f() {
        return this.f4659c;
    }
}
