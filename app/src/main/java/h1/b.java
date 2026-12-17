package h1;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.l f11346p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.l f11347q;

        a(l9.l lVar, l9.l lVar2) {
            this.f11346p = lVar;
            this.f11347q = lVar2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d m(q qVar) {
            long j10;
            synchronized (w.O()) {
                j10 = w.n();
                w.A(w.n() + (long) 1);
            }
            return new d(j10, qVar, this.f11346p, this.f11347q);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((q) codexArg1);
        }
    }

    /* JADX INFO: renamed from: h1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0194b implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.l f11348p;

        C0194b(l9.l lVar) {
            this.f11348p = lVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final i m(q qVar) {
            long j10;
            synchronized (w.O()) {
                j10 = w.n();
                w.A(w.n() + (long) 1);
            }
            return new i(j10, qVar, this.f11348p);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((q) codexArg1);
        }
    }

    public b(long j10, q qVar) {
        super(j10, qVar, null, new l9.l() { // from class: h1.a
            @Override // l9.l
            public final Object m(Object obj) {
                return b.V(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 V(Object obj) {
        synchronized (w.O()) {
            List list = w.l();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((l9.l) list.get(i10)).m(obj);
            }
        }
        return y8.n0.f23721a;
    }

    @Override // h1.d
    public n C() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // h1.d
    public d R(l9.l lVar, l9.l lVar2) {
        l9.l lVar3;
        Map map;
        a1.f fVar = i1.b.a();
        if (fVar != null) {
            y8.v vVarE = i1.b.e(fVar, null, false, lVar, lVar2);
            i1.a aVar = (i1.a) vVarE.c();
            l9.l lVarA = aVar.a();
            l9.l lVarB = aVar.b();
            map = (Map) vVarE.d();
            lVar = lVarA;
            lVar3 = lVarB;
        } else {
            lVar3 = lVar2;
            map = null;
        }
        d dVar = (d) w.i0(new a(lVar, lVar3));
        if (fVar != null) {
            i1.b.b(fVar, null, dVar, map);
        }
        return dVar;
    }


    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void W(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void m(l lVar) {
        W(lVar);
    }


    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void X(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void n(l lVar) {
        X(lVar);
    }

    @Override // h1.d, h1.l
    public void d() {
        synchronized (w.O()) {
            q();
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    @Override // h1.d, h1.l
    public void o() {
        w.G();
    }

    @Override // h1.d, h1.l
    public l x(l9.l lVar) {
        Map map;
        a1.f fVar = i1.b.a();
        if (fVar != null) {
            y8.v vVarE = i1.b.e(fVar, null, true, lVar, null);
            i1.a aVar = (i1.a) vVarE.c();
            l9.l lVarA = aVar.a();
            aVar.b();
            map = (Map) vVarE.d();
            lVar = lVarA;
        } else {
            map = null;
        }
        i iVar = (i) w.i0(new C0194b(lVar));
        if (fVar != null) {
            i1.b.b(fVar, null, iVar, map);
        }
        return iVar;
    }
}
