package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 extends c9.a implements c9.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f14974q = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends c9.b {

        /* JADX INFO: renamed from: oc.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0290a extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0290a f14975q = new C0290a();

            C0290a() {
                super(1);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final f0 m(c9.i.b bVar) {
                if (bVar instanceof f0) {
                    return (f0) bVar;
                }
                return null;
            }

            @Override
            public Object m(Object codexArg1) {
                return m((c9.i.b) codexArg1);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
            super(c9.f.f7118d, C0290a.f14975q);
        }
    }

    public f0() {
        super(c9.f.f7118d);
    }

    @Override // c9.f
    public final c9.e F(c9.e eVar) {
        return new tc.j(this, eVar);
    }

    @Override // c9.a, c9.i
    public c9.i R(c9.i.c cVar) {
        return c9.f.a.b(this, cVar);
    }

    @Override // c9.f
    public final void Z(c9.e eVar) {
        m9.t.c(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((tc.j) eVar).s();
    }

    public abstract void a0(c9.i iVar, Runnable runnable);

    public void b0(c9.i iVar, Runnable runnable) {
        a0(iVar, runnable);
    }

    @Override // c9.a, c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return c9.f.a.a(this, cVar);
    }

    public boolean c0(c9.i iVar) {
        return true;
    }

    public f0 d0(int i10) {
        tc.n.a(i10);
        return new tc.m(this, i10);
    }

    public String toString() {
        return n0.a(this) + '@' + n0.b(this);
    }
}
