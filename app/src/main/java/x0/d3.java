package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d3 {
    public static final void a(p.e0 e0Var, int i10) {
        if (e0Var.f15315b == 0 || !(e0Var.d(0) == i10 || e0Var.d(e0Var.f15315b - 1) == i10)) {
            int i11 = e0Var.f15315b;
            e0Var.i(i10);
            while (i11 > 0) {
                int i12 = ((i11 + 1) >>> 1) - 1;
                int iD = e0Var.d(i12);
                if (i10 <= iD) {
                    break;
                }
                e0Var.o(i11, iD);
                i11 = i12;
            }
            e0Var.o(i11, i10);
        }
    }

    public static p.e0 b(p.e0 e0Var) {
        return e0Var;
    }

    public static /* synthetic */ p.e0 c(p.e0 e0Var, int i10, m9.k kVar) {
        int i11 = 1;
        if ((i10 & 1) != 0) {
            e0Var = new p.e0(0, i11, null);
        }
        return b(e0Var);
    }

    public static final boolean d(p.e0 e0Var) {
        return e0Var.f15315b != 0;
    }

    public static final int e(p.e0 e0Var) {
        return e0Var.c();
    }

    public static final int f(p.e0 e0Var) {
        int iD;
        int i10 = e0Var.f15315b;
        int iD2 = e0Var.d(0);
        while (e0Var.f15315b != 0 && e0Var.d(0) == iD2) {
            e0Var.o(0, e0Var.g());
            e0Var.m(e0Var.f15315b - 1);
            int i11 = e0Var.f15315b;
            int i12 = i11 >>> 1;
            int i13 = 0;
            while (i13 < i12) {
                int iD3 = e0Var.d(i13);
                int i14 = (i13 + 1) * 2;
                int i15 = i14 - 1;
                int iD4 = e0Var.d(i15);
                if (i14 < i11 && (iD = e0Var.d(i14)) > iD4) {
                    if (iD <= iD3) {
                        break;
                    }
                    e0Var.o(i13, iD);
                    e0Var.o(i14, iD3);
                    i13 = i14;
                } else {
                    if (iD4 <= iD3) {
                        break;
                    }
                    e0Var.o(i13, iD4);
                    e0Var.o(i15, iD3);
                    i13 = i15;
                }
            }
        }
        return iD2;
    }
}
