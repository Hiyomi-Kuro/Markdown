package sc;

import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;
import oc.j0;
import oc.k0;
import oc.l0;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c9.i f18328p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f18329q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final qc.a f18330r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18331t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f18332u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ rc.e f18333v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f18334w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(rc.e eVar, e eVar2, c9.e eVar3) {
            super(2, eVar3);
            this.f18333v = eVar;
            this.f18334w = eVar2;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f18333v, this.f18334w, eVar);
            aVar.f18332u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18331t;
            if (i10 == 0) {
                y.b(obj);
                j0 j0Var = (j0) this.f18332u;
                rc.e eVar = this.f18333v;
                qc.s sVarL = this.f18334w.l(j0Var);
                this.f18331t = 1;
                if (rc.f.i(eVar, sVarL, this) == objF) {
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
    final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18335t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f18336u;

        b(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(qc.r rVar, c9.e eVar) {
            return ((b) a(rVar, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((qc.r) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = e.this.new b(eVar);
            bVar.f18336u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18335t;
            if (i10 == 0) {
                y.b(obj);
                qc.r rVar = (qc.r) this.f18336u;
                e eVar = e.this;
                this.f18335t = 1;
                if (eVar.f(rVar, this) == objF) {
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

    public e(c9.i iVar, int i10, qc.a aVar) {
        this.f18328p = iVar;
        this.f18329q = i10;
        this.f18330r = aVar;
    }

    static /* synthetic */ Object e(e eVar, rc.e eVar2, c9.e eVar3) {
        Object objF = k0.f(new a(eVar2, eVar, null), eVar3);
        return objF == d9.b.f() ? objF : n0.f23721a;
    }

    @Override // rc.d
    public Object a(rc.e eVar, c9.e eVar2) {
        return e(this, eVar, eVar2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // sc.m
    public rc.d b(c9.i iVar, int i10, qc.a aVar) {
        c9.i iVarY = iVar.y(this.f18328p);
        if (aVar == qc.a.SUSPEND) {
            int i11 = this.f18329q;
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = IntCompanionObject.MAX_VALUE;
                        }
                    }
                }
            }
            aVar = this.f18330r;
        }
        return (m9.t.a(iVarY, this.f18328p) && i10 == this.f18329q && aVar == this.f18330r) ? this : g(iVarY, i10, aVar);
    }

    protected String d() {
        return null;
    }

    protected abstract Object f(qc.r rVar, c9.e eVar);

    protected abstract e g(c9.i iVar, int i10, qc.a aVar);

    public rc.d h() {
        return null;
    }

    public final l9.p j() {
        return new b(null);
    }

    public final int k() {
        int i10 = this.f18329q;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    public qc.s l(j0 j0Var) {
        return qc.p.b(j0Var, this.f18328p, k(), this.f18330r, l0.ATOMIC, null, j(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        if (this.f18328p != c9.j.f7120p) {
            arrayList.add("context=" + this.f18328p);
        }
        if (this.f18329q != -3) {
            arrayList.add("capacity=" + this.f18329q);
        }
        if (this.f18330r != qc.a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f18330r);
        }
        return oc.n0.a(this) + '[' + z8.u.k0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
