package sc;

import oc.e0;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final rc.d f18338s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18339t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f18340u;

        a(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(rc.e eVar, c9.e eVar2) {
            return ((a) a(eVar, eVar2)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((rc.e) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = g.this.new a(eVar);
            aVar.f18340u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18339t;
            if (i10 == 0) {
                y.b(obj);
                rc.e eVar = (rc.e) this.f18340u;
                g gVar = g.this;
                this.f18339t = 1;
                if (gVar.s(eVar, this) == objF) {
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

    public g(rc.d dVar, c9.i iVar, int i10, qc.a aVar) {
        super(iVar, i10, aVar);
        this.f18338s = dVar;
    }

    static /* synthetic */ Object m(g gVar, rc.e eVar, c9.e eVar2) {
        if (gVar.f18329q == -3) {
            c9.i context = eVar2.getContext();
            c9.i iVarD = e0.d(context, gVar.f18328p);
            if (m9.t.a(iVarD, context)) {
                Object objS = gVar.s(eVar, eVar2);
                return objS == d9.b.f() ? objS : n0.f23721a;
            }
            c9.f.b bVar = c9.f.f7118d;
            if (m9.t.a(iVarD.c(bVar), context.c(bVar))) {
                Object objQ = gVar.q(eVar, iVarD, eVar2);
                return objQ == d9.b.f() ? objQ : n0.f23721a;
            }
        }
        Object objA = e.e(gVar, eVar, eVar2);
        return objA == d9.b.f() ? objA : n0.f23721a;
    }

    static /* synthetic */ Object o(g gVar, qc.r rVar, c9.e eVar) {
        Object objS = gVar.s(new t(rVar), eVar);
        return objS == d9.b.f() ? objS : n0.f23721a;
    }

    private final Object q(rc.e eVar, c9.i iVar, c9.e eVar2) {
        return f.c(iVar, f.d(eVar, eVar2.getContext()), null, new a(null), eVar2, 4, null);
    }

    @Override // sc.e, rc.d
    public Object a(rc.e eVar, c9.e eVar2) {
        return m(this, eVar, eVar2);
    }

    @Override // sc.e
    protected Object f(qc.r rVar, c9.e eVar) {
        return o(this, rVar, eVar);
    }

    protected abstract Object s(rc.e eVar, c9.e eVar2);

    @Override // sc.e
    public String toString() {
        return this.f18338s + " -> " + super.toString();
    }
}
