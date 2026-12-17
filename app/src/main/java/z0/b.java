package z0;

import l9.l;
import m9.k;
import m9.t;
import m9.v0;
import p.l0;
import p.o0;
import p.t0;
import p.u0;
import z8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f24247a;

    private /* synthetic */ b(o0 o0Var) {
        this.f24247a = o0Var;
    }

    public static final void a(o0 o0Var, Object obj, Object obj2) {
        int iN = o0Var.n(obj);
        boolean z10 = iN < 0;
        Object obj3 = z10 ? null : o0Var.f15417c[iN];
        v0.j(obj3);
        if (obj3 != null) {
            if (obj3 instanceof l0) {
                t.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableObjectList<kotlin.Any>");
                l0 l0Var = (l0) obj3;
                l0Var.n(obj2);
                obj2 = l0Var;
            } else {
                obj2 = u0.h(obj3, obj2);
            }
        }
        if (!z10) {
            o0Var.f15417c[iN] = obj2;
            return;
        }
        int i10 = ~iN;
        o0Var.f15416b[i10] = obj;
        o0Var.f15417c[i10] = obj2;
    }

    public static final /* synthetic */ b b(o0 o0Var) {
        return new b(o0Var);
    }

    public static final void c(o0 o0Var) {
        o0Var.k();
    }

    public static o0 d(o0 o0Var) {
        return o0Var;
    }

    public static /* synthetic */ o0 e(o0 o0Var, int i10, k kVar) {
        int i11 = 1;
        if ((i10 & 1) != 0) {
            o0Var = new o0(0, i11, null);
        }
        return d(o0Var);
    }

    public static final boolean f(o0 o0Var, Object obj) {
        return o0Var.b(obj);
    }

    public static boolean g(o0 o0Var, Object obj) {
        return (obj instanceof b) && t.a(o0Var, ((b) obj).o());
    }

    public static int h(o0 o0Var) {
        return o0Var.hashCode();
    }

    public static final boolean i(o0 o0Var) {
        return o0Var.h();
    }

    public static final boolean j(o0 o0Var) {
        return o0Var.i();
    }

    public static final Object k(o0 o0Var, Object obj) {
        Object objE = o0Var.e(obj);
        if (objE == null) {
            return null;
        }
        if (!(objE instanceof l0)) {
            o0Var.u(obj);
            return objE;
        }
        l0 l0Var = (l0) objE;
        Object objB = l0Var.B(0);
        if (l0Var.g()) {
            o0Var.u(obj);
        }
        if (l0Var.e() == 1) {
            o0Var.x(obj, l0Var.c());
        }
        return objB;
    }

    public static final Object l(o0 o0Var, Object obj) {
        Object objE = o0Var.e(obj);
        if (objE == null) {
            return null;
        }
        if (!(objE instanceof l0)) {
            o0Var.u(obj);
            return objE;
        }
        l0 l0Var = (l0) objE;
        Object objA = a.a(l0Var);
        t.c(objA, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (l0Var.g()) {
            o0Var.u(obj);
        }
        if (l0Var.e() == 1) {
            o0Var.x(obj, l0Var.c());
        }
        return objA;
    }

    public static final void m(o0 o0Var, Object obj, l lVar) {
        Object objE = o0Var.e(obj);
        if (objE != null) {
            if (!(objE instanceof l0)) {
                if (((Boolean) lVar.m(objE)).booleanValue()) {
                    o0Var.u(obj);
                    return;
                }
                return;
            }
            l0 l0Var = (l0) objE;
            int i10 = l0Var.f15389b;
            Object[] objArr = l0Var.f15388a;
            int i11 = 0;
            s9.f fVarP = s9.g.p(0, i10);
            int iH = fVarP.h();
            int iJ = fVarP.j();
            if (iH <= iJ) {
                while (true) {
                    objArr[iH - i11] = objArr[iH];
                    if (((Boolean) lVar.m(objArr[iH])).booleanValue()) {
                        i11++;
                    }
                    if (iH == iJ) {
                        break;
                    } else {
                        iH++;
                    }
                }
            }
            n.s(objArr, null, i10 - i11, i10);
            l0Var.f15389b -= i11;
            if (l0Var.g()) {
                o0Var.u(obj);
            }
            if (l0Var.e() == 0) {
                o0Var.x(obj, l0Var.c());
            }
        }
    }

    public static String n(o0 o0Var) {
        return "MultiValueMap(map=" + o0Var + ')';
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[LOOP:0: B:9:0x001d->B:22:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[EDGE_INSN: B:25:0x0069->B:23:0x0069 BREAK  A[LOOP:0: B:9:0x001d->B:22:0x0066], SYNTHETIC] */
    public static final t0 p(o0 o0Var) {
        if (o0Var.h()) {
            return u0.f();
        }
        l0 l0Var = new l0(0, 1, null);
        Object[] objArr = o0Var.f15417c;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof l0) {
                                t.c(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                l0Var.r((l0) obj);
                            } else {
                                t.c(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                l0Var.n(obj);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return l0Var;
    }

    public boolean equals(Object obj) {
        return g(this.f24247a, obj);
    }

    public int hashCode() {
        return h(this.f24247a);
    }

    public final /* synthetic */ o0 o() {
        return this.f24247a;
    }

    public String toString() {
        return n(this.f24247a);
    }
}
