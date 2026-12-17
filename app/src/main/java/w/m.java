package w;

import java.util.concurrent.CancellationException;
import s.y1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s.b0 f21243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k1.r f21244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21245c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21246t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f21247u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21248v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f21249w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ m f21250x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ u0 f21251y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, m mVar, u0 u0Var, c9.e eVar) {
            super(2, eVar);
            this.f21249w = f10;
            this.f21250x = mVar;
            this.f21251y = u0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 F(m9.l0 l0Var, u0 u0Var, m9.l0 l0Var2, m mVar, s.k kVar) {
            float fFloatValue = ((Number) kVar.e()).floatValue() - l0Var.f14418p;
            float fA = u0Var.a(fFloatValue);
            l0Var.f14418p = ((Number) kVar.e()).floatValue();
            l0Var2.f14418p = ((Number) kVar.f()).floatValue();
            if (Math.abs(fFloatValue - fA) > 0.5f) {
                kVar.a();
            }
            mVar.d(mVar.c() + 1);
            return y8.n0.f23721a;
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.f21249w, this.f21250x, this.f21251y, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            if (this.f21248v == 1) {
                s.n animation = (s.n) this.f21247u;
                m9.l0 value = (m9.l0) this.f21246t;
                try {
                    y8.y.b(obj);
                } catch (CancellationException failure) {
                    value.f14418p = ((Number) animation.m()).floatValue();
                }
                return e9.b.b(value.f14418p);
            }
            if (this.f21248v != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            float target = this.f21249w;
            if (!(Math.abs(target) > 1.0f)) return e9.b.b(target);
            final m9.l0 value = new m9.l0();
            value.f14418p = target;
            final m9.l0 initial = new m9.l0();
            s.n animation = s.o.b(0.0f, target, 0L, 0L, false, 28, null);
            try {
                s.b0 clock = this.f21250x.f21243a;
                final u0 receiver = this.f21251y;
                final m owner = this.f21250x;
                l9.l update = new l9.l() {
                    @Override public Object m(Object frame) {
                        return m.a.F(initial, receiver, value, owner, (s.k) frame);
                    }
                };
                this.f21246t = value;
                this.f21247u = animation;
                this.f21248v = 1;
                if (y1.u(animation, clock, false, update, this, 2, null) == suspended) return suspended;
            } catch (CancellationException failure) {
                value.f14418p = ((Number) animation.m()).floatValue();
            }
            return e9.b.b(value.f14418p);
        }
    }

    public m(s.b0 b0Var, k1.r rVar) {
        this.f21243a = b0Var;
        this.f21244b = rVar;
    }

    @Override // w.b0
    public Object a(u0 u0Var, float f10, c9.e eVar) {
        this.f21245c = 0;
        return oc.i.g(this.f21244b, new a(f10, this, u0Var, null), eVar);
    }

    public final int c() {
        return this.f21245c;
    }

    public final void d(int i10) {
        this.f21245c = i10;
    }

    public void e(f3.e eVar) {
        this.f21243a = r.f.c(eVar);
    }

    public /* synthetic */ m(s.b0 b0Var, k1.r rVar, int i10, m9.k kVar) {
        this(b0Var, (i10 & 2) != 0 ? androidx.compose.foundation.gestures.a.g() : rVar);
    }
}
