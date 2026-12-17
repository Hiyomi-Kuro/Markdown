package a5;

import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RemoteViews f691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f692b;

    public r0(RemoteViews remoteViews, d0 d0Var) {
        this.f691a = remoteViews;
        this.f692b = d0Var;
    }

    public final RemoteViews a() {
        return this.f691a;
    }

    public final d0 b() {
        return this.f692b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return m9.t.a(this.f691a, r0Var.f691a) && m9.t.a(this.f692b, r0Var.f692b);
    }

    public int hashCode() {
        return (this.f691a.hashCode() * 31) + this.f692b.hashCode();
    }

    public String toString() {
        return "RemoteViewsInfo(remoteViews=" + this.f691a + ", view=" + this.f692b + ')';
    }
}
