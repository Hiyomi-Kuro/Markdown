package d2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.t4;
import java.util.Spliterator;
import j2.__NativeAlias_z1_bf2635;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import oc.q1;
import q1.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends k1.n.c implements s0, k0, f3.e {
    private Object D;
    private Object E;
    private Object[] F;
    private l9.p G;
    private PointerInputEventHandler H;
    private q1 I;
    private r J = q0.b();
    private final z0.c K;
    private final Object L;
    private final z0.c M;
    private r N;
    private long O;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a implements d2.c, f3.e, c9.e {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final /* synthetic */ t0 f9149p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c9.e f9150q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private oc.m f9151r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private t f9152s = t.Main;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final c9.i f9153t = c9.j.f7120p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f9159t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ long f9160u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ a f9161v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(long j10, a aVar, c9.e eVar) {
                super(2, eVar);
                this.f9160u = j10;
                this.f9161v = aVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(oc.j0 j0Var, c9.e eVar) {
                return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return D((oc.j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new b(this.f9160u, this.f9161v, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f9159t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    this.f9159t = 1;
                    obj = oc.t0.b(this.f9160u - 8, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else if (i10 == 1) {
                    y8.y.b(obj);
                } else if (i10 == 2) {
                    y8.y.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (i10 != 2) {
                    this.f9159t = 2;
                    obj = oc.t0.b(8, this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                oc.m mVar = this.f9161v.f9151r;
                if (mVar != null) {
                    y8.x.a aVar = y8.x.f23732q;
                    mVar.o(y8.x.b(y8.y.a(new u(this.f9160u))));
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class c extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            /* synthetic */ Object f9162s;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f9164u;

            final a t;

            c(a owner, c9.e eVar) {
                super(eVar);
                this.t = owner;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f9162s = obj;
                this.f9164u |= IntCompanionObject.MIN_VALUE;
                return this.t.o0(0L, null, this);
            }
        }

        public a(c9.e eVar) {
            this.f9149p = t0.this;
            this.f9150q = eVar;
        }

        @Override // f3.e
        public float A0(int i10) {
            return this.f9149p.A0(i10);
        }

        @Override // f3.e
        public float C0(float f10) {
            return this.f9149p.C0(f10);
        }

        public final void L(Throwable th) {
            oc.m mVar = this.f9151r;
            if (mVar != null) {
                mVar.Q(th);
            }
            this.f9151r = null;
        }

        @Override // f3.n
        public float L0() {
            return this.f9149p.L0();
        }

        public final void M(r rVar, t tVar) {
            oc.m mVar;
            if (tVar != this.f9152s || (mVar = this.f9151r) == null) {
                return;
            }
            this.f9151r = null;
            mVar.o(y8.x.b(rVar));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [oc.q1] */
        /* JADX WARN: Type inference failed for: r11v3, types: [oc.q1] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r13v0, types: [l9.p] */
        @Override // d2.c
        public Object Q0(long j10, l9.p pVar, c9.e eVar) {
            t0$a$a c0146a;
            oc.m mVar;
            if (eVar instanceof t0$a$a) {
                c0146a = (t0$a$a) eVar;
                int i10 = c0146a.f9158v;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    c0146a.f9158v = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    c0146a = new t0$a$a(this, eVar);
                }
            } else {
                c0146a = new t0$a$a(this, eVar);
            }
            Object objU = c0146a.f9156t;
            Object objF = d9.b.f();
            int i11 = c0146a.f9158v;
            if (i11 == 0) {
                y8.y.b(objU);
                if (j10 <= 0 && (mVar = this.f9151r) != null) {
                    y8.x.a aVar = y8.x.f23732q;
                    mVar.o(y8.x.b(y8.y.a(new u(j10))));
                }
                q1 q1VarD = oc.i.d(t0.this.B1(), null, null, new b(j10, this, null), 3, null);
                c0146a.f9155s = q1VarD;
                c0146a.f9158v = 1;
                try {
                    objU = pVar.u(this, c0146a);
                } catch (Throwable th) {
                    q1VarD.d(d2.d.f9052p);
                    throw th;
                }
                if (objU == objF) {
                    return objF;
                }
                q1VarD.d(d2.d.f9052p);
                return objU;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q1 q1Var = (q1) c0146a.f9155s;
            try {
                y8.y.b(objU);
            } catch (Throwable th) {
                q1Var.d(d2.d.f9052p);
                throw th;
            }
            q1Var.d(d2.d.f9052p);
            return objU;
        }

        @Override // f3.e
        public float R0(float f10) {
            return this.f9149p.R0(f10);
        }

        @Override // d2.c
        public r V() {
            return t0.this.J;
        }

        @Override // d2.c
        public long V0() {
            return t0.this.V0();
        }

        @Override // f3.n
        public long Z(float f10) {
            return this.f9149p.Z(f10);
        }

        @Override // d2.c
        public long a() {
            return t0.this.O;
        }

        @Override // f3.e
        public long a0(long j10) {
            return this.f9149p.a0(j10);
        }

        @Override // f3.e
        public int b1(float f10) {
            return this.f9149p.b1(f10);
        }

        @Override // c9.e
        public c9.i getContext() {
            return this.f9153t;
        }

        @Override // f3.e
        public float getDensity() {
            return this.f9149p.getDensity();
        }

        @Override // d2.c
        public t4 getViewConfiguration() {
            return t0.this.getViewConfiguration();
        }

        @Override // f3.n
        public float j0(long j10) {
            return this.f9149p.j0(j10);
        }

        @Override // d2.c
        public Object j1(t tVar, c9.e eVar) {
            oc.n nVar = new oc.n(d9.b.c(eVar), 1);
            nVar.C();
            this.f9152s = tVar;
            this.f9151r = nVar;
            Object objV = nVar.v();
            if (objV == d9.b.f()) {
                e9.h.c(eVar);
            }
            return objV;
        }

        @Override // f3.e
        public long k1(long j10) {
            return this.f9149p.k1(j10);
        }

        @Override // c9.e
        public void o(Object obj) {
            Object obj2 = t0.this.L;
            t0 t0Var = t0.this;
            synchronized (obj2) {
                t0Var.K.r(this);
                y8.n0 n0Var = y8.n0.f23721a;
            }
            this.f9150q.o(obj);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // d2.c
        public Object o0(long j10, l9.p pVar, c9.e eVar) {
            c cVar;
            if (eVar instanceof c) {
                cVar = (c) eVar;
                int i10 = cVar.f9164u;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    cVar.f9164u = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    cVar = new c(this, eVar);
                }
            } else {
                cVar = new c(this, eVar);
            }
            Object obj = cVar.f9162s;
            Object objF = d9.b.f();
            int i11 = cVar.f9164u;
            try {
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    return obj;
                }
                y8.y.b(obj);
                cVar.f9164u = 1;
                Object objQ0 = Q0(j10, pVar, cVar);
                return objQ0 == objF ? objF : objQ0;
            } catch (u unused) {
                return null;
            }
        }

        @Override // f3.e
        public float o1(long j10) {
            return this.f9149p.o1(j10);
        }

        @Override // f3.e
        public long v0(float f10) {
            return this.f9149p.v0(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9165a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9165a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ a f9166q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a aVar) {
            super(1);
            this.f9166q = aVar;
        }

        public final void a(Throwable th) {
            this.f9166q.L(th);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f9167t;

        final t0 u;

        d(t0 outer, c9.e eVar) {
            super(2, eVar);
            this.u = outer;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new d(this.u, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r5.u(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        
            return r0;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f9167t;
            if (i10 == 0) {
                y8.y.b(obj);
                if (this.u.G != null) {
                    l9.p pVar = this.u.G;
                    m9.t.b(pVar);
                    t0 t0Var = this.u;
                    this.f9167t = 1;
                } else {
                    PointerInputEventHandler pointerInputEventHandlerK2 = this.u.k2();
                    t0 t0Var2 = this.u;
                    this.f9167t = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    public t0(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.D = obj;
        this.E = obj2;
        this.F = objArr;
        this.H = pointerInputEventHandler;
        z0.c cVar = new z0.c(new a[16], 0);
        this.K = cVar;
        this.L = cVar;
        this.M = new z0.c(new a[16], 0);
        this.O = f3.t.f10015b.a();
    }

    private final void j2(r rVar, t tVar) {
        synchronized (this.L) {
            z0.c cVar = this.M;
            cVar.h(cVar.n(), this.K);
        }
        try {
            int i10 = b.f9165a[tVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                z0.c cVar2 = this.M;
                Object[] objArr = cVar2.f24249p;
                int iN = cVar2.n();
                for (int i11 = 0; i11 < iN; i11++) {
                    ((a) objArr[i11]).M(rVar, tVar);
                }
            } else {
                if (i10 != 3) {
                    throw new y8.t();
                }
                z0.c cVar3 = this.M;
                int iN2 = cVar3.n() - 1;
                Object[] objArr2 = cVar3.f24249p;
                if (iN2 < objArr2.length) {
                    while (iN2 >= 0) {
                        ((a) objArr2[iN2]).M(rVar, tVar);
                        iN2--;
                    }
                }
            }
            this.M.k();
        } catch (Throwable th) {
            this.M.k();
            throw th;
        }
    }

    @Override // f3.e
    public /* synthetic */ float A0(int i10) {
        return f3.d.c(this, i10);
    }

    @Override // f3.e
    public /* synthetic */ float C0(float f10) {
        return f3.d.b(this, f10);
    }

    @Override // f3.n
    public float L0() {
        return j2.l.p(this).R().L0();
    }

    @Override // k1.n.c
    public void M1() {
        x1();
    }

    @Override // k1.n.c
    public void N1() {
        x1();
        super.N1();
    }

    @Override // f3.e
    public /* synthetic */ float R0(float f10) {
        return f3.d.f(this, f10);
    }

    public long V0() {
        long jK1 = k1(getViewConfiguration().e());
        long jA = a();
        return k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jK1 >> 32)) - ((int) (jA >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jK1 & 4294967295L)) - ((int) (jA & 4294967295L))) / 2.0f)) & 4294967295L));
    }

    @Override // j2.a2
    public /* synthetic */ long W() {
        return __NativeAlias_z1_bf2635.a(this);
    }

    @Override // f3.n
    public /* synthetic */ long Z(float f10) {
        return f3.m.b(this, f10);
    }

    public long a() {
        return this.O;
    }

    @Override // f3.e
    public /* synthetic */ long a0(long j10) {
        return f3.d.d(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ int b1(float f10) {
        return f3.d.a(this, f10);
    }

    @Override // d2.k0
    public Object d0(l9.p pVar, c9.e eVar) {
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        a aVar = new a(nVar);
        synchronized (this.L) {
            this.K.b(aVar);
            c9.e eVarA = c9.g.a(pVar, aVar, aVar);
            y8.x.a aVar2 = y8.x.f23732q;
            eVarA.o(y8.x.b(y8.n0.f23721a));
        }
        nVar.h(new c(aVar));
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV;
    }

    @Override // f3.e
    public float getDensity() {
        return j2.l.p(this).R().getDensity();
    }

    @Override // d2.k0
    public t4 getViewConfiguration() {
        return j2.l.p(this).D0();
    }

    @Override // j2.a2
    public /* synthetic */ boolean i1() {
        return __NativeAlias_z1_bf2635.e(this);
    }

    @Override // f3.n
    public /* synthetic */ float j0(long j10) {
        return f3.m.a(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ long k1(long j10) {
        return f3.d.g(this, j10);
    }

    public PointerInputEventHandler k2() {
        return this.H;
    }

    @Override // j2.a2
    public void l0(r rVar, t tVar, long j10) {
        this.O = j10;
        if (tVar == t.Initial) {
            this.J = rVar;
        }
        if (this.I == null) {
            this.I = oc.i.d(B1(), null, oc.l0.UNDISPATCHED, new d(this, null), 1, null);
        }
        j2(rVar, tVar);
        List listC = rVar.c();
        int size = listC.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            } else if (!s.d((d0) listC.get(i10))) {
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            rVar = null;
        }
        this.N = rVar;
    }

    public final void l2(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        boolean z10 = !m9.t.a(this.D, obj);
        this.D = obj;
        if (!m9.t.a(this.E, obj2)) {
            z10 = true;
        }
        this.E = obj2;
        Object[] objArr2 = this.F;
        if (objArr2 != null && objArr == null) {
            z10 = true;
        }
        if (objArr2 == null && objArr != null) {
            z10 = true;
        }
        if (objArr2 != null && objArr != null && !Arrays.equals(objArr, objArr2)) {
            z10 = true;
        }
        this.F = objArr;
        if (k2().getClass() == pointerInputEventHandler.getClass() ? z10 : true) {
            x1();
        }
        this.H = pointerInputEventHandler;
    }

    @Override // j2.a2
    public void m1() {
        x1();
    }

    @Override // f3.e
    public /* synthetic */ float o1(long j10) {
        return f3.d.e(this, j10);
    }

    @Override // j2.a2
    public void s0() {
        r rVar = this.N;
        if (rVar == null) {
            return;
        }
        List listC = rVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((d0) listC.get(i10)).i()) {
                List listC2 = rVar.c();
                ArrayList arrayList = new ArrayList(listC2.size());
                int size2 = listC2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    d0 d0Var = (d0) listC2.get(i11);
                    long jF = d0Var.f();
                    long jH = d0Var.h();
                    arrayList.add(new d0(jF, d0Var.o(), jH, false, d0Var.j(), d0Var.o(), d0Var.h(), d0Var.i(), d0Var.i(), d0Var.n(), 0L, Spliterator.IMMUTABLE, (m9.k) null));
                }
                r rVar2 = new r(arrayList);
                this.J = rVar2;
                j2(rVar2, t.Initial);
                j2(rVar2, t.Main);
                j2(rVar2, t.Final);
                this.N = null;
                return;
            }
        }
    }

    @Override // f3.e
    public /* synthetic */ long v0(float f10) {
        return f3.d.h(this, f10);
    }

    @Override // d2.s0
    public void x1() {
        q1 q1Var = this.I;
        if (q1Var != null) {
            q1Var.d(new j0());
            this.I = null;
        }
    }

    @Override // j2.a2
    public /* synthetic */ boolean z0() {
        return __NativeAlias_z1_bf2635.b(this);
    }
}
