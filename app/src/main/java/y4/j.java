package y4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f23587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f23588c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p f23586a = p.f23596a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23589d = h5.f.f11591b.c();

    @Override // y4.i
    public p a() {
        return this.f23586a;
    }

    @Override // y4.i
    public i b() {
        j jVar = new j();
        jVar.c(a());
        jVar.f23587b = this.f23587b;
        jVar.f23588c = this.f23588c;
        jVar.f23589d = this.f23589d;
        return jVar;
    }

    @Override // y4.i
    public void c(p pVar) {
        this.f23586a = pVar;
    }

    public final f d() {
        return this.f23588c;
    }

    public final int e() {
        return this.f23589d;
    }

    public final u f() {
        return this.f23587b;
    }

    public final void g(f fVar) {
        this.f23588c = fVar;
    }

    public final void h(int i10) {
        this.f23589d = i10;
    }

    public final void i(u uVar) {
        this.f23587b = uVar;
    }

    public String toString() {
        return "EmittableImage(modifier=" + a() + ", provider=" + this.f23587b + ", colorFilterParams=" + this.f23588c + ", contentScale=" + ((Object) h5.f.i(this.f23589d)) + ')';
    }
}
