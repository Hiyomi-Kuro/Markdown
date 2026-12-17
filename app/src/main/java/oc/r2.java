package oc;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        long f15022s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15023t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15024u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f15025v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15026w;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15025v = obj;
            this.f15026w |= IntCompanionObject.MIN_VALUE;
            return r2.c(0L, null, this);
        }
    }

    public static final p2 a(long j10, s0 s0Var, q1 q1Var) {
        return new p2("Timed out waiting for " + j10 + " ms", q1Var);
    }

    private static final Object b(q2 q2Var, l9.p pVar) {
        u1.h(q2Var, t0.d(q2Var.f19554s.getContext()).u(q2Var.f15019t, q2Var, q2Var.getContext()));
        return uc.b.c(q2Var, q2Var, pVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(long j10, l9.p pVar, c9.e eVar) {
        a aVar;
        m9.o0 o0Var;
        p2 e;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f15026w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f15026w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f15025v;
        Object objF = d9.b.f();
        int i11 = aVar.f15026w;
        if (i11 == 0) {
            y8.y.b(obj);
            if (j10 <= 0) {
                return null;
            }
            m9.o0 o0Var2 = new m9.o0();
            try {
                aVar.f15023t = pVar;
                aVar.f15024u = o0Var2;
                aVar.f15022s = j10;
                aVar.f15026w = 1;
                q2 q2Var = new q2(j10, aVar);
                o0Var2.f14422p = q2Var;
                Object objB = b(q2Var, pVar);
                if (objB == d9.b.f()) {
                    e9.h.c(aVar);
                }
                return objB == objF ? objF : objB;
            } catch (p2 e10) {
                e = e10;
                o0Var = o0Var2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o0Var = (m9.o0) aVar.f15024u;
            try {
                y8.y.b(obj);
                return obj;
            } catch (p2 e11) {
                e = e11;
            }
        }
        if (e.f15015p == o0Var.f14422p) {
            return null;
        }
        throw e;
    }
}
