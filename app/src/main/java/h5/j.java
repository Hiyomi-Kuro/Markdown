package h5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements y4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y4.p f11604a = y4.p.f23596a;

    @Override // y4.i
    public y4.p a() {
        return this.f11604a;
    }

    @Override // y4.i
    public y4.i b() {
        j jVar = new j();
        jVar.c(a());
        return jVar;
    }

    @Override // y4.i
    public void c(y4.p pVar) {
        this.f11604a = pVar;
    }

    public String toString() {
        return "EmittableSpacer(modifier=" + a() + ')';
    }
}
