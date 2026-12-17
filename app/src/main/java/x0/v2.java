package x0;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 implements u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f22918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f22919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f22920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.p f22921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f22922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f22923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f22924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicReference f22925h = new AtomicReference(w2.InitialPending);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p.a1 f22926i = p.b1.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f1.p f22927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w3 f22928k;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22929a;

        static {
            int[] iArr = new int[w2.values().length];
            try {
                iArr[w2.InitialPending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w2.RecomposePending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w2.Recomposing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w2.ApplyPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[w2.Applied.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[w2.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[w2.Invalid.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f22929a = iArr;
        }
    }

    public v2(d0 d0Var, a0 a0Var, u uVar, Set set, l9.p pVar, boolean z10, e eVar, Object obj) {
        this.f22918a = d0Var;
        this.f22919b = a0Var;
        this.f22920c = uVar;
        this.f22921d = pVar;
        this.f22922e = z10;
        this.f22923f = eVar;
        this.f22924g = obj;
        f1.p pVar2 = new f1.p();
        pVar2.r(set, uVar.K0());
        this.f22927j = pVar2;
        this.f22928k = new w3(eVar.a());
    }

    private final void c() {
        synchronized (this.f22924g) {
            try {
                w3 w3Var = this.f22928k;
                e eVar = this.f22923f;
                m9.t.c(eVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                w3Var.l(eVar, this.f22927j);
                this.f22927j.m();
                this.f22927j.n();
                this.f22927j.j();
                this.f22918a.T(null);
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                this.f22927j.j();
                this.f22918a.T(null);
                throw th;
            }
        }
    }

    private final void g() {
        w2 w2Var = w2.RecomposePending;
        w2 w2Var2 = w2.ApplyPending;
        if (s.e1.a(this.f22925h, w2Var, w2Var2)) {
            return;
        }
        a3.b("Unexpected state change from: " + w2Var + " to: " + w2Var2 + '.');
    }

    @Override // x0.u2
    public boolean a(h4 h4Var) {
        try {
            switch (a.f22929a[((w2) this.f22925h.get()).ordinal()]) {
                case 1:
                    if (this.f22922e) {
                        this.f22920c.z1();
                    }
                    try {
                        this.f22926i = this.f22919b.b(this.f22918a, h4Var, this.f22921d);
                        if (this.f22922e) {
                            this.f22920c.x0();
                        }
                        w2 w2Var = w2.InitialPending;
                        w2 w2Var2 = w2.RecomposePending;
                        if (!s.e1.a(this.f22925h, w2Var, w2Var2)) {
                            a3.b("Unexpected state change from: " + w2Var + " to: " + w2Var2 + '.');
                        }
                        if (this.f22926i.d()) {
                            g();
                        }
                        return b();
                    } catch (Throwable th) {
                        if (this.f22922e) {
                            this.f22920c.x0();
                        }
                        throw th;
                    }
                case 2:
                    w2 w2Var3 = w2.RecomposePending;
                    w2 w2Var4 = w2.Recomposing;
                    if (!s.e1.a(this.f22925h, w2Var3, w2Var4)) {
                        a3.b("Unexpected state change from: " + w2Var3 + " to: " + w2Var4 + '.');
                    }
                    try {
                        this.f22926i = this.f22919b.o(this.f22918a, h4Var, this.f22926i);
                        if (!s.e1.a(this.f22925h, w2Var4, w2Var3)) {
                            a3.b("Unexpected state change from: " + w2Var4 + " to: " + w2Var3 + '.');
                        }
                        if (this.f22926i.d()) {
                            g();
                        }
                        return b();
                    } catch (Throwable th2) {
                        w2 w2Var5 = w2.Recomposing;
                        w2 w2Var6 = w2.RecomposePending;
                        if (!s.e1.a(this.f22925h, w2Var5, w2Var6)) {
                            a3.b("Unexpected state change from: " + w2Var5 + " to: " + w2Var6 + '.');
                        }
                        throw th2;
                    }
                case 3:
                    y.u("Recursive call to resume()");
                    throw new y8.k();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new y8.t();
            }
        } catch (Exception e10) {
            this.f22925h.set(w2.Invalid);
            throw v2.<RuntimeException>__r971Rethrow(e10);
        }
    }

    @Override // x0.u2
    public void apply() {
        try {
            switch (a.f22929a[((w2) this.f22925h.get()).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    c();
                    w2 w2Var = w2.ApplyPending;
                    w2 w2Var2 = w2.Applied;
                    if (s.e1.a(this.f22925h, w2Var, w2Var2)) {
                        return;
                    }
                    a3.b("Unexpected state change from: " + w2Var + " to: " + w2Var2 + '.');
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new y8.t();
            }
        } catch (Exception e10) {
            this.f22925h.set(w2.Invalid);
            throw v2.<RuntimeException>__r971Rethrow(e10);
        }
    }

    @Override // x0.u2
    public boolean b() {
        return ((w2) this.f22925h.get()).compareTo(w2.ApplyPending) >= 0;
    }

    @Override // x0.u2
    public void cancel() {
        this.f22925h.set(w2.Cancelled);
        p.a1 a1VarO = this.f22927j.o();
        this.f22927j.j();
        this.f22918a.T(a1VarO);
    }

    public final w3 d() {
        return this.f22928k;
    }

    public final f1.p e() {
        return this.f22927j;
    }

    public final boolean f() {
        return this.f22925h.get() == w2.Recomposing;
    }

    public final void h() {
        Object obj = this.f22925h.get();
        w2 w2Var = w2.RecomposePending;
        if (obj == w2Var) {
            return;
        }
        w2 w2Var2 = w2.ApplyPending;
        if (s.e1.a(this.f22925h, w2Var2, w2Var)) {
            return;
        }
        a3.b("Unexpected state change from: " + w2Var2 + " to: " + w2Var + '.');
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> T __r971Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
