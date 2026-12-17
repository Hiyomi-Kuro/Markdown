package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dd.b f9878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, dd.b bVar) {
        super(tVar);
        m9.t.e(tVar, "writer");
        m9.t.e(bVar, "json");
        this.f9878c = bVar;
    }

    @Override // ed.h
    public void b() {
        o(true);
        this.f9879d++;
    }

    @Override // ed.h
    public void c() {
        o(false);
        k("\n");
        int i10 = this.f9879d;
        for (int i11 = 0; i11 < i10; i11++) {
            k(this.f9878c.c().n());
        }
    }

    @Override // ed.h
    public void d() {
        if (a()) {
            o(false);
        } else {
            c();
        }
    }

    @Override // ed.h
    public void p() {
        f(' ');
    }

    @Override // ed.h
    public void q() {
        this.f9879d--;
    }
}
