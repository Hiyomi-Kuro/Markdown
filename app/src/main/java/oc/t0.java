package oc;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f15029s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15030t;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15029s = obj;
            this.f15030t |= IntCompanionObject.MIN_VALUE;
            return t0.a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f15030t;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f15030t = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f15029s;
        Object objF = d9.b.f();
        int i11 = aVar.f15030t;
        if (i11 == 0) {
            y8.y.b(obj);
            aVar.f15030t = 1;
            n nVar = new n(d9.b.c(aVar), 1);
            nVar.C();
            Object objV = nVar.v();
            if (objV == d9.b.f()) {
                e9.h.c(aVar);
            }
            if (objV == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
        }
        throw new y8.k();
    }

    public static final Object b(long j10, c9.e eVar) {
        if (j10 <= 0) {
            return y8.n0.f23721a;
        }
        n nVar = new n(d9.b.c(eVar), 1);
        nVar.C();
        if (j10 < LongCompanionObject.MAX_VALUE) {
            d(nVar.getContext()).l(j10, nVar);
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : y8.n0.f23721a;
    }

    public static final Object c(long j10, c9.e eVar) {
        Object objB = b(e(j10), eVar);
        return objB == d9.b.f() ? objB : y8.n0.f23721a;
    }

    public static final s0 d(c9.i iVar) {
        c9.i.b bVarC = iVar.c(c9.f.f7118d);
        s0 s0Var = bVarC instanceof s0 ? (s0) bVarC : null;
        return s0Var == null ? p0.a() : s0Var;
    }

    public static final long e(long j10) {
        boolean zI = mc.a.I(j10);
        if (zI) {
            return mc.a.u(mc.a.J(j10, mc.c.t(999999L, mc.d.NANOSECONDS)));
        }
        if (zI) {
            throw new y8.t();
        }
        return 0L;
    }
}
