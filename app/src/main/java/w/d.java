package w;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f20976b = z0.c.f24248s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.c f20977a = new z0.c(new i.a[16], 0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(d dVar, i.a aVar, Throwable th) {
        dVar.f20977a.r(aVar);
        return y8.n0.f23721a;
    }

    public final void c(Throwable th) {
        z0.c cVar = this.f20977a;
        int iN = cVar.n();
        oc.m[] mVarArr = new oc.m[iN];
        for (int i10 = 0; i10 < iN; i10++) {
            mVarArr[i10] = ((i.a) cVar.f24249p[i10]).a();
        }
        for (int i11 = 0; i11 < iN; i11++) {
            mVarArr[i11].Q(th);
        }
        if (this.f20977a.n() == 0) {
            return;
        }
        y.e.c("uncancelled requests present");
    }

    public final boolean d(final i.a aVar) {
        q1.g gVar = (q1.g) aVar.b().b();
        if (gVar == null) {
            oc.m mVarA = aVar.a();
            y8.x.a aVar2 = y8.x.f23732q;
            mVarA.o(y8.x.b(y8.n0.f23721a));
            return false;
        }
        aVar.a().h(new l9.l() { // from class: w.c
            @Override // l9.l
            public final Object m(Object obj) {
                return d.e(d.this, aVar, (Throwable) obj);
            }
        });
        s9.f fVarP = s9.g.p(0, this.f20977a.n());
        int iH = fVarP.h();
        int iJ = fVarP.j();
        if (iH <= iJ) {
            while (true) {
                q1.g gVar2 = (q1.g) ((i.a) this.f20977a.f24249p[iJ]).b().b();
                if (gVar2 != null) {
                    q1.g gVarN = gVar.n(gVar2);
                    if (!m9.t.a(gVarN, gVar)) {
                        if (!m9.t.a(gVarN, gVar2)) {
                            CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                            int iN = this.f20977a.n() - 1;
                            if (iN <= iJ) {
                                while (true) {
                                    ((i.a) this.f20977a.f24249p[iJ]).a().Q(cancellationException);
                                    if (iN == iJ) {
                                        break;
                                    }
                                    iN++;
                                }
                            }
                        }
                    } else {
                        this.f20977a.a(iJ + 1, aVar);
                        return true;
                    }
                }
                if (iJ != iH) {
                    iJ--;
                }
            }
        }
        this.f20977a.a(0, aVar);
        return true;
    }

    public final void f() {
        s9.f fVarP = s9.g.p(0, this.f20977a.n());
        int iH = fVarP.h();
        int iJ = fVarP.j();
        if (iH <= iJ) {
            while (true) {
                ((i.a) this.f20977a.f24249p[iH]).a().o(y8.x.b(y8.n0.f23721a));
                if (iH == iJ) {
                    break;
                } else {
                    iH++;
                }
            }
        }
        this.f20977a.k();
    }


    public static final z0.c b(d dVar) {
        return dVar.f20977a;
    }
}
