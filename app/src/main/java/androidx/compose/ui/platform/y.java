package androidx.compose.ui.platform;

import android.content.res.Resources;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3220a;

        static {
            int[] iArr = new int[s2.a.values().length];
            try {
                iArr[s2.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s2.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s2.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3220a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f3221q = new b();

        b() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001a  */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(j2.n0 n0Var) {
            boolean z10 = false;
            q2.k kVarC = n0Var.c();
            if (kVarC != null) {
                z10 = kVarC.x() && kVarC.j(q2.w.f16720a.g());
            }
            return Boolean.valueOf(z10);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((j2.n0) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p.m f3222q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p.m mVar) {
            super(1);
            this.f3222q = mVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(q2.r rVar) {
            return Boolean.valueOf(this.f3222q.a(rVar.q()));
        }

        @Override
        public Object m(Object codexArg1) {
            return m((q2.r) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Resources f3223q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Resources resources) {
            super(1);
            this.f3223q = resources;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(q2.r rVar) {
            return Boolean.valueOf(y.u(rVar, this.f3223q));
        }

        @Override
        public Object m(Object codexArg1) {
            return m((q2.r) codexArg1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(q2.a aVar, Object obj) {
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof q2.a)) {
            return false;
        }
        q2.a aVar2 = (q2.a) obj;
        if (!m9.t.a(aVar.b(), aVar2.b())) {
            return false;
        }
        if (aVar.a() != null || aVar2.a() == null) {
            return aVar.a() == null || aVar2.a() != null;
        }
        return false;
    }

    private static final String m(q2.r rVar, Resources resources) {
        q2.k kVarP = rVar.b().p();
        q2.w wVar = q2.w.f16720a;
        Collection collection = (Collection) q2.l.a(kVarP, wVar.d());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) q2.l.a(kVarP, wVar.H());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) q2.l.a(kVarP, wVar.g());
        if (charSequence == null || charSequence.length() == 0) {
            return resources.getString(k1.t.f13188h);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(q2.r rVar) {
        return !rVar.p().j(q2.w.f16720a.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(q2.r rVar) {
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        if (kVarY.j(wVar.g()) && !m9.t.a(q2.l.a(rVar.y(), wVar.i()), Boolean.TRUE)) {
            return true;
        }
        j2.n0 n0VarP = p(rVar.s(), b.f3221q);
        if (n0VarP != null) {
            q2.k kVarC = n0VarP.c();
            if (!(kVarC != null ? m9.t.a(q2.l.a(kVarC, wVar.i()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j2.n0 p(j2.n0 n0Var, l9.l lVar) {
        for (j2.n0 n0VarZ0 = n0Var.z0(); n0VarZ0 != null; n0VarZ0 = n0VarZ0.z0()) {
            if (((Boolean) lVar.m(n0VarZ0)).booleanValue()) {
                return n0VarZ0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(q2.r rVar) {
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        s2.a aVar = (s2.a) q2.l.a(kVarY, wVar.K());
        q2.f fVar = (q2.f) q2.l.a(rVar.y(), wVar.B());
        boolean z10 = aVar != null;
        if (((Boolean) q2.l.a(rVar.y(), wVar.D())) != null) {
            if (!(fVar != null ? q2.f.m(fVar.p(), q2.f.f16645b.h()) : false)) {
                return true;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(q2.r rVar, Resources resources) {
        int iL;
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        Object objA = q2.l.a(kVarY, wVar.F());
        s2.a aVar = (s2.a) q2.l.a(rVar.y(), wVar.K());
        q2.f fVar = (q2.f) q2.l.a(rVar.y(), wVar.B());
        if (aVar != null) {
            int i10 = a.f3220a[aVar.ordinal()];
            if (i10 == 1) {
                if ((fVar == null ? false : q2.f.m(fVar.p(), q2.f.f16645b.g())) && objA == null) {
                    objA = resources.getString(k1.t.f13190j);
                }
            } else if (i10 == 2) {
                if ((fVar == null ? false : q2.f.m(fVar.p(), q2.f.f16645b.g())) && objA == null) {
                    objA = resources.getString(k1.t.f13189i);
                }
            } else {
                if (i10 != 3) {
                    throw new y8.t();
                }
                if (objA == null) {
                    objA = resources.getString(k1.t.f13185e);
                }
            }
        }
        Boolean bool = (Boolean) q2.l.a(rVar.y(), wVar.D());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(fVar == null ? false : q2.f.m(fVar.p(), q2.f.f16645b.h())) && objA == null) {
                objA = zBooleanValue ? resources.getString(k1.t.f13187g) : resources.getString(k1.t.f13186f);
            }
        }
        q2.e eVar = (q2.e) q2.l.a(rVar.y(), wVar.A());
        if (eVar != null) {
            if (eVar != q2.e.f16639d.a()) {
                if (objA == null) {
                    s9.b bVarC = eVar.c();
                    float fB = ((((Number) bVarC.e()).floatValue() - ((Number) bVarC.p()).floatValue()) > 0.0f ? 1 : ((((Number) bVarC.e()).floatValue() - ((Number) bVarC.p()).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (eVar.b() - ((Number) bVarC.p()).floatValue()) / (((Number) bVarC.e()).floatValue() - ((Number) bVarC.p()).floatValue());
                    if (fB < 0.0f) {
                        fB = 0.0f;
                    }
                    if (fB > 1.0f) {
                        fB = 1.0f;
                    }
                    if (fB == 0.0f) {
                        iL = 0;
                    } else {
                        iL = 100;
                        if (!(fB == 1.0f)) {
                            iL = s9.g.l(Math.round(fB * 100), 1, 99);
                        }
                    }
                    objA = resources.getString(k1.t.f13193m, Integer.valueOf(iL));
                }
            } else if (objA == null) {
                objA = resources.getString(k1.t.f13184d);
            }
        }
        if (rVar.y().j(wVar.g())) {
            objA = m(rVar, resources);
        }
        return (String) objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t2.e s(q2.r rVar) {
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        t2.e eVar = (t2.e) q2.l.a(kVarY, wVar.g());
        List list = (List) q2.l.a(rVar.y(), wVar.H());
        return eVar == null ? list != null ? (t2.e) z8.u.d0(list) : null : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(q2.r rVar) {
        return rVar.r().getLayoutDirection() == f3.v.Rtl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(q2.r rVar, Resources resources) {
        List list = (List) q2.l.a(rVar.y(), q2.w.f16720a.d());
        return !q2.v.c(rVar) && (rVar.y().x() || (rVar.C() && ((list != null ? (String) z8.u.d0(list) : null) != null || s(rVar) != null || r(rVar, resources) != null || q(rVar))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(q2.r rVar, q2.k kVar) {
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            if (!rVar.p().j((q2.a0) ((Map.Entry) it.next()).getKey())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(p.m mVar, p.d0 d0Var, p.d0 d0Var2, Resources resources) {
        d0Var.i();
        d0Var2.i();
        q2.t tVar = (q2.t) mVar.b(-1);
        q2.r rVarB = tVar != null ? tVar.b() : null;
        m9.t.b(rVarB);
        List listF = q2.f0.f(rVarB, new c(mVar), new d(resources), z8.u.e(rVarB));
        int iN = z8.u.n(listF);
        int i10 = 1;
        if (1 > iN) {
            return;
        }
        while (true) {
            int iQ = ((q2.r) listF.get(i10 - 1)).q();
            int iQ2 = ((q2.r) listF.get(i10)).q();
            d0Var.r(iQ, iQ2);
            d0Var2.r(iQ2, iQ);
            if (i10 == iN) {
                return;
            } else {
                i10++;
            }
        }
    }
}
