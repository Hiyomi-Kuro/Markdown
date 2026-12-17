package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ l9.l f22917p;

    public v1(l9.l lVar) {
        this.f22917p = lVar;
    }

    public final Object a(long j10) {
        return this.f22917p.m(Long.valueOf(j10 / 1000000));
    }

    @Override // l9.l
    public /* bridge */ /* synthetic */ Object m(Object obj) {
        return a(((Number) obj).longValue());
    }
}
