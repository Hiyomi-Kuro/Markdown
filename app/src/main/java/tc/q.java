package tc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class q {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19597p = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19598q = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19599r = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a extends tc.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q f19600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public q f19601c;

        public a(q qVar) {
            this.f19600b = qVar;
        }


        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void f(q qVar, Object obj) {
            boolean z10 = obj == null;
            q qVar2 = z10 ? this.f19600b : this.f19601c;
            if (qVar2 != null && androidx.concurrent.futures.b.a(q.o(), qVar, this, qVar2) && z10) {
                q qVar3 = this.f19600b;
                q qVar4 = this.f19601c;
                m9.t.b(qVar4);
                qVar3.k(qVar4);
            }
        }

        public void b(Object obj, Object obj2) {
            f((q) obj, obj2);
        }
    }

    private final q i(y yVar) {
        q qVar;
        Object obj;
        loop0: while (true) {
            q qVar2 = (q) f19598q.get(this);
            qVar = qVar2;
            while (true) {
                q qVar3 = null;
                while (true) {
                    obj = f19597p.get(qVar);
                    if (obj == this) {
                        if (qVar2 == qVar || androidx.concurrent.futures.b.a(f19598q, this, qVar2, qVar)) {
                            break loop0;
                        }
                        continue loop0;
                    }
                    if (r()) {
                        return null;
                    }
                    if (obj == yVar) {
                        break loop0;
                    }
                    if (obj instanceof y) {
                        ((y) obj).a(qVar);
                        continue loop0;
                    }
                    if (!(obj instanceof z)) {
                        m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        qVar3 = qVar;
                        qVar = (q) obj;
                        continue;
                    }
                    if (qVar3 != null) {
                        if (!androidx.concurrent.futures.b.a(f19597p, qVar3, qVar, ((z) obj).f19617a)) {
                            continue loop0;
                        }
                        qVar = qVar3;
                        qVar3 = null;
                        continue;
                    }
                    qVar = (q) f19598q.get(qVar);
                }
            }
        }
        return qVar;
    }

    private final q j(q qVar) {
        while (qVar.r()) {
            qVar = (q) f19598q.get(qVar);
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(q qVar) {
        q qVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19598q;
        do {
            qVar2 = (q) atomicReferenceFieldUpdater.get(qVar);
            if (l() != qVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f19598q, qVar, qVar2, this));
        if (r()) {
            qVar.i(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater o() {
        return f19597p;
    }

    private final z u() {
        z zVar = (z) f19599r.get(this);
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z(this);
        f19599r.set(this, zVar2);
        return zVar2;
    }

    public final boolean h(q qVar) {
        f19598q.set(qVar, this);
        f19597p.set(qVar, this);
        while (l() == this) {
            if (androidx.concurrent.futures.b.a(f19597p, this, this, qVar)) {
                qVar.k(this);
                return true;
            }
        }
        return false;
    }

    public final Object l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19597p;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof y)) {
                return obj;
            }
            ((y) obj).a(this);
        }
    }

    public final q m() {
        q qVar;
        Object objL = l();
        z zVar = objL instanceof z ? (z) objL : null;
        if (zVar != null && (qVar = zVar.f19617a) != null) {
            return qVar;
        }
        m9.t.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (q) objL;
    }

    public final q n() {
        q qVarI = i(null);
        return qVarI == null ? j((q) f19598q.get(this)) : qVarI;
    }

    public boolean r() {
        return l() instanceof z;
    }

    public boolean s() {
        return t() == null;
    }

    public final q t() {
        Object objL;
        q qVar;
        do {
            objL = l();
            if (objL instanceof z) {
                return ((z) objL).f19617a;
            }
            if (objL == this) {
                return (q) objL;
            }
            m9.t.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            qVar = (q) objL;
        } while (!androidx.concurrent.futures.b.a(f19597p, this, objL, qVar.u()));
        qVar.i(null);
        return null;
    }

    public String toString() {
        return new m9.e0(this, oc.n0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) { // from class: tc.q.b
            @Override // t9.l
            public Object get() {
                return oc.n0.a(this.f14404q);
            }
        } + "@" + oc.n0.b(this);
    }

    public final int v(q qVar, q qVar2, a aVar) {
        f19598q.set(qVar, this);
        f19597p.set(qVar, qVar2);
        aVar.f19601c = qVar2;
        if (androidx.concurrent.futures.b.a(f19597p, this, qVar2, aVar)) {
            return aVar.a(this) == null ? 1 : 2;
        }
        return 0;
    }
}
