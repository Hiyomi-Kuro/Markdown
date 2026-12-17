package sc;

import oc.u1;
import y8.n0;
import y8.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends e9.d implements rc.e, e9.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final rc.e f18369s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c9.i f18370t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f18371u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c9.i f18372v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c9.e f18373w;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f18374q = new a();

        a() {
            super(2);
        }

        public final Integer a(int i10, c9.i.b bVar) {
            return Integer.valueOf(i10 + 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (c9.i.b) obj2);
        }
    }

    public q(rc.e eVar, c9.i iVar) {
        super(n.f18363p, c9.j.f7120p);
        this.f18369s = eVar;
        this.f18370t = iVar;
        this.f18371u = ((Number) iVar.U(0, a.f18374q)).intValue();
    }

    private final void D(c9.i iVar, c9.i iVar2, Object obj) {
        if (iVar2 instanceof k) {
            F((k) iVar2, obj);
        }
        s.a(this, iVar);
    }

    private final Object E(c9.e eVar, Object obj) {
        c9.i context = eVar.getContext();
        u1.i(context);
        c9.i iVar = this.f18372v;
        if (iVar != context) {
            D(context, iVar, obj);
            this.f18372v = context;
        }
        this.f18373w = eVar;
        l9.q qVar = r.a();
        rc.e eVar2 = this.f18369s;
        m9.t.c(eVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        m9.t.c(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objL = qVar.l(eVar2, obj, this);
        if (!m9.t.a(objL, d9.b.f())) {
            this.f18373w = null;
        }
        return objL;
    }

    private final void F(k kVar, Object obj) {
        throw new IllegalStateException(lc.p.m("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + kVar.f18361p + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // e9.d, e9.a
    public void A() {
        super.A();
    }

    @Override // rc.e
    public Object c(Object obj, c9.e eVar) {
        try {
            Object objE = E(eVar, obj);
            if (objE == d9.b.f()) {
                e9.h.c(eVar);
            }
            return objE == d9.b.f() ? objE : n0.f23721a;
        } catch (Throwable th) {
            this.f18372v = new k(th, eVar.getContext());
            throw th;
        }
    }

    @Override // e9.a, e9.e
    public e9.e g() {
        c9.e eVar = this.f18373w;
        if (eVar instanceof e9.e) {
            return (e9.e) eVar;
        }
        return null;
    }

    @Override // e9.d, c9.e
    public c9.i getContext() {
        c9.i iVar = this.f18372v;
        return iVar == null ? c9.j.f7120p : iVar;
    }

    @Override // e9.a
    public StackTraceElement y() {
        return null;
    }

    @Override // e9.a
    public Object z(Object obj) {
        Throwable thE = x.e(obj);
        if (thE != null) {
            this.f18372v = new k(thE, getContext());
        }
        c9.e eVar = this.f18373w;
        if (eVar != null) {
            eVar.o(obj);
        }
        return d9.b.f();
    }
}
