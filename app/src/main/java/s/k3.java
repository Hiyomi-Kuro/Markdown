package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q2 f17745a = K(new l9.l() { // from class: s.s2
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.w(((Float) obj).floatValue());
        }
    }, new l9.l() { // from class: s.j3
        @Override // l9.l
        public final Object m(Object obj) {
            return Float.valueOf(k3.x((__NativeAlias_p_a0f149) obj));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q2 f17746b = K(new l9.l() { // from class: s.t2
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.C(((Integer) obj).intValue());
        }
    }, new l9.l() { // from class: s.u2
        @Override // l9.l
        public final Object m(Object obj) {
            return Integer.valueOf(k3.D((__NativeAlias_p_a0f149) obj));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q2 f17747c = K(new l9.l() { // from class: s.v2
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.u((f3.i) obj);
        }
    }, new l9.l() { // from class: s.w2
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.v((__NativeAlias_p_a0f149) obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final q2 f17748d = K(new l9.l() { // from class: s.x2
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.s((f3.k) obj);
        }
    }, new l9.l() { // from class: s.y2
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.t((q) obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final q2 f17749e = K(new l9.l() { // from class: s.z2
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.I((q1.k) obj);
        }
    }, new l9.l() { // from class: s.a3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.J((q) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final q2 f17750f = K(new l9.l() { // from class: s.b3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.E((q1.e) obj);
        }
    }, new l9.l() { // from class: s.c3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.F((q) obj);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final q2 f17751g = K(new l9.l() { // from class: s.d3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.y((f3.p) obj);
        }
    }, new l9.l() { // from class: s.e3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.z((q) obj);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final q2 f17752h = K(new l9.l() { // from class: s.f3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.A((f3.t) obj);
        }
    }, new l9.l() { // from class: s.g3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.B((q) obj);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final q2 f17753i = K(new l9.l() { // from class: s.h3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.G((q1.g) obj);
        }
    }, new l9.l() { // from class: s.i3
        @Override // l9.l
        public final Object m(Object obj) {
            return k3.H((s) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final q A(f3.t tVar) {
        return new q((int) (tVar.h() >> 32), (int) (tVar.h() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.t B(q qVar) {
        int iRound = Math.round(qVar.f());
        if (iRound < 0) {
            iRound = 0;
        }
        int iRound2 = Math.round(qVar.g());
        return f3.t.b(f3.t.c((((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L) | (((long) iRound) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final __NativeAlias_p_a0f149 C(int i10) {
        return new __NativeAlias_p_a0f149(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(__NativeAlias_p_a0f149 pVar) {
        return (int) pVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q E(q1.e eVar) {
        return new q(Float.intBitsToFloat((int) (eVar.t() >> 32)), Float.intBitsToFloat((int) (eVar.t() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.e F(q qVar) {
        float f10 = qVar.f();
        float fG = qVar.g();
        return q1.e.d(q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s G(q1.g gVar) {
        return new s(gVar.h(), gVar.k(), gVar.i(), gVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.g H(s sVar) {
        return new q1.g(sVar.f(), sVar.g(), sVar.h(), sVar.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q I(q1.k kVar) {
        return new q(Float.intBitsToFloat((int) (kVar.m() >> 32)), Float.intBitsToFloat((int) (kVar.m() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.k J(q qVar) {
        float f10 = qVar.f();
        float fG = qVar.g();
        return q1.k.c(q1.k.d((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L)));
    }

    public static final q2 K(l9.l lVar, l9.l lVar2) {
        return new r2(lVar, lVar2);
    }

    public static final q2 L(f3.i.a aVar) {
        return f17747c;
    }

    public static final q2 M(f3.k.a aVar) {
        return f17748d;
    }

    public static final q2 N(f3.p.a aVar) {
        return f17751g;
    }

    public static final q2 O(f3.t.a aVar) {
        return f17752h;
    }

    public static final q2 P(m9.m mVar) {
        return f17745a;
    }

    public static final q2 Q(m9.s sVar) {
        return f17746b;
    }

    public static final q2 R(q1.e.a aVar) {
        return f17750f;
    }

    public static final q2 S(q1.g.a aVar) {
        return f17753i;
    }

    public static final q2 T(q1.k.a aVar) {
        return f17749e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q s(f3.k kVar) {
        return new q(f3.k.d(kVar.h()), f3.k.e(kVar.h()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.k t(q qVar) {
        float fM = f3.i.m(qVar.f());
        float fM2 = f3.i.m(qVar.g());
        return f3.k.a(f3.k.b((((long) Float.floatToRawIntBits(fM)) << 32) | (((long) Float.floatToRawIntBits(fM2)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final __NativeAlias_p_a0f149 u(f3.i iVar) {
        return new __NativeAlias_p_a0f149(iVar.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.i v(__NativeAlias_p_a0f149 pVar) {
        return f3.i.i(f3.i.m(pVar.f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final __NativeAlias_p_a0f149 w(float f10) {
        return new __NativeAlias_p_a0f149(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float x(__NativeAlias_p_a0f149 pVar) {
        return pVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q y(f3.p pVar) {
        return new q(f3.p.g(pVar.m()), f3.p.h(pVar.m()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.p z(q qVar) {
        return f3.p.c(f3.p.d((((long) Math.round(qVar.f())) << 32) | (((long) Math.round(qVar.g())) & 4294967295L)));
    }
}
