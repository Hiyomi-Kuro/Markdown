package sc;

import tc.j0;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class w implements rc.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c9.i f18381p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f18382q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l9.p f18383r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18384t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f18385u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ rc.e f18386v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(rc.e eVar, c9.e eVar2) {
            super(2, eVar2);
            this.f18386v = eVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(Object obj, c9.e eVar) {
            return ((a) a(obj, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((Object) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f18386v, eVar);
            aVar.f18385u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18384t;
            if (i10 == 0) {
                y.b(obj);
                Object obj2 = this.f18385u;
                rc.e eVar = this.f18386v;
                this.f18384t = 1;
                if (eVar.c(obj2, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            return n0.f23721a;
        }
    }

    public w(rc.e eVar, c9.i iVar) {
        this.f18381p = iVar;
        this.f18382q = j0.b(iVar);
        this.f18383r = new a(eVar, null);
    }

    @Override // rc.e
    public Object c(Object obj, c9.e eVar) {
        Object objB = f.b(this.f18381p, obj, this.f18382q, this.f18383r, eVar);
        return objB == d9.b.f() ? objB : n0.f23721a;
    }
}
