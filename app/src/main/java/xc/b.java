package xc;

import androidx.appcompat.app.g0;
import c9.i;
import e9.h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l9.l;
import l9.q;
import m9.v;
import oc.f0;
import oc.m;
import oc.n;
import oc.p;
import oc.v2;
import tc.c0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends d implements xc.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23227i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f23228h;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements m, v2 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final n f23229p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Object f23230q;

        /* JADX INFO: renamed from: xc.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0397a extends v implements l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ xc.b f23232q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ xc.b.a f23233r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0397a(xc.b bVar, xc.b.a aVar) {
                super(1);
                this.f23232q = bVar;
                this.f23233r = aVar;
            }

            public final void a(Throwable th) {
                this.f23232q.c(this.f23233r.f23230q);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((Throwable) obj);
                return n0.f23721a;
            }
        }

        /* JADX INFO: renamed from: xc.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0398b extends v implements l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ xc.b f23234q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ xc.b.a f23235r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0398b(xc.b bVar, xc.b.a aVar) {
                super(1);
                this.f23234q = bVar;
                this.f23235r = aVar;
            }

            public final void a(Throwable th) {
                xc.b.t().set(this.f23234q, this.f23235r.f23230q);
                this.f23234q.c(this.f23235r.f23230q);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((Throwable) obj);
                return n0.f23721a;
            }
        }

        public a(n nVar, Object obj) {
            this.f23229p = nVar;
            this.f23230q = obj;
        }

        @Override // oc.m
        public Object J(Throwable th) {
            return this.f23229p.J(th);
        }

        @Override // oc.m
        public boolean Q(Throwable th) {
            return this.f23229p.Q(th);
        }

        @Override // oc.m
        public void Y(Object obj) {
            this.f23229p.Y(obj);
        }

        @Override // oc.v2
        public void a(c0 c0Var, int i10) {
            this.f23229p.a(c0Var, i10);
        }

        @Override // oc.m
        public void H(Object obj, l lVar) {
            b((n0) obj, lVar);
        }

        @Override // oc.m
        public void B(f0 f0Var, Object obj) {
            c(f0Var, (n0) obj);
        }

        @Override // oc.m
        public Object W(Object obj, Object obj2, l lVar) {
            return d((n0) obj, obj2, lVar);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(n0 n0Var, l lVar) {
            xc.b.t().set(xc.b.this, this.f23230q);
            this.f23229p.H(n0Var, new C0397a(xc.b.this, this));
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void c(f0 f0Var, n0 n0Var) {
            this.f23229p.B(f0Var, n0Var);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object d(n0 n0Var, Object obj, l lVar) {
            Object objW = this.f23229p.W(n0Var, obj, new C0398b(xc.b.this, this));
            if (objW != null) {
                xc.b.t().set(xc.b.this, this.f23230q);
            }
            return objW;
        }

        @Override // oc.m
        public boolean f() {
            return this.f23229p.f();
        }

        @Override // c9.e
        public i getContext() {
            return this.f23229p.getContext();
        }

        @Override // oc.m
        public void h(l lVar) {
            this.f23229p.h(lVar);
        }

        @Override // c9.e
        public void o(Object obj) {
            this.f23229p.o(obj);
        }
    }

    /* JADX INFO: renamed from: xc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0399b extends v implements q {

        private final xc.b capturedOwner;

        /* JADX INFO: renamed from: xc.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends v implements l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ xc.b f23237q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Object f23238r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(xc.b bVar, Object obj) {
                super(1);
                this.f23237q = bVar;
                this.f23238r = obj;
            }

            public final void a(Throwable th) {
                this.f23237q.c(this.f23238r);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((Throwable) obj);
                return n0.f23721a;
            }
        }

        C0399b(xc.b capturedOwner) {
            super(3);
            this.capturedOwner = capturedOwner;
        }

        public final l a(wc.a aVar, Object obj, Object obj2) {
            return new a(this.capturedOwner, obj);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            g0.a(obj);
            return a(null, obj2, obj3);
        }
    }

    public b(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : xc.c.c();
        this.f23228h = new C0399b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater t() {
        return f23227i;
    }

    private final int u(Object obj) {
        while (b()) {
            Object obj2 = f23227i.get(this);
            if (obj2 != xc.c.c()) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object v(xc.b bVar, Object obj, c9.e eVar) {
        if (bVar.a(obj)) {
            return n0.f23721a;
        }
        Object objW = bVar.w(obj, eVar);
        return objW == d9.b.f() ? objW : n0.f23721a;
    }

    private final Object w(Object obj, c9.e eVar) {
        n nVarB = p.b(d9.b.c(eVar));
        try {
            e(new a(nVarB, obj));
            Object objV = nVarB.v();
            if (objV == d9.b.f()) {
                h.c(eVar);
            }
            return objV == d9.b.f() ? objV : n0.f23721a;
        } catch (Throwable th) {
            nVarB.M();
            throw th;
        }
    }

    private final int x(Object obj) {
        while (!p()) {
            if (obj == null) {
                return 1;
            }
            int iU = u(obj);
            if (iU == 1) {
                return 2;
            }
            if (iU == 2) {
                return 1;
            }
        }
        f23227i.set(this, obj);
        return 0;
    }

    @Override // xc.a
    public boolean a(Object obj) {
        int iX = x(obj);
        if (iX == 0) {
            return true;
        }
        if (iX == 1) {
            return false;
        }
        if (iX != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // xc.a
    public boolean b() {
        return i() == 0;
    }

    @Override // xc.a
    public void c(Object obj) {
        while (b()) {
            Object obj2 = f23227i.get(this);
            if (obj2 != xc.c.c()) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (androidx.concurrent.futures.b.a(f23227i, this, obj2, xc.c.c())) {
                    o();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Override // xc.a
    public Object d(Object obj, c9.e eVar) {
        return v(this, obj, eVar);
    }

    public String toString() {
        return "Mutex@" + oc.n0.b(this) + "[isLocked=" + b() + ",owner=" + f23227i.get(this) + ']';
    }
}
