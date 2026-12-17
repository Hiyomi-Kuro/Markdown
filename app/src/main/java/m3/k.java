package m3;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class k extends p {
    public k(l3.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f14355h.f14305k.add(fVar);
        fVar.f14306l.add(this.f14355h);
    }

    @Override // m3.p, m3.d
    public void a(d dVar) {
        l3.a aVar = (l3.a) this.f14349b;
        int iV1 = aVar.v1();
        Iterator it = this.f14355h.f14306l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f14301g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iV1 == 0 || iV1 == 2) {
            this.f14355h.d(i11 + aVar.w1());
        } else {
            this.f14355h.d(i10 + aVar.w1());
        }
    }

    @Override // m3.p
    void d() {
        l3.e eVar = this.f14349b;
        if (eVar instanceof l3.a) {
            this.f14355h.f14296b = true;
            l3.a aVar = (l3.a) eVar;
            int iV1 = aVar.v1();
            boolean zU1 = aVar.u1();
            int i10 = 0;
            if (iV1 == 0) {
                this.f14355h.f14299e = f.a.LEFT;
                while (i10 < aVar.M0) {
                    l3.e eVar2 = aVar.L0[i10];
                    if (zU1 || eVar2.V() != 8) {
                        f fVar = eVar2.f13682e.f14355h;
                        fVar.f14305k.add(this.f14355h);
                        this.f14355h.f14306l.add(fVar);
                    }
                    i10++;
                }
                q(this.f14349b.f13682e.f14355h);
                q(this.f14349b.f13682e.f14356i);
                return;
            }
            if (iV1 == 1) {
                this.f14355h.f14299e = f.a.RIGHT;
                while (i10 < aVar.M0) {
                    l3.e eVar3 = aVar.L0[i10];
                    if (zU1 || eVar3.V() != 8) {
                        f fVar2 = eVar3.f13682e.f14356i;
                        fVar2.f14305k.add(this.f14355h);
                        this.f14355h.f14306l.add(fVar2);
                    }
                    i10++;
                }
                q(this.f14349b.f13682e.f14355h);
                q(this.f14349b.f13682e.f14356i);
                return;
            }
            if (iV1 == 2) {
                this.f14355h.f14299e = f.a.TOP;
                while (i10 < aVar.M0) {
                    l3.e eVar4 = aVar.L0[i10];
                    if (zU1 || eVar4.V() != 8) {
                        f fVar3 = eVar4.f13684f.f14355h;
                        fVar3.f14305k.add(this.f14355h);
                        this.f14355h.f14306l.add(fVar3);
                    }
                    i10++;
                }
                q(this.f14349b.f13684f.f14355h);
                q(this.f14349b.f13684f.f14356i);
                return;
            }
            if (iV1 != 3) {
                return;
            }
            this.f14355h.f14299e = f.a.BOTTOM;
            while (i10 < aVar.M0) {
                l3.e eVar5 = aVar.L0[i10];
                if (zU1 || eVar5.V() != 8) {
                    f fVar4 = eVar5.f13684f.f14356i;
                    fVar4.f14305k.add(this.f14355h);
                    this.f14355h.f14306l.add(fVar4);
                }
                i10++;
            }
            q(this.f14349b.f13684f.f14355h);
            q(this.f14349b.f13684f.f14356i);
        }
    }

    @Override // m3.p
    public void e() {
        l3.e eVar = this.f14349b;
        if (eVar instanceof l3.a) {
            int iV1 = ((l3.a) eVar).v1();
            if (iV1 == 0 || iV1 == 1) {
                this.f14349b.m1(this.f14355h.f14301g);
            } else {
                this.f14349b.n1(this.f14355h.f14301g);
            }
        }
    }

    @Override // m3.p
    void f() {
        this.f14350c = null;
        this.f14355h.c();
    }

    @Override // m3.p
    boolean m() {
        return false;
    }
}
