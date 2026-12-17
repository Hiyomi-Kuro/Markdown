package a5;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f221q = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, y4.p.b bVar) {
            return bVar instanceof z4.c ? bVar : obj;
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u(codexArg1, (y4.p.b) codexArg2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f222q = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, y4.p.b bVar) {
            return bVar instanceof a5.d ? bVar : obj;
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u(codexArg1, (y4.p.b) codexArg2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f223q = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, y4.p.b bVar) {
            return bVar instanceof h5.u ? bVar : obj;
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u(codexArg1, (y4.p.b) codexArg2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f224q = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, y4.p.b bVar) {
            return bVar instanceof h5.k ? bVar : obj;
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u(codexArg1, (y4.p.b) codexArg2);
        }
    }

    public static final d5.g b(Context context, y4.i iVar) {
        d5.g.a aVarE0 = d5.g.e0();
        aVarE0.A(d(iVar));
        aVarE0.C(k(e(iVar.a()), context));
        aVarE0.w(k(c(iVar.a()), context));
        aVarE0.t(iVar.a().b(null, a.f221q) != null);
        if (iVar.a().b(null, b.f222q) != null) {
            aVarE0.y(d5.i.BACKGROUND_NODE);
        }
        if (iVar instanceof y4.j) {
            i(aVarE0, (y4.j) iVar);
        } else if (iVar instanceof h5.h) {
            h(aVarE0, (h5.h) iVar);
        } else if (iVar instanceof h5.i) {
            j(aVarE0, (h5.i) iVar);
        } else if (iVar instanceof h5.g) {
            g(aVarE0, (h5.g) iVar);
        }
        if (iVar instanceof y4.k) {
            List listE = ((y4.k) iVar).e();
            ArrayList arrayList = new ArrayList(z8.u.w(listE, 10));
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(b(context, (y4.i) it.next()));
            }
            aVarE0.s(arrayList);
        }
        return (d5.g) aVarE0.j();
    }

    private static final m5.d c(y4.p pVar) {
        m5.d dVarE;
        h5.k kVar = (h5.k) pVar.b(null, d.f224q);
        return (kVar == null || (dVarE = kVar.e()) == null) ? m5.d.e.f14371a : dVarE;
    }

    private static final d5.h d(y4.i iVar) {
        if (iVar instanceof h5.g) {
            return d5.h.BOX;
        }
        if (iVar instanceof h5.i) {
            return q0.a(iVar.a()) ? d5.h.RADIO_ROW : d5.h.ROW;
        }
        if (iVar instanceof h5.h) {
            return q0.a(iVar.a()) ? d5.h.RADIO_COLUMN : d5.h.COLUMN;
        }
        if (iVar instanceof l5.a) {
            return d5.h.TEXT;
        }
        if (iVar instanceof h5.j) {
            return d5.h.SPACER;
        }
        if (iVar instanceof y4.j) {
            return d5.h.IMAGE;
        }
        if (iVar instanceof s0) {
            return d5.h.REMOTE_VIEWS_ROOT;
        }
        if (iVar instanceof t) {
            return d5.h.SIZE_BOX;
        }
        throw new IllegalArgumentException("Unknown element type " + iVar.getClass().getCanonicalName());
    }

    private static final m5.d e(y4.p pVar) {
        m5.d dVarE;
        h5.u uVar = (h5.u) pVar.b(null, c.f223q);
        return (uVar == null || (dVarE = uVar.e()) == null) ? m5.d.e.f14371a : dVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(int i10) {
        return "appWidgetLayout-" + i10;
    }

    private static final void g(d5.g.a aVar, h5.g gVar) {
        aVar.x(m(gVar.i().g()));
        aVar.B(l(gVar.i().h()));
    }

    private static final void h(d5.g.a aVar, h5.h hVar) {
        aVar.x(m(hVar.i()));
    }

    private static final void i(d5.g.a aVar, y4.j jVar) {
        d5.b bVar;
        int iE = jVar.e();
        h5.f.a aVar2 = h5.f.f11591b;
        if (h5.f.g(iE, aVar2.c())) {
            bVar = d5.b.FIT;
        } else if (h5.f.g(iE, aVar2.a())) {
            bVar = d5.b.CROP;
        } else {
            if (!h5.f.g(iE, aVar2.b())) {
                throw new IllegalStateException(("Unknown content scale " + ((Object) h5.f.i(jVar.e()))).toString());
            }
            bVar = d5.b.FILL_BOUNDS;
        }
        aVar.z(bVar);
        aVar.v(!y4.t.c(jVar));
        aVar.u(jVar.d() != null);
    }

    private static final void j(d5.g.a aVar, h5.i iVar) {
        aVar.B(l(iVar.j()));
    }

    private static final d5.c k(m5.d dVar, Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e1.f178a.a(dVar);
        }
        m5.d dVarH = h0.h(dVar, context);
        if (dVarH instanceof m5.d.a) {
            return d5.c.EXACT;
        }
        if (dVarH instanceof m5.d.e) {
            return d5.c.WRAP;
        }
        if (dVarH instanceof m5.d.c) {
            return d5.c.FILL;
        }
        if (dVarH instanceof m5.d.b) {
            return d5.c.EXPAND;
        }
        throw new IllegalStateException("After resolution, no other type should be present");
    }

    private static final d5.j l(int i10) {
        h5.a.c.C0203a c0203a = h5.a.c.f11567b;
        if (h5.a.c.g(i10, c0203a.c())) {
            return d5.j.TOP;
        }
        if (h5.a.c.g(i10, c0203a.b())) {
            return d5.j.CENTER_VERTICALLY;
        }
        if (h5.a.c.g(i10, c0203a.a())) {
            return d5.j.BOTTOM;
        }
        throw new IllegalStateException(("unknown vertical alignment " + ((Object) h5.a.c.i(i10))).toString());
    }

    private static final d5.d m(int i10) {
        h5.a.b.C0202a c0202a = h5.a.b.f11562b;
        if (h5.a.b.g(i10, c0202a.c())) {
            return d5.d.START;
        }
        if (h5.a.b.g(i10, c0202a.a())) {
            return d5.d.CENTER_HORIZONTALLY;
        }
        if (h5.a.b.g(i10, c0202a.b())) {
            return d5.d.END;
        }
        throw new IllegalStateException(("unknown horizontal alignment " + ((Object) h5.a.b.i(i10))).toString());
    }
}
