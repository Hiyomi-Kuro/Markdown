package androidx.recyclerview.widget;

import p.e1;
import p.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e1 f5522a = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final x f5523b = new x();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static e4.e f5524d = new e4.f(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.l.b f5526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.l.b f5527c;

        private a() {
        }

        static void a() {
            while (f5524d.b() != null) {
            }
        }

        static a b() {
            a aVar = (a) f5524d.b();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f5525a = 0;
            aVar.f5526b = null;
            aVar.f5527c = null;
            f5524d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface b {
        void a(RecyclerView.c0 c0Var);

        void b(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void c(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void d(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);
    }

    q() {
    }

    private RecyclerView.l.b l(RecyclerView.c0 c0Var, int i10) {
        a aVar;
        RecyclerView.l.b bVar;
        int iD = this.f5522a.d(c0Var);
        if (iD >= 0 && (aVar = (a) this.f5522a.j(iD)) != null) {
            int i11 = aVar.f5525a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f5525a = i12;
                if (i10 == 4) {
                    bVar = aVar.f5526b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f5527c;
                }
                if ((i12 & 12) == 0) {
                    this.f5522a.h(iD);
                    a.c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    void a(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f5522a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f5522a.put(c0Var, aVarB);
        }
        aVarB.f5525a |= 2;
        aVarB.f5526b = bVar;
    }

    void b(RecyclerView.c0 c0Var) {
        a aVarB = (a) this.f5522a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f5522a.put(c0Var, aVarB);
        }
        aVarB.f5525a |= 1;
    }

    void c(long j10, RecyclerView.c0 c0Var) {
        this.f5523b.l(j10, c0Var);
    }

    void d(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f5522a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f5522a.put(c0Var, aVarB);
        }
        aVarB.f5527c = bVar;
        aVarB.f5525a |= 8;
    }

    void e(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f5522a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f5522a.put(c0Var, aVarB);
        }
        aVarB.f5526b = bVar;
        aVarB.f5525a |= 4;
    }

    void f() {
        this.f5522a.clear();
        this.f5523b.b();
    }

    RecyclerView.c0 g(long j10) {
        return (RecyclerView.c0) this.f5523b.f(j10);
    }

    boolean h(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f5522a.get(c0Var);
        return (aVar == null || (aVar.f5525a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f5522a.get(c0Var);
        return (aVar == null || (aVar.f5525a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.c0 c0Var) {
        p(c0Var);
    }

    RecyclerView.l.b m(RecyclerView.c0 c0Var) {
        return l(c0Var, 8);
    }

    RecyclerView.l.b n(RecyclerView.c0 c0Var) {
        return l(c0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.f5522a.size() - 1; size >= 0; size--) {
            RecyclerView.c0 c0Var = (RecyclerView.c0) this.f5522a.f(size);
            a aVar = (a) this.f5522a.h(size);
            int i10 = aVar.f5525a;
            if ((i10 & 3) == 3) {
                bVar.a(c0Var);
            } else if ((i10 & 1) != 0) {
                RecyclerView.l.b bVar2 = aVar.f5526b;
                if (bVar2 == null) {
                    bVar.a(c0Var);
                } else {
                    bVar.c(c0Var, bVar2, aVar.f5527c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.b(c0Var, aVar.f5526b, aVar.f5527c);
            } else if ((i10 & 12) == 12) {
                bVar.d(c0Var, aVar.f5526b, aVar.f5527c);
            } else if ((i10 & 4) != 0) {
                bVar.c(c0Var, aVar.f5526b, null);
            } else if ((i10 & 8) != 0) {
                bVar.b(c0Var, aVar.f5526b, aVar.f5527c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f5522a.get(c0Var);
        if (aVar == null) {
            return;
        }
        aVar.f5525a &= -2;
    }

    void q(RecyclerView.c0 c0Var) {
        for (int iO = this.f5523b.o() - 1; iO >= 0; iO--) {
            if (c0Var == this.f5523b.p(iO)) {
                this.f5523b.n(iO);
                break;
            }
        }
        a aVar = (a) this.f5522a.remove(c0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
