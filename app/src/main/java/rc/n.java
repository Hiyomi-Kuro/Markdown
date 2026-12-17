package rc;

import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f17503a = tc.g0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, IntCompanionObject.MAX_VALUE);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17504t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f17505u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f17506v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.p f17507w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.p pVar, c9.e eVar) {
            super(3, eVar);
            this.f17507w = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(e eVar, Object obj, c9.e eVar2) {
            a aVar = new a(this.f17507w, eVar2);
            aVar.f17505u = eVar;
            aVar.f17506v = obj;
            return aVar.z(n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((e) obj, (Object) obj2, (c9.e) obj3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.c(r6, r5) == r0) goto L15;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            e eVar;
            Object objF = d9.b.f();
            int i10 = this.f17504t;
            if (i10 != 0) {
                if (i10 == 1) {
                    eVar = (e) this.f17505u;
                    y8.y.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return n0.f23721a;
            }
            y8.y.b(obj);
            eVar = (e) this.f17505u;
            Object obj2 = this.f17506v;
            l9.p pVar = this.f17507w;
            this.f17505u = eVar;
            this.f17504t = 1;
            obj = pVar.u(obj2, this);
            if (obj == objF) {
                return objF;
            }
            this.f17505u = null;
            this.f17504t = 2;
            if (eVar.c(obj, this) == objF) {
                return objF;
            }
            return n0.f23721a;
        }
    }

    public static final d a(d dVar, l9.p pVar) {
        return f.w(dVar, new a(pVar, null));
    }

    public static final d b(d dVar, l9.q qVar) {
        return new sc.i(qVar, dVar, null, 0, null, 28, null);
    }
}
