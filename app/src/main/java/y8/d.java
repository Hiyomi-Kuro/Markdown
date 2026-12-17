package y8;

import m9.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d extends c implements c9.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private l9.q f23683p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f23684q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c9.e f23685r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f23686s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l9.q qVar, Object obj) {
        super(null);
        m9.t.e(qVar, "block");
        this.f23683p = qVar;
        this.f23684q = obj;
        m9.t.c(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f23685r = this;
        this.f23686s = b.a();
    }

    @Override // y8.c
    public Object a(Object obj, c9.e eVar) {
        m9.t.c(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f23685r = eVar;
        this.f23684q = obj;
        Object objF = d9.b.f();
        if (objF == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objF;
    }

    public final Object b() {
        while (true) {
            Object obj = this.f23686s;
            c9.e eVar = this.f23685r;
            if (eVar == null) {
                y.b(obj);
                return obj;
            }
            if (x.d(b.a(), obj)) {
                try {
                    l9.q qVar = this.f23683p;
                    Object obj2 = this.f23684q;
                    Object objE = !(qVar instanceof e9.a) ? d9.b.e(qVar, this, obj2, eVar) : ((l9.q) v0.d(qVar, 3)).l(this, obj2, eVar);
                    if (objE != d9.b.f()) {
                        eVar.o(x.b(objE));
                    }
                } catch (Throwable th) {
                    x.a aVar = x.f23732q;
                    eVar.o(x.b(y.a(th)));
                }
            } else {
                this.f23686s = b.a();
                eVar.o(obj);
            }
        }
    }

    @Override // c9.e
    public c9.i getContext() {
        return c9.j.f7120p;
    }

    @Override // c9.e
    public void o(Object obj) {
        this.f23685r = null;
        this.f23686s = obj;
    }
}
