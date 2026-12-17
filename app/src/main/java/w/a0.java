package w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l9.q f20967a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l9.q f20968b = new b(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f20969t;

        a(c9.e eVar) {
            super(3, eVar);
        }

        public final Object D(oc.j0 j0Var, long j10, c9.e eVar) {
            return new a(eVar).z(y8.n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((oc.j0) obj, ((q1.e) obj2).t(), (c9.e) obj3);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f20969t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f20970t;

        b(c9.e eVar) {
            super(3, eVar);
        }

        public final Object D(oc.j0 j0Var, float f10, c9.e eVar) {
            return new b(eVar).z(y8.n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((oc.j0) obj, ((Number) obj2).floatValue(), (c9.e) obj3);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f20970t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long b(long j10) {
        return f3.b0.a(Float.isNaN(f3.a0.h(j10)) ? 0.0f : f3.a0.h(j10), Float.isNaN(f3.a0.i(j10)) ? 0.0f : f3.a0.i(j10));
    }
}
