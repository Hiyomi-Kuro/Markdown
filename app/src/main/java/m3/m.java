package m3;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f14322h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f14325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f14326d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f14328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f14329g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14323a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14324b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f14327e = new ArrayList();

    public m(p pVar, int i10) {
        this.f14325c = null;
        this.f14326d = null;
        int i11 = f14322h;
        this.f14328f = i11;
        f14322h = i11 + 1;
        this.f14325c = pVar;
        this.f14326d = pVar;
        this.f14329g = i10;
    }

    private long c(f fVar, long j10) {
        p pVar = fVar.f14298d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f14305k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f14305k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f14298d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f14300f) + j10));
                }
            }
        }
        if (fVar != pVar.f14356i) {
            return jMin;
        }
        long j11 = j10 - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.f14355h, j11)), j11 - ((long) pVar.f14355h.f14300f));
    }

    private long d(f fVar, long j10) {
        p pVar = fVar.f14298d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f14305k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.f14305k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f14298d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f14300f) + j10));
                }
            }
        }
        if (fVar != pVar.f14355h) {
            return jMax;
        }
        long j11 = j10 + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.f14356i, j11)), j11 - ((long) pVar.f14356i.f14300f));
    }

    public void a(p pVar) {
        this.f14327e.add(pVar);
        this.f14326d = pVar;
    }

    public long b(l3.f fVar, int i10) {
        long j10;
        int i11;
        p pVar = this.f14325c;
        if (pVar instanceof c) {
            if (((c) pVar).f14353f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f13682e : fVar.f13684f).f14355h;
        f fVar3 = (i10 == 0 ? fVar.f13682e : fVar.f13684f).f14356i;
        boolean zContains = pVar.f14355h.f14306l.contains(fVar2);
        boolean zContains2 = this.f14325c.f14356i.f14306l.contains(fVar3);
        long j11 = this.f14325c.j();
        if (zContains && zContains2) {
            long jD = d(this.f14325c.f14355h, 0L);
            long jC = c(this.f14325c.f14356i, 0L);
            long j12 = jD - j11;
            p pVar2 = this.f14325c;
            int i12 = pVar2.f14356i.f14300f;
            if (j12 >= (-i12)) {
                j12 += (long) i12;
            }
            int i13 = pVar2.f14355h.f14300f;
            long j13 = ((-jC) - j11) - ((long) i13);
            if (j13 >= i13) {
                j13 -= (long) i13;
            }
            float fQ = pVar2.f14349b.q(i10);
            float f10 = fQ > 0.0f ? (long) ((j13 / fQ) + (j12 / (1.0f - fQ))) : 0L;
            long j14 = ((long) ((f10 * fQ) + 0.5f)) + j11 + ((long) ((f10 * (1.0f - fQ)) + 0.5f));
            p pVar3 = this.f14325c;
            j10 = ((long) pVar3.f14355h.f14300f) + j14;
            i11 = pVar3.f14356i.f14300f;
        } else {
            if (zContains) {
                f fVar4 = this.f14325c.f14355h;
                return Math.max(d(fVar4, fVar4.f14300f), ((long) this.f14325c.f14355h.f14300f) + j11);
            }
            if (zContains2) {
                f fVar5 = this.f14325c.f14356i;
                return Math.max(-c(fVar5, fVar5.f14300f), ((long) (-this.f14325c.f14356i.f14300f)) + j11);
            }
            p pVar4 = this.f14325c;
            j10 = ((long) pVar4.f14355h.f14300f) + pVar4.j();
            i11 = this.f14325c.f14356i.f14300f;
        }
        return j10 - ((long) i11);
    }
}
