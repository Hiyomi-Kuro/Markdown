package m3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class j extends p {
    public j(l3.e eVar) {
        super(eVar);
        eVar.f13682e.f();
        eVar.f13684f.f();
        this.f14353f = ((l3.h) eVar).s1();
    }

    private void q(f fVar) {
        this.f14355h.f14305k.add(fVar);
        fVar.f14306l.add(this.f14355h);
    }

    @Override // m3.p, m3.d
    public void a(d dVar) {
        f fVar = this.f14355h;
        if (fVar.f14297c && !fVar.f14304j) {
            this.f14355h.d((int) ((((f) fVar.f14306l.get(0)).f14301g * ((l3.h) this.f14349b).v1()) + 0.5f));
        }
    }

    @Override // m3.p
    void d() {
        l3.h hVar = (l3.h) this.f14349b;
        int iT1 = hVar.t1();
        int iU1 = hVar.u1();
        hVar.v1();
        if (hVar.s1() == 1) {
            if (iT1 != -1) {
                this.f14355h.f14306l.add(this.f14349b.f13675a0.f13682e.f14355h);
                this.f14349b.f13675a0.f13682e.f14355h.f14305k.add(this.f14355h);
                this.f14355h.f14300f = iT1;
            } else if (iU1 != -1) {
                this.f14355h.f14306l.add(this.f14349b.f13675a0.f13682e.f14356i);
                this.f14349b.f13675a0.f13682e.f14356i.f14305k.add(this.f14355h);
                this.f14355h.f14300f = -iU1;
            } else {
                f fVar = this.f14355h;
                fVar.f14296b = true;
                fVar.f14306l.add(this.f14349b.f13675a0.f13682e.f14356i);
                this.f14349b.f13675a0.f13682e.f14356i.f14305k.add(this.f14355h);
            }
            q(this.f14349b.f13682e.f14355h);
            q(this.f14349b.f13682e.f14356i);
            return;
        }
        if (iT1 != -1) {
            this.f14355h.f14306l.add(this.f14349b.f13675a0.f13684f.f14355h);
            this.f14349b.f13675a0.f13684f.f14355h.f14305k.add(this.f14355h);
            this.f14355h.f14300f = iT1;
        } else if (iU1 != -1) {
            this.f14355h.f14306l.add(this.f14349b.f13675a0.f13684f.f14356i);
            this.f14349b.f13675a0.f13684f.f14356i.f14305k.add(this.f14355h);
            this.f14355h.f14300f = -iU1;
        } else {
            f fVar2 = this.f14355h;
            fVar2.f14296b = true;
            fVar2.f14306l.add(this.f14349b.f13675a0.f13684f.f14356i);
            this.f14349b.f13675a0.f13684f.f14356i.f14305k.add(this.f14355h);
        }
        q(this.f14349b.f13684f.f14355h);
        q(this.f14349b.f13684f.f14356i);
    }

    @Override // m3.p
    public void e() {
        if (((l3.h) this.f14349b).s1() == 1) {
            this.f14349b.m1(this.f14355h.f14301g);
        } else {
            this.f14349b.n1(this.f14355h.f14301g);
        }
    }

    @Override // m3.p
    void f() {
        this.f14355h.c();
    }

    @Override // m3.p
    boolean m() {
        return false;
    }
}
