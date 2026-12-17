package l0;

import androidx.compose.ui.focus.m;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c9.e;
import d2.c;
import d2.c0;
import d2.d0;
import d2.k0;
import d2.m0;
import d2.q0;
import d2.r;
import d2.s0;
import d2.t;
import e9.k;
import j2.a2;
import j2.l;
import j2.n;
import j2.__NativeAlias_z1_bf2635;
import java.util.List;
import l9.p;
import p1.d;
import p1.o;
import w.l1;
import w.m1;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends n implements a2, d, p1.n {
    private l9.a F;
    private boolean G;
    private final s0 H = (s0) e2(q0.a(new C0257a(this)));

    /* JADX INFO: renamed from: l0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0257a implements PointerInputEventHandler {
        final a owner;

        C0257a(a owner) {
            this.owner = owner;
        }

        /* JADX INFO: renamed from: l0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0258a extends k implements p {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f13545r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f13546s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f13547t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f13548u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ a f13549v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0258a(a aVar, e eVar) {
                super(2, eVar);
                this.f13549v = aVar;
            }

            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object u(c cVar, e eVar) {
                return ((C0258a) a(cVar, eVar)).z(n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((c) codexArg1, (e) codexArg2);
            }

            @Override // e9.a
            public final e a(Object obj, e eVar) {
                C0258a c0258a = new C0258a(this.f13549v, eVar);
                c0258a.f13548u = obj;
                return c0258a;
            }

            @Override
            public final Object z(Object obj) {
                Object suspended = d9.b.f();
                int state = this.f13547t;
                if (state < 0 || state > 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c pointer = (c) this.f13548u;
                d0 down;
                t phase = null;
                Object event = null;
                boolean haveEvent = state >= 2;
                boolean finishing = state == 3;
                if (state == 0) {
                    y.b(obj);
                    obj = l1.e(pointer, true, t.Initial, this);
                    if (obj == suspended) {
                        return suspended;
                    }
                } else if (state == 1) {
                    y.b(obj);
                } else {
                    down = (d0) this.f13545r;
                    if (state == 2) {
                        phase = (t) this.f13546s;
                    }
                    y.b(obj);
                    event = obj;
                }
                if (state < 2) {
                    down = (d0) obj;
                    int status = down.n();
                    m0.a flags = m0.f9120a;
                    if (!m0.g(status, flags.c()) && !m0.g(down.n(), flags.a())) {
                        return n0.f23721a;
                    }
                    long position = down.h();
                    boolean initial = this.f13549v.G ||
                            (Float.intBitsToFloat((int) (position >> 32)) >= 0.0f &&
                             Float.intBitsToFloat((int) (position >> 32)) < (float) (int) (pointer.a() >> 32) &&
                             Float.intBitsToFloat((int) position) >= 0.0f &&
                             Float.intBitsToFloat((int) position) < (float) (int) pointer.a());
                    phase = initial ? t.Initial : t.Main;
                } else {
                    down = (d0) this.f13545r;
                }
                while (true) {
                    if (!haveEvent) {
                        this.f13548u = pointer;
                        this.f13545r = down;
                        this.f13546s = finishing ? null : phase;
                        this.f13547t = finishing ? 3 : 2;
                        event = pointer.j1(finishing ? t.Initial : phase, this);
                        if (event == suspended) {
                            return suspended;
                        }
                    }
                    haveEvent = false;
                    r result = (r) event;
                    List events = result.c();
                    int count = events.size();
                    d0 matching = null;
                    for (int index = 0; index < count; index++) {
                        d0 candidate = (d0) events.get(index);
                        if (!candidate.p() && c0.b(candidate.f(), down.f()) && candidate.i()) {
                            matching = candidate;
                            break;
                        }
                    }
                    if (finishing) {
                        if (matching == null) {
                            return n0.f23721a;
                        }
                        matching.a();
                        continue;
                    }
                    if (matching == null ||
                            matching.o() - down.o() >= pointer.getViewConfiguration().c() ||
                            m1.b(result)) {
                        return n0.f23721a;
                    }
                    float distance = q1.e.k(q1.e.p(matching.h(), down.h()));
                    if (!(distance > pointer.getViewConfiguration().d())) {
                        continue;
                    }
                    if (!this.f13549v.G) {
                        m.a(this.f13549v);
                    }
                    this.f13549v.l2().b();
                    matching.a();
                    finishing = true;
                }
            }
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(k0 k0Var, e eVar) {
            Object objD = w.d0.d(k0Var, new C0258a(this.owner, null), eVar);
            return objD == d9.b.f() ? objD : n0.f23721a;
        }
    }

    public a(l9.a aVar) {
        this.F = aVar;
    }

    @Override // p1.d
    public void H0(o oVar) {
        this.G = oVar.f();
    }

    @Override // k1.n.c
    public /* synthetic */ void M1() {
        __NativeAlias_z1_bf2635.c(this);
    }

    @Override // j2.a2
    public long W() {
        return androidx.compose.foundation.text.handwriting.a.a().a(l.l(this));
    }

    @Override // j2.a2
    public /* synthetic */ boolean i1() {
        return __NativeAlias_z1_bf2635.e(this);
    }

    @Override // j2.a2
    public void l0(r rVar, t tVar, long j10) {
        this.H.l0(rVar, tVar, j10);
    }

    public final l9.a l2() {
        return this.F;
    }

    @Override // j2.a2
    public /* synthetic */ void m1() {
        __NativeAlias_z1_bf2635.d(this);
    }

    public final void m2(l9.a aVar) {
        this.F = aVar;
    }

    @Override // j2.a2
    public void s0() {
        this.H.s0();
    }

    @Override // j2.a2
    public /* synthetic */ boolean z0() {
        return __NativeAlias_z1_bf2635.b(this);
    }
}
