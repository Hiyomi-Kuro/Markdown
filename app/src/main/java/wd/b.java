package wd;

import android.util.Log;
import androidx.lifecycle.q0;
import androidx.lifecycle.r0;
import e9.l;
import e9.m;
import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import m9.k;
import m9.t;
import oc.j0;
import rc.q;
import rc.u;
import rc.w;
import x0.g2;
import y8.n0;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends q0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f22478g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f22479h = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final nd.a f22480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g2 f22481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g2 f22482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f22483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f22484f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: wd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0383b {

        /* JADX INFO: renamed from: wd.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements InterfaceC0383b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f22485a = new a();

            private a() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return 1905339141;
            }

            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: wd.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0384b implements InterfaceC0383b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0384b f22486a = new C0384b();

            private C0384b() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C0384b);
            }

            public int hashCode() {
                return -1043836106;
            }

            public String toString() {
                return "Finish";
            }
        }

        /* JADX INFO: renamed from: wd.b$b$c */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c implements InterfaceC0383b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f22487a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final hd.b.Loaded f22488b;

            public c(int i10, hd.b.Loaded cVar) {
                t.e(cVar, "widgetState");
                this.f22487a = i10;
                this.f22488b = cVar;
            }

            public final int a() {
                return this.f22487a;
            }

            public final hd.b.Loaded b() {
                return this.f22488b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return this.f22487a == cVar.f22487a && t.a(this.f22488b, cVar.f22488b);
            }

            public int hashCode() {
                return (this.f22487a * 31) + this.f22488b.hashCode();
            }

            public String toString() {
                return "SaveToAppWidget(appwidgetId=" + this.f22487a + ", widgetState=" + this.f22488b + ")";
            }
        }

        /* JADX INFO: renamed from: wd.b$b$d */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class d implements InterfaceC0383b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f22489a = new d();

            private d() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof d);
            }

            public int hashCode() {
                return -1771815093;
            }

            public String toString() {
                return "SaveToQsTile";
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface c {
        b a(d dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface d {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final kd.g f22490a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final kd.a f22491b;

            public a(kd.g gVar, kd.a aVar) {
                t.e(gVar, "quickActionKind");
                t.e(aVar, "entrypointSurfaceKey");
                this.f22490a = gVar;
                this.f22491b = aVar;
            }

            public final kd.a a() {
                return this.f22491b;
            }

            public final kd.g b() {
                return this.f22490a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f22490a == aVar.f22490a && t.a(this.f22491b, aVar.f22491b);
            }

            public int hashCode() {
                return (this.f22490a.hashCode() * 31) + this.f22491b.hashCode();
            }

            public String toString() {
                return "Data(quickActionKind=" + this.f22490a + ", entrypointSurfaceKey=" + this.f22491b + ")";
            }
        }

        /* JADX INFO: renamed from: wd.b$d$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0385b implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0385b f22492a = new C0385b();

            private C0385b() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C0385b);
            }

            public int hashCode() {
                return -874900630;
            }

            public String toString() {
                return "Error";
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m implements p {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ b u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22493t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Throwable f22495v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b bVar, Throwable th, c9.e eVar) {
            super(2, eVar);
            this.u = bVar;
            this.f22495v = th;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new e(this.u, this.f22495v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object obj2;
            Object objF = d9.b.f();
            int i10 = this.f22493t;
            if (i10 == 0) {
                y.b(obj);
                q qVar = this.u.f22483e;
                Throwable th = this.f22495v;
                if (th != null) {
                    obj2 = InterfaceC0383b.a.f22485a;
                    Log.e("SetupQuickActionViewMdl", "Failed to save", th);
                } else {
                    obj2 = InterfaceC0383b.C0384b.f22486a;
                }
                this.f22493t = 1;
                if (qVar.c(obj2, this) == objF) {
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
    static final class f extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f22496s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f22497t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f22498u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f22499v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f22501x;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ b w;

        f(b bVar, c9.e eVar) {
            super(eVar);
            this.w = bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f22499v = obj;
            this.f22501x |= IntCompanionObject.MIN_VALUE;
            return this.w.l(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m implements p {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ b u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22502t;

        g(b bVar, c9.e eVar) {
            super(2, eVar);
            this.u = bVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((g) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new g(this.u, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f22502t;
            if (i10 == 0) {
                y.b(obj);
                q qVar = this.u.f22483e;
                InterfaceC0383b.C0384b c0384b = InterfaceC0383b.C0384b.f22486a;
                this.f22502t = 1;
                if (qVar.c(c0384b, this) == objF) {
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
    static final class h extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f22504t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f22505u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f22506v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f22507w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ kd.a f22508x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ kd.b f22509y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ b f22510z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(kd.a aVar, kd.b bVar, b bVar2, c9.e eVar) {
            super(2, eVar);
            this.f22508x = aVar;
            this.f22509y = bVar;
            this.f22510z = bVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String F() {
            return "Not supported";
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((h) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new h(this.f22508x, this.f22509y, this.f22510z, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
        
            if (r7.c(r2, r6) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00cc, code lost:
        
            if (r1.c(r4, r6) == r0) goto L36;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object objB;
            Object objF = d9.b.f();
            int i10 = this.f22507w;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                    } else if (i10 == 2) {
                        y.b(obj);
                        objB = x.b(n0.f23721a);
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    y.b(obj);
                    return n0.f23721a;
                }
                y.b(obj);
                kd.a aVar = this.f22508x;
                if (aVar instanceof kd.a.AppWidget) {
                    InterfaceC0383b.c cVar = new InterfaceC0383b.c(((kd.a.AppWidget) this.f22508x).getWidgetId(), ld.a.b(this.f22509y));
                    q qVar = this.f22510z.f22483e;
                    this.f22504t = cVar;
                    this.f22505u = l.a(cVar);
                    this.f22506v = 0;
                    this.f22507w = 1;
                } else {
                    if (!(aVar instanceof kd.a.QsTile)) {
                        if (aVar instanceof kd.a.Shortcut) {
                            throw new IllegalStateException(new l9.a() { // from class: wd.c
                                @Override // l9.a
                                public final Object b() {
                                    return b.h.F();
                                }
                            }.toString());
                        }
                        throw new y8.t();
                    }
                    kd.f quickActionConfig = new kd.f(this.f22508x, this.f22509y);
                    b bVar = this.f22510z;
                    x.a aVar2 = x.f23732q;
                    nd.a aVar3 = bVar.f22480b;
                    this.f22504t = l.a(quickActionConfig);
                    this.f22506v = 0;
                    this.f22507w = 2;
                    if (aVar3.c(quickActionConfig, this) != objF) {
                        objB = x.b(n0.f23721a);
                    }
                }
                return objF;
            } catch (Throwable th) {
                x.a aVar4 = x.f23732q;
                objB = x.b(y.a(th));
            }
            x xVarA = x.a(objB);
            b bVar2 = this.f22510z;
            Object objJ = xVarA.j();
            Throwable thE = x.e(objJ);
            if (thE != null) {
                bVar2.h(thE);
            } else {
                q qVar2 = bVar2.f22483e;
                InterfaceC0383b.d dVar = InterfaceC0383b.d.f22489a;
                this.f22504t = xVarA;
                this.f22505u = l.a(objJ);
                this.f22506v = 0;
                this.f22507w = 3;
            }
            return n0.f23721a;
        }
    }

    public b(nd.a aVar, d dVar) {
        Object cVar;
        t.e(aVar, "entrypointConfigRepository");
        t.e(dVar, "initParams");
        this.f22480b = aVar;
        this.f22481c = x0.a5.f(Boolean.FALSE, x0.a5.n());
        if (dVar instanceof d.a) {
            d.a aVar2 = (d.a) dVar;
            cVar = new wd.a.c(aVar2.b(), aVar2.a());
        } else {
            if (!t.a(dVar, d.C0385b.f22492a)) {
                throw new y8.t();
            }
            cVar = wd.a.C0382a.f22473a;
        }
        this.f22482d = x0.a5.f(cVar, x0.a5.n());
        q qVarB = w.b(0, 0, null, 7, null);
        this.f22483e = qVarB;
        this.f22484f = qVarB;
    }

    private final void q(boolean z10) {
        this.f22481c.setValue(Boolean.valueOf(z10));
    }

    private final void r(wd.a aVar) {
        this.f22482d.setValue(aVar);
    }

    public final void h(Throwable th) {
        q(false);
        oc.k.d(r0.a(this), null, null, new e(this, th, null), 3, null);
    }

    public final u i() {
        return this.f22484f;
    }

    public final wd.a j() {
        return (wd.a) this.f22482d.getValue();
    }

    public final boolean k() {
        return ((Boolean) this.f22481c.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(c9.e eVar) {
        f fVar;
        Throwable th;
        kd.a aVar;
        kd.g gVar;
        kd.f quickActionConfig;
        kd.b bVarC;
        if (eVar instanceof f) {
            fVar = (f) eVar;
            int i10 = fVar.f22501x;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                fVar.f22501x = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                fVar = new f(this, eVar);
            }
        } else {
            fVar = new f(this, eVar);
        }
        Object objB = fVar.f22499v;
        Object objF = d9.b.f();
        int i11 = fVar.f22501x;
        if (i11 == 0) {
            y.b(objB);
            wd.a aVarJ = j();
            if (!(aVarJ instanceof wd.a.c)) {
                return n0.f23721a;
            }
            wd.a.c cVar = (wd.a.c) aVarJ;
            kd.g gVarB = cVar.b();
            kd.a aVarA = cVar.a();
            if (gVarB == kd.g.OPEN_APP) {
                return n0.f23721a;
            }
            try {
                nd.a aVar2 = this.f22480b;
                fVar.f22496s = l.a(aVarJ);
                fVar.f22497t = gVarB;
                fVar.f22498u = aVarA;
                fVar.f22501x = 1;
                objB = aVar2.b(aVarA, fVar);
                if (objB == objF) {
                    return objF;
                }
                aVar = aVarA;
                gVar = gVarB;
            } catch (Throwable th2) {
                th = th2;
                aVar = aVarA;
                gVar = gVarB;
                Log.e("SetupQuickActionViewMdl", "Failed to load quick action config", th);
                quickActionConfig = null;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kd.a) fVar.f22498u;
            gVar = (kd.g) fVar.f22497t;
            try {
                y.b(objB);
            } catch (Throwable th3) {
                th = th3;
                Log.e("SetupQuickActionViewMdl", "Failed to load quick action config", th);
                quickActionConfig = null;
            }
        }
        quickActionConfig = (kd.f) objB;
        if (quickActionConfig == null || (bVarC = quickActionConfig.getQuickAction()) == null) {
            bVarC = ld.b.c(gVar, null, null, null, 7, null);
        }
        r(new wd.a.b(bVarC, aVar));
        return n0.f23721a;
    }

    public final void m(hd.b bVar) {
        kd.b bVarB;
        t.e(bVar, "widgetState");
        wd.a aVarJ = j();
        if (aVarJ instanceof wd.a.c) {
            if (t.a(bVar, hd.b.a.INSTANCE)) {
                bVarB = ld.b.c(((wd.a.c) aVarJ).b(), null, null, null, 7, null);
            } else {
                if (!(bVar instanceof hd.b.Loaded)) {
                    throw new y8.t();
                }
                hd.b.Loaded cVar = (hd.b.Loaded) bVar;
                bVarB = ld.b.b(kd.g.f13518p.a(cVar.getQuickAction()), cVar.getVaultName(), cVar.getFileOrPath(), cVar.getQuery());
            }
            r(new wd.a.b(bVarB, ((wd.a.c) aVarJ).a()));
        }
    }

    public final void n() {
        if (k()) {
            return;
        }
        oc.k.d(r0.a(this), null, null, new g(this, null), 3, null);
    }

    public final void o() {
        if (k()) {
            return;
        }
        wd.a aVarJ = j();
        if (aVarJ instanceof wd.a.b) {
            q(true);
            wd.a.b bVar = (wd.a.b) aVarJ;
            kd.b bVarB = bVar.b();
            oc.k.d(r0.a(this), null, null, new h(bVar.a(), bVarB, this, null), 3, null);
        }
    }

    public final void p(kd.b bVar) {
        t.e(bVar, "quickAction");
        wd.a aVarJ = j();
        if (aVarJ instanceof wd.a.b) {
            r(new wd.a.b(bVar, ((wd.a.b) aVarJ).a()));
        }
    }
}
