package p4;

import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xc.a f16148a = xc.c.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.v f16149b = oc.x.b(null, 1, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16150s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16151t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f16152u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f16154w;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16152u = obj;
            this.f16154w |= IntCompanionObject.MIN_VALUE;
            try {
                return z.this.c(this);
            } catch (Throwable failure) {
                z.<RuntimeException>sneakyThrow(failure);
                throw new AssertionError(failure);
            }
        }
    }

    public final Object a(c9.e eVar) {
        Object objO = this.f16149b.O(eVar);
        return objO == d9.b.f() ? objO : n0.f23721a;
    }

    protected abstract Object b(c9.e eVar);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(c9.e eVar) throws Throwable {
        a aVar;
        xc.a aVar2;
        z zVar;
        xc.a aVar3;
        Throwable th;
        z zVar2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f16154w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f16154w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f16152u;
        Object objF = d9.b.f();
        int i11 = aVar.f16154w;
        try {
            if (i11 == 0) {
                y8.y.b(obj);
                if (this.f16149b.f()) {
                    return n0.f23721a;
                }
                aVar2 = this.f16148a;
                aVar.f16150s = this;
                aVar.f16151t = aVar2;
                aVar.f16154w = 1;
                if (aVar2.d(null, aVar) != objF) {
                    zVar = this;
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar3 = (xc.a) aVar.f16151t;
                zVar2 = (z) aVar.f16150s;
                try {
                    y8.y.b(obj);
                    oc.v vVar = zVar2.f16149b;
                    n0 n0Var = n0.f23721a;
                    vVar.N(n0Var);
                    aVar3.c(null);
                    return n0Var;
                } catch (Throwable th2) {
                    th = th2;
                    aVar3.c(null);
                    throw th;
                }
            }
            xc.a aVar4 = (xc.a) aVar.f16151t;
            zVar = (z) aVar.f16150s;
            y8.y.b(obj);
            aVar2 = aVar4;
            if (zVar.f16149b.f()) {
                n0 n0Var2 = n0.f23721a;
                aVar2.c(null);
                return n0Var2;
            }
            aVar.f16150s = zVar;
            aVar.f16151t = aVar2;
            aVar.f16154w = 2;
            if (zVar.b(aVar) != objF) {
                aVar3 = aVar2;
                zVar2 = zVar;
                oc.v vVar2 = zVar2.f16149b;
                n0 n0Var3 = n0.f23721a;
                vVar2.N(n0Var3);
                aVar3.c(null);
                return n0Var3;
            }
            return objF;
        } catch (Throwable th3) {
            aVar3 = (xc.a) aVar.f16151t;
            th = th3;
            aVar3.c(null);
            throw th;
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void sneakyThrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
