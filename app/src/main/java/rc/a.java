package rc;

import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: rc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class C0325a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17403s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f17404t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f17406v;

        C0325a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17404t = obj;
            this.f17406v |= IntCompanionObject.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // rc.d
    public final Object a(e eVar, c9.e eVar2) {
        C0325a c0325a;
        Throwable th;
        sc.q qVar;
        if (eVar2 instanceof C0325a) {
            c0325a = (C0325a) eVar2;
            int i10 = c0325a.f17406v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                c0325a.f17406v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                c0325a = new C0325a(eVar2);
            }
        } else {
            c0325a = new C0325a(eVar2);
        }
        Object obj = c0325a.f17404t;
        Object objF = d9.b.f();
        int i11 = c0325a.f17406v;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = (sc.q) c0325a.f17403s;
            try {
                y8.y.b(obj);
                qVar.A();
                return n0.f23721a;
            } catch (Throwable th2) {
                th = th2;
                qVar.A();
                throw throwUnchecked(th);
            }
        }
        y8.y.b(obj);
        sc.q qVar2 = new sc.q(eVar, c0325a.getContext());
        try {
            c0325a.f17403s = qVar2;
            c0325a.f17406v = 1;
            if (d(qVar2, c0325a) == objF) {
                return objF;
            }
            qVar = qVar2;
            qVar.A();
            return n0.f23721a;
        } catch (Throwable th3) {
            th = th3;
            qVar = qVar2;
            qVar.A();
            throw throwUnchecked(th);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    public abstract Object d(e eVar, c9.e eVar2);
}
