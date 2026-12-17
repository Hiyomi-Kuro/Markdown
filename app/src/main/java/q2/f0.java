package q2;

import j2.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator[] f16656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l9.p f16657b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f16658q = new a();

        /* JADX INFO: renamed from: q2.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0312a extends m9.v implements l9.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0312a f16659q = new C0312a();

            C0312a() {
                super(0);
            }

            @Override // l9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float b() {
                return Float.valueOf(0.0f);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m9.v implements l9.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final b f16660q = new b();

            b() {
                super(0);
            }

            @Override // l9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float b() {
                return Float.valueOf(0.0f);
            }
        }

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer a(r rVar, r rVar2) {
            k kVarY = rVar.y();
            w wVar = w.f16720a;
            return Integer.valueOf(Float.compare(((Number) kVarY.t(wVar.L(), C0312a.f16659q)).floatValue(), ((Number) rVar2.y().t(wVar.L(), b.f16660q)).floatValue()));
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((r) obj, (r) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f16661q = new b();

        b() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f16662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f16663b;

        public c(Comparator comparator, Comparator comparator2) {
            this.f16662a = comparator;
            this.f16663b = comparator2;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f16662a.compare(obj, obj2);
            return iCompare != 0 ? iCompare : this.f16663b.compare(((r) obj).s(), ((r) obj2).s());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f16664a;

        public d(Comparator comparator) {
            this.f16664a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f16664a.compare(obj, obj2);
            return iCompare != 0 ? iCompare : b9.a.d(Integer.valueOf(((r) obj).q()), Integer.valueOf(((r) obj2).q()));
        }
    }

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i10 = 0;
        while (i10 < 2) {
            comparatorArr[i10] = new d(new c(i10 == 0 ? g.f16665a : q2.d.f16638a, n0.f12508g0.b()));
            i10++;
        }
        f16656a = comparatorArr;
        f16657b = a.f16658q;
    }

    private static final void b(r rVar, ArrayList arrayList, l9.l lVar, l9.l lVar2, p.f0 f0Var) {
        boolean zBooleanValue = ((Boolean) rVar.y().t(w.f16720a.u(), b.f16661q)).booleanValue();
        if ((zBooleanValue || ((Boolean) lVar2.m(rVar)).booleanValue()) && ((Boolean) lVar.m(rVar)).booleanValue()) {
            arrayList.add(rVar);
        }
        if (zBooleanValue) {
            f0Var.r(rVar.q(), f(rVar, lVar, lVar2, rVar.m()));
            return;
        }
        List listM = rVar.m();
        int size = listM.size();
        for (int i10 = 0; i10 < size; i10++) {
            b((r) listM.get(i10), arrayList, lVar, lVar2, f0Var);
        }
    }

    private static final boolean c(ArrayList arrayList, r rVar) {
        float fK = rVar.l().k();
        float fE = rVar.l().e();
        boolean z10 = fK >= fE;
        int iN = z8.u.n(arrayList);
        if (iN >= 0) {
            int i10 = 0;
            while (true) {
                q1.g gVar = (q1.g) ((y8.v) arrayList.get(i10)).c();
                boolean z11 = gVar.k() >= gVar.e();
                if (!z10 && !z11 && Math.max(fK, gVar.k()) < Math.min(fE, gVar.e())) {
                    arrayList.set(i10, new y8.v(gVar.m(0.0f, fK, Float.POSITIVE_INFINITY, fE), ((y8.v) arrayList.get(i10)).d()));
                    ((List) ((y8.v) arrayList.get(i10)).d()).add(rVar);
                    return true;
                }
                if (i10 != iN) {
                    i10++;
                }
            }
        }
        return false;
    }

    public static final List d(r rVar, List list, l9.l lVar, p.m mVar) {
        int size = 0;
        char c10 = rVar.r().getLayoutDirection() == f3.v.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        int iN = z8.u.n(list);
        if (iN >= 0) {
            int i10 = 0;
            while (true) {
                r rVar2 = (r) list.get(i10);
                if (i10 == 0 || !c(arrayList, rVar2)) {
                    arrayList.add(new y8.v(rVar2.l(), z8.u.r(rVar2)));
                }
                if (i10 == iN) {
                    break;
                }
                i10++;
            }
        }
        z8.u.A(arrayList, g0.f16666a);
        ArrayList arrayList2 = new ArrayList();
        Comparator comparator = f16656a[c10 ^ 1];
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            y8.v vVar = (y8.v) arrayList.get(i11);
            z8.u.A((List) vVar.d(), comparator);
            arrayList2.addAll((Collection) vVar.d());
        }
        final l9.p pVar = f16657b;
        z8.u.A(arrayList2, new Comparator() { // from class: q2.e0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f0.e(pVar, obj, obj2);
            }
        });
        while (size <= z8.u.n(arrayList2)) {
            List list2 = (List) mVar.b(((r) arrayList2.get(size)).q());
            if (list2 != null) {
                if (((Boolean) lVar.m(arrayList2.get(size))).booleanValue()) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, list2);
                size += list2.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(l9.p pVar, Object obj, Object obj2) {
        return ((Number) pVar.u(obj, obj2)).intValue();
    }

    public static final List f(r rVar, l9.l lVar, l9.l lVar2, List list) {
        p.f0 f0VarC = p.n.c();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b((r) list.get(i10), arrayList, lVar, lVar2, f0VarC);
        }
        return d(rVar, arrayList, lVar2, f0VarC);
    }
}
