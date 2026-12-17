package s0;

import java.util.ArrayList;
import java.util.List;
import l9.p;
import m9.t;
import oc.j0;
import r1.n1;
import r1.o1;
import y8.n0;
import y8.y;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f17996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.a f17997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.b f17998c = s.c.b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f17999d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x.i f18000e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18001t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ float f18003v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ s.l f18004w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, s.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f18003v = f10;
            this.f18004w = lVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return m.this.new a(this.f18003v, this.f18004w, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18001t;
            if (i10 == 0) {
                y.b(obj);
                s.b bVar = m.this.f17998c;
                Float fB = e9.b.b(this.f18003v);
                s.l lVar = this.f18004w;
                this.f18001t = 1;
                if (s.b.f(bVar, fB, lVar, null, null, this, 12, null) == objF) {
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18005t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ s.l f18007v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(s.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f18007v = lVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return m.this.new b(this.f18007v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18005t;
            if (i10 == 0) {
                y.b(obj);
                s.b bVar = m.this.f17998c;
                Float fB = e9.b.b(0.0f);
                s.l lVar = this.f18007v;
                this.f18005t = 1;
                if (s.b.f(bVar, fB, lVar, null, null, this, 12, null) == objF) {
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

    public m(boolean z10, l9.a aVar) {
        this.f17996a = z10;
        this.f17997b = aVar;
    }

    public final void b(t1.g gVar, float f10, long j10) {
        long j11;
        float fFloatValue = ((Number) this.f17998c.m()).floatValue();
        if (fFloatValue <= 0.0f) {
            return;
        }
        long jK = o1.k(j10, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.f17996a) {
            t1.f.e(gVar, jK, f10, 0L, 0.0f, null, null, 0, 124, null);
            return;
        }
        float fI = q1.k.i(gVar.c());
        float fG = q1.k.g(gVar.c());
        int iB = n1.f17173a.b();
        t1.d dVarU0 = gVar.U0();
        long jC = dVarU0.c();
        dVarU0.i().i();
        try {
            dVarU0.f().c(0.0f, 0.0f, fI, fG, iB);
            t1.f.e(gVar, jK, f10, 0L, 0.0f, null, null, 0, 124, null);
        } finally {
            dVarU0.i().q();
            dVarU0.g(jC);
        }
    }

    public final void c(x.i iVar, j0 j0Var) {
        float fA;
        if (iVar instanceof x.g) {
            this.f17999d.add(iVar);
        } else if (iVar instanceof x.h) {
            this.f17999d.remove(((x.h) iVar).a());
        } else if (iVar instanceof x.d) {
            this.f17999d.add(iVar);
        } else if (iVar instanceof x.e) {
            this.f17999d.remove(((x.e) iVar).a());
        } else if (iVar instanceof x.b) {
            this.f17999d.add(iVar);
        } else if (iVar instanceof x.c) {
            this.f17999d.remove(((x.c) iVar).a());
        } else if (!(iVar instanceof x.a)) {
            return;
        } else {
            this.f17999d.remove(((x.a) iVar).a());
        }
        x.i iVar2 = (x.i) u.o0(this.f17999d);
        if (t.a(this.f18000e, iVar2)) {
            return;
        }
        if (iVar2 != null) {
            c cVar = (c) this.f17997b.b();
            if (iVar2 instanceof x.g) {
                fA = cVar.c();
            } else if (iVar2 instanceof x.d) {
                fA = cVar.b();
            } else {
                fA = iVar2 instanceof x.b ? cVar.a() : 0.0f;
            }
            oc.k.d(j0Var, null, null, new a(fA, j.d(iVar2), null), 3, null);
        } else {
            oc.k.d(j0Var, null, null, new b(j.e(this.f18000e), null), 3, null);
        }
        this.f18000e = iVar2;
    }
}
