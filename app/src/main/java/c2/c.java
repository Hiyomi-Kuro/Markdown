package c2;

import f3.a0;
import kotlin.jvm.internal.IntCompanionObject;
import m9.v;
import oc.j0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f6983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f6984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l9.a f6985c = new a(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j0 f6986d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {
        final c q;

        a(c cVar) {
            super(0);
            this.q = cVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j0 b() {
            return this.q.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        final c t;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f6988s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f6990u;

        b(c cVar, c9.e eVar) {
            super(eVar);
            this.t = cVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f6988s = obj;
            this.f6990u |= IntCompanionObject.MIN_VALUE;
            return this.t.a(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: c2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0113c extends e9.d {

        final c t;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f6991s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f6993u;

        C0113c(c cVar, c9.e eVar) {
            super(eVar);
            this.t = cVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f6991s = obj;
            this.f6993u |= IntCompanionObject.MIN_VALUE;
            return this.t.c(0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r12 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r12 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j10, long j11, c9.e eVar) {
        b bVar;
        long jA;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f6990u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f6990u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(this, eVar);
            }
        } else {
            bVar = new b(this, eVar);
        }
        b bVar2 = bVar;
        Object objR1 = bVar2.f6988s;
        Object objF = d9.b.f();
        int i11 = bVar2.f6990u;
        if (i11 == 0) {
            y.b(objR1);
            if (g() == null) {
                d dVar = this.f6984b;
                if (dVar != null) {
                    bVar2.f6990u = 1;
                    objR1 = dVar.r1(j10, j11, bVar2);
                    if (objR1 == objF) {
                        return objF;
                    }
                    jA = ((a0) objR1).n();
                } else {
                    jA = a0.f9982b.a();
                }
            } else {
                c2.b bVarG = g();
                if (bVarG != null) {
                    bVar2.f6990u = 2;
                    objR1 = bVarG.r1(j10, j11, bVar2);
                    if (objR1 == objF) {
                        return objF;
                    }
                    jA = ((a0) objR1).n();
                } else {
                    jA = a0.f9982b.a();
                }
            }
        } else if (i11 == 1) {
            y.b(objR1);
            jA = ((a0) objR1).n();
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(objR1);
            jA = ((a0) objR1).n();
        }
        return a0.b(jA);
    }

    public final long b(long j10, long j11, int i10) {
        c2.b bVarG = g();
        return bVarG != null ? bVarG.l1(j10, j11, i10) : q1.e.f16606b.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j10, c9.e eVar) {
        C0113c c0113c;
        long jA;
        if (eVar instanceof C0113c) {
            c0113c = (C0113c) eVar;
            int i10 = c0113c.f6993u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                c0113c.f6993u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                c0113c = new C0113c(this, eVar);
            }
        } else {
            c0113c = new C0113c(this, eVar);
        }
        Object objS = c0113c.f6991s;
        Object objF = d9.b.f();
        int i11 = c0113c.f6993u;
        if (i11 == 0) {
            y.b(objS);
            c2.b bVarG = g();
            if (bVarG != null) {
                c0113c.f6993u = 1;
                objS = bVarG.S(j10, c0113c);
                if (objS == objF) {
                    return objF;
                }
                jA = ((a0) objS).n();
            } else {
                jA = a0.f9982b.a();
            }
            return a0.b(jA);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        y.b(objS);
        jA = ((a0) objS).n();
        return a0.b(jA);
    }

    public final long d(long j10, int i10) {
        c2.b bVarG = g();
        return bVarG != null ? bVarG.I0(j10, i10) : q1.e.f16606b.c();
    }

    public final j0 e() {
        j0 j0Var = (j0) this.f6985c.b();
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final d f() {
        return this.f6983a;
    }

    public final c2.b g() {
        d dVar = this.f6983a;
        if (dVar != null) {
            return dVar.h2();
        }
        return null;
    }

    public final j0 h() {
        return this.f6986d;
    }

    public final void i(l9.a aVar) {
        this.f6985c = aVar;
    }

    public final void j(d dVar) {
        this.f6984b = dVar;
    }

    public final void k(d dVar) {
        this.f6983a = dVar;
    }

    public final void l(j0 j0Var) {
        this.f6986d = j0Var;
    }
}
