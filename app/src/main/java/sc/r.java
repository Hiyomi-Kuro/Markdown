package sc;

import m9.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l9.q f18375a;

    public static final l9.q a() {
        return f18375a;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ static class a extends m9.q implements l9.q {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f18376y = new a();

        a() {
            super(3, rc.e.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Object y(rc.e eVar, Object obj, c9.e eVar2) {
            return eVar.c(obj, eVar2);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return y((rc.e) obj, (Object) obj2, (c9.e) obj3);
        }
    }

    static {
        a aVar = a.f18376y;
        m9.t.c(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f18375a = (l9.q) v0.d(aVar, 3);
    }
}
