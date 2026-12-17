package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d2.q0;
import e9.m;
import j2.h;
import j2.n;
import j2.x;
import k0.i;
import k0.j;
import l9.l;
import l9.p;
import m9.k;
import m9.q;
import q1.g;
import x0.a5;
import x0.g2;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c extends n implements h, x {
    private static final C0032c H = new C0032c(null);
    private l F;
    private final g2 G = a5.f(null, a5.h());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements PointerInputEventHandler {

        final c a;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.modifier.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        /* synthetic */ class C0031a extends q implements l {
            C0031a(Object obj) {
                super(1, obj, c.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                y(((q1.e) obj).t());
                return n0.f23721a;
            }

            public final void y(long j10) {
                ((c) this.f14404q).p2(j10);
            }
        }

        a(c cVar) {
            this.a = cVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(d2.k0 k0Var, c9.e eVar) {
            Object objC = h0.a.c(k0Var, new C0031a(this.a), eVar);
            return objC == d9.b.f() ? objC : n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class b implements i {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final long f2237p;

        public /* synthetic */ b(c cVar, long j10, k kVar) {
            this(j10);
        }

        @Override // k0.i
        public g0.c B0() {
            return j0.e.c(c.this);
        }

        @Override // k0.i
        public g J(h2.q qVar) {
            return q1.h.b(h0(qVar), q1.k.f16627b.b());
        }

        @Override // k0.i
        public long h0(h2.q qVar) {
            h2.q qVarN2 = c.this.n2();
            if (qVarN2 != null) {
                return qVar.K(qVarN2, this.f2237p);
            }
            y.e.d("Tried to open context menu before the anchor was placed.");
            throw new y8.k();
        }

        private b(long j10) {
            this.f2237p = j10;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.modifier.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0032c {
        public /* synthetic */ C0032c(k kVar) {
            this();
        }

        private C0032c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m implements p {

        final c u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f2239t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ j f2241v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ b f2242w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(c cVar, j jVar, b bVar, c9.e eVar) {
            super(2, eVar);
            this.u = cVar;
            this.f2241v = jVar;
            this.f2242w = bVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new d(this.u, this.f2241v, this.f2242w, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r5.a(r1, r4) == r0) goto L17;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            if (this.f2239t == 0) {
                y8.y.b(obj);
                l callback = this.u.F;
                if (callback != null) {
                    this.f2239t = 1;
                    if (callback.m(this) == suspended) return suspended;
                }
            } else if (this.f2239t == 1) {
                y8.y.b(obj);
            } else if (this.f2239t == 2) {
                y8.y.b(obj);
                return n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f2239t = 2;
            if (this.f2241v.a(this.f2242w, this) == suspended) return suspended;
            return n0.f23721a;
        }
    }

    public c(l lVar) {
        this.F = lVar;
        e2(q0.a(new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h2.q n2() {
        return (h2.q) this.G.getValue();
    }

    private final void o2(h2.q qVar) {
        this.G.setValue(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p2(long j10) {
        j jVar = (j) j2.i.a(this, k0.m.e());
        if (jVar == null) {
            return;
        }
        oc.k.d(B1(), null, null, new d(this, jVar, new b(this, j10, null), null), 3, null);
    }

    @Override // j2.x
    public void T0(h2.q qVar) {
        o2(qVar);
    }

    public final void q2(l lVar) {
        this.F = lVar;
    }
}
