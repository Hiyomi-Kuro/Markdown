package androidx.compose.ui.platform;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_x0_7ca6ee implements x0.u1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Choreographer f3206p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final v0 f3207q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ v0 f3208q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f3209r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v0 v0Var, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f3208q = v0Var;
            this.f3209r = frameCallback;
        }

        public final void a(Throwable th) {
            this.f3208q.s0(this.f3209r);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f3211r;

        final __NativeAlias_x0_7ca6ee owner;

        b(__NativeAlias_x0_7ca6ee owner, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.owner = owner;
            this.f3211r = frameCallback;
        }

        public final void a(Throwable th) {
            this.owner.e().removeFrameCallback(this.f3211r);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ oc.m f3212p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x0_7ca6ee f3213q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.l f3214r;

        c(oc.m mVar, __NativeAlias_x0_7ca6ee x0Var, l9.l lVar) {
            this.f3212p = mVar;
            this.f3213q = x0Var;
            this.f3214r = lVar;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            Object objB;
            oc.m mVar = this.f3212p;
            l9.l lVar = this.f3214r;
            try {
                y8.x.a aVar = y8.x.f23732q;
                objB = y8.x.b(lVar.m(Long.valueOf(j10)));
            } catch (Throwable th) {
                y8.x.a aVar2 = y8.x.f23732q;
                objB = y8.x.b(y8.y.a(th));
            }
            mVar.o(objB);
        }
    }

    public __NativeAlias_x0_7ca6ee(Choreographer choreographer, v0 v0Var) {
        this.f3206p = choreographer;
        this.f3207q = v0Var;
    }

    @Override // c9.i
    public c9.i R(c9.i.c cVar) {
        return x0.u1.a.c(this, cVar);
    }

    @Override // c9.i
    public Object U(Object obj, l9.p pVar) {
        return x0.u1.a.a(this, obj, pVar);
    }

    @Override // c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return x0.u1.a.b(this, cVar);
    }

    public final Choreographer e() {
        return this.f3206p;
    }

    @Override // c9.i.b
    public /* synthetic */ c9.i.c getKey() {
        return x0.t1.a(this);
    }

    @Override // x0.u1
    public Object p(l9.l lVar, c9.e eVar) {
        v0 v0Var = this.f3207q;
        if (v0Var == null) {
            c9.i.b bVarC = eVar.getContext().c(c9.f.f7118d);
            v0Var = bVarC instanceof v0 ? (v0) bVarC : null;
        }
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        c cVar = new c(nVar, this, lVar);
        if (v0Var == null || !m9.t.a(v0Var.m0(), e())) {
            e().postFrameCallback(cVar);
            nVar.h(new b(this, cVar));
        } else {
            v0Var.r0(cVar);
            nVar.h(new a(v0Var, cVar));
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV;
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return x0.u1.a.d(this, iVar);
    }
}
