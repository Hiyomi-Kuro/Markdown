package x0;

import j1.e;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final z f22537p;

    public c0(z zVar) {
        this.f22537p = zVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c0) && m9.t.a(this.f22537p, ((c0) obj).f22537p);
    }

    public int hashCode() {
        return this.f22537p.hashCode() * 31;
    }
}
