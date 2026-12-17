package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class q extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f5020k = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m.a f5022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l.b f5023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f5024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f5028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final rc.r f5029j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final l.b a(l.b bVar, l.b bVar2) {
            m9.t.e(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l.b f5030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f5031b;

        public b(o oVar, l.b bVar) {
            m9.t.e(bVar, "initialState");
            m9.t.b(oVar);
            this.f5031b = u.f(oVar);
            this.f5030a = bVar;
        }

        public final void a(p pVar, l.a aVar) {
            m9.t.e(aVar, "event");
            l.b bVarF = aVar.f();
            this.f5030a = q.f5020k.a(this.f5030a, bVarF);
            n nVar = this.f5031b;
            m9.t.b(pVar);
            nVar.i(pVar, aVar);
            this.f5030a = bVarF;
        }

        public final l.b b() {
            return this.f5030a;
        }
    }

    private q(p pVar, boolean z10) {
        this.f5021b = z10;
        this.f5022c = new m.a();
        l.b bVar = l.b.INITIALIZED;
        this.f5023d = bVar;
        this.f5028i = new ArrayList();
        this.f5024e = new WeakReference(pVar);
        this.f5029j = rc.g0.a(bVar);
    }

    private final void d(p pVar) {
        Iterator itDescendingIterator = this.f5022c.descendingIterator();
        m9.t.d(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.f5027h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            m9.t.b(entry);
            o oVar = (o) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f5023d) > 0 && !this.f5027h && this.f5022c.contains(oVar)) {
                l.a aVarA = l.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                l(aVarA.f());
                bVar.a(pVar, aVarA);
                k();
            }
        }
    }

    private final l.b e(o oVar) {
        b bVar;
        Map.Entry entryS = this.f5022c.s(oVar);
        l.b bVar2 = null;
        l.b bVarB = (entryS == null || (bVar = (b) entryS.getValue()) == null) ? null : bVar.b();
        if (!this.f5028i.isEmpty()) {
            ArrayList arrayList = this.f5028i;
            bVar2 = (l.b) arrayList.get(arrayList.size() - 1);
        }
        a aVar = f5020k;
        return aVar.a(aVar.a(this.f5023d, bVarB), bVar2);
    }

    private final void f(String str) {
        if (!this.f5021b || s.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(p pVar) {
        m.b.d dVarJ = this.f5022c.j();
        m9.t.d(dVarJ, "iteratorWithAdditions(...)");
        while (dVarJ.hasNext() && !this.f5027h) {
            Map.Entry entry = (Map.Entry) dVarJ.next();
            o oVar = (o) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f5023d) < 0 && !this.f5027h && this.f5022c.contains(oVar)) {
                l(bVar.b());
                l.a aVarB = l.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(pVar, aVarB);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.f5022c.size() == 0) {
            return true;
        }
        Map.Entry entryE = this.f5022c.e();
        m9.t.b(entryE);
        l.b bVarB = ((b) entryE.getValue()).b();
        Map.Entry entryL = this.f5022c.l();
        m9.t.b(entryL);
        l.b bVarB2 = ((b) entryL.getValue()).b();
        return bVarB == bVarB2 && this.f5023d == bVarB2;
    }

    private final void j(l.b bVar) {
        if (this.f5023d == bVar) {
            return;
        }
        r.a((p) this.f5024e.get(), this.f5023d, bVar);
        this.f5023d = bVar;
        if (this.f5026g || this.f5025f != 0) {
            this.f5027h = true;
            return;
        }
        this.f5026g = true;
        n();
        this.f5026g = false;
        if (this.f5023d == l.b.DESTROYED) {
            this.f5022c = new m.a();
        }
    }

    private final void k() {
        ArrayList arrayList = this.f5028i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void l(l.b bVar) {
        this.f5028i.add(bVar);
    }

    private final void n() {
        p pVar = (p) this.f5024e.get();
        if (pVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.f5027h = false;
            l.b bVar = this.f5023d;
            Map.Entry entryE = this.f5022c.e();
            m9.t.b(entryE);
            if (bVar.compareTo(((b) entryE.getValue()).b()) < 0) {
                d(pVar);
            }
            Map.Entry entryL = this.f5022c.l();
            if (!this.f5027h && entryL != null && this.f5023d.compareTo(((b) entryL.getValue()).b()) > 0) {
                g(pVar);
            }
        }
        this.f5027h = false;
        this.f5029j.setValue(b());
    }

    @Override // androidx.lifecycle.l
    public void a(o oVar) {
        p pVar;
        m9.t.e(oVar, "observer");
        f("addObserver");
        l.b bVar = this.f5023d;
        l.b bVar2 = l.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = l.b.INITIALIZED;
        }
        b bVar3 = new b(oVar, bVar2);
        if (((b) this.f5022c.p(oVar, bVar3)) == null && (pVar = (p) this.f5024e.get()) != null) {
            boolean z10 = this.f5025f != 0 || this.f5026g;
            l.b bVarE = e(oVar);
            this.f5025f++;
            while (bVar3.b().compareTo(bVarE) < 0 && this.f5022c.contains(oVar)) {
                l(bVar3.b());
                l.a aVarB = l.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(pVar, aVarB);
                k();
                bVarE = e(oVar);
            }
            if (!z10) {
                n();
            }
            this.f5025f--;
        }
    }

    @Override // androidx.lifecycle.l
    public l.b b() {
        return this.f5023d;
    }

    @Override // androidx.lifecycle.l
    public void c(o oVar) {
        m9.t.e(oVar, "observer");
        f("removeObserver");
        this.f5022c.r(oVar);
    }

    public void h(l.a aVar) {
        m9.t.e(aVar, "event");
        f("handleLifecycleEvent");
        j(aVar.f());
    }

    public void m(l.b bVar) {
        m9.t.e(bVar, "state");
        f("setCurrentState");
        j(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(p pVar) {
        this(pVar, true);
        m9.t.e(pVar, "provider");
    }
}
