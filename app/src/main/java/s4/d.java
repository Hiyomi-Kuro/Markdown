package s4;

import e9.m;
import l9.p;
import m9.t;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p4.i f18171a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18172t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f18173u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p f18174v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p pVar, c9.e eVar) {
            super(2, eVar);
            this.f18174v = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(f fVar, c9.e eVar) {
            return ((a) a(fVar, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((f) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f18174v, eVar);
            aVar.f18173u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18172t;
            if (i10 == 0) {
                y.b(obj);
                f fVar = (f) this.f18173u;
                p pVar = this.f18174v;
                this.f18172t = 1;
                obj = pVar.u(fVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            f fVar2 = (f) obj;
            t.c(fVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((c) fVar2).f();
            return fVar2;
        }
    }

    public d(p4.i iVar) {
        t.e(iVar, "delegate");
        this.f18171a = iVar;
    }

    @Override // p4.i
    public Object a(p pVar, c9.e eVar) {
        return this.f18171a.a(new a(pVar, null), eVar);
    }

    @Override // p4.i
    public rc.d getData() {
        return this.f18171a.getData();
    }
}
