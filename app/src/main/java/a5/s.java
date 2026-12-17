package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements y4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y4.p f693a = y4.p.f23596a;

    @Override // y4.i
    public y4.p a() {
        return this.f693a;
    }

    @Override // y4.i
    public void c(y4.p pVar) {
        this.f693a = pVar;
    }

    @Override // y4.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public s b() {
        s sVar = new s();
        sVar.c(a());
        return sVar;
    }
}
