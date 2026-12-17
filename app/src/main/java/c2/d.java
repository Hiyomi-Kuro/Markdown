package c2;

import f3.a0;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;
import k1.i;
import k1.n;
import kotlin.jvm.internal.IntCompanionObject;
import m9.v;
import oc.j0;
import oc.k0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n.c implements __NativeAlias_n2_bf2635, c2.b {
    private c2.b D;
    private c2.c E;
    private d F;
    private final Object G;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        final d v;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        long f6994s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        long f6995t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f6996u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f6998w;

        a(d dVar, c9.e eVar) {
            super(eVar);
            this.v = dVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f6996u = obj;
            this.f6998w |= IntCompanionObject.MIN_VALUE;
            return this.v.r1(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        final d u;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        long f6999s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f7000t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f7002v;

        b(d dVar, c9.e eVar) {
            super(eVar);
            this.u = dVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f7000t = obj;
            this.f7002v |= IntCompanionObject.MIN_VALUE;
            return this.u.S(0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.a {
        final d q;

        c(d dVar) {
            super(0);
            this.q = dVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j0 b() {
            return this.q.f2();
        }
    }

    public d(c2.b bVar, c2.c cVar) {
        this.D = bVar;
        this.E = cVar == null ? new c2.c() : cVar;
        this.G = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j0 f2() {
        j0 j0VarF2;
        if (!i.f13131m) {
            d dVarH2 = h2();
            if (dVarH2 != null && (j0VarF2 = dVarH2.f2()) != null) {
                return j0VarF2;
            }
            j0 j0VarH = this.E.h();
            if (j0VarH != null) {
                return j0VarH;
            }
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        d dVarH3 = h2();
        j0 j0VarF3 = dVarH3 != null ? dVarH3.f2() : null;
        if (j0VarF3 != null && k0.h(j0VarF3)) {
            return j0VarF3;
        }
        j0 j0VarH2 = this.E.h();
        if (j0VarH2 != null) {
            return j0VarH2;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    private final c2.b g2() {
        if (I1()) {
            return h2();
        }
        return null;
    }

    private final void i2() {
        if (this.E.f() == this) {
            this.E.k(null);
        }
    }

    private final void j2() {
        this.E.k(this);
        this.E.j(null);
        this.F = null;
        this.E.i(new c(this));
        this.E.l(B1());
    }

    @Override // c2.b
    public long I0(long j10, int i10) {
        c2.b bVarG2 = g2();
        long jI0 = bVarG2 != null ? bVarG2.I0(j10, i10) : q1.e.f16606b.c();
        return q1.e.q(jI0, this.D.I0(q1.e.p(j10, jI0), i10));
    }

    @Override // k1.n.c
    public void L1() {
        j2();
    }

    @Override // k1.n.c
    public void N1() {
        d dVar = (d) e.b(this);
        this.F = dVar;
        this.E.j(dVar);
        i2();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r11 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        if (r11 == r1) goto L26;
     */
    @Override // c2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object S(long j10, c9.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f7002v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f7002v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(this, eVar);
            }
        } else {
            bVar = new b(this, eVar);
        }
        Object objS = bVar.f7000t;
        Object objF = d9.b.f();
        long delegatedBound;
        int state = bVar.f7002v;
        if (state == 0) {
            y.b(objS);
            c2.b firstDelegate = g2();
            if (firstDelegate != null) {
                bVar.f6999s = j10;
                bVar.f7002v = 1;
                objS = firstDelegate.S(j10, bVar);
                if (objS == objF) {
                    return objF;
                }
                delegatedBound = ((a0) objS).n();
            } else {
                delegatedBound = a0.f9982b.a();
            }
        } else if (state == 1) {
            j10 = bVar.f6999s;
            y.b(objS);
            delegatedBound = ((a0) objS).n();
        } else if (state == 2) {
            delegatedBound = bVar.f6999s;
            y.b(objS);
            return a0.b(a0.l(delegatedBound, ((a0) objS).n()));
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bVar.f6999s = delegatedBound;
        bVar.f7002v = 2;
        objS = this.D.S(a0.k(j10, delegatedBound), bVar);
        if (objS == objF) {
            return objF;
        }
        return a0.b(a0.l(delegatedBound, ((a0) objS).n()));
    }
    @Override // j2.n2
    public Object T() {
        return this.G;
    }

    public final d h2() {
        if (I1()) {
            return (d) o2.b(this);
        }
        return null;
    }

    @Override // c2.b
    public long l1(long j10, long j11, int i10) {
        long jL1 = this.D.l1(j10, j11, i10);
        c2.b bVarG2 = g2();
        return q1.e.q(jL1, bVarG2 != null ? bVarG2.l1(q1.e.q(j10, jL1), q1.e.p(j11, jL1), i10) : q1.e.f16606b.c());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // c2.b
    public Object r1(long j10, long j11, c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f6998w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f6998w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        a aVar2 = aVar;
        Object objR1 = aVar2.f6996u;
        Object objF = d9.b.f();
        long inputStart;
        long inputEnd;
        int state = aVar2.f6998w;
        if (state == 0) {
            y.b(objR1);
            aVar2.f6994s = j10;
            aVar2.f6995t = j11;
            aVar2.f6998w = 1;
            objR1 = this.D.r1(j10, j11, aVar2);
            if (objR1 == objF) {
                return objF;
            }
            inputStart = j10;
            inputEnd = j11;
        } else if (state == 1) {
            inputEnd = aVar2.f6995t;
            inputStart = aVar2.f6994s;
            y.b(objR1);
        } else if (state == 2) {
            long delegatedBound = aVar2.f6994s;
            y.b(objR1);
            return a0.b(a0.l(delegatedBound, ((a0) objR1).n()));
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long delegatedBound = ((a0) objR1).n();
        c2.b nextDelegate = I1() ? g2() : this.F;
        long finalBound;
        if (nextDelegate != null) {
            long jL = a0.l(inputStart, delegatedBound);
            long jK = a0.k(inputEnd, delegatedBound);
            aVar2.f6994s = delegatedBound;
            aVar2.f6998w = 2;
            objR1 = nextDelegate.r1(jL, jK, aVar2);
            if (objR1 == objF) {
                return objF;
            }
            finalBound = ((a0) objR1).n();
        } else {
            finalBound = a0.f9982b.a();
        }
        return a0.b(a0.l(delegatedBound, finalBound));
    }
}
