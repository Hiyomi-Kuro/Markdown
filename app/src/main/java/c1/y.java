package c1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f6982s;

    public y(i iVar) {
        this.f6982s = iVar;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        e1.a.a(h());
        p(f() + 2);
        return new c(this.f6982s, e()[f() - 2], e()[f() - 1]);
    }
}
