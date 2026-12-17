package g6;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.fragment.app.a0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f10783a;

        a(Rect rect) {
            this.f10783a = rect;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements l.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f10786b;

        b(View view, ArrayList arrayList) {
            this.f10785a = view;
            this.f10786b = arrayList;
        }

        @Override // g6.l.f
        public void a(l lVar) {
        }

        @Override // g6.l.f
        public void b(l lVar) {
        }

        @Override // g6.l.f
        public void c(l lVar) {
            lVar.R(this);
            this.f10785a.setVisibility(8);
            int size = this.f10786b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f10786b.get(i10)).setVisibility(0);
            }
        }

        @Override // g6.l.f
        public void d(l lVar) {
            lVar.R(this);
            lVar.a(this);
        }

        @Override // g6.l.f
        public void e(l lVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f10789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f10790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f10791d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f10792e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f10793f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f10788a = obj;
            this.f10789b = arrayList;
            this.f10790c = obj2;
            this.f10791d = arrayList2;
            this.f10792e = obj3;
            this.f10793f = arrayList3;
        }

        @Override // g6.l.f
        public void c(l lVar) {
            lVar.R(this);
        }

        @Override // g6.m, g6.l.f
        public void d(l lVar) {
            Object obj = this.f10788a;
            if (obj != null) {
                e.this.w(obj, this.f10789b, null);
            }
            Object obj2 = this.f10790c;
            if (obj2 != null) {
                e.this.w(obj2, this.f10791d, null);
            }
            Object obj3 = this.f10792e;
            if (obj3 != null) {
                e.this.w(obj3, this.f10793f, null);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements z3.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f10795a;

        d(l lVar) {
            this.f10795a = lVar;
        }

        @Override // z3.e.a
        public void onCancel() {
            this.f10795a.g();
        }
    }

    /* JADX INFO: renamed from: g6.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0184e implements l.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f10797a;

        C0184e(Runnable runnable) {
            this.f10797a = runnable;
        }

        @Override // g6.l.f
        public void a(l lVar) {
        }

        @Override // g6.l.f
        public void b(l lVar) {
        }

        @Override // g6.l.f
        public void c(l lVar) {
            this.f10797a.run();
        }

        @Override // g6.l.f
        public void d(l lVar) {
        }

        @Override // g6.l.f
        public void e(l lVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f extends l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f10799a;

        f(Rect rect) {
            this.f10799a = rect;
        }
    }

    private static boolean v(l lVar) {
        return (androidx.fragment.app.a0.i(lVar.B()) && androidx.fragment.app.a0.i(lVar.C()) && androidx.fragment.app.a0.i(lVar.D())) ? false : true;
    }

    @Override // androidx.fragment.app.a0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((l) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.a0
    public void b(Object obj, ArrayList arrayList) {
        l lVar = (l) obj;
        if (lVar == null) {
            return;
        }
        int i10 = 0;
        if (lVar instanceof __NativeAlias_p_f6f0e8) {
            __NativeAlias_p_f6f0e8 pVar = (__NativeAlias_p_f6f0e8) lVar;
            int iJ0 = pVar.j0();
            while (i10 < iJ0) {
                b(pVar.i0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (v(lVar) || !androidx.fragment.app.a0.i(lVar.E())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            lVar.b((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.a0
    public void c(ViewGroup viewGroup, Object obj) {
        n.a(viewGroup, (l) obj);
    }

    @Override // androidx.fragment.app.a0
    public boolean e(Object obj) {
        return obj instanceof l;
    }

    @Override // androidx.fragment.app.a0
    public Object f(Object obj) {
        if (obj != null) {
            return ((l) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.a0
    public Object j(Object obj, Object obj2, Object obj3) {
        l lVarO0 = (l) obj;
        l lVar = (l) obj2;
        l lVar2 = (l) obj3;
        if (lVarO0 != null && lVar != null) {
            lVarO0 = new __NativeAlias_p_f6f0e8().g0(lVarO0).g0(lVar).o0(1);
        } else if (lVarO0 == null) {
            lVarO0 = lVar != null ? lVar : null;
        }
        if (lVar2 == null) {
            return lVarO0;
        }
        __NativeAlias_p_f6f0e8 pVar = new __NativeAlias_p_f6f0e8();
        if (lVarO0 != null) {
            pVar.g0(lVarO0);
        }
        pVar.g0(lVar2);
        return pVar;
    }

    @Override // androidx.fragment.app.a0
    public Object k(Object obj, Object obj2, Object obj3) {
        __NativeAlias_p_f6f0e8 pVar = new __NativeAlias_p_f6f0e8();
        if (obj != null) {
            pVar.g0((l) obj);
        }
        if (obj2 != null) {
            pVar.g0((l) obj2);
        }
        if (obj3 != null) {
            pVar.g0((l) obj3);
        }
        return pVar;
    }

    @Override // androidx.fragment.app.a0
    public void m(Object obj, View view, ArrayList arrayList) {
        ((l) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.a0
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((l) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.a0
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((l) obj).X(new f(rect));
        }
    }

    @Override // androidx.fragment.app.a0
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((l) obj).X(new a(rect));
        }
    }

    @Override // androidx.fragment.app.a0
    public void q(androidx.fragment.app.i iVar, Object obj, z3.e eVar, Runnable runnable) {
        l lVar = (l) obj;
        eVar.b(new d(lVar));
        lVar.a(new C0184e(runnable));
    }

    @Override // androidx.fragment.app.a0
    public void s(Object obj, View view, ArrayList arrayList) {
        __NativeAlias_p_f6f0e8 pVar = (__NativeAlias_p_f6f0e8) obj;
        List listE = pVar.E();
        listE.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.a0.d(listE, (View) arrayList.get(i10));
        }
        listE.add(view);
        arrayList.add(view);
        b(pVar, arrayList);
    }

    @Override // androidx.fragment.app.a0
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        __NativeAlias_p_f6f0e8 pVar = (__NativeAlias_p_f6f0e8) obj;
        if (pVar != null) {
            pVar.E().clear();
            pVar.E().addAll(arrayList2);
            w(pVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.a0
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        __NativeAlias_p_f6f0e8 pVar = new __NativeAlias_p_f6f0e8();
        pVar.g0((l) obj);
        return pVar;
    }

    public void w(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        l lVar = (l) obj;
        int i10 = 0;
        if (lVar instanceof __NativeAlias_p_f6f0e8) {
            __NativeAlias_p_f6f0e8 pVar = (__NativeAlias_p_f6f0e8) lVar;
            int iJ0 = pVar.j0();
            while (i10 < iJ0) {
                w(pVar.i0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (v(lVar)) {
            return;
        }
        List listE = lVar.E();
        if (listE.size() == arrayList.size() && listE.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                lVar.b((View) arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                lVar.S((View) arrayList.get(size2));
            }
        }
    }
}
