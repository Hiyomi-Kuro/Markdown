package rc;

import kotlin.jvm.internal.IntCompanionObject;
import m9.o0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class c implements d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f17412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l9.l f17413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l9.p f17414r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a implements e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o0 f17416q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ e f17417r;

        /* JADX INFO: renamed from: rc.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        final class C0326a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            /* synthetic */ Object f17418s;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f17420u;

            C0326a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f17418s = obj;
                this.f17420u |= IntCompanionObject.MIN_VALUE;
                return a.this.c(null, this);
            }
        }

        a(o0 o0Var, e eVar) {
            this.f17416q = o0Var;
            this.f17417r = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // rc.e
        public final Object c(Object obj, c9.e eVar) {
            C0326a c0326a;
            if (eVar instanceof C0326a) {
                c0326a = (C0326a) eVar;
                int i10 = c0326a.f17420u;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    c0326a.f17420u = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    c0326a = new C0326a(eVar);
                }
            } else {
                c0326a = new C0326a(eVar);
            }
            Object obj2 = c0326a.f17418s;
            Object objF = d9.b.f();
            int i11 = c0326a.f17420u;
            if (i11 == 0) {
                y8.y.b(obj2);
                Object objM = c.this.f17413q.m(obj);
                Object obj3 = this.f17416q.f14422p;
                if (obj3 != sc.p.f18366a && ((Boolean) c.this.f17414r.u(obj3, objM)).booleanValue()) {
                    return n0.f23721a;
                }
                this.f17416q.f14422p = objM;
                e eVar2 = this.f17417r;
                c0326a.f17420u = 1;
                if (eVar2.c(obj, c0326a) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj2);
            }
            return n0.f23721a;
        }
    }

    public c(d dVar, l9.l lVar, l9.p pVar) {
        this.f17412p = dVar;
        this.f17413q = lVar;
        this.f17414r = pVar;
    }

    @Override // rc.d
    public Object a(e eVar, c9.e eVar2) {
        o0 o0Var = new o0();
        o0Var.f14422p = sc.p.f18366a;
        Object objA = this.f17412p.a(new a(o0Var, eVar), eVar2);
        return objA == d9.b.f() ? objA : n0.f23721a;
    }
}
