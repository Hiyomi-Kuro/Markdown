package androidx.compose.ui.draw;

import f3.u;
import j2.__NativeAlias_j1_bf2635;
import j2.m1;
import j2.__NativeAlias_n1_bf2635;
import j2.w;
import k1.n;
import kotlin.uuid.Uuid;
import l9.l;
import m9.t;
import m9.v;
import o1.h;
import r1.w2;
import y8.k;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a extends n.c implements o1.c, m1, o1.b {
    private final o1.d D;
    private boolean E;
    private f F;
    private l G;

    /* JADX INFO: renamed from: androidx.compose.ui.draw.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0033a extends v implements l9.a {
        final a q;

        C0033a(a aVar) {
            super(0);
            this.q = aVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w2 b() {
            return this.q.f2();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.a {

        final a q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ o1.d f2321r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a aVar, o1.d dVar) {
            super(0);
            this.q = aVar;
            this.f2321r = dVar;
        }

        public final void a() {
            this.q.e2().m(this.f2321r);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public a(o1.d dVar, l lVar) {
        this.D = dVar;
        this.G = lVar;
        dVar.u(this);
        dVar.H(new C0033a(this));
    }

    private final h g2(t1.c cVar) {
        if (!this.E) {
            o1.d dVar = this.D;
            dVar.B(null);
            dVar.y(cVar);
            __NativeAlias_n1_bf2635.a(this, new b(this, dVar));
            if (dVar.f() == null) {
                g2.a.c("DrawResult not defined, did you forget to call onDraw?");
                throw new k();
            }
            this.E = true;
        }
        h hVarF = this.D.f();
        t.b(hVarF);
        return hVarF;
    }

    @Override // k1.n.c
    public void M1() {
        Y();
    }

    @Override // k1.n.c
    public void N1() {
        super.N1();
        f fVar = this.F;
        if (fVar != null) {
            fVar.d();
        }
    }

    @Override // k1.n.c
    public void O1() {
        Y();
    }

    @Override // k1.n.c
    public void P1() {
        super.P1();
        Y();
    }

    @Override // o1.c
    public void Y() {
        f fVar = this.F;
        if (fVar != null) {
            fVar.d();
        }
        this.E = false;
        this.D.B(null);
        w.a(this);
    }

    @Override // j2.m1
    public void Y0() {
        Y();
    }

    @Override // o1.b
    public long c() {
        return u.c(j2.l.k(this, __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS)).a());
    }

    public final l e2() {
        return this.G;
    }

    public final w2 f2() {
        f fVar = this.F;
        if (fVar == null) {
            fVar = new f();
            this.F = fVar;
        }
        if (fVar.c() == null) {
            fVar.e(j2.l.m(this));
        }
        return fVar;
    }

    @Override // o1.b
    public f3.e getDensity() {
        return j2.l.l(this);
    }

    @Override // o1.b
    public f3.v getLayoutDirection() {
        return j2.l.o(this);
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        g2(cVar).a().m(cVar);
    }

    public final void h2(l lVar) {
        this.G = lVar;
        Y();
    }

    @Override // j2.v
    public void w0() {
        Y();
    }
}
