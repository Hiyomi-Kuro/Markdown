package z0;

import m9.k;
import m9.t;
import p.o0;
import p.p0;
import p.z0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final void a(o0 o0Var, Object obj, Object obj2) {
        int iN = o0Var.n(obj);
        boolean z10 = iN < 0;
        Object obj3 = z10 ? null : o0Var.f15417c[iN];
        if (obj3 != null) {
            if (obj3 instanceof p0) {
                t.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                ((p0) obj3).h(obj2);
            } else if (obj3 != obj2) {
                p0 p0Var = new p0(0, 1, null);
                t.c(obj3, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                p0Var.h(obj3);
                p0Var.h(obj2);
                obj2 = p0Var;
            }
            obj2 = obj3;
        }
        if (!z10) {
            o0Var.f15417c[iN] = obj2;
            return;
        }
        int i10 = ~iN;
        o0Var.f15416b[i10] = obj;
        o0Var.f15417c[i10] = obj2;
    }

    public static final void b(o0 o0Var) {
        o0Var.k();
    }

    public static o0 c(o0 o0Var) {
        return o0Var;
    }

    public static /* synthetic */ o0 d(o0 o0Var, int i10, k kVar) {
        if ((i10 & 1) != 0) {
            o0Var = z0.b();
        }
        return c(o0Var);
    }

    public static final boolean e(o0 o0Var, Object obj) {
        return o0Var.c(obj);
    }

    public static final int f(o0 o0Var) {
        return o0Var.g();
    }

    public static final boolean g(o0 o0Var, Object obj, Object obj2) {
        Object objE = o0Var.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof p0)) {
            if (!t.a(objE, obj2)) {
                return false;
            }
            o0Var.u(obj);
            return true;
        }
        p0 p0Var = (p0) objE;
        boolean zY = p0Var.y(obj2);
        if (zY && p0Var.d()) {
            o0Var.u(obj);
        }
        return zY;
    }

    public static final void h(o0 o0Var, Object obj) {
        boolean zD;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj2 = o0Var.f15416b[i13];
                        Object obj3 = o0Var.f15417c[i13];
                        if (obj3 instanceof p0) {
                            t.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            p0 p0Var = (p0) obj3;
                            p0Var.y(obj);
                            zD = p0Var.d();
                        } else {
                            zD = obj3 == obj;
                        }
                        if (zD) {
                            o0Var.v(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public static final void i(o0 o0Var, Object obj, Object obj2) {
        o0Var.x(obj, obj2);
    }
}
