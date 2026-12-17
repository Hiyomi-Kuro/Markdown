package rc;

import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import oc.t0;
import p.r;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class d0 implements a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17430c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17431t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f17432u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ int f17433v;

        a(c9.e eVar) {
            super(3, eVar);
        }

        public final Object D(e eVar, int i10, c9.e eVar2) {
            a aVar = d0.this.new a(eVar2);
            aVar.f17432u = eVar;
            aVar.f17433v = i10;
            return aVar.z(n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((e) obj, ((Number) obj2).intValue(), (c9.e) obj3);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:29:0x007d A[PHI: r1
  0x007d: PHI (r1v4 rc.e) = (r1v3 rc.e), (r1v9 rc.e) binds: [B:27:0x007a, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x008e A[PHI: r1
  0x008e: PHI (r1v5 rc.e) = (r1v3 rc.e), (r1v4 rc.e), (r1v11 rc.e) binds: [B:25:0x006e, B:30:0x008b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.c(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r1.c(r10, r9) == r0) goto L34;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            e eVar;
            y yVar;
            long j10;
            Object objF = d9.b.f();
            int i10 = this.f17431t;
            if (i10 == 0) {
                y8.y.b(obj);
                eVar = (e) this.f17432u;
                if (this.f17433v > 0) {
                    y yVar2 = y.START;
                    this.f17431t = 1;
                } else {
                    long j11 = d0.this.f17429b;
                    this.f17432u = eVar;
                    this.f17431t = 2;
                    if (t0.b(j11, this) != objF) {
                        if (d0.this.f17430c > 0) {
                            yVar = y.STOP;
                            this.f17432u = eVar;
                            this.f17431t = 3;
                            if (eVar.c(yVar, this) != objF) {
                                j10 = d0.this.f17430c;
                                this.f17432u = eVar;
                                this.f17431t = 4;
                                if (t0.b(j10, this) != objF) {
                                    y yVar3 = y.STOP_AND_RESET_REPLAY_CACHE;
                                    this.f17432u = null;
                                    this.f17431t = 5;
                                }
                            }
                        } else {
                            y yVar4 = y.STOP_AND_RESET_REPLAY_CACHE;
                            this.f17432u = null;
                            this.f17431t = 5;
                        }
                    }
                }
                return objF;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    eVar = (e) this.f17432u;
                    y8.y.b(obj);
                    if (d0.this.f17430c > 0) {
                        yVar = y.STOP;
                        this.f17432u = eVar;
                        this.f17431t = 3;
                        if (eVar.c(yVar, this) != objF) {
                            j10 = d0.this.f17430c;
                            this.f17432u = eVar;
                            this.f17431t = 4;
                            if (t0.b(j10, this) != objF) {
                            }
                        }
                    }
                    return objF;
                }
                if (i10 == 3) {
                    eVar = (e) this.f17432u;
                    y8.y.b(obj);
                    j10 = d0.this.f17430c;
                    this.f17432u = eVar;
                    this.f17431t = 4;
                    if (t0.b(j10, this) != objF) {
                    }
                    return objF;
                }
                if (i10 == 4) {
                    eVar = (e) this.f17432u;
                    y8.y.b(obj);
                } else if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y yVar5 = y.STOP_AND_RESET_REPLAY_CACHE;
                this.f17432u = null;
                this.f17431t = 5;
            }
            y8.y.b(obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17435t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f17436u;

        b(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(y yVar, c9.e eVar) {
            return ((b) a(yVar, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((y) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(eVar);
            bVar.f17436u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f17435t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return e9.b.a(((y) this.f17436u) != y.START);
        }
    }

    public d0(long j10, long j11) {
        this.f17429b = j10;
        this.f17430c = j11;
        if (j10 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j10 + " ms) cannot be negative").toString());
        }
        if (j11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j11 + " ms) cannot be negative").toString());
    }

    @Override // rc.a0
    public d a(e0 e0Var) {
        return f.g(f.h(f.w(e0Var, new a(null)), new b(null)));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f17429b == d0Var.f17429b && this.f17430c == d0Var.f17430c;
    }

    public int hashCode() {
        return (r.a(this.f17429b) * 31) + r.a(this.f17430c);
    }

    public String toString() {
        List listD = z8.u.d(2);
        if (this.f17429b > 0) {
            listD.add("stopTimeout=" + this.f17429b + "ms");
        }
        if (this.f17430c < LongCompanionObject.MAX_VALUE) {
            listD.add("replayExpiration=" + this.f17430c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + z8.u.k0(z8.u.a(listD), null, null, null, 0, null, null, 63, null) + ')';
    }
}
