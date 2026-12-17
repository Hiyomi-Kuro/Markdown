package a5;

import static c.j0.a;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f294q = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(y4.p.b bVar) {
            return Boolean.valueOf(bVar instanceof z4.c);
        }

        @Override
        public final Object m(Object value) {
            return a((y4.p.b) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f295q = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y8.v a(y8.v vVar, y4.p.b bVar) {
            return bVar instanceof z4.c ? y8.c0.a(bVar, vVar.d()) : y8.c0.a(vVar.c(), ((y4.p) vVar.d()).d(bVar));
        }

        @Override
        public final Object u(Object first, Object second) {
            return a((y8.v) first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f296q = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(y4.p.b bVar) {
            return Boolean.valueOf((bVar instanceof h5.u) || (bVar instanceof h5.k) || (bVar instanceof q));
        }

        @Override
        public final Object m(Object value) {
            return a((y4.p.b) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f297q = new d();

        d() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v a(v vVar, y4.p.b bVar) {
            return ((bVar instanceof h5.u) || (bVar instanceof h5.k) || (bVar instanceof q)) ? v.d(vVar, vVar.f().d(bVar), null, 2, null) : v.d(vVar, null, vVar.e().d(bVar), 1, null);
        }

        @Override
        public final Object u(Object first, Object second) {
            return a((v) first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f298q = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y4.i a(y4.i iVar) {
            return l0.j(iVar);
        }

        @Override
        public final Object m(Object value) {
            return a((y4.i) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f f299q = new f();

        public f() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object a(Object obj, y4.p.b bVar) {
            return bVar instanceof h5.k ? bVar : obj;
        }

        @Override
        public final Object u(Object first, Object second) {
            return a(first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class g extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f300q = new g();

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object a(Object obj, y4.p.b bVar) {
            return bVar instanceof h5.u ? bVar : obj;
        }

        @Override
        public final Object u(Object first, Object second) {
            return a(first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class h extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final h f301q = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object a(Object obj, y4.p.b bVar) {
            return bVar instanceof h5.k ? bVar : obj;
        }

        @Override
        public final Object u(Object first, Object second) {
            return a(first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class i extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final i f302q = new i();

        public i() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object a(Object obj, y4.p.b bVar) {
            return bVar instanceof h5.u ? bVar : obj;
        }

        @Override
        public final Object u(Object first, Object second) {
            return a(first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class j extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j f303q = new j();

        public j() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(y4.p.b bVar) {
            return Boolean.valueOf(bVar instanceof y4.d);
        }

        @Override
        public final Object m(Object value) {
            return a((y4.p.b) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class k extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final k f304q = new k();

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y8.v a(y8.v vVar, y4.p.b bVar) {
            return bVar instanceof y4.d ? y8.c0.a(bVar, vVar.d()) : y8.c0.a(vVar.c(), ((y4.p) vVar.d()).d(bVar));
        }

        @Override
        public final Object u(Object first, Object second) {
            return a((y8.v) first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class l extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final l f305q = new l();

        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(y4.p.b bVar) {
            return Boolean.valueOf(bVar instanceof z4.c);
        }

        @Override
        public final Object m(Object value) {
            return a((y4.p.b) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class m extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final m f306q = new m();

        public m() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y8.v a(y8.v vVar, y4.p.b bVar) {
            return bVar instanceof z4.c ? y8.c0.a(bVar, vVar.d()) : y8.c0.a(vVar.c(), ((y4.p) vVar.d()).d(bVar));
        }

        @Override
        public final Object u(Object first, Object second) {
            return a((y8.v) first, (y4.p.b) second);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class n extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f307q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ y4.i f308r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(boolean z10, y4.i iVar) {
            super(1);
            this.f307q = z10;
            this.f308r = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(y4.p.b bVar) {
            return Boolean.valueOf((this.f307q && Build.VERSION.SDK_INT <= 30) || ((bVar instanceof z4.c) && !l0.g(this.f308r)));
        }

        @Override
        public final Object m(Object value) {
            return a((y4.p.b) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class o extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final o f309q = new o();

        o() {
            super(2);
        }

        public final Integer a(int i10, y4.p.b bVar) {
            if (bVar instanceof z4.c) {
                i10++;
            }
            return Integer.valueOf(i10);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (y4.p.b) obj2);
        }
    }

    private static final void c(y4.k kVar) {
        if (!kVar.e().isEmpty()) {
            List listE = kVar.e();
            if (!a(listE) || !listE.isEmpty()) {
                Iterator it = listE.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!(((y4.i) it.next()) instanceof t)) {
                        }
                    }
                }
            }
            for (Object child : kVar.e()) {
            y4.i iVar = (y4.i) child;
                m9.t.c(iVar, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
                t tVar = (t) iVar;
                if (tVar.e().size() != 1) {
                    h5.g gVar = new h5.g();
                    z8.u.B(gVar.e(), tVar.e());
                    tVar.e().clear();
                    tVar.e().add(gVar);
                }
            }
            return;
        }
        if (kVar.e().size() == 1) {
            return;
        }
        h5.g gVar2 = new h5.g();
        z8.u.B(gVar2.e(), kVar.e());
        kVar.e().clear();
        kVar.e().add(gVar2);
    }

    private static final y4.p d(List list) {
        y4.p pVarD;
        y4.p aVar = y4.p.f23596a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y4.p pVar = (y4.p) it.next();
            if (pVar != null && (pVarD = aVar.d(pVar)) != null) {
                aVar = pVarD;
            }
        }
        return aVar;
    }

    private static final y8.v e(y4.p pVar) {
        y8.v vVarA = pVar.c(a.f294q) ? (y8.v) pVar.b(y8.c0.a(null, y4.p.f23596a), b.f295q) : y8.c0.a(null, pVar);
        z4.c cVar = (z4.c) vVarA.a();
        y4.p pVar2 = (y4.p) vVarA.b();
        z4.a aVarE = cVar != null ? cVar.e() : null;
        return aVarE instanceof z4.f ? y8.c0.a(aVarE, pVar2) : y8.c0.a(null, pVar2);
    }

    private static final v f(y4.p pVar) {
        return pVar.c(c.f296q) ? (v) pVar.b(new v(null, null, 3, null), d.f297q) : new v(null, pVar, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(y4.i iVar) {
        return false;
    }

    public static final void h(s0 s0Var) {
        c(s0Var);
        i(s0Var);
        k(s0Var, e.f298q);
    }

    private static final void i(y4.k kVar) {
        m5.d dVarE;
        m5.d dVarE2;
        for (Object child : kVar.e()) {
            y4.i iVar = (y4.i) child;
            if (iVar instanceof y4.k) {
                i((y4.k) iVar);
            }
        }
        h5.k kVar2 = (h5.k) kVar.a().b(null, f.f299q);
        if (kVar2 == null || (dVarE = kVar2.e()) == null) {
            dVarE = m5.d.e.f14371a;
        }
        if (dVarE instanceof m5.d.e) {
            List listE = kVar.e();
            if (!a(listE) || !listE.isEmpty()) {
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    h5.k kVar3 = (h5.k) ((y4.i) it.next()).a().b(null, h.f301q);
                    if ((kVar3 != null ? kVar3.e() : null) instanceof m5.d.c) {
                        kVar.c(h5.s.a(kVar.a()));
                        break;
                    }
                }
            }
        }
        h5.u uVar = (h5.u) kVar.a().b(null, g.f300q);
        if (uVar == null || (dVarE2 = uVar.e()) == null) {
            dVarE2 = m5.d.e.f14371a;
        }
        if (dVarE2 instanceof m5.d.e) {
            List listE2 = kVar.e();
            if (a(listE2) && listE2.isEmpty()) {
                return;
            }
            Iterator it2 = listE2.iterator();
            while (it2.hasNext()) {
                h5.u uVar2 = (h5.u) ((y4.i) it2.next()).a().b(null, i.f302q);
                if ((uVar2 != null ? uVar2.e() : null) instanceof m5.d.c) {
                    kVar.c(h5.s.c(kVar.a()));
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y4.i j(y4.i iVar) {
        y4.j jVar;
        if ((iVar instanceof t) || !iVar.a().c(new n(false, iVar))) {
            return iVar;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        y4.p pVarA = iVar.a();
        y8.v vVarA = pVarA.c(j.f303q) ? (y8.v) pVarA.b(y8.c0.a(null, y4.p.f23596a), k.f304q) : y8.c0.a(null, pVarA);
        y4.d dVar = (y4.d) vVarA.a();
        y4.p pVar = (y4.p) vVarA.b();
        if (dVar != null && (dVar instanceof y4.d.a)) {
            arrayList2.add(dVar);
        }
        m(pVar);
        y8.v vVarA2 = pVar.c(l.f305q) ? (y8.v) pVar.b(y8.c0.a(null, y4.p.f23596a), m.f306q) : y8.c0.a(null, pVar);
        z4.c cVar = (z4.c) vVarA2.a();
        y4.p pVar2 = (y4.p) vVarA2.b();
        arrayList.add(cVar);
        if (cVar == null || g(iVar)) {
            jVar = null;
        } else {
            int iF = cVar.f();
            y4.u uVarB = iF != 0 ? y4.t.b(iF) : y4.t.b(m0.f314a);
            jVar = new y4.j();
            jVar.c(h5.s.b(y4.p.f23596a));
            jVar.i(uVarB);
        }
        v vVarF = f(pVar2);
        y4.p pVarA2 = vVarF.a();
        y4.p pVarB = vVarF.b();
        arrayList.add(pVarA2);
        arrayList2.add(h5.s.b(pVarB));
        h5.g gVar = new h5.g();
        gVar.c(d(arrayList));
        iVar.c(d(arrayList2));
        y4.m.b(gVar, null);
        y4.m.a(gVar, iVar);
        y4.m.b(gVar, jVar);
        return gVar;
    }

    private static final void k(y4.k kVar, l9.l lVar) {
        int i10 = 0;
        for (Object obj : kVar.e()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            y4.i iVar = (y4.i) lVar.m((y4.i) obj);
            kVar.e().set(i10, iVar);
            if (iVar instanceof y4.k) {
                k((y4.k) iVar, lVar);
            }
            i10 = i11;
        }
    }

    public static final Map l(y4.k kVar) {
        List listE = kVar.e();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 0;
        for (Object obj : listE) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            y4.i iVar = (y4.i) obj;
            y8.v vVarE = e(iVar.a());
            z4.f fVar = (z4.f) vVarE.a();
            y4.p pVar = (y4.p) vVarE.b();
            if (fVar != null && !(iVar instanceof t)) {
                String str = fVar.d() + '+' + i10;
                z4.f fVar2 = new z4.f(str, fVar.c());
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(fVar2);
                iVar.c(pVar.d(new z4.c(fVar2, 0, 2, null)));
            }
            if (iVar instanceof y4.k) {
                for (Object entryObject : l((y4.k) iVar).entrySet()) {
                    Map.Entry entry = (Map.Entry) entryObject;
                    String str2 = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    Object arrayList2 = linkedHashMap.get(str2);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(str2, arrayList2);
                    }
                    ((List) arrayList2).addAll(list);
                }
            }
            i10 = i11;
        }
        return linkedHashMap;
    }

    private static final void m(y4.p pVar) {
        if (((Number) pVar.b(0, o.f309q)).intValue() > 1) {
            Log.w("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
        }
    }
}
